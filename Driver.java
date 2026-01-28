package test;

import bean.Applicant;
import service.MarriageBookingSystem;
import exception.*;
import java.util.*;

public class Driver {
    public static void main(String[] args)throws Exception
    {
        int ch;
        Scanner sc = new Scanner(System.in);
        MarriageBookingSystem mbs = new MarriageBookingSystem();
        do {
            System.out.println("AddRecipients------1");
            System.out.println("FindMatch----------2");
            System.out.println("AssignApplicant----3");
            System.out.println("DropProposal-------4");
            System.out.println("FindApplicant------5");
            System.out.println("Exit---------------6");
            System.out.println("Enter ur choice:");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("Enter PersonId,name,age,sex,applicantId:");
                    int personId = sc.nextInt();
                    String name = sc.next();
                    int age = sc.nextInt();
                    String sex = sc.next();
                    int applicantId = sc.nextInt();
                    mbs.addApplicant(new Applicant(personId, name, age, sex, applicantId));
                    break;
                case 2:
                    List<Applicant>mapp=new ArrayList<>();
                    System.out.println("Enter PersonId,name,age,sex,applicantId:");
                    personId = sc.nextInt();
                    name = sc.next();
                    age = sc.nextInt();
                    sex = sc.next();
                    applicantId = sc.nextInt();
                     mapp=mbs.findMatch(new Applicant(personId, name, age, sex, applicantId));
                     for(Applicant k:mapp)
                         System.out.println("PersonId:"+k.getPersonId()+"\tName:"+k.getName()+"\tAge:"+k.getAge()+"\tGender:"+k.getSex()+"\tApplicantId"+k.applicantId+"\n");
                    break;
                case 3:
                    System.out.println("Enter PersonId,name,age,sex,applicantId,AApplicantId:");
                    personId = sc.nextInt();
                    name = sc.next();
                    age = sc.nextInt();
                    sex = sc.next();
                    applicantId = sc.nextInt();
                    int AApplicantId = sc.nextInt();
                    boolean b = mbs.assignApplicant(AApplicantId, new Applicant(personId, name, age, sex, applicantId));
                    if (b)
                        System.out.println("partner is assigned!!");
                    break;
                case 4:
                    System.out.println("Enter applicantId:");
                    applicantId = sc.nextInt();
                    b = mbs.dropProposal(applicantId);
                    if (b )
                        System.out.println("Proposal Dropped");
                    else
                        System.out.println("applicant not found");
                    break;
                case 5:
                    System.out.println(mbs.findApplicantSummary());
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Invalid Option");
                    break;
            }

        } while (ch != 6);
    }
}
