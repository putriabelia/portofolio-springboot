package id.ac.cwe.portofolio.service;

import id.ac.cwe.portofolio.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PortfolioService {

    private final Profile profile;
    private final List<Skill> skills = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();
    private final List<ContactMessage> messages = new ArrayList<>();

    private final AtomicLong projectIdGen = new AtomicLong(1);
    private final AtomicLong messageIdGen = new AtomicLong(1);

    public PortfolioService() {
        List<Education> riwayatPendidikan = List.of(
                new Education(
                        "Politeknik Kelapa Sawit Citra Widya Edukasi",
                        "D4 Teknologi Rekayasa Perangkat Lunak",
                        "2025 - Sekarang",
                        "Fokus pada pengembangan aplikasi web backend, REST API, dan sistem informasi perkebunan."
                ),
                new Education(
                        "MA D-Baito",
                        "Ilmu Pengetahun Alam (IPA)",
                        "2021 - 2024",
                        "Lulusan jurusan IPA yang menikmati proses belajar dasar logika dan hitungan sebelum akhirnya memilih kuliah di bidang perangkat lunak"
                )
        );

        this.profile = new Profile(
                "Putri Abelia",
                "202515043",
                "Teknologi Rekayasa Perangkat Lunak",
                "/images/foto-profil.jpg",
                "Mahasiswa yang berfokus pada pengembangan aplikasi backend menggunakan Java & Spring Boot serta perancangan antarmuka web modern yang bersih dan responsif.",
                "Putriabelia1905@gmail.com",
                "https://github.com/putriabelia",
                riwayatPendidikan
        );

        // Minimal 5 keahlian
        skills.add(new Skill(1L, "Java & Spring Boot", "Backend", "Dasar", 30));
        skills.add(new Skill(2L, "RESTful API Design", "Backend", "Dasar", 20));
        skills.add(new Skill(3L, "HTML5, CSS3 & Thymeleaf", "Frontend", "Dasar", 20));
        skills.add(new Skill(4L, "MySQL & Basis Data", "Database", "Dasar", 30));
        skills.add(new Skill(5L, "Git & GitHub", "Tools", "Dasar", 30));
        skills.add(new Skill(6L, "Pengujian API (HTTPie)", "Testing", "Dasar", 35));

        // Minimal 3 proyek
        projects.add(new Project(
                projectIdGen.getAndIncrement(),
                "Sistem Monitoring Panen Sawit",
                "Aplikasi web untuk mencatat hasil panen harian tandan buah segar (TBS) per blok kebun lengkap dengan laporan rekap otomatis.",
                "Java, Spring Boot, Thymeleaf, MySQL"
        ));
        projects.add(new Project(
                projectIdGen.getAndIncrement(),
                "REST API Manajemen Inventaris Gudang",
                "Layanan API untuk pengelolaan stok pupuk, barang masuk/keluar, serta validasi data secara terstruktur.",
                "Spring Boot, Spring Validation, JSON"
        ));
        projects.add(new Project(
                projectIdGen.getAndIncrement(),
                "Portal Portofolio Web Tema Aurora",
                "Situs portofolio pribadi responsif dengan desain glassmorphism bertema aurora yang terintegrasi dengan REST API.",
                "Spring Boot, Thymeleaf, CSS3, JavaScript"
        ));
    }

    public Profile getProfile() {
        return profile;
    }

    public List<Skill> getAllSkills() {
        return skills;
    }

    public List<Project> getAllProjects() {
        return projects;
    }

    public Optional<Project> getProjectById(Long id) {
        return projects.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Project addProject(Project project) {
        project.setId(projectIdGen.getAndIncrement());
        projects.add(project);
        return project;
    }

    public Optional<Project> updateProject(Long id, Project updated) {
        return getProjectById(id).map(existing -> {
            existing.setJudul(updated.getJudul());
            existing.setDeskripsi(updated.getDeskripsi());
            existing.setTeknologi(updated.getTeknologi());
            return existing;
        });
    }

    public boolean deleteProject(Long id) {
        return projects.removeIf(p -> p.getId().equals(id));
    }

    public ContactMessage saveMessage(ContactMessage message) {
        message.setId(messageIdGen.getAndIncrement());
        message.setWaktuKirim(LocalDateTime.now());
        messages.add(message);
        return message;
    }

    public List<ContactMessage> getAllMessages() {
        return messages;
    }
}