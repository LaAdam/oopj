package Services;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.Map;

import Booking.Booking;
import UI.BookingRepository;

public class ReportService {
    private final BookingRepository bookingRepository;
    private final Map<String, Room> rooms;

    public ReportService(BookingRepository bookingRepository, Map<String, Room> rooms) {
        if (bookingRepository == null || rooms == null) {
            throw new IllegalArgumentException("Repository and rooms map must not be null.");
        }
        this.bookingRepository = bookingRepository;
        this.rooms = rooms;
    }

    public String generateMonthlyReport(YearMonth targetMonth, Path outputFilePath) {
        LocalDate monthStart = targetMonth.atDay(1);
        LocalDate monthEndExclusive = targetMonth.plusMonths(1).atDay(1);
        int daysInMonth = targetMonth.lengthOfMonth();
        int totalRooms = rooms.size();

        long bookedRoomNights = 0;
        BigDecimal grossRevenue = BigDecimal.ZERO;
        BigDecimal totalRefunds = BigDecimal.ZERO;

        for (Booking booking : bookingRepository.getAll()) {
            String stateName = booking.getState().getName();
            LocalDate checkIn = booking.getDateRange().getFirst();
            LocalDate checkOut = booking.getDateRange().getSecond();

            boolean isRevenueStatus = stateName.equals("CONFIRMED")
                    || stateName.equals("CHECKED_IN")
                    || stateName.equals("CHECKED OUT");
            if (isRevenueStatus) {
                LocalDate overlapStart = checkIn.isAfter(monthStart) ? checkIn : monthStart;
                LocalDate overlapEnd = checkOut.isBefore(monthEndExclusive) ? checkOut : monthEndExclusive;

                if (overlapStart.isBefore(overlapEnd)) {
                    bookedRoomNights += ChronoUnit.DAYS.between(overlapStart, overlapEnd);
                }
            }
            if (YearMonth.from(checkIn).equals(targetMonth)) {
                if (isRevenueStatus) {
                    grossRevenue = grossRevenue.add(booking.getTotalAmount());
                    totalRefunds = totalRefunds.add(booking.getRefundedAmount());
                } else if (stateName.equals("CANCELLED")) {
                    totalRefunds = totalRefunds.add(booking.getRefundedAmount());
                }
            }
        }

        BigDecimal netRevenue = grossRevenue.subtract(totalRefunds).setScale(2, RoundingMode.HALF_UP);

        BigDecimal occupancyRate = BigDecimal.ZERO;
        long totalAvailableRoomNights = (long) totalRooms * daysInMonth;
        if (totalAvailableRoomNights > 0) {
            occupancyRate = BigDecimal.valueOf(bookedRoomNights)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(BigDecimal.valueOf(totalAvailableRoomNights), 2, RoundingMode.HALF_UP);
        }

        String report = String.format(
                "========================================%n" +
                "  MONTHLY HOTEL REPORT (%s)%n" +
                "========================================%n" +
                "Total Rooms         : %d%n" +
                "Days in Month       : %d%n" +
                "Booked Room-Nights  : %d / %d%n" +
                "Occupancy Rate      : %s%%%n" +
                "Gross Revenue       : %s%n" +
                "Refunds             : %s%n" +
                "Net Revenue         : %s%n" +
                "========================================",
                targetMonth,
                totalRooms,
                daysInMonth,
                bookedRoomNights,
                totalAvailableRoomNights,
                occupancyRate,
                grossRevenue.setScale(2, RoundingMode.HALF_UP),
                totalRefunds.setScale(2, RoundingMode.HALF_UP),
                netRevenue
        );

        System.out.println(report);
        exportToFile(report, outputFilePath);
        return report;
    }

    private void exportToFile(String content, Path outputFilePath) {
        try {
            Files.writeString(outputFilePath, content + System.lineSeparator(), StandardCharsets.UTF_8);
            System.out.println("Report exported to: " + outputFilePath.toAbsolutePath());
        } catch (IOException e) {
            throw new IllegalStateException("Failed to export report to file: " + outputFilePath, e);
        }
    }
}