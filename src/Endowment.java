import oopspackage.Abstraction;

import java.util.Scanner;

public abstract class Endowment {
    protected String endowmentId;
    protected String holderName;
    protected String endowmentType;
    protected String registrationDate;
    public abstract double calculateEndowment();
    public Endowment(String endowmentId,String holderName,String endowmentType,String registrationDate){
        this.endowmentId=endowmentId;
        this.holderName=holderName;
        this.endowmentType=endowmentType;
        this.registrationDate=registrationDate;
    }
    public String getendowmentId(){
        return endowmentId;
    }
    public String getholderName(){
        return holderName;
    }
    public String getendowmentType(){
        return endowmentType;
    }
    public String getregistrationDate(){
        return registrationDate;
    }
    public void setendowmentId(String endowmentId){
        this.endowmentId=endowmentId;
    }
    public void setholderName(String holderName){
        this.holderName=holderName;
    }
    public void setendowmentType(String endowmentType){
        this.endowmentType=endowmentType;
    }
    public void setregistrationDate(String registrationDate){
        this.registrationDate=registrationDate;
    }
}
class EducationalEndowment extends Endowment{
    private String educationalInstitution;
    private String educationalDivision;
    public String geteducationalInstitution(){
        return educationalInstitution;
    }
    public String geteducationalDivision(){
        return educationalDivision;
    }
    public void seteducationalInstitution(String educationalInstitution){
        this.educationalInstitution=educationalInstitution;
    }
    public void seteducationalDivision(String educationalDivision){
        this.educationalDivision=educationalDivision;
    }
    public EducationalEndowment(String endowmentId,String holderName,String endowmentType,String registrationDate,String educationalInstitution,String educationalDivision){
        super(endowmentId,holderName,endowmentType,registrationDate);
        this.educationalInstitution=educationalInstitution;
        this.educationalDivision=educationalDivision;
    }
    @Override
    public double calculateEndowment() {
        if("School".equalsIgnoreCase(educationalDivision)){
            return 30000;
        }
        else if("UnderGraduate".equalsIgnoreCase(educationalDivision)){
            return 60000;
        }
        else if("PostGraduate".equalsIgnoreCase(educationalDivision)){
            return 90000;
        }
        else{
            return 20000;
        }

    }
}
class HealthEndowment extends Endowment{
    private String healthCareCenter;
    private int holderAge;
    public String getehealthCareCenter(){
        return healthCareCenter;
    }
    public int getholderAge(){
        return holderAge;
    }
    public void sethealthCareCenter(String healthCareCenter){
        this.healthCareCenter=healthCareCenter;
    }
    public void setholderAge(int holderAge){
        this.holderAge=holderAge;
    }
    public HealthEndowment(String endowmentId,String holderName,String endowmentType,String registrationDate,String healthCareCenter,int holderAge){
        super(endowmentId,holderName,endowmentType,registrationDate);
        this.healthCareCenter=healthCareCenter;
        this.holderAge=holderAge;
    }
    @Override
    public double calculateEndowment(){
        if(holderAge<=30){
            return 120000;
        }
        else if(holderAge>30&&holderAge<60){
            return 200000;
        }
        else if(holderAge>=60){
            return 500000;
        }
        else{
            return 10000;
        }
    }
}
class userInterface{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the endowment Id");
        String endowmentId=sc.next();
        System.out.println("enter the holder name");
        String holderName= sc.next();
        System.out.println("Enter Endowment Type");
        String endowmentType= sc.next();
        if(endowmentType.equalsIgnoreCase("health")) {
            System.out.println("Enter Registration Date");
            String registrationDate = sc.next();
            System.out.println("Enter Health Care Center");
            String healthCareCenter = sc.next();
            System.out.println("Enter Holder Age");
            int holderAge = sc.nextInt();
            HealthEndowment ob=new HealthEndowment(endowmentId,holderName,endowmentType,registrationDate,healthCareCenter,holderAge);
            System.out.println("Calculated Endowment Amount: ₹" + ob.calculateEndowment());
            ob.calculateEndowment();
        }
        else if(endowmentType.equalsIgnoreCase(("education"))) {
            System.out.println("Enter Registration Date");
            String registrationDate = sc.next();
            System.out.println("Enter Educational Institution");
            String educationalInstitution = sc.next();
            System.out.println("Enter Educational Division");
            String educationalDivision = sc.next();
            EducationalEndowment ob2 = new EducationalEndowment(endowmentId, holderName, endowmentType, registrationDate, educationalInstitution, educationalDivision);
            System.out.println("Calculated Endowment Amount: ₹" + ob2.calculateEndowment());
            ob2.calculateEndowment();
        }
        else{
            System.out.println("invalid endownment");
        }
    }
}