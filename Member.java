
public class Member extends Person {

    private String plan;

    public Member(String name, int age, String plan) {
        super(name, age);
        this.plan = plan;
    }

    public String getPlan() {
        return plan;
    }

    public String toString() {
        return name + "," + age + "," + plan;
    }
}
