import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

abstract class Person {
    String name;
    int age;

    public Person(String name) {
        this.name = name;
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    abstract void showDetails();
}

class Patient extends Person {
    int id;

    public Patient(int id, String name, int age) {
        super(name, age);
        this.id = id;
    }

    public void showDetails() {
        System.out.println("ID: " + id + " Name: " + name + " Age: " + age);
    }

    public void showDetails(boolean full) {
        if (full) {
            System.out.println("Patient Full Details → " + id + " " + name + " " + age);
        }
    }

}

class InPatient extends Patient {
    int roomNumber;

    public InPatient(int id, String name, int age, int roomNumber) {
        super(id, name, age);
        this.roomNumber = roomNumber;

    }

    public void showDetails() {
        System.out.println("InPatient → " + name + " Room: " + roomNumber);
    }
}

class OutPatient extends Patient {
    String visitDate;

    public OutPatient(int id, String name, int age, String visitDate) {
        super(id, name, age);
        this.visitDate = visitDate;
        System.out.println("OutPatient → " + name + " Date: " + visitDate);

    }
}

public class Main {
    public static boolean isIdDuplicate(ArrayList<Patient> patients, int id) {
        for (Patient p : patients) {
            if (p.id == id) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> patients = new ArrayList<>();

        while (true) {
            System.out.println("\n1 Add InPatient");
            System.out.println("2 Add OutPatient");
            System.out.println("3 Show Patients");
            System.out.println("4 Save To File");
            System.out.println("5 Exit");
            System.out.print("Enter choice: ");
            try {
                int choice = sc.nextInt();
                if (choice == 1) {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Room: ");
                    int room = sc.nextInt();
                    if (isIdDuplicate(patients, id)) {
                        System.out.println("ID already exists! Try again.");
                    } else {
                        patients.add(new InPatient(id, name, age, room));
                    }
                } else if (choice == 2) {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Visit Date: ");
                    String date = sc.next();
                    patients.add(new OutPatient(id, name, age, date));

                } else if (choice == 3) {
                    for (Patient p : patients) {
                        p.showDetails();
                    }
                } else if (choice == 4) {
                    try {
                        FileWriter fw = new FileWriter("patients.txt");
                        for (Patient p : patients) {
                            fw.write(p.name + "\n");
                        }
                        fw.close();
                        System.out.println("Saved to file");
                    }

                    catch (IOException e) {
                        System.out.println("File Error!");
                    }
                }

                else if (choice == 5) {
                    System.out.println("Exiting...");
                    break;
                }

                else {
                    System.out.println("Invalid choice");

                }
            } catch (Exception e) {
                System.out.println("Invalid Input!");
                sc.nextLine();
            }
        }
        sc.close();

    }

}