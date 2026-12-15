/*4.Finish by giving `Member` two overloaded constructors: `Member(String memberName)` sets the city to 'Not given', 
 and `Member(String memberName, String city)` sets both. Both must give `memberId` automatically from a `static int nextId` 
 that starts at 1001, and the first must call the second with `this(...)`. Create 4 members in 'LibraryDesk.java', 
 2 with each constructor, print their ids (1001 to 1004), and submit the 'LibraryRegister' folder.*/
public class Member {

    String memberName;
    String city;
    int memberId;

    static int nextId = 1001;

    Member(String memberName) {
        this(memberName, "Not given");
    }

    Member(String memberName, String city) {
        this.memberName = memberName;
        this.city = city;
        this.memberId = nextId++;
    }

    void displayMember() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + memberName);
        System.out.println("City: " + city);
        System.out.println("-------------------------");
    }
}