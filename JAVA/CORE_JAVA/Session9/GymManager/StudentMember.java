/*
Task : 2.Create `StudentMember` in 'StudentMember.java' that extends `Member` and adds `collegeName` and a method `showCollege()`. 
Its constructor must call `super(...)` and pass the base fee reduced by 20%. 
In 'GymApp.java', create 2 student members with a base fee of ₹1,500 and call the inherited `showCard()` and `showCollege()`. 
Constraint: Do not write another `showCard()` in the subclass; overriding comes in the next session.
*/
package Session9.GymManager;

public class StudentMember extends Member {
    String collegeName;
    StudentMember(int memberId,String name,String city,double monthlyFee,String collegeName){
        super(memberId,name,city,monthlyFee-((monthlyFee * 20)/100));
        this.collegeName = collegeName;
    }

    void showCollege(){
        System.out.println("College : " + this.collegeName);
    }
}
