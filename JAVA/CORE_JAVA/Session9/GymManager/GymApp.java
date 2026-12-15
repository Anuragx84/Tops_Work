/*
Finish 'GymApp.java': store 6 members (1 plain, 2 student, 2 premium and 1 VIP, all with a base fee of ₹1,500) in one `Member[]`, 
print every card in a loop, then print the total monthly fees (expected ₹11,200) and the name of the member paying the most. 
Submit the 'GymManager' folder. Hint: A parent-type array can hold child objects: `Member[] all = { m1, s1, p1 };`.
*/
package Session9.GymManager;

public class GymApp {

    public static void main(String[] args) {

        //Normal Members
        Member m1 = new Member(1, "Rahul", "Indore", 1200);
        Member m2 = new Member(2, "Anurag", "Ahmedabad", 1500);
        System.out.println("========== TASK 1 ==========");
        m1.showCard();
        m2.showCard();

        //Student Members
        StudentMember s1 = new StudentMember(
                3, "Amit", "Indore", 1500, "DAVV College");
        StudentMember s2 = new StudentMember(
                4, "Rohit", "Ahmedabad", 1500, "Mandsaur University");
        System.out.println("\n========== TASK 2 ==========");
        s1.showCard();
        s1.showCollege();
        s2.showCard();
        s2.showCollege();

        //Premium Members
        PremiumMember p1 = new PremiumMember(
                5, "Karan", "Jaipur", 1500, 101, "Vikram");
        PremiumMember p2 = new PremiumMember(
                6, "Mohit", "Delhi", 1500, 102, "Rahul");
        System.out.println("\n========== TASK 3 ==========");
        p1.showCard();
        p1.showPremiumDetails();
        p2.showCard();
        p2.showPremiumDetails();

        // VIP Member
        VipMember v1 = new VipMember(
                7, "Arjun", "Mumbai", 1500, 103, "Aman", true);
        v1.showCard();
        v1.showVipDetails();

        //Array

        System.out.println("\n========== TASK 4 ==========");
        Member[] all = {m2, s1, s2, p1, p2, v1};
        double totalFees = 0;
        Member highestPayer = all[0];
        for (Member member : all) {
            member.showCard();
            totalFees += member.monthlyFee;
            if (member.monthlyFee > highestPayer.monthlyFee) {
                highestPayer = member;
            }
        }
        System.out.println("\nTotal Monthly Fees: ₹" + totalFees);
        System.out.println("Highest Paying Member: "
                + highestPayer.name);
        System.out.println("Highest Monthly Fee: ₹"
                + highestPayer.monthlyFee);
    }
}