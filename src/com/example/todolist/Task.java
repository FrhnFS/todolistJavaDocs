package com.example.todolist;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Mewakili satu item tugas pada daftar todo.
 * <p>
 * Kelas ini bersifat immutable untuk field id, namun deskripsi, tanggal jatuh tempo,
 * dan prioritas dapat diubah melalui setter yang aman.
 * </p>
 *
 * @since 1.0
 */
public class Task {
    private final int id;
    private String description;
    private LocalDate dueDate;
    private Priority priority;
    private Status status;

    /**
     * Membuat instance {@code Task} baru.
     *
     * @param id id unik yang diberikan oleh {@link TodoList}
     * @param description deskripsi singkat tugas (tidak boleh kosong)
     * @param dueDate tanggal jatuh tempo, boleh {@code null} jika tidak ditentukan
     * @param priority prioritas tugas, default {@link Priority#MEDIUM} bila {@code null}
     * @throws IllegalArgumentException jika {@code description} null/kosong
     */
    public Task(int id, String description, LocalDate dueDate, Priority priority) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description must not be null/blank");
        }
        this.id = id;
        this.description = description;
        this.dueDate = dueDate;
        this.priority = (priority == null) ? Priority.MEDIUM : priority;
        this.status = Status.PENDING;
    }

    /**
     * Mengembalikan id unik tugas.
     * @return id tugas
     */
    public int getId() { return id; }

    /**
     * Mengembalikan deskripsi tugas.
     * @return deskripsi
     */
    public String getDescription() { return description; }

    /**
     * Mengubah deskripsi tugas.
     * @param description deskripsi baru (tidak boleh kosong)
     * @throws IllegalArgumentException jika kosong/null
     */
    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description must not be null/blank");
        }
        this.description = description;
    }

    /**
     * Mengembalikan tanggal jatuh tempo.
     * @return tanggal jatuh tempo atau {@code null}
     */
    public LocalDate getDueDate() { return dueDate; }

    /**
     * Mengatur tanggal jatuh tempo.
     * @param dueDate tanggal baru; boleh {@code null} untuk menghapus due date
     */
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    /**
     * Mengembalikan prioritas tugas.
     * @return prioritas
     */
    public Priority getPriority() { return priority; }

    /**
     * Mengatur prioritas tugas.
     * @param priority prioritas baru (tidak boleh null)
     * @throws NullPointerException jika {@code priority} null
     */
    public void setPriority(Priority priority) {
        this.priority = Objects.requireNonNull(priority, "priority");
    }

    /**
     * Mengembalikan status tugas.
     * @return status PENDING atau DONE
     */
    public Status getStatus() { return status; }

    /**
     * Menandai tugas sebagai selesai.
     */
    public void markAsDone() { this.status = Status.DONE; }

    /** {@inheritDoc} */
    @Override public String toString() {
        return "#" + id + " [" + status + "] " + description +
                (dueDate != null ? " (due: " + dueDate + ")" : "") +
                " | priority=" + priority;
    }
}