package com.example.aplikasicatatantugaskuliah;

import java.io.Serializable;

public class TugasKuliah implements Serializable {

    private String judulTugas;
    private String mataKuliah;
    private String deskripsi;
    private String deadline;
    private boolean statusSelesai;
    public TugasKuliah() {
    }

    public TugasKuliah(String judulTugas, String mataKuliah, String deskripsi, String deadline, boolean statusSelesai) {
        this.judulTugas = judulTugas;
        this.mataKuliah = mataKuliah;
        this.deskripsi = deskripsi;
        this.deadline = deadline;
        this.statusSelesai = statusSelesai;
    }

    public String getRingkasanTugas() {
        String status = statusSelesai ? "SUDAH SELESAI" : "BELUM SELESAI";
        return "Tugas: " + judulTugas + " (" + mataKuliah + ")\nDeadline: " + deadline + "\nStatus: " + status;
    }

    public String getDeadline() { return deadline; }
    public void setDeadline(String deadline) { this.deadline = deadline; }

    public String getJudulTugas() { return judulTugas; }
    public void setJudulTugas(String judulTugas) { this.judulTugas = judulTugas; }

    public String getMataKuliah() { return mataKuliah; }
    public void setMataKuliah(String mataKuliah) { this.mataKuliah = mataKuliah; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public boolean isStatusSelesai() { return statusSelesai; }
    public void setStatusSelesai(boolean statusSelesai) { this.statusSelesai = statusSelesai; }
}