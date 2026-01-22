package com.example.main;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.model.Student;
import com.example.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Hibernate CRUD Menu =====");
            System.out.println("1. Create Student");
            System.out.println("2. Read Student by ID");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display All Students");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: // CREATE
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter City: ");
                    String city = sc.nextLine();

                    Session session = HibernateUtil.getSessionFactory().openSession();
                    Transaction tx = session.beginTransaction();
                    Student s = new Student(id, name, city);
                    session.save(s);
                    tx.commit();
                    session.close();
                    System.out.println("Student created successfully!");
                    break;

                case 2: // READ
                    System.out.print("Enter Student ID to fetch: ");
                    int readId = sc.nextInt();
                    session = HibernateUtil.getSessionFactory().openSession();
                    Student sRead = session.get(Student.class, readId);
                    session.close();
                    if (sRead != null)
                        System.out.println("Student: " + sRead.getName() + ", " + sRead.getCity());
                    else
                        System.out.println("Student not found!");
                    break;

                case 3: // UPDATE
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    session = HibernateUtil.getSessionFactory().openSession();
                    tx = session.beginTransaction();
                    Student sUpdate = session.get(Student.class, updateId);
                    if (sUpdate != null) {
                        System.out.print("Enter new Name: ");
                        sUpdate.setName(sc.nextLine());
                        System.out.print("Enter new City: ");
                        sUpdate.setCity(sc.nextLine());
                        session.update(sUpdate);
                        tx.commit();
                        System.out.println("Student updated successfully!");
                    } else {
                        System.out.println("Student not found!");
                        tx.rollback();
                    }
                    session.close();
                    break;

                case 4: // DELETE
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();
                    session = HibernateUtil.getSessionFactory().openSession();
                    tx = session.beginTransaction();
                    Student sDelete = session.get(Student.class, deleteId);
                    if (sDelete != null) {
                        session.delete(sDelete);
                        tx.commit();
                        System.out.println("Student deleted successfully!");
                    } else {
                        System.out.println("Student not found!");
                        tx.rollback();
                    }
                    session.close();
                    break;

                case 5: // READ ALL
                    session = HibernateUtil.getSessionFactory().openSession();
                    List<Student> students = session.createQuery("from Student", Student.class).list();
                    session.close();
                    System.out.println("All Students:");
                    for (Student st : students) {
                        System.out.println(st.getId() + " - " + st.getName() + " - " + st.getCity());
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }
}
