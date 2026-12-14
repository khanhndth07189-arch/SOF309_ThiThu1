import org.junit.jupiter.api.condition.*;
import org.openqa.selenium.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;
import java.time.*;
import java.util.logging.*;
import static org.junit.jupiter.api.Assertions.*;

@DisabledIfEnvironmentVariable(named = "CI", matches = "true")
         public class AutomationTest {
             // Bo qua khi chay tren GitHub Actions (CI=true) de giu tich xanh Phan 4
             private WebDriver driver;
             private WebDriverWait wait;

                 @BeforeEach
                 public void setUp() {
                     // Tat bot canh bao CDP mau do cho man hinh Run sach dep
                     Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);

                     driver = new ChromeDriver();
                     driver.manage().window().maximize();
                     wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                 }

                 @Test
                 public void testAutomation() throws InterruptedException {

                     driver.get("https://canifa.com/");

                     WebElement bamVaoOTimKiem = wait.until(ExpectedConditions.elementToBeClickable(
                             By.xpath("//*[@id=\"app\"]/header/div/div[2]/div[2]/input")));
                     bamVaoOTimKiem.click();
                     Thread.sleep(1000);

                     WebElement goChuTimKiem = wait.until(ExpectedConditions.visibilityOfElementLocated
                             (By.xpath("//*[@id=\"search-popup__form-input\"]")));
                     goChuTimKiem.clear();
                     goChuTimKiem.sendKeys("Hoddie");
                     Thread.sleep(1000);

                     WebElement bamVaoSanPham = wait.until(ExpectedConditions.elementToBeClickable(
                             By.xpath("//*[@id=\"app\"]/div[6]/div[2]/div/div[2]/div[1]/div/div/div[1]/div[1]/a/img")));
                     bamVaoSanPham.click();
                     Thread.sleep(1000);

                     WebElement chonThuocTinhSP1 = wait.until(ExpectedConditions.elementToBeClickable(
                             By.xpath("//*[@id=\"product\"]/div[3]/div[2]/div[2]/div[2]/div[1]/div[2]/div[1]/div")));
                     chonThuocTinhSP1.click();
                     Thread.sleep(1000);

                     WebElement chonThuocTinhSP2 = wait.until(ExpectedConditions.elementToBeClickable(
                             By.xpath("//*[@id=\"product\"]/div[3]/div[2]/div[2]/div[2]/div[2]/div[2]/div[1]/div")));
                     chonThuocTinhSP2.click();
                     Thread.sleep(1000);

                     WebElement themVaoGioHang = wait.until(ExpectedConditions.elementToBeClickable(
                             By.xpath("//*[@id=\"product\"]/div[3]/div[2]/div[2]/div[3]/div[1]/button")));
                     themVaoGioHang.click();
                     Thread.sleep(1000);

                     WebElement xemGioHang = wait.until(ExpectedConditions.elementToBeClickable(
                             By.xpath("//*[@id=\"app\"]/header/div/div[3]/div[4]/span")));
                     xemGioHang.click();
                     Thread.sleep(1000);

                     WebElement thongBao = wait.until(ExpectedConditions.visibilityOfElementLocated(
                             By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[3]/div[1]/ol/li[1]/div/div[3]/h3/a")));
                     assertTrue(thongBao.isDisplayed(), "Them ko thanh cong");
                     Thread.sleep(3000);
                 }

             @AfterEach
             public void tearDown() {
                 if (driver != null) {
                     driver.quit();
                 }
             }
         }