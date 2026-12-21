package id.ac.cwe.portofolio.model;

import java.util.List;

public class Profile {
    private String nama;
    private String nim;
    private String programStudi;
    private String fotoUrl;
    private String bio;
    private String email;
    private String githubUrl;
    private List<Education> riwayatPendidikan;

    public Profile(String nama, String nim, String programStudi, String fotoUrl,
                   String bio, String email, String githubUrl, List<Education> riwayatPendidikan) {
        this.nama = nama;
        this.nim = nim;
        this.programStudi = programStudi;
        this.fotoUrl = fotoUrl;
        this.bio = bio;
        this.email = email;
        this.githubUrl = githubUrl;
        this.riwayatPendidikan = riwayatPendidikan;
    }

    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getProgramStudi() { return programStudi; }
    public String getFotoUrl() { return fotoUrl; }
    public String getBio() { return bio; }
    public String getEmail() { return email; }
    public String getGithubUrl() { return githubUrl; }
    public List<Education> getRiwayatPendidikan() { return riwayatPendidikan; }
}