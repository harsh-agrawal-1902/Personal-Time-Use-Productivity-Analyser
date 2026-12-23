import java.util.Scanner;
class Activity{
	String name;
	double plannedTime;
	double actualTime;
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter No. of Activites: ");
		int MaxSize;
		while(true){
			if (!sc.hasNextInt()) {
    				System.out.println("Enter integer only");
				sc.next();
				System.out.print("Enter no. of activities again : ");
    				continue;
			}	

			MaxSize = sc.nextInt();
			sc.nextLine();

			if (MaxSize <= 0) {
    				System.out.println("Enter a positive number");
    				System.out.print("Enter no. of activities again : ");
			}
			else{
				break;
			}
		}

		Activity[] activities = new Activity[MaxSize];
		for(int i = 0; i < MaxSize; i++) {
    			activities[i] = new Activity();

			while (true) {
    				System.out.print("Enter Activity Name: ");
    				activities[i].name = sc.nextLine().trim();

    				if (activities[i].name.isEmpty()) {
        				System.out.println("Name cannot be empty.");
    				}
    				else if (activities[i].name.matches("[0-9]+")) {
        				System.out.println("Activity name cannot be a number");
    				}
    				else {
        				break;
    				}
			}

    			System.out.print("Enter Planned Time: ");

			while (!sc.hasNextDouble()) {
    				System.out.println("Please enter numbers only.");
    				sc.next();
    				System.out.print("Enter Planned Time again: ");
			}

			activities[i].plannedTime = sc.nextDouble();

			while (activities[i].plannedTime < 0) {
    				System.out.println("Time cannot be negative.");
    				System.out.print("Enter Planned Time again: ");
    				activities[i].plannedTime = sc.nextDouble();
			}


    			System.out.print("Enter Actual Time: ");
			while (!sc.hasNextDouble()) {
    				System.out.println("Please enter numbers only.");
    				sc.next();
    				System.out.print("Enter  Time again: ");
			}

			activities[i].actualTime = sc.nextDouble();

			while (activities[i].actualTime < 0) {
    				System.out.println("Time cannot be negative.");
    				System.out.print("Enter actual Time again: ");
    				activities[i].actualTime = sc.nextDouble();
			}

    			sc.nextLine();
		}
		double totalPlanned = 0;
		double totalActual = 0;
	
		System.out.println("\n===== PRODUCTIVITY ANALYSIS =====");

		for (int i = 0; i < MaxSize; i++) {

    			System.out.println("\nActivity: " + activities[i].name);
    			System.out.println("Planned Time: " + activities[i].plannedTime + " hours");
    			System.out.println("Actual Time: " + activities[i].actualTime + " hours");

    			double difference = activities[i].actualTime - activities[i].plannedTime;

    			if (difference > 0) {
        			System.out.println("Time Status: " + difference + " hours extra");
    			}
    			else if (difference < 0) {
        			System.out.println("Time Status: " + (-difference) + " hours less");
    			}
    			else {
        			System.out.println("Time Status: Planned time achieved");
    			}

    			totalPlanned += activities[i].plannedTime;
    			totalActual += activities[i].actualTime;
		}

		System.out.println("\n===== OVERALL SUMMARY =====");
		System.out.println("Total Planned Time: " + totalPlanned + " hours");
		System.out.println("Total Actual Time: " + totalActual + " hours");
		System.out.println("Overall Difference: " + (totalActual - totalPlanned) + " hours");
	}
}