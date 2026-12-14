import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
      private SinhVienService service;
      private SinhVien svGoc;

      @BeforeEach
      public void setUp() {
          service = new SinhVienService();
          svGoc = new SinhVien("SV001", "Nguyen Danh Khanh", 18, 8.5f, 4, "PTPM");
          service.themSV(svGoc);
      }

      // Bien HL: 0, 1, 9, 10
      @Test
      public void HL_suaSV_bien0() {
          SinhVien svMoi = new SinhVien("SV001", "Nguyen Danh Khanh", 18, 0.0f, 4, "PTPM");
          assertTrue(service.suaSV(svMoi));
          assertEquals(0.0f, svGoc.getDiemTrungBinh());
      }
      @Test
      public void HL_suaSV_bien1() {
          SinhVien svMoi = new SinhVien("SV001", "Nguyen Danh Khanh", 18, 1.0f, 4, "PTPM");
          assertTrue(service.suaSV(svMoi));
          assertEquals(1.0f, svGoc.getDiemTrungBinh());
      }
      @Test
      public void HL_suaSV_bien9() {
          SinhVien svMoi = new SinhVien("SV001", "Nguyen Danh Khanh", 18, 9.0f, 4, "PTPM");
          assertTrue(service.suaSV(svMoi));
          assertEquals(9.0f, svGoc.getDiemTrungBinh());
      }
      @Test
      public void HL_suaSV_bien10() {
          SinhVien svMoi = new SinhVien("SV001", "Nguyen Danh Khanh", 18, 10.0f, 4, "PTPM");
          assertTrue(service.suaSV(svMoi));
          assertEquals(10.0f, svGoc.getDiemTrungBinh());
      }

      // Bien KHL: -1, 11
      @Test
      public void KHL_suaSV_bienAm1() {
          SinhVien svMoi = new SinhVien("SV001", "Nguyen Danh Khanh", 18, -1f, 4, "PTPM");
          assertThrows(IllegalArgumentException.class, ()-> service.suaSV(svMoi));
      }
      @Test
      public void KHL_suaSV_bien11() {
          SinhVien svMoi = new SinhVien("SV001", "Nguyen Danh Khanh", 18, 11.0f, 4, "PTPM");
          assertThrows(IllegalArgumentException.class, ()-> service.suaSV(svMoi));
      }

      // Validate ds sv ko dc null
      @Test
      public void KHL_suaSV_null() {
          assertThrows(IllegalArgumentException.class, ()-> service.suaSV(null));
      }

      // Validate cac truong ko dc de trong
      @Test
      public void KHL_suaSV_maSVTrong() {
          SinhVien svMoi = new SinhVien("", "Nguyen Danh Khanh", 18, 8.5f, 4, "PTPM");
          assertThrows(IllegalArgumentException.class, ()-> service.suaSV(svMoi));
      }
      @Test
      public void KHL_suaSV_tenSVTrong() {
          SinhVien svMoi = new SinhVien("SV001", "", 18, 8.5f, 4, "PTPM");
          assertThrows(IllegalArgumentException.class, ()-> service.suaSV(svMoi));
      }
      @Test
      public void KHL_suaSV_chuyenNganhTrong() {
          SinhVien svMoi = new SinhVien("SV001", "Nguyen Danh Khanh", 18, 8.5f, 4, "");
          assertThrows(IllegalArgumentException.class, ()-> service.suaSV(svMoi));
      }

      // Validate ma SV phai ton tai trc khi sua
      @Test
      public void KHL_suaSV_maSVTonTai() {
          SinhVien svMoi = new SinhVien("SV999", "Nguyen Danh Khanh", 18, 8.5f, 4, "PTPM");
          assertThrows(IllegalArgumentException.class, ()-> service.suaSV(svMoi));
      }

      // EP HL: 5
      @Test
      public void HL_suaSV_EP5() {
          SinhVien svMoi = new SinhVien("SV001", "Nguyen Danh Khanh", 18, 5.0f, 4, "PTPM");
          assertTrue(service.suaSV(svMoi));
          assertEquals(5.0f, svGoc.getDiemTrungBinh());
      }

      // EP KHL: 100
      @Test
      public void KHL_suaSV_EP100() {
          SinhVien svMoi = new SinhVien("SV001", "Nguyen Danh Khanh", 18, 100.0f, 4, "PTPM");
          assertThrows(IllegalArgumentException.class, ()-> service.suaSV(svMoi));
      }
}