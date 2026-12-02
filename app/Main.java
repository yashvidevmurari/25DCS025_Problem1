package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        processFreeze(members[2], 20);
        processFreeze(members[2], 15);
        processFreeze(members[3], 30);
        processFreeze(members[0], 10);

        double total = 0;

        for (Membership m : members) {
            total = total + m.totalFee();
        }

        System.out.println("Memberships created: "
                + Membership.getCreated());

        System.out.println("Total fees: Rs. "
                + String.format("%.2f", total));
    }

    private static void processFreeze(Membership member, int days) {

        if (member instanceof Freezable) {

            Freezable f = (Freezable) member;

            try {
                f.freeze(days);

                System.out.println(member.getName()
                        + ": frozen " + days + " day(s)");

            } catch (FreezeLimitException e) {

                System.out.println(member.getName()
                        + ": " + e.getMessage());
            }

        } else {

            System.out.println(member.getName()
                    + ": freezing not available for "
                    + member.type());
        }
    }
}