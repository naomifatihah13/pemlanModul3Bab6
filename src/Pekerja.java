import java.time.LocalDate;

public class Pekerja extends Manusia {
    private double gaji;
    private LocalDate tahunMasuk;
    private int jumlahAnak;

    public Pekerja() {
    }

    public Pekerja(double gaji, LocalDate tahunMasuk, int jumlahAnak, String nama, String nik, boolean jenisKelamin, boolean menikah) {
        super(nama, nik, jenisKelamin, menikah);
        this.gaji = gaji;
        this.tahunMasuk = tahunMasuk;
        this.jumlahAnak = jumlahAnak;
    }

    public double getGaji() {
        return gaji + getBonus() + (jumlahAnak * 20);
    }

    public void setGaji(double gaji) {
        this.gaji = gaji;
    }

    public LocalDate getTahunMasuk() {
        return tahunMasuk;
    }

    public void setTahunMasuk(LocalDate tahunMasuk) {
        this.tahunMasuk = tahunMasuk;
    }

    public int getJumlahAnak() {
        return jumlahAnak;
    }

    public void setJumlahAnak(int jumlahAnak) {
        this.jumlahAnak = jumlahAnak;
    }

    public double getBonus() {
        int lamaKerja = LocalDate.now().getYear() - tahunMasuk.getYear();
        double bonus = 0;

        if (lamaKerja <= 5) {
            bonus += 0.05 * gaji;
        } else if (lamaKerja<= 10) {
            bonus += 0.1 * gaji;
        } else {
            bonus += 0.15 * gaji;
        }
        return bonus;
    }

    @Override
    public double getPendapatan() {
        return super.getPendapatan() + getGaji();
    }

    @Override
    public String toString() {
        return super.toString() + "\ntahun masuk : " + tahunMasuk + "\njumlah anak : " + jumlahAnak + "\ngaji : " + getGaji();
    }
}