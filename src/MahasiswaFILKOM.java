public class MahasiswaFILKOM extends Manusia {
    private String nim;
    private double ipk;

    public MahasiswaFILKOM(String nim, double ipk, String nama, String nik, boolean jenisKelamin, boolean menikah) {
        super(nama, nik, jenisKelamin, menikah);
        this.nim = nim;
        this.ipk = ipk;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    public double getBeasiswa() {
        if (ipk >= 3.0) {
            return 50;
        } else if (ipk >= 3.5) {
            return 75;
        }
        return 0;
    }

    public String getStatus() {
        String prefix2 = nim.substring(6, 7);
        String status;
        switch(prefix2) {
            case "2":
                status = "Teknik Informatika";
                break;
            case "3":
                status = "Teknik Komputer";
                break;
            case "4":
                status = "Sistem Informasi";
                break;
            case "6":
                status = "Pendidikan Teknologi Informasi";
                break;
            case "7":
                status = "Teknologi Informasi";
                break;
            default:
                status = "Status Tidak Diketahui";
        }

        String angkatan = nim.substring(0, 2);
        return status + ", 20" + angkatan;
    }

    @Override
    public double getPendapatan() {
        return super.getPendapatan() + getBeasiswa();
    }

    @Override
    public String toString() {
        return super.toString() + "\nnim : " + nim + "\nipk : " + ipk + "\nstatus : " + getStatus();
    }
}
