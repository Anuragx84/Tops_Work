/*
3.Extend the hierarchy: create `PremiumMember` extending `Member` with `lockerNumber` and `trainerName`, 
charging the base fee plus ₹800, and `VipMember` extending `PremiumMember` with a `boolean hasSteamAccess`, 
so that a VIP pays ₹1,200 above the base fee in total. Each constructor must call its parent's constructor with `super(...)`. 
Create one object of each in 'GymApp.java' and print their cards.
*/

package Session9.GymManager;

public class VipMember extends PremiumMember {

    boolean hasSteamAccess;

    VipMember(int memberId, String name, String city,
            double baseFee, int lockerNumber,
            String trainerName, boolean hasSteamAccess) {

        super(memberId, name, city, baseFee + 400,
                lockerNumber, trainerName);

        this.hasSteamAccess = hasSteamAccess;
    }

    void showVipDetails() {

        showPremiumDetails();

        System.out.println("Steam Access: " + hasSteamAccess);
    }
}