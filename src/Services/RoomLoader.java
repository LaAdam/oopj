package Services;

import Services.RoomsFactory.RoomFactory;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RoomLoader {
    private final Map<String, RoomFactory> factories;

    public RoomLoader(Map<String, RoomFactory> factories) {
        if (factories == null || factories.isEmpty()) {
            throw new IllegalArgumentException("Room factories map must not be empty");
        }
        this.factories = Map.copyOf(factories) ;
    }

    public List<Room> loadFromFile(Path filePath, Map<String, Room> roomsByNumber) {
        if (filePath == null) {
            throw new IllegalArgumentException("Rooms file path must not be null");
        }
        if (roomsByNumber == null) {
            throw new IllegalArgumentException("Rooms map must not be null");
        }

        List<Room> rooms = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                Room room = parseLine(trimmed, lineNumber);
                roomsByNumber.put(room.getRoomNumber(), room);
                rooms.add(room);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read rooms file: " + filePath, e);
        }

        return List.copyOf(rooms);
    }

    private Room parseLine(String line, int lineNumber) {
        String[] parts = line.split(";");
        if (parts.length < 2 || parts.length > 3) {
            throw new IllegalArgumentException(
                "Invalid room format at line " + lineNumber + ": " + line
            );
        }

        String type = parts[0].trim();
        String roomNumber = parts[1].trim();
        if (type.isEmpty() || roomNumber.isEmpty()) {
            throw new IllegalArgumentException(
                "Room type and number are required at line " + lineNumber
            );
        }

        RoomStatus status = resolveStatus(parts, lineNumber);

        RoomFactory factory = factories.get(type);
        if (factory == null) {
            throw new IllegalArgumentException(
                "Unknown room type '" + type + "' at line " + lineNumber
            );
        }

        return factory.createRoom(roomNumber, status);
    }

    private RoomStatus resolveStatus(String[] parts, int lineNumber) {
        if (parts.length == 2 || parts[2].trim().isEmpty()) {
            return RoomStatus.AVAILABLE;
        }
        try {
            return RoomStatus.valueOf(parts[2].trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                "Invalid room status '" + parts[2].trim() + "' at line " + lineNumber, e
            );
        }
    }
}