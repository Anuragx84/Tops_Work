/*
Task 1.Create a folder 'GymManager' with a class `Member` in 'Member.java' (fields `memberId`, `name`, `city` 
and `monthlyFee` as a `double`), a constructor whose parameters have the same names as the fields (use `this.`),
 and a method `showCard()` that prints one line about the member. In 'GymApp.java', 
 create 2 members with fees ₹1,200 and ₹1,500 and call `showCard()` on both.
*/
package Session9.GymManager;

public class Member {

    int memberId;
    String name;
    String city;
    double monthlyFee;

    Member(){}
    Member(int memberId,String name,String city,double monthlyFee){
        this.memberId = memberId;
        this.name = name;
        this.city = city;
        this.monthlyFee = monthlyFee;
    }

    void showCard(){
        System.out.println("id: " + this.memberId + " || name: " + this.name + " || city: " + this.city + " || MonthlyFee : " + this.monthlyFee);
    }

}
