import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("===============================");
        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("===============================");

        System.out.println("=== Registrasi Anggota ===");
        Member m1 = new Member("Alice Johnson", "alice.j@email.com", "081234567890", 2020, "Platinum" );

        m1.displayInfo();

        m1.upgradeMembership("Platinum");

        System.out.println("\nAfter upgrade:\n");

        m1.displayInfo();

        System.out.println("Total members: " +Member.gettotalMembers());
        }
    }
