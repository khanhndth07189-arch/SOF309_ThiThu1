import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    List<SinhVien> dsSinhVien = new ArrayList<>();

    // Them SV de sua
    public void themSV(SinhVien sv) {
        dsSinhVien.add(sv);
    }
    // Sua SV
    public boolean suaSV(SinhVien svMoi) {

        // Validate sinh vien ko dc null
        if(svMoi == null) {
            throw new IllegalArgumentException("Ds sv ko dc null");
        }
        // Validate cac truong ko dc de trong
        if (svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty() ||
            svMoi.getTenSV() == null || svMoi.getTenSV().trim().isEmpty() ||
            svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()) {
            throw new IllegalArgumentException("Cac truong ko dc de trong");
        }
        // Validate diem trung binh phai nam trong khoang tu 0.0 - 10.0
        if (svMoi.getDiemTrungBinh() < 0.0f || svMoi.getDiemTrungBinh() > 10.0f) {
            throw new IllegalArgumentException("Diem trung binh phai nam trong khoang 0-10");
        }
        // Validate ma SV phai ton tai truoc khi sua
        for(SinhVien sv : dsSinhVien) {
            if(sv.getMaSV().equals(svMoi.getMaSV())) {
            sv.setTenSV(svMoi.getTenSV());
            sv.setTuoi(svMoi.getTuoi());
            sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
            sv.setKyHoc(svMoi.getKyHoc());
            sv.setChuyenNganh(svMoi.getChuyenNganh());
            return true;
            }
        }
        throw new IllegalArgumentException("Ma SV phai ton tai truoc khi sua" + svMoi.getMaSV());
    }
}
