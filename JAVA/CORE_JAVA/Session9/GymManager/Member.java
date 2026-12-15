/*
1.Create a folder 'GymManager' with a class `Member` in 'Member.java' (fields `memberId`, `name`, `city` and `monthlyFee` as a `double`), 
a constructor whose parameters have the same names as the fields (use `this.`), and a method `showCard()` that prints one line about 
the member. In 'GymApp.java', create 2 members with fees ₹1,200 and ₹1,500 and call `showCard()` on both.</p>package Session9.GymManager;
 */

public class Member {

    int memberId;
    String name;
    String city;
    double monthlyFee;

    public Member(int memberId, String name, String city, double monthlyFee) {

        this.memberId = memberId;
        this.name = name;
        this.city = city;
        this.monthlyFee = monthlyFee;
    }

    public void showCard() {

        System.out.println("ID: " + memberId
                + " | Name: " + name
                + " | City: " + city
                + " | Monthly Fee: ₹" + monthlyFee);
    }
}