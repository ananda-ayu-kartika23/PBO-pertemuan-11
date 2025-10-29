# 🧩 Tugas Pertemuan 11 — Implementasi Java Persistence API (JPA) pada DataPenduduk

Proyek ini merupakan penerapan **Java Persistence API (JPA)** dalam pengembangan aplikasi berbasis Java untuk melakukan manajemen data **DataPenduduk** di dalam database.  
Aplikasi ini dikembangkan menggunakan **NetBeans IDE** dengan pendekatan arsitektur **Entity–DAO–GUI**, yang memungkinkan interaksi antara objek Java dan tabel database dilakukan secara otomatis melalui **Object Relational Mapping (ORM)**.

---

## 🎯 Tujuan Pembelajaran

Tujuan utama dari proyek ini adalah untuk memahami dan menerapkan konsep **Persistence Layer** pada Java, khususnya:

- Menghubungkan aplikasi Java dengan database menggunakan **JPA**.  
- Mengelola data entitas **DataPenduduk** (Create, Read, Update, Delete) tanpa menulis query SQL secara langsung.  
- Mengimplementasikan **EntityManager**, **Persistence Unit**, dan **NamedQuery** dalam operasi database.  
- Mengimpor data dari file **CSV** ke dalam database menggunakan entitas JPA.

  ## ▶️ Cara Menjalankan

1. Buka proyek di **NetBeans**.  
2. Pastikan database sudah dibuat dengan tabel **data_penduduk**.  
3. Periksa konfigurasi **persistence.xml** agar sesuai dengan database lokalmu.  
4. Jalankan program — aplikasi akan menampilkan tabel data penduduk dan dapat melakukan **CRUD + import CSV**.
