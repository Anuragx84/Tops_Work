package GymManager;
/*
Task 3.Make `Member` abstract by changing `monthlyCharge()` into an abstract method with no body. 
Create `RegularMember` in 'RegularMember.java' to replace the plain `Member` object, and 
make `RegularMember`, `StudentMember` and `PremiumMember` each return the member's fee (plus ₹150 for premium) 
from their own `monthlyCharge()`, so 'GymApp.java' still shows 6 members and the same total. 
Hint: An abstract method cannot be called with `super`, so `PremiumMember` must start from the fee getter instead.
*/
abstract class Member implements Billable{
    /*
    Task 1.Encapsulate `Member` in your 'GymManager' folder: make every field `private`, add public getters for all of them, 
    and add public setters only for `name`, `city` and `monthlyFee`. `setMonthlyFee` must reject a fee below ₹500 or 
    above ₹5,000 by printing 'Invalid fee' and keeping the old value. Update the subclasses and 'GymApp.java' 
    so everything compiles, then test with fees 450 and 1,800. 
    Hint: Subclasses cannot read the parent's private fields; use the getters.
    */
    private int memberId;
    private String name;
    private String city;
    private double monthlyFee;

    public int getmemberId(){
        return memberId;
    }
    public String getname(){
        return name;
    }
    public String getcity(){
        return city;
    }
    public double getmonthlyFee(){
        return monthlyFee;
    }

    public void setname(String name){
        this.name = name;
    }
    public void setcity(String city){
        this.city = city;
    }
    public void setmonthlyFee(double monthlyFee){
        if(monthlyFee>=500 &&monthlyFee<=5000){
            this.monthlyFee = monthlyFee;
        }
        else{
            System.out.println("Invalid Fee");
        }
    }
    /*
    Task 2.Add two more access levels to `Member`: a `protected String membershipCode()` that returns 'GYM-' plus 
    the member id and is used inside the `showCard()` overrides of the subclasses, and a method `String branchName()` 
    with no access modifier (default access) that returns a branch name you invent and is called from 'GymApp.java'. 
    Constraint: Do not make either method `public`.
    */
    protected String membershipCode(){
        return "GYM-"+this.memberId;
    }

    String branchName(){
        return "Fitclub";
    }
    Member(){}
    Member(int memberId,String name,String city,double monthlyFee){
        this.memberId = memberId;
        this.name = name;
        this.city = city;
        this.monthlyFee = monthlyFee;
    }

    public abstract double monthlyCharge();

    @Override
    public String billLabel() {
        return membershipCode() + " - " + name;
    }
    

    void showCard(){
        System.out.println(
            "id: " + this.memberId + " || name: " + this.name + " || city: " + this.city 
            + " || MonthlyFee : " + this.monthlyFee + " || Membership Code : " + membershipCode()
        );
    }

    double renewalAmount(int months){
        return months * monthlyCharge();
    }
    double renewalAmount(int months,String couponCode){
        if(couponCode.equals("GYM10")){
            return (months * monthlyCharge()) - (months * monthlyCharge()) * 10/100;
        }
        return months * monthlyCharge();
    }

}
