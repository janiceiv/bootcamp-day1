package org.example.model;

public class Karyawan {
    private String npk;
    private String namaDepan;
    private String namaBelakang;
    private Double gajiDasar;

    public Karyawan(String npk, String namaDepan, String namaBelakang, Double gajiDasar){
        this.npk = npk;
        this.namaBelakang = namaBelakang;
        this.namaDepan = namaDepan;
        this.gajiDasar = gajiDasar;

    }

    public String getNpk() {
        return npk;
    }

    public String getNamaDepan() {
        return namaDepan;
    }

    public String getNamaBelakang() {
        return namaBelakang;
    }

    public Double getGajiDasar() {
        return gajiDasar;
    }

    public void setNpk(String npk) {
        this.npk = npk;
    }

    public void setNamaDepan(String namaDepan) {
        this.namaDepan = namaDepan;
    }

    public void setNamaBelakang(String namaBelakang) {
        this.namaBelakang = namaBelakang;
    }

    public void setGajiDasar(Double gajiDasar) {
        this.gajiDasar = gajiDasar;
    }


}
