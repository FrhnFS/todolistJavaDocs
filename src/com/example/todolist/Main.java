package com.example.todolist;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Titik masuk aplikasi konsol TodoList.
 * <p>Class ini hanya contoh penggunaan API {@link TodoList} untuk tujuan demo.</p>
 * @since 1.0
 */
public class Main {
    /**
     * Menjalankan aplikasi konsol sederhana.
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        TodoList todo = new TodoList();
        Scanner sc = new Scanner(System.in);
        System.out.println("=== TodoList Console ===");
        loop:
        while (true) {
            System.out.println("\n1) Add  2) List  3) Done  4) Remove  5) Search  0) Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.print("Desc: ");
                        String d = sc.nextLine();
                        System.out.print("Due date (yyyy-mm-dd or blank): ");
                        String ds = sc.nextLine().trim();
                        LocalDate due = ds.isBlank() ? null : LocalDate.parse(ds);
                        System.out.print("Priority (LOW/MEDIUM/HIGH, default MEDIUM): ");
                        String ps = sc.nextLine().trim();
                        Priority pr = ps.isBlank() ? null : Priority.valueOf(ps.toUpperCase());
                        System.out.println("Added: " + todo.addTask(d, due, pr));
                        break;
                    case "2":
                        List<Task> all = todo.getAll();
                        if (all.isEmpty()) System.out.println("(empty)");
                        else all.forEach(System.out::println);
                        break;
                    case "3":
                        System.out.print("Task id: ");
                        int idDone = Integer.parseInt(sc.nextLine());
                        todo.markAsDone(idDone);
                        System.out.println("Marked as DONE");
                        break;
                    case "4":
                        System.out.print("Task id: ");
                        int idRem = Integer.parseInt(sc.nextLine());
                        System.out.println("Removed: " + todo.removeTask(idRem));
                        break;
                    case "5":
                        System.out.print("Keyword: ");
                        String kw = sc.nextLine();
                        todo.findByKeyword(kw).forEach(System.out::println);
                        break;
                    case "0":
                        break loop;
                    default:
                        System.out.println("Unknown choice");
                }
            } catch (IllegalArgumentException | NoSuchElementException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }
}
