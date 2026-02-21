import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagement {
	
	
	static int average(ArrayList<Integer> m)
	{
		int sum=0;
		for(int x:m)
		{
			sum=sum+x;
		}
		return sum/m.size();
		
	}
	static int highest(ArrayList<Integer> m)
	{
		int max=m.get(0);
		for(int x:m)
		{
			if(x>max)
			{
				max=x;
			}
		}
		return max;
		
	}
	static int lowest(ArrayList<Integer> m)
	{
		int min=m.get(0);
		for(int x:m)
		{
			if(x<min)
			{
				min=x;
			}
		}
		return min;
	}
	static char grade(int avg)
	{
		if(avg>=90)
		{
			return 'A';
		}
		else if(avg>=75)
		{
			return 'B';
		}
		else if(avg>=60)
		{
			return 'C';
		}
		else if(avg>=40)
		{
			return 'D';
		}
		else
		{
			return 'F';
			
		}
	}
	
	
	public static void  ViewStduent(ArrayList<String> names, ArrayList<ArrayList<Integer>> marks) 
	{
		if(names.size()==0)
		{
            System.out.println("No student records available!");
            return;
        }

        for(int i=0;i<names.size();i++) {

            System.out.println("\nName: " + names.get(i));
            System.out.println("Marks: " + marks.get(i));

            int avg = average(marks.get(i));

            System.out.println("Average : " + avg);
            System.out.println("Highest : " + highest(marks.get(i)));
            System.out.println("Lowest  : " + lowest(marks.get(i)));
            System.out.println("Grade   : " + grade(avg));
        }
	}
	
	public static void searchStudent(ArrayList<String> names, ArrayList<ArrayList<Integer>> marks, Scanner sc) 
	{
		 if(names.size()==0){
	            System.out.println("No student records available!");
	            return;
	        }

	        System.out.print("Enter student name to search: ");
	        String key=sc.nextLine();

	        for(int i=0;i<names.size();i++) {

	            if(names.get(i).equalsIgnoreCase(key))
	            {

	                int avg=average(marks.get(i));
	                System.out.println("\nStudent Found!");
	                System.out.println("\n Names:" +names.get(i));
	                System.out.println("  Marks:" +marks.get(i));
	                System.out.println("\nAverage : "+avg);
	                System.out.println("Highest : "+highest(marks.get(i)));
	                System.out.println("Lowest  : "+lowest(marks.get(i)));
	                System.out.println("Grade   : "+grade(avg));
	                return;
	            }
	        }

	        System.out.println("Student not found!");
	    	
	}
	
	public static void performanceSummary(ArrayList<String> names, ArrayList<ArrayList<Integer>> marks)
	{
	    if(names.size() == 0) {
	        System.out.println("No student records available!");
	        return;
	    }

	    int topperIndex = 0;
	    int totalAverage = 0;

	    for(int i = 0;i<names.size(); i++) {

	        int avg = average(marks.get(i));
	        totalAverage += avg;

	        if(avg > average(marks.get(topperIndex))) {
	            topperIndex = i;
	        }
	    }

	    double classAverage = totalAverage / (double) names.size();

	    System.out.println("\n===== PERFORMANCE SUMMARY =====");
	    System.out.println("Topper Name   : " + names.get(topperIndex));
	    System.out.println("Topper Average: " + average(marks.get(topperIndex)));
	    System.out.println("Class Average : " + classAverage);
	}

	public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   
	   
	   System.out.println("Enter Number of Subjects:");
	   int subjects=sc.nextInt();
	   
	   ArrayList<String> names = new ArrayList<>();
	   ArrayList<ArrayList<Integer>> marks = new ArrayList<>();

	   
	   
	   sc.nextLine(); 
	   while(true)
	   {
		   System.out.println("==========Menu===========");
		   System.out.println("1. Add Students");
		   System.out.println("2. View Students");
		   System.out.println("3. Search Student ");
		   System.out.println("4. Analayze Performance");
		   System.out.println("5. Exit");
		   System.out.println("Enter a choice:");
		   int ch=sc.nextInt();
		   
		   sc.nextLine();
		   switch(ch)
		   {
		 
			   
		   case 1:

			    System.out.print("Enter name of student: ");
			    String name = sc.nextLine();

			    ArrayList<Integer> studentMarks = new ArrayList<>();

			    for(int j=0;j<subjects;j++) {
			        while(true) {
			            System.out.print("Enter marks for subject "+(j+1)+" (0-100): ");
			            int m=sc.nextInt();

			            if(m>=0 && m<=100) {
			                studentMarks.add(m);
			                break;
			            } else
			                System.out.println("Invalid marks! Enter between 0 and 100");
			        }
			    }
			    sc.nextLine();

			    names.add(name);
			    marks.add(studentMarks);

			    System.out.println("Student added successfully!");
			    break;

	   
		    
	   case 2:
           ViewStduent(names,marks);
           break;

       case 3:
           searchStudent(names,marks,sc);
           break;
       case 4:
    	   performanceSummary(names,marks);
           break;
       case 5:
           System.out.println("Exiting program...");
           return;

       default:
           System.out.println("Invalid choice!");
	   }
	}	 
	   
	}
	

}
