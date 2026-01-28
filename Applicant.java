package bean;

public class Applicant extends Person {
    public int applicantId;
    public Person partner=null;
    public Applicant() {
    }

    public Applicant(int personId, String name, int age, String sex, int applicantId) {
        super(personId, name, age, sex);
        this.applicantId = applicantId;
    }


}
