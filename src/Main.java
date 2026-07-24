import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        while(true){

            System.out.println("\n===== Student Management System =====");
            System.out.println("1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Search Student");
            System.out.println("4.Update Student");
            System.out.println("5.Delete Student");
            System.out.println("6.Exit");

            System.out.print("Enter Choice : ");

            int choice=sc.nextInt();

            switch(choice){

                case 1:

                    System.out.print("ID : ");
                    int id=sc.nextInt();

                    sc.nextLine();

                    System.out.print("Name : ");
                    String name=sc.nextLine();

                    System.out.print("Course : ");
                    String course=sc.nextLine();

                    System.out.print("Marks : ");
                    double marks=sc.nextDouble();

                    dao.addStudent(
                            new Student(id,name,course,marks));

                    break;

                case 2:

                    dao.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter ID : ");

                    dao.searchStudent(sc.nextInt());

                    break;

                case 4:

                    System.out.print("Enter ID : ");

                    int uid=sc.nextInt();

                    System.out.print("New Marks : ");

                    double m=sc.nextDouble();

                    dao.updateStudent(uid,m);

                    break;

                case 5:

                    System.out.print("Enter ID : ");

                    dao.deleteStudent(sc.nextInt());

                    break;

                case 6:

                    System.exit(0);

            }

        }

    }

}