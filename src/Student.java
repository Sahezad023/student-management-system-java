import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] roll = new int[10];
        String[] name = new String[10];
        double[] marks = new double[10];

        int count = 0;
        int choice;
        boolean b = true;

        while (b) {
            System.out.println("======== Student-Management-System ========");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. exit\n");

            System.out.print("Enter number to use option : ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if (count < 10) {
                        System.out.print("Enter Roll Number : ");
                        roll[count] = sc.nextInt();
                        int i = 0;

                        while(i < count) {
                            if(roll[count] == roll[i]) {
                                System.out.println("This Roll no. is already exists");
                                System.out.print("Enter Roll no. : ");
                                roll[count] = sc.nextInt();
                                i = 0;
                                continue;
                            }
                            i++;
                        }
                        sc.nextLine();
                        System.out.print("Enter Name : ");
                        name[count] = sc.nextLine();

                        System.out.print("Enter Marks : ");
                        marks[count] = sc.nextDouble();
                        int j = 0;

                        while(marks[count] > 100) {
                            System.out.println("Invalid! Marks");
                            System.out.println("Enter valid marks : ");
                            marks[count] = sc.nextInt();
                        }

                        count++;

                        System.out.println("\nStudent added Successfully\n");

                    } else {
                        System.out.println("Storage full\n");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No, Student found!");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println("\nStudent = " + (i + 1));
                            System.out.println("Name = " + name[i]);
                            System.out.println("Roll no. = " + roll[i]);
                            System.out.println("Marks = " + marks[i] + "\n");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll no. : ");
                    int search = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (search == roll[i]) {
                            System.out.println("\nName = " + name[i]);
                            System.out.println("Roll no. = " + roll[i]);
                            System.out.println("Marks = " + marks[i] + "\n");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found!\n");
                    }
                    break;

                case 4:
                    System.out.print("Enter roll no. : ");
                    int search1 = sc.nextInt();
                    boolean update = false;

                    for (int i = 0; i < count; i++) {
                        if (search1 == roll[i]) {
                            System.out.print("Enter New Name : ");
                            sc.nextLine();
                            name[i] = sc.nextLine();

                            System.out.print("Enter New Marks : ");
                            marks[i] = sc.nextDouble();
                            update = true;
                            break;
                        }
                    }
                    if(update) {
                        System.out.println("Student Updated Successfully\n");
                    }
                    else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll no. : ");
                    int search2 = sc.nextInt();
                    boolean delete = false;

                    for(int i = 0; i < count; i++) {
                        if(search2 == roll[i]) {
                            for(int j = i; j < count - 1; j++) {
                                roll[j] = roll[j + 1];
                                name[j] = name[j + 1];
                                marks[j] = marks[j + 1];
                            }
                            delete = true;
                            count--;
                            break;
                        }
                    }

                    if(delete) {
                        System.out.println("Student Deleted Successfully");
                    }
                    else {
                        System.out.println("Student not found!");
                    }
                    break;
                case 6:
                    System.out.println("Thanks for visiting");
                    b = false;
                    break;

                default:
                    System.out.println("Invalid! number\n");
                    break;
            }
        }
        sc.close();
    }
}