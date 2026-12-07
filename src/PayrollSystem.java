package java_bad_design;

// ============================================================
//  PayrollSystem.java  --  A working payroll calculator.
//
//  Task B Implemented (along with Task A):
//  - Added performanceRating[] parallel array (size 10)
//  - Updated addEmployee() to accept and store rating
//  - Updated calculateBonus() to multiply by (rating / 3.0)
//  - Updated all addEmployee() calls in main() with ratings
// ============================================================

public class PayrollSystem {

    // ----------------------------------------------------------
    // All employee data is stored in parallel arrays.
    // Index 0 in every array belongs to the same employee.
    // ----------------------------------------------------------
    public static String[] employeeNames     = new String[10];
    public static String[] employeeTypes     = new String[10]; // "FULLTIME", "PARTTIME", or "CONTRACTOR"
    public static double[] rateOrSalary      = new double[10]; // annual salary, hourly rate, OR daily rate
    public static int[]    workUnits         = new int[10];    // 0 for FULLTIME, hours for PARTTIME, days for CONTRACTOR
    public static int[]    performanceRating = new int[10];    // Task B: 1 to 5 rating
    public static int      employeeCount     = 0;

    // ----------------------------------------------------------
    // Adds one employee record to the parallel arrays.
    // Supported types: "FULLTIME", "PARTTIME", "CONTRACTOR"
    // ----------------------------------------------------------
    public static void addEmployee(String name, String type,
                                   double rate, int units, int rating) { // Task B: added rating parameter
        employeeNames[employeeCount]     = name;
        employeeTypes[employeeCount]     = type;
        rateOrSalary[employeeCount]      = rate;
        workUnits[employeeCount]         = units;
        performanceRating[employeeCount] = rating; // Task B: store rating
        employeeCount++;
    }

    // ----------------------------------------------------------
    // Returns the gross monthly salary for employee at index i.
    // ----------------------------------------------------------
    public static double calculateMonthlySalary(int i) {
        if (employeeTypes[i].equals("FULLTIME")) {
            return rateOrSalary[i] / 12.0;         // annual ÷ 12
        } else if (employeeTypes[i].equals("PARTTIME")) {
            return rateOrSalary[i] * workUnits[i]; // hourly × hours
        } else if (employeeTypes[i].equals("CONTRACTOR")) {
            return rateOrSalary[i] * workUnits[i]; // dailyRate × daysWorked
        }
        return 0;
    }

    // ----------------------------------------------------------
    // Returns the monthly tax deduction for employee at index i.
    // ----------------------------------------------------------
    public static double calculateTax(int i) {
        double salary = calculateMonthlySalary(i);
        if (employeeTypes[i].equals("FULLTIME")) {
            if (salary > 4000) {
                return salary * 0.20; // 20% bracket
            } else {
                return salary * 0.10; // 10% bracket
            }
        } else if (employeeTypes[i].equals("PARTTIME")) {
            return salary * 0.05;     // flat 5%
        } else if (employeeTypes[i].equals("CONTRACTOR")) {
            return salary * 0.08;     // flat 8%
        }
        return 0;
    }

    // ----------------------------------------------------------
    // Returns the monthly performance bonus for employee at index i.
    // Task B: multiplied by bonusMultiplier = rating / 3.0
    // ----------------------------------------------------------
    public static double calculateBonus(int i) {
        double salary = calculateMonthlySalary(i);
        double bonusMultiplier = performanceRating[i] / 3.0; // Task B: formula

        if (employeeTypes[i].equals("FULLTIME")) {
            return (salary * 0.10) * bonusMultiplier; 
        } else if (employeeTypes[i].equals("PARTTIME")) {
            return (salary * 0.05) * bonusMultiplier;
        } else if (employeeTypes[i].equals("CONTRACTOR")) {
            return 0.0;                               // Contractors do not receive a bonus
        }
        return 0;
    }

    // ----------------------------------------------------------
    // Returns net pay: salary - tax + bonus.
    // ----------------------------------------------------------
    public static double calculateNetPay(int i) {
        return calculateMonthlySalary(i)
                - calculateTax(i)
                + calculateBonus(i);
    }

    // ----------------------------------------------------------
    // Prints the full payroll report for all employees.
    // ----------------------------------------------------------
    public static void printReport() {
        System.out.println("========================================");
        System.out.println("          MONTHLY PAYROLL REPORT        ");
        System.out.println("========================================");

        for (int i = 0; i < employeeCount; i++) {
            System.out.println("Name   : " + employeeNames[i]);
            System.out.println("Type   : " + employeeTypes[i]);
            System.out.println("Rating : " + performanceRating[i]);
            System.out.printf( "Salary : %.2f%n", calculateMonthlySalary(i));
            System.out.printf( "Tax    : %.2f%n", calculateTax(i));
            System.out.printf( "Bonus  : %.2f%n", calculateBonus(i));
            System.out.printf( "Net Pay: %.2f%n", calculateNetPay(i));
            System.out.println("----------------------------------------");
        }

        double totalCost = 0;
        for (int i = 0; i < employeeCount; i++) {
            totalCost += calculateNetPay(i);
        }
        System.out.printf("Total Monthly Payroll Cost: %.2f%n", totalCost);
        System.out.println("========================================");
    }

    // ----------------------------------------------------------
    // Entry point.
    // ----------------------------------------------------------
    public static void main(String[] args) {
        // Task B: Added ratings 1–5 as the 5th argument
        // (Using rating 5 for Alice to test bonus scaling, 3 for baseline, etc.)
        addEmployee("Alice Johnson", "FULLTIME",   72000, 0,  5);
        addEmployee("Carol White",   "FULLTIME",   54000, 0,  3);
        addEmployee("Bob Smith",     "PARTTIME",   25.0,  80, 4);
        addEmployee("David Lee",     "PARTTIME",   18.0,  60, 1);
        addEmployee("Eve Torres",    "CONTRACTOR", 350.0, 20, 5);

        printReport();
    }
}