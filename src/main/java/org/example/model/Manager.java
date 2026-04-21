package org.example.model;

public class Manager extends Karyawan {
    private Double bonusTunjangan;
    public Manager(
            String npk,
            String namaDepan,
            String namaBelakang,
            Double gajiDasar,
            Double bonusTunjangan

    ){
        super(npk,namaDepan, namaBelakang, gajiDasar);
        this.bonusTunjangan = bonusTunjangan;
    }

    @Override
    public Double getGajiDasar(){
        return super.getGajiDasar() + this.bonusTunjangan;
    }
}
