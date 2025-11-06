package com.example.todolist;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Kumpulan utilitas untuk mengelola daftar {@link Task}.
 * <p>Thread-safe untuk operasi penambahan/pengubahan melalui sinkronisasi sederhana.</p>
 *
 * @since 1.0
 */
public class TodoList {
    private final Map<Integer, Task> tasks = new LinkedHashMap<>();
    private int nextId = 1;

    /**
     * Menambahkan tugas baru ke daftar.
     *
     * @param description deskripsi tugas (wajib, tidak boleh kosong)
     * @param dueDate tanggal jatuh tempo; boleh {@code null}
     * @param priority prioritas tugas; jika {@code null} akan menjadi {@link Priority#MEDIUM}
     * @return instance {@link Task} yang baru dibuat
     * @throws IllegalArgumentException jika deskripsi kosong/null
     */
    public synchronized Task addTask(String description, LocalDate dueDate, Priority priority) {
        Task t = new Task(nextId++, description, dueDate, priority);
        tasks.put(t.getId(), t);
        return t;
    }

    /**
     * Menghapus tugas berdasarkan id.
     * @param id id tugas
     * @return tugas yang dihapus
     * @throws NoSuchElementException jika id tidak ditemukan
     */
    public synchronized Task removeTask(int id) {
        Task removed = tasks.remove(id);
        if (removed == null) {
            throw new NoSuchElementException("Task id=" + id + " not found");
        }
        return removed;
    }

    /**
     * Menandai tugas sebagai selesai.
     * @param id id tugas
     * @throws NoSuchElementException jika id tidak ditemukan
     */
    public synchronized void markAsDone(int id) {
        Task t = tasks.get(id);
        if (t == null) throw new NoSuchElementException("Task id=" + id + " not found");
        t.markAsDone();
    }

    /**
     * Mengambil daftar semua tugas dalam urutan penambahan.
     * @return daftar semua tugas (salinan baru)
     */
    public synchronized List<Task> getAll() {
        return new ArrayList<>(tasks.values());
    }

    /**
     * Mengambil daftar tugas yang belum selesai.
     * @return daftar tugas dengan status {@link Status#PENDING}
     */
    public synchronized List<Task> getPending() {
        return tasks.values().stream()
                .filter(t -> t.getStatus() == Status.PENDING)
                .collect(Collectors.toList());
    }

    /**
     * Mencari tugas berdasarkan kata kunci pada deskripsi (case-insensitive).
     * @param keyword kata kunci yang dicari (tidak boleh kosong)
     * @return daftar tugas yang cocok
     * @throws IllegalArgumentException jika keyword kosong/null
     */
    public synchronized List<Task> findByKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException("keyword must not be null/blank");
        }
        String k = keyword.toLowerCase(Locale.ROOT);
        return tasks.values().stream()
                .filter(t -> t.getDescription().toLowerCase(Locale.ROOT).contains(k))
                .collect(Collectors.toList());
    }
}
