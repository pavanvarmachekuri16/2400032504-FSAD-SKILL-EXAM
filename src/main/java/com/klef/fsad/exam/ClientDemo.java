package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;
import java.util.Scanner;

public class ClientDemo {
    private static SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        } catch (Exception e) {
            System.err.println("Initial SessionFactory creation failed." + e);
            throw new ExceptionInInitializerError(e);
        }
    }

    public static int insertCourse(Course course) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        int courseId = -1;
        try {
            transaction = session.beginTransaction();
            courseId = (int) session.save(course);
            transaction.commit();
            System.out.println("✓ Course inserted successfully with ID: " + courseId);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error inserting course: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
        return courseId;
    }

    public static Course viewCourseById(int courseId) {
        Session session = sessionFactory.openSession();
        Course course = null;
        try {
            course = session.get(Course.class, courseId);
            if (course != null) {
                System.out.println("✓ Course retrieved successfully:");
                System.out.println(course);
            } else {
                System.out.println("✗ No course found with ID: " + courseId);
            }
        } catch (Exception e) {
            System.err.println("Error retrieving course: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
        return course;
    }

    public static void displayMenu() {
        System.out.println("\n===== Course Management System =====");
        System.out.println("1. Insert a new course");
        System.out.println("2. View course by ID");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        System.out.println("Welcome to Course Management System");
        System.out.println("Using Hibernate with MySQL Database");
        while (running) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("\n--- Insert New Course ---");
                    System.out.print("Enter course name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter course description: ");
                    String description = scanner.nextLine();
                    System.out.print("Enter course status: ");
                    String status = scanner.nextLine();
                    Course newCourse = new Course(name, description, new Date(), status);
                    insertCourse(newCourse);
                    break;
                case 2:
                    System.out.println("\n--- View Course by ID ---");
                    System.out.print("Enter course ID: ");
                    int courseId = scanner.nextInt();
                    scanner.nextLine();
                    viewCourseById(courseId);
                    break;
                case 3:
                    System.out.println("\nThank you!");
                    running = false;
                    break;
                default:
                    System.out.println("✗ Invalid choice.");
            }
        }
        scanner.close();
    }
}