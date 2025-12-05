import java.util.Scanner;

public class Member {
        private String memberId;
        private String name;
        private String email;
        private String phoneNumber;
        private int registrationYear;
        private String membershipType;

        private static int totalMembers = 0;

        public Member(){
            totalMembers++;
            this.memberId = generateMemberId();
        }

        public Member(String name, String email, String phoneNumber, int registrationYear, String membershipType) {
            totalMembers++;
            this.memberId = generateMemberId();

            this.name = name;
            this.membershipType = membershipType;
        }

        private String generateMemberId(){
            return String.format("MBR%03d", totalMembers);
        }

        public void displayInfo(int currentYear){
            System.out.println("ID                : " + memberId);
            System.out.println("Name              : " + name);
            System.out.println("Email             : " + email);
            System.out.println("Phone Number      : " + phoneNumber);
            System.out.println("Registration Year : " + registrationYear);
            System.out.println("Membership Type   : " + membershipType);
            System.out.println("Borrow Limit      : " + getMaxBorrowLimit() + " books");
            System.out.println("Membership Age    : " + getMembershipDuration(currentYear) + " years");
            System.out.println("Fine Discount     : " + (getMembershipDiscount() * 100) + "%");
        }

        public void upgradeMembership(String newType) {
            if (membershipType.equals("Silver") && newType.equals("Gold")) {
                membershipType = "Gold";
            } else if (membershipType.equals("Gold") && newType.equals("Platinum")) {
                membershipType = "Platinum";
            } else {
                System.out.println("Upgrade Not Allowed");
            }
        }
        public int getMaxBorrowLimit() {
            switch (membershipType) {
                case "Platinum":
                    return 10;
                case "Gold":
                    return 7;
                case "Silver":
                    return 5;
                default:
                    return 0;
            }
        }

        public static int gettotalMembers(){
            return totalMembers;
        }

        public String getName(){
            return name;
        }

        public void setEmail(String email) {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty");
            }
            this.name = email;
        }

        public String getPhoneNumber(){
            return phoneNumber;
        }

        public void setRegistrationYear(int registrationYear) {
            if (registrationYear < 2015 || registrationYear > 2025) {
                throw new IllegalArgumentException("Registration year must be 2015 - 2025");
            }
            this.registrationYear = registrationYear;
        }

        public String getMembershipType(){
            return membershipType;
        }

        public void setMembershipType(String membershipType){
            if (!(membershipType.equals("Silver") || membershipType.equals("Gold") || membershipType.equals("Platinum"))) {
                throw new IllegalArgumentException("Membership must be Silver, Gold, or Platinum");
            }
        }
}
