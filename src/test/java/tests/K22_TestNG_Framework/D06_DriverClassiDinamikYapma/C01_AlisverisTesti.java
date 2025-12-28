package tests.K22_TestNG_Framework.D06_DriverClassiDinamikYapma;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TestotomasyonuPage;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

import static utilities.Driver.driver;


public class C01_AlisverisTesti {

    @Test(groups = "E2E")
    public void alisverisTesti(){

        //1- https://www.testotomasyonu.com/ anasayfasina gidin
        Driver.getDriver().get(ConfigReader.getProperty("toUrl"));

        //2- belirlenmis arama kelimesi icin arama yapin
        TestotomasyonuPage testotomasyonuPage = new TestotomasyonuPage();

        testotomasyonuPage.aramaKutusu
                .sendKeys(ConfigReader.getProperty("toAranacakKelime") + Keys.ENTER);

        //3- Listelenen sonuclardan ilkini tiklayin
        testotomasyonuPage.bulunanUrunElementleriList
                .get(0)
                .click();

        //4- urun ismini kaydedin ve urunu sepete ekleyin
        String ilkUrunIsmi = testotomasyonuPage.ilkUrunSayfasindakiIsimElementi
                .getText();

        WebElement element = driver.findElement(By.id("footer"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        ReusableMethods.bekle(5);

        testotomasyonuPage.addToCartButonu
                .click();
        ReusableMethods.bekle(3);
        JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0)");
        ReusableMethods.bekle(4);

        //5- your cart linkine tiklayin
        testotomasyonuPage.yourCartElementi
                .click();

        //6- kaydettiginiz urun ismi ile sepetteki urun isminin ayni oldugunu test edin
        String sepettekiUrunIsmi = testotomasyonuPage.sepettekiUrunIsimElementi.getText();

        Assert.assertEquals(sepettekiUrunIsmi,ilkUrunIsmi);

        //7- sayfayi kapatin
        Driver.quitDriver();


    }
}