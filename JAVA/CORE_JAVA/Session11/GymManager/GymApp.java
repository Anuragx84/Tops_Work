package GymManager;

public class GymApp {
    public static void main(String[] args){

        RegularMember m1 = new RegularMember(1,"Aman","Jabalpur",1200);
        RegularMember m2 = new RegularMember(2,"Raman","Dholpur",1500);
        m1.showCard();
        m1.setmonthlyFee(450);
        m1.setmonthlyFee(1800);
        m1.showCard();
        m2.showCard();
        System.out.println("Branch: " + m1.branchName());
        StudentMember s1 = new StudentMember(3,"Rohit","Mandsaur", 1500,"Mandsaur University");
        StudentMember s2 = new StudentMember(4,"Arpit","Neemuch", 1500,"Gyanodaya University");
        s1.showCard();
        s1.showCollege();
        s2.showCard();
        s2.showCollege();

        PremiumMember p1 = new PremiumMember(5,"Anant","Delhi",1500,"1044","Akash");
        PremiumMember p2 = new PremiumMember(7,"Sohell","Hyderabad",1500,"1046","Akash");
        p1.showCard();
        VipMember v1 = new VipMember(6, "mukesh", "Mumbai", 1500, "1045","Akash", true);
        v1.showCard();

        Member[] all = {m2,s1,s2,p1,p2,v1};
        double totalMonthlyCharge = 0;
        for (Member member : all) {
            member.showCard();
            double charge = member.monthlyCharge();
            System.out.println("Monthly Charge : " + charge);
            System.out.println();
            totalMonthlyCharge += charge;
            }

        System.out.println("Total Monthly Charge : " + totalMonthlyCharge);

        System.out.println("\n--- Task 3: Renewal Check (Single Member) ---");
        System.out.println(m2.getname()+"3-month renewal (no coupon) : "+m2.renewalAmount(3));
        System.out.println(m2.getname()+"3-month renewal (GYM10)     : "+m2.renewalAmount(3,"GYM10"));

        // Task 4: 3-month renewal amounts for every member in the array
        System.out.println("\n--- Task 4: 3-Month Renewal Amounts (All Members) ---");
        for (Member member : all) {
            System.out.println(
                member.getname()+" | No Coupon: " + member.renewalAmount(3)
                +" | GYM10: "+member.renewalAmount(3, "GYM10")
                +" | gym10: "+member.renewalAmount(3, "gym10")
            );
        }

        LockerRental r1 = new LockerRental("L-101");
        LockerRental r2 = new LockerRental("L-102");
        Billable[] bills = { m2, s1, s2, p1, p2, v1, r1, r2 };
        double grandTotal = 0;
        System.out.println("\n--- Task 4: Billable Summary ---");
        for (Billable b : bills) {
            double charge = b.monthlyCharge();
            System.out.println(b.billLabel() + " : Rs. " + charge);
            grandTotal += charge;
        }
        System.out.println("Grand Total : Rs. " + grandTotal);
    }        
}
/*
PS A:\Tops\JAVA\CORE_JAVA>  & 'C:\Users\anura\.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64\bin\java.exe' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\anura\AppData\Roaming\Code\User\workspaceStorage\a95cc85852727bd150fa7ec6bcd32acc\redhat.java\jdt_ws\CORE_JAVA_be780c70\bin' 'GymManager.GymApp' 
id: 1 || name: Aman || city: Jabalpur || MonthlyFee : 1200.0
id: 2 || name: Raman || city: Dholpur || MonthlyFee : 1500.0
id: 3 || name: Rohit || city: Mandsaur || MonthlyFee : 1200.0
College : Mandsaur University
College : Mandsaur University
id: 4 || name: Arpit || city: Neemuch || MonthlyFee : 1200.0
College : Gyanodaya University
College : Gyanodaya University
id: 5 || name: Anant || city: Delhi || MonthlyFee : 2300.0
LockerNumber : 1044 || Trainer : Akash
id: 6 || name: mukesh || city: Mumbai || MonthlyFee : 2700.0
LockerNumber : 1045 || Trainer : Akash
hasSteamAccess ?  : true
id: 2 || name: Raman || city: Dholpur || MonthlyFee : 1500.0
Monthly Charge : 1500.0

id: 3 || name: Rohit || city: Mandsaur || MonthlyFee : 1200.0
College : Mandsaur University
Monthly Charge : 1200.0

id: 4 || name: Arpit || city: Neemuch || MonthlyFee : 1200.0
College : Gyanodaya University
Monthly Charge : 1200.0

id: 5 || name: Anant || city: Delhi || MonthlyFee : 2300.0
LockerNumber : 1044 || Trainer : Akash
Monthly Charge : 2450.0

id: 7 || name: Sohell || city: Hyderabad || MonthlyFee : 2300.0
LockerNumber : 1046 || Trainer : Akash
Monthly Charge : 2450.0

id: 6 || name: mukesh || city: Mumbai || MonthlyFee : 2700.0
LockerNumber : 1045 || Trainer : Akash
hasSteamAccess ?  : true
Monthly Charge : 3100.0

Total Monthly Charge : 11900.0

--- Task 3: Renewal Check (Single Member) ---
Raman3-month renewal (no coupon) : 4500.0
Raman3-month renewal (GYM10)     : 4050.0

--- Task 4: 3-Month Renewal Amounts (All Members) ---
Raman | No Coupon: 4500.0 | GYM10: 4050.0 | gym10: 4500.0
Rohit | No Coupon: 3600.0 | GYM10: 3240.0 | gym10: 3600.0
Arpit | No Coupon: 3600.0 | GYM10: 3240.0 | gym10: 3600.0
Anant | No Coupon: 7350.0 | GYM10: 6615.0 | gym10: 7350.0
Sohell | No Coupon: 7350.0 | GYM10: 6615.0 | gym10: 7350.0
mukesh | No Coupon: 9300.0 | GYM10: 8370.0 | gym10: 9300.0
*/