package Mypack;

import java.util.*;
import java.io.*;

public class college {

    /* ---------- NODE CLASS ---------- */
    static class Node {
        String data;
        Node link;

        Node(String data) {
            this.data = data;
            this.link = null;
        }
    }

    /* ---------- INSERT AT END ---------- */
    static Node insertatend(Node head, String data) {
        Node newNode = new Node(data);

        if (head == null)
            return newNode;

        Node temp = head;
        while (temp.link != null)
            temp = temp.link;

        temp.link = newNode;
        return head;
    }

    /* ---------- DISPLAY LINKED LIST ---------- */
    static void displayList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.link;
        }
    }

    /* ---------- STACK IMPLEMENTATION ---------- */
    static class StackNode {
        String data;
        StackNode next;

        StackNode(String data) {
            this.data = data;
        }
    }

    static class Stack {
        StackNode top;

        void push(String data) {
            StackNode newNode = new StackNode(data);
            newNode.next = top;
            top = newNode;
        }

        void display() {
            StackNode temp = top;
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
    }

    /* ---------- QUEUE IMPLEMENTATION ---------- */
    static class QueueNode {
        String data;
        QueueNode next;

        QueueNode(String data) {
            this.data = data;
        }
    }

    static class Queue {
        QueueNode front, rear;

        void enqueue(String data) {
            QueueNode newNode = new QueueNode(data);

            if (rear == null) {
                front = rear = newNode;
                return;
            }

            rear.next = newNode;
            rear = newNode;
        }

        void dequeue() {
            if (front == null) {
                System.out.println("Queue is empty");
                return;
            }

            System.out.println("Processed: " + front.data);
            front = front.next;

            if (front == null)
                rear = null;
        }

        void display() {
            QueueNode temp = front;
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
    }

    /* ---------- STUDENT CLASS ---------- */
    static class Student {
        int roll;
        String name;
        int marks;
        int attendance;

        Student(int roll, String name, int marks, int attendance) {
            this.roll = roll;
            this.name = name;
            this.marks = marks;
            this.attendance = attendance;
        }
    }

    /* ---------- MERGE SORT ---------- */
    static void mergeSort(Student[] arr, int si, int ei) {
        if (si < ei) {
            int mi = (si + ei) / 2;
            mergeSort(arr, si, mi);
            mergeSort(arr, mi + 1, ei);
            merge(arr, si, mi, ei);
        }
    }

    static void merge(Student[] arr, int si, int mi, int ei) {

        Student[] temp = new Student[ei - si + 1];
        int i = si, j = mi + 1, k = 0;

        while (i <= mi && j <= ei) {
            if (arr[i].marks >= arr[j].marks)
                temp[k++] = arr[i++];
            else
                temp[k++] = arr[j++];
        }

        while (i <= mi)
            temp[k++] = arr[i++];

        while (j <= ei)
            temp[k++] = arr[j++];

        for (int x = si, y = 0; x <= ei; x++, y++)
            arr[x] = temp[y];
    }

    /* ---------- LINEAR SEARCH ---------- */
    static void linearSearch(Student[] students, int key) {

        boolean found = false;
        for (Student s : students) {
            if (s.roll == key) {
                System.out.println("\nStudent Found");
                System.out.println("Roll: " + s.roll);
                System.out.println("Name: " + s.name);
                System.out.println("Marks: " + s.marks);
                System.out.println("Attendance: " + s.attendance + "%");
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Student not found");
    }

    /* ---------- WRITE FILE ---------- */
    static void writeFile(Student[] students) {

        try {

            FileWriter fw = new FileWriter("students.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            for (Student s : students) {
                bw.write(s.roll + "," + s.name + "," + s.marks + "," + s.attendance);
                bw.newLine();
            }

            bw.close();
            System.out.println("\nStudent data saved to students.txt");

        } catch (IOException e) {
            System.out.println("File writing error");
        }
    }

    /* ---------- READ FILE ---------- */
    static void readFile() {

        try {

            FileReader fr = new FileReader("students.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;

            System.out.println("\n===== DATA FROM FILE =====");

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                System.out.println(
                        "Roll: " + data[0] +
                        " Name: " + data[1] +
                        " Marks: " + data[2] +
                        " Attendance: " + data[3] + "%"
                );
            }

            br.close();

        } catch (IOException e) {
            System.out.println("File reading error");
        }
    }

    /* ---------- MAIN METHOD ---------- */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];
        String[] names = new String[n];
        int[] attendanceArray = new int[n];
        int[] subjectCodes = {501, 502, 503};

        Node attendanceRecords = null;
        Node courseRegistration = null;
        Node libraryHistory = null;

        Stack actionStack = new Stack();

        Queue admissionQueue = new Queue();
        Queue examQueue = new Queue();
        Queue serviceQueue = new Queue();

        for (int i = 0; i < n; i++) {

            int roll = 0;
            String name = "";
            int marks = 0;
            int attendance = 0;
            String course = "";
            String book = "";

            int choice;

            System.out.println("\n===== Student " + (i + 1) + " =====");

            do {
                System.out.println("\n1. Enter Name");
                System.out.println("2. Enter Roll Number");
                System.out.println("3. Enter Marks");
                System.out.println("4. Enter Attendance");
                System.out.println("5. Enter Course");
                System.out.println("6. Enter Book Borrowed");
                System.out.println("7. Save Student");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Name: ");
                        name = sc.nextLine();
                        break;

                    case 2:
                        System.out.print("Enter Roll Number: ");
                        roll = sc.nextInt();
                        sc.nextLine();
                        break;

                    case 3:
                        System.out.print("Enter Marks: ");
                        marks = sc.nextInt();
                        break;
                    case 4:
                        System.out.print("Enter Attendance %: ");
                        attendance = sc.nextInt();
                        break;

                    case 5:
                        System.out.print("Enter Course Selected: ");
                        course = sc.nextLine();
                        break;

                    case 6:
                        System.out.print("Enter Book Borrowed: ");
                        book = sc.nextLine();
                        break;

                    case 7:
                        System.out.println("✅ Student Saved");
                        break;

                    default:
                        System.out.println("❌ Invalid choice");
                }

            } while (choice != 7);

            // SAME ORIGINAL LOGIC
            students[i] = new Student(roll, name, marks, attendance);
            names[i] = name;
            attendanceArray[i] = attendance;

            attendanceRecords = insertatend(attendanceRecords, roll + " - " + attendance + "%");
            courseRegistration = insertatend(courseRegistration, roll + " - " + course);
            libraryHistory = insertatend(libraryHistory, roll + " - Borrowed: " + book);

            actionStack.push("Student Added: " + name);

            admissionQueue.enqueue("Admission Request - " + name);
            examQueue.enqueue("Exam Application - " + name);
            serviceQueue.enqueue("Service Request - " + name);
        }

        writeFile(students);
        readFile();

        mergeSort(students, 0, n - 1);
        Arrays.sort(names);
        Arrays.sort(attendanceArray);

        System.out.println("\n===== STUDENT ROLL NUMBERS =====");
        for (Student s : students)
            System.out.println(s.roll);

        System.out.println("\n===== SUBJECT CODES =====");
        for (int code : subjectCodes)
            System.out.println(code);

        System.out.println("\n===== SORTING STUDENTS ALPHABETICALLY =====");
        for (String name : names)
            System.out.println(name);

        System.out.println("\n===== RANKING STUDENTS BASED ON MARKS =====");
        for (Student s : students)
            System.out.println(s.name + " - " + s.marks);

        System.out.println("\n===== SORTING ATTENDANCE PERCENTAGES =====");
        for (int att : attendanceArray)
            System.out.println(att + "%");

        System.out.println("\n===== STUDENT ATTENDANCE RECORDS =====");
        displayList(attendanceRecords);

        System.out.println("\n===== COURSE REGISTRATION LIST =====");
        displayList(courseRegistration);

        System.out.println("\n===== LIBRARY BOOK ISSUE HISTORY =====");
        displayList(libraryHistory);

        System.out.println("\n===== STACK HISTORY =====");
        actionStack.display();

        System.out.println("\n===== ADMISSION QUEUE =====");
        admissionQueue.display();

        System.out.println("\n===== EXAM APPLICATION QUEUE =====");
        examQueue.display();

        System.out.println("\n===== STUDENT SERVICE REQUEST QUEUE =====");
        serviceQueue.display();

        System.out.print("\nEnter Roll Number to Search: ");
        int key = sc.nextInt();

        linearSearch(students, key);
        sc.close();
    }
}