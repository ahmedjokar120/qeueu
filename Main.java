package printqueue;

import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static CircularArrayQueue queue = new CircularArrayQueue();
    private static int nextJobId = 101;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n================================");
            System.out.println("     PRINT JOB QUEUE SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add New Print Job");
            System.out.println("2. Print Next Job");
            System.out.println("3. Display All Jobs");
            System.out.println("4. Display Queue Status");
            System.out.println("5. Expand Capacity");
            System.out.println("6. Run Assignment Testing");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = readInteger();

            switch (choice) {
                case 1: addNewJob(); break;
                case 2: queue.dequeue(); break;
                case 3: queue.displayAll(); break;
                case 4: queue.displayStatus(); break;
                case 5: queue.expandCapacity(); queue.displayStatus(); break;
                case 6: runTesting(); break;
                case 0: System.out.println("Program closed."); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
        input.close();
    }

    public static void addNewJob() {
        System.out.println("\n===== NEW PRINT JOB =====");
        String studentName;
        do {
            System.out.print("Enter student name: ");
            studentName = input.nextLine().trim();
            if (studentName.isEmpty()) System.out.println("Student name cannot be empty.");
        } while (studentName.isEmpty());

        String documentName;
        do {
            System.out.print("Enter document name: ");
            documentName = input.nextLine().trim();
            if (documentName.isEmpty()) System.out.println("Document name cannot be empty.");
        } while (documentName.isEmpty());

        int pages;
        do {
            System.out.print("Enter number of pages: ");
            pages = readInteger();
            if (pages <= 0) System.out.println("Pages must be a positive number.");
        } while (pages <= 0);

        String jobId = "J" + nextJobId++;
        queue.enqueue(new PrintJob(jobId, studentName, documentName, pages));
    }

    public static int readInteger() {
        while (true) {
            String value = input.nextLine();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid whole number: ");
            }
        }
    }

    public static PrintJob createSampleJob(int id) {
        String[] students = {"Amina", "Hassan", "Fatima", "Ahmed", "Hodan", "Abdi", "Maryan"};
        String[] documents = {"Assignment.docx", "Report.pdf", "Presentation.pptx", "Notes.docx", "Project.pdf", "CV.docx", "LabReport.pdf"};
        int[] pages = {5, 3, 8, 2, 6, 1, 4};
        int index = id - 101;
        return new PrintJob("J" + id, students[index], documents[index], pages[index]);
    }

    public static void runTesting() {
        queue = new CircularArrayQueue();
        nextJobId = 101;
        System.out.println("\n========== ASSIGNMENT TESTING ==========");

        System.out.println("\nSTEP 1: Check new queue and dequeue");
        queue.displayStatus();
        queue.dequeue();

        System.out.println("\nSTEP 2: Enqueue J101 to J104");
        for (int i = 101; i <= 104; i++) queue.enqueue(createSampleJob(i));
        queue.displayStatus();

        System.out.println("\nSTEP 3: Dequeue twice");
        queue.dequeue();
        queue.dequeue();
        queue.displayStatus();

        System.out.println("\nSTEP 4: Enqueue J105 and J106");
        queue.enqueue(createSampleJob(105));
        queue.enqueue(createSampleJob(106));
        queue.displayStatus();

        System.out.println("\nSTEP 5: Enqueue J107 (should expand capacity)");
        queue.enqueue(createSampleJob(107));
        queue.displayStatus();
        queue.displayAll();

        System.out.println("\nSTEP 6: Display all, then dequeue all");
        queue.displayAll();
        while (!queue.isEmpty()) queue.dequeue();
        queue.displayStatus();

        System.out.println("\nSTEP 7: Call expandCapacity separately");
        queue.enqueue(new PrintJob("J108", "Ali", "Database.pdf", 5));
        queue.enqueue(new PrintJob("J109", "Omar", "Java.docx", 7));
        System.out.println("Before expansion:");
        queue.displayStatus();
        queue.displayAll();
        queue.expandCapacity();
        System.out.println("After expansion:");
        queue.displayStatus();
        queue.displayAll();

        nextJobId = 110;
        System.out.println("\n========== TESTING COMPLETED ==========");
    }
}
