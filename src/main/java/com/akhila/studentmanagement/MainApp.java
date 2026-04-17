package com.akhila.studentmanagement;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            try {
                System.out.println("\n=== Student Management System ===");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Update Score");
                System.out.println("4. Delete Student");
                System.out.println("5. Search");
                System.out.println("6. Sort");
                System.out.println("7. Exit");

                int option = sc.nextInt();
                sc.nextLine();

                switch (option) {

                    case 1:
                        Student s = new Student();

                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        if (!ValidationUtil.isValidName(name)) {
                            System.out.println("Invalid Name!");
                            break;
                        }

                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        if (!ValidationUtil.isValidAge(age)) {
                            System.out.println("Invalid Age!");
                            break;
                        }
                        sc.nextLine();

                        System.out.print("City: ");
                        String city = sc.nextLine();
                        if (!ValidationUtil.isValidCity(city)) {
                            System.out.println("Invalid City!");
                            break;
                        }

                        System.out.print("Score: ");
                        double score = sc.nextDouble();
                        if (!ValidationUtil.isValidScore(score)) {
                            System.out.println("Invalid Score!");
                            break;
                        }

                        s.setName(name);
                        s.setAge(age);
                        s.setCity(city);
                        s.setScore(score);

                        dao.addStudent(s);
                        System.out.println("Student added!");
                        break;

                    case 2:
                        List<Student> list = dao.getAllStudents();
                        list.forEach(st -> System.out.println(
                                st.getId() + " | " + st.getName() + " | " +
                                st.getAge() + " | " + st.getCity() + " | " + st.getScore()));
                        break;

                    case 3:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        System.out.print("New Score: ");
                        double sc1 = sc.nextDouble();
                        dao.updateStudentScore(id, sc1);
                        break;

                    case 4:
                        System.out.print("ID: ");
                        int delId = sc.nextInt();
                        dao.deleteStudent(delId);
                        break;

                    case 5:
                        System.out.print("Name: ");
                        String n = sc.nextLine();
                        System.out.print("City: ");
                        String c = sc.nextLine();

                        List<Student> res = dao.searchStudents(
                                n.isEmpty() ? null : n,
                                c.isEmpty() ? null : c,
                                null, null
                        );
                        res.forEach(System.out::println);
                        break;

                    case 6:
                        System.out.print("Field (age/score): ");
                        String field = sc.nextLine();
                        System.out.print("Order (asc/desc): ");
                        String order = sc.nextLine();

                        dao.sortStudents(field, order)
                                .forEach(System.out::println);
                        break;

                    case 7:
                        System.exit(0);
                }

            } catch (Exception e) {
                System.out.println("Invalid Input! Try again.");
                sc.nextLine();
            }
        }
    }
}