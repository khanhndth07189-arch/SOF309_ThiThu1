import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraDoTuoiTest {
      private KiemTraDoTuoi kiemTraDoTuoi;

      @BeforeEach
      void setUp() {
          kiemTraDoTuoi = new KiemTraDoTuoi();
      }

      // Bien HL: 18, 19, 59, 60
      @Test
      public void HL_bien18() {
          assertTrue(kiemTraDoTuoi.kiemTraTuoi(18));
      }
      @Test
      public void HL_bien19() {
          assertTrue(kiemTraDoTuoi.kiemTraTuoi(19));
      }
      @Test
      public void HL_bien59() {
          assertTrue(kiemTraDoTuoi.kiemTraTuoi(59));
      }
      @Test
      public void HL_bien60() {
          assertTrue(kiemTraDoTuoi.kiemTraTuoi(60));
      }

      // Bien KHL: 17, 61
      @Test
      public void KHL_bien17() {
          assertThrows(IllegalArgumentException.class, ()-> kiemTraDoTuoi.kiemTraTuoi(17));
      }
      @Test
      public void KHL_bien61() {
          assertThrows(IllegalArgumentException.class, ()-> kiemTraDoTuoi.kiemTraTuoi(61));
      }

      // EP HL: 35
      @Test
      public void HL_EP35() {
          assertTrue(kiemTraDoTuoi.kiemTraTuoi(35));
      }

      // EP KHL: 1, 100
      @Test
      public void KHL_EP1() {
          assertThrows(IllegalArgumentException.class, ()-> kiemTraDoTuoi.kiemTraTuoi(1));
      }
      @Test
      public void KHL_EP100() {
          assertThrows(IllegalArgumentException.class, ()-> kiemTraDoTuoi.kiemTraTuoi(100));
      }
}