package br.com.vivo.primeiraAutomacao;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;


public class CartTests {
    private WebDriver driver;
    @Before
    public void setUp(){
        //Gerencia o chormeDrive
        WebDriverManager.chromedriver().setup();

        // Inicia o driver
        driver = new ChromeDriver();

        // Maximiza a tela do chorme
        driver.manage().window().maximize();

        // Espera implicita que esperar 20 segundos, tempo para aguarda encontra o xpath
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @Test
    public void ct1testCreateCart (){
        //Gerencia o chormeDrive
        WebDriverManager.chromedriver().setup();

        // Inicia o driver
        WebDriver driver = new ChromeDriver();

        // Maximiza a tela do chorme
        driver.manage().window().maximize();

        // Espera implicita que esperar 20 segundos, tempo para aguarda encontra o xpath
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        // Navega em um site
        driver.get("https://store.vivo.com.br/");

        // Cliclar no botão de cookies
        driver.findElement(By.xpath("//button[@id=\'consent\']")).click();

        // Clica no menu celulares
        driver.findElement(By.xpath("//a[@title='Celulares']")).click();

        // Clicar sobre o primeiro card do celular
        driver.findElement(By.xpath("(//a[@class='product-card product-card--grid'])[1]")).click();

        // Pega o  preco do Celular

        String pegarPreco = driver.findElement(By.xpath("(//div[@aria-label=\"new item price\"]//p[contains(text(),'R$')])[1]")).getText();
        System.out.println("Mostrar Preço" + pegarPreco);

        // Colocar celular no carrinho

        driver.findElement(By.xpath("//span[normalize-space()='Colocar no carrinho']")).click();

        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement itemNoCarrinho = espera.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='item-description']")));

        assertTrue ("O produto deve estar visivel no carrinho", itemNoCarrinho.isDisplayed());

        String precoCarrinho = driver.findElement(By.id("total-value")).getText();
        System.out.println("Valor total do carrinho" + precoCarrinho);

        assertEquals("O valor total do carrinho deve ser igual o valor total do produto", pegarPreco,precoCarrinho);

        }

        @Test
        public void ct2cadastrarCliente(){
            driver.get("https://www.google.com/?hl=pt_BR&zx=1782446254714");
        }
        @After
        public void tearDown(){
        driver.quit();
        //Encerra o processo do chorme Driver


    }
}
