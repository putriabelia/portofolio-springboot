package id.ac.cwe.portofolio.model;

public class Skill {
    private Long id;
    private String nama;
    private String kategori;
    private String level;
    private int persentase;

    public Skill(Long id, String nama, String kategori, String level, int persentase) {
        this.id = id;
        this.nama = nama;
        this.kategori = kategori;
        this.level = level;
        this.persentase = persentase;
    }

    public Long getId() { return id; }
    public String getNama() { return nama; }
    public String getKategori() { return kategori; }
    public String getLevel() { return level; }
    public int getPersentase() { return persentase; }
}