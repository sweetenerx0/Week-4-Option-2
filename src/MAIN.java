import java.util.Scanner;
import java.util.ArrayList; // Create list to store grade values
import java.util.List;
public class MAIN {
	
	public static void main(String[] args) {	
		Scanner scnr = new Scanner(System.in);
		List<Float> gradeList = new ArrayList<>();

		for (int i = 0; i < 10; i++) {
			System.out.println("Enter grade as a decimal number (" + (i+1) + "/10) :");
			float grade = scnr.nextFloat();
			gradeList.add(grade);
		}
		float gradeMin = gradeList.get(0);
		float gradeMax = gradeList.get(0);
		float total = 0;
		for (float grade : gradeList) { // since no built in method like Python sum(), iterate through each item in list
			total += grade;
			if (grade < gradeMin){ // checking if entry is minimum value
				gradeMin = grade;
			}
			
			if (grade > gradeMax){ //checking if entry is max value
				gradeMax = grade;
			}
		}
		System.out.println("Grade average: " + (total/gradeList.size()) + ". Grade maximum: " + gradeMax + ". Grade minimum: " + gradeMin + ".");
	}
}

