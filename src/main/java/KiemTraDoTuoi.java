public class KiemTraDoTuoi {
    public boolean kiemTraTuoi (int tuoi) {
         if (tuoi < 18 || tuoi > 60) {
             throw new IllegalArgumentException("Do tuoi hop le la tu 18-60");
         }
         return true;
    }
}
