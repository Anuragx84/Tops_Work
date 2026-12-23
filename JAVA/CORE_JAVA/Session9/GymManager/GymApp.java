package Session9.GymManager;

public class GymApp {
    public static void main(String[] args){

        /*
        Task 1. In 'GymApp.java', create 2 members with fees ₹1,200 and ₹1,500 and call `showCard()` on both.
        */
        Member m1 = new Member(1,"Aman","Jabalpur",1200);
        Member m2 = new Member(2,"Raman","Dholpur",1500);
        m1.showCard();
        m2.showCard();

        /*
        Task 2.In 'GymApp.java', create 2 student members with a base fee of ₹1,500 and call the inherited `showCard()` and `showCollege()`. 
        */
        StudentMember s1 = new StudentMember(3,"Rohit","Mandsaur", 1500,"Mandsaur University");
        StudentMember s2 = new StudentMember(4,"Arpit","Neemuch", 1500,"Gyanodaya University");
        s1.showCard();
        s1.showCollege();
        s2.showCard();
        s2.showCollege();

        //Task3
        PremiumMember p1 = new PremiumMember(5,"Anant","Delhi",1500,"1044","Akash");
        PremiumMember p2 = new PremiumMember(7,"Sohell","Hyderabad",1500,"1046","Akash");
        p1.showCard();
        VipMember v1 = new VipMember(6, "mukesh", "Mumbai", 1500, "1045","Akash", true);
        v1.showCard();

        /*
        Task 4.Finish 'GymApp.java': store 6 members (1 plain, 2 student, 2 premium and 1 VIP, all with a base fee of ₹1,500) in one `Member[]`, 
        print every card in a loop, then print the total monthly fees (expected ₹11,200) and the name of the member paying the most. 
        Submit the 'GymManager' folder. Hint: A parent-type array can hold child objects: `Member[] all = { m1, s1, p1 };`. 
        */

            Member[] all = {m2,s1,s2,p1,p2,v1};
            double totalmonthlyfee = 0;
            Member Highestpayer = m2;
            for (Member member : all) {
                member.showCard();
                totalmonthlyfee += member.monthlyFee;
                if(member.monthlyFee>Highestpayer.monthlyFee){
                    Highestpayer = member;
                }
            }
            System.out.println("Total Monthly Fee : " + totalmonthlyfee);
            System.out.println("Highest Payer : " + Highestpayer.name);
            System.out.println("Highest Fee : " + Highestpayer.monthlyFee);
    }
}
