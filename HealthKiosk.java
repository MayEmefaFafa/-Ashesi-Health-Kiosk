// Name : Marfo Mavis
// ID Number : 47492028
import java.util.Scanner;
public class HealthKiosk {
    public static void main (String[] args) {
      // TASK ONE
        System.out.println("Welcome to the Ashesi Health Center!");
      System.out.println("Service code: P - Pharmacy");
      System.out.println("Service code: L - lab");
        System.out.println("Service code: T - Triage");
        System.out.println("Service code: C - Counselling");

        Scanner input = new Scanner (System.in);
        System.out.println("Please enter your service code, (P/L/T/C)");
        char code = input.next().charAt(0);
        char newCode = Character.toUpperCase(code);

        String reason;
        switch(newCode){
            case 'P':
                reason="Go to : the Pharmacy Desk";
                break;
            case 'L':
                reason="Go to : the Lab Desk";
                break;
            case 'T':
                reason="Go to : the Triage Desk";
                break;
            case 'C':
                reason="Go to : the Counselling Desk";
                break;
            default:
                reason="Invalid service code";
                break;
        }
        System.out.println(reason);


        // TASK 2

        double metricValue = 0;
        if (newCode=='T'){
            System.out.println("Enter the health metric: 1 for BMI, 2 for Dosage round-up, 3 for simple trig helper");
            int option = input.nextInt();
            switch (option){
                case 1:
                    System.out.println("Enter your weight in kilograms");
                    System.out.println("Enter your height in meters");
                    double weight = input.nextDouble();
                    double height = input.nextDouble();
                    double bMI = weight/(Math.pow(height,2));
                    System.out.println("BMI is: " + Math.round(bMI * 10)/10.0);
                    metricValue = bMI;
                    String category;
                    if (bMI< 18.5) {
                        category="Underweight";
                    }
                    else if (bMI >= 18.25 && bMI <= 24.9){
                        category="Normal";
                    } else if (bMI>= 25.0 && bMI<= 29.9){
                        category="Overweight";
                    }else{
                        category="Obese";
                    }
                    System.out.println("Category :" + category);
                    break;

                case 2:
                    System.out.println("Enter the required dosage in mg");
                    double dosage = input.nextDouble();
                    if (dosage > 250) {
                        System.out.println("Your dosage is above the 250 mg dosage given in the health center");
                    }else {
                        double ceilDosage = Math.ceil(dosage/250);
                        metricValue=ceilDosage;
                        int newDosage = (int) ceilDosage;
                        System.out.println("Number of tablets :" + newDosage);
                    }
                    break;
                case 3:
                    System.out.println("Enter an angle in degrees");
                    double angle = input.nextDouble();
                    double radians = Math.toRadians(angle);
                    double sinValue = Math.sin(radians);
                    double cosValue = Math.cos(radians);
                    double roundedSin = Math.round(sinValue * 1000) / 1000.0;
                    double roundedCos = Math.round(cosValue * 1000) / 1000.0;
                    System.out.println("The sin and cos of the angle to radians in a 3 decimal places are :" + roundedSin + " " + roundedCos);
                    metricValue= roundedSin;
                    break;
            }


            }


        // TASK 3

        char guess = (char)( 65 + (int)(Math.random() * 26));
        int guess1 = 3 + (int)(Math.random() * 7);
        int guess2 = 3 + (int)(Math.random() * 7);
        int guess3 = 3 + (int)(Math.random() * 7);
        int guess4 = 3 + (int)(Math.random() * 7);
        String shortID = ""+guess + guess1+ guess2+ guess3 + guess4;
        if (shortID.length() != 5) {
            System.out.println("Invalid length, length must be exactly 5 ");
        }else if (!Character.isLetter(shortID.charAt(0))) {
            System.out.println("Invalid: first char must be a letter");
        } else if (!(Character.isDigit(shortID.charAt(1)) && Character.isDigit(shortID.charAt(2))
                && Character.isDigit(shortID.charAt(3)) && Character.isDigit(shortID.charAt(4)))) {
            System.out.println("Invalid: last 4 must be digits");
        }else{
            System.out.println("Valid ID");
        }


        //TASK 4


       System.out.println("Enter your first name: ");
        input.nextLine();
        String firstName= input.nextLine();
        char baseCode = Character.toUpperCase(firstName.charAt(0));
        char shift = (char)('A' + (baseCode - 'A' + 2) % 26);
        String lastTwoID = shortID.substring(3,5);
        String displayCode = "" + shift + lastTwoID + "-" + (int) Math.round(metricValue);
        System.out.println("Display Code: " + displayCode);


        // TASK 5
        String service="";
        switch (newCode) {
            case 'P':
                service = "PHARMACY";
                System.out.println("Summary: " + service + " | ID=" + shortID + " | Code=" + displayCode);
                break;
            case 'L':
                service = "LAB";
                System.out.println("Summary: " + service + " | ID=" + shortID + " | Code=" + displayCode);
                break;
            case 'T':
                service = "TRIAGE";
                System.out.println("Summary: " + service + " | ID=" + shortID + " | BMI=" + metricValue + " | Code=" + displayCode);
                break;
            case 'C':
                service= "COUNSELING";
                System.out.println("Summary: " + service + " | ID=" + shortID + " | Code=" + displayCode);
                break;
            default:
                System.out.println("No summary available: invalid service code.");
                break;
        }






    }
}
