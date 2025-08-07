import java.util.*;

public class Main {
    public static void main(String args[]) {
        int choice;
        Scanner scan = new Scanner(System.in); 
        ArrayList<college> list = new ArrayList<>();  // ✅ Type safety ✅ No need for casting ✅ Compile-time checks
        ArrayList<college> search_list = new ArrayList<>();

        do {
            System.out.println("Choose your action plan and give the serial number of it:");
            System.out.println("1. Enter your details");
            System.out.println("2. Print 1student details");
            System.out.println("3. Search student name");
            System.out.println("4. Exit");
            choice = scan.nextInt();
            scan.nextLine(); 

            if (choice == 1) {
                System.out.println("Enter student details");
                System.out.print("Enter student name: ");
                String stdname = scan.nextLine();
                System.out.print("Enter the roll number of the student: ");
                int stdrollno = scan.nextInt();
                scan.nextLine();
                System.out.print("Enter the department of the student: ");
                String stddept = scan.nextLine();
                college c = new college(stdname, stdrollno, stddept);
                list.add(c);

            } else if (choice == 2) {
                for (college element : list) {
                    System.out.println(element);
                }
            } else if (choice == 3) {
                System.out.println("Enter the name to search:");
                String search_name = scan.nextLine();
                search_list.clear();
                int count=0;
				for (college each_object : list) {
                	if(each_object.stdname.equalsIgnoreCase(search_name)) {
                		search_list.add(each_object);
                		count++;
                	}
           
                }
				if(count==1) {
					System.out.println(search_list.get(0));
				} else if(count>1) {
					System.out.println(search_list);
				}  else {
					System.out.println("Requested Student name not found!");
				}
         
                
            }

        } while (choice != 4);
        
        scan.close();
    }
}

class college {
    String stdname;
    int stdrollno;
    String stddept;

    college(String stdname, int stdrollno, String stddept) {
        this.stdname = stdname;
        this.stdrollno = stdrollno;
        this.stddept = stddept;
    }

    public String toString() {
        return "Name: " + stdname + " Rollno: " + stdrollno + " Department: " + stddept;
        
        
    }
}
