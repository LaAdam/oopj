package oopj.src.Guests;

import oopj.src.Services.RoomStatus;
import oopj.src.Notifications.BookingObserver;
public class Guest implements BookingObserver {
    private final String name;
    private final String email;
    private String phoneNumber;
    private final MembershipLevel membershipLevel;

    private Guest(GuestBuilder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.phoneNumber = builder.phoneNumber;
        this.membershipLevel = builder.membershipLevel;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean hasPhoneNumber() {
        return phoneNumber != null && !phoneNumber.isBlank();
    }

    public boolean hasSMS() {
        return hasPhoneNumber();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public MembershipLevel getMembershipLevel() {
        return membershipLevel;
    }
@Override
public void updateStatus(RoomStatus status)
{
    System.out.println("Guest notified : Booking status changed to "+status);
}
    public static class GuestBuilder {
        private final String name;
        private final String email;
        private String phoneNumber;
        private final MembershipLevel membershipLevel;

      public GuestBuilder(String name, String email, MembershipLevel membershipLevel) {
            this.name = name;
            this.email = email;
            this.membershipLevel = membershipLevel;
        }
        public GuestBuilder SetPhoneNumber(String phone) {
            this.phoneNumber = phone;
            return this;
        }

        public Guest build() {
            return new Guest(this);
        }
    }
}