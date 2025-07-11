import java.util.Scanner;

class Employee {
    String FirstName;
    String LastName;
    int RegistrationNo;
    int age;
    int DaysWorked;
    int VocationTaken;
    double Salary;
    int Workedyears;
    int RetirementDate;
    int VocationDays;
    int LeaveLeft;
    int TimeLeft;
    int NoleaveBonus;

    public Employee(String FirstName, String LastName, int RegistrationNo, int age, int DaysWorked, int VocationTaken, double Salary, int Workedyears, int RetirementDate, int VocationDays) {
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.RegistrationNo = RegistrationNo;
        this.age = age;
        this.DaysWorked = DaysWorked;
        this.VocationTaken = VocationTaken;
        this.Salary = Salary;
        this.Workedyears = Workedyears;
        this.RetirementDate = RetirementDate;
        this.VocationDays = VocationDays;
        this.TimeLeft = 0;
        this.LeaveLeft = 0;
        this.NoleaveBonus = 0;
    }

    public String TimetoRetirement() {
        if (age < RetirementDate) {
            TimeLeft = RetirementDate - age;
            return String.valueOf(TimeLeft);
        } else if (age > RetirementDate) {
            return "Retired";
        } else {
            return "Last year";
        }
    }

    public int VocationLeft() {
        LeaveLeft = VocationDays - VocationTaken;
        return LeaveLeft;
    }

    public double CalculateBonus() {
        if (VocationTaken < VocationDays) {
            NoleaveBonus = (VocationDays - VocationTaken) * 500;
            return NoleaveBonus;
        }
        return 0;
    }
}

class SalesRepresentation extends Employee {
    int salesMade;

    public SalesRepresentation(String FirstName, String LastName, int RegistrationNo, int age, int DaysWorked, int VocationTaken, double Salary, int Workedyears, int RetirementDate, int VocationDays, int salesMade) {
        super(FirstName, LastName, RegistrationNo, age, DaysWorked, VocationTaken, Salary, Workedyears, RetirementDate, VocationDays);
        this.salesMade = salesMade;
    }

    public double calcCommission() {
        return salesMade * 1000.0;
    }
}

public class SalesManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the First Name: ");
        String FirstName = sc.next();

        System.out.print("Enter the Last Name: ");
        String LastName = sc.next();

        System.out.print("Enter the Registration Number: ");
        int RegistrationNo = sc.nextInt();

        System.out.print("Enter the Age: ");
        int age = sc.nextInt();

        System.out.print("Enter the Days Worked: ");
        int DaysWorked = sc.nextInt();

        System.out.print("Enter the Vocations Taken: ");
        int VocationTaken = sc.nextInt();

        System.out.print("Enter the Number of Sales Made: ");
        int salesMade = sc.nextInt();

        int RetirementDate = 60;
        int VocationDays = 5;
        double Salary = 50000.0;
        int WorkedYears = 5;

        SalesRepresentation ob = new SalesRepresentation(FirstName, LastName, RegistrationNo, age, DaysWorked, VocationTaken, Salary, WorkedYears, RetirementDate, VocationDays, salesMade);

        System.out.println("\n--- Employee Details ---");
        System.out.println("Name: " + FirstName + " " + LastName);
        System.out.println("Registration No: " + ob.RegistrationNo);
        System.out.println("Time to Retirement: " + ob.TimetoRetirement());
        System.out.println("Vacation Left: " + ob.VocationLeft());
        System.out.println("Bonus: " + ob.CalculateBonus());
        System.out.println("Sales Commission: " + ob.calcCommission());
        Salary=ob.CalculateBonus()+ob.calcCommission()+Salary;
        System.out.println("Total Salary="+Salary);
    }
}
