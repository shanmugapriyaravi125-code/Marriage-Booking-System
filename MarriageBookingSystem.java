package service;

import bean.Applicant;
import exception.ApplicantNotFoundException;

import java.util.*;

public class MarriageBookingSystem {

    List<Applicant> applicantList = new ArrayList<>();

    public void addApplicant(Applicant a) {

        applicantList.add(a);
    }


    public boolean  assignApplicant(int applicantId,Applicant a) {

        for (Applicant k: applicantList)
        {
            if(k.applicantId==applicantId)
            {
                 k.partner=a;
                 //System.out.println(k.getName() + a.getName());
                 return true;

            }
        }
        return false;


    }

    public boolean dropProposal(int applicantId)
    {

        for(Applicant v:applicantList)
        {
            if(v.applicantId==applicantId)
            {

                v.partner=null;
                return true;
            }

        }

        return false;
    }

    public List<Applicant> findMatch(Applicant a) throws ApplicantNotFoundException {
        List<Applicant> matchingApplicants = new ArrayList<>();

        for (Applicant k : applicantList) {
            if ((k.getAge() >= a.getAge()) && (!k.getSex().equals(a.getSex())))
                matchingApplicants.add(k);
        }
        if(matchingApplicants.isEmpty())
            throw new ApplicantNotFoundException("Applicant Not Found");
        return matchingApplicants;
    }


  public  Map<String,Integer> findApplicantSummary()
   {

        Map<String,Integer>mp=new TreeMap<>();
        for(Applicant a:applicantList)
        {
             if(a.getSex().equals("Male") && a.partner==null)
                 mp.put("Male",mp.getOrDefault("Male",0)+1);
             if(a.getSex().equals("Female") && a.partner==null)
                mp.put("Female",mp.getOrDefault("Female",0)+1);
        }
        return mp;
   }


}

