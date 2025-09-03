package exercicio02Selenium.Test;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import exercicio02Selenium.Page.MiroLoginPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class MiroLoginTest extends BaseTeste{

    private static MiroLoginPO miroLoginPage;

    @BeforeClass
    public static void prepararTestes(){
        driver.get("https://miro.com/login/");
        miroLoginPage = new MiroLoginPO(driver);
    }

    @Test
    public void TC001_nãoDeixarLogarNoSistemaComEmailESenhaVazios(){
        miroLoginPage.Login("", "");
        String mensagemErroEmail = miroLoginPage.obterMensagemEmailErro();
        String mensagemErroSenha = miroLoginPage.obterMensagemSenhaErro();

        assertEquals(mensagemErroEmail, "O campo de e-mail está vazio. Digite seu e-mail.");
        assertEquals(mensagemErroSenha, "O campo da senha está vazio. Digite sua senha.");
        miroLoginPage.limparCampos();
    }

    @Test public void TC002_nãoDeixarLogarNoSistemaComEmailVazio(){
        miroLoginPage.Login("", "RoiRoi@5420");
        String mensagemErroEmail = miroLoginPage.obterMensagemEmailErro();

        assertEquals(mensagemErroEmail, "O campo de e-mail está vazio. Digite seu e-mail.");
    }

    @Test public void TC003_nãoDeixarLogarNoSistemaComSenhaVazia(){
        miroLoginPage.Login("vivianecorreasv@gmail.com", "");
        String mensagemErroSenha = miroLoginPage.obterMensagemSenhaErro();

        assertEquals(mensagemErroSenha, "O campo da senha está vazio. Digite sua senha.");
        miroLoginPage.limparCampos();
    }

    @Test public void TC004_nãoDeixarLogarNoSistemaComEmailESenhaErradas(){

    miroLoginPage.Login("vivianecorrea@gmail.com", "Lalala");
    WebDriverWait wait = new WebDriverWait(driver, 10);
    // Esperar pela presença do elemento da mensagem de erro de senha
    WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password-error")));
    // Validar o texto da mensagem de erro
    String mensagemErro = element.getText();
    
    assertEquals(mensagemErro, "Insira uma combinação de e-mail e senha válidos.");

    miroLoginPage.limparCampos();
}
    
    @Test
    public void TC005_nãoDeixarLogarNoSistemaComEmailErradoESenhaCerta(){
        miroLoginPage.Login("vivianecorrea@gmail.com", "RoiRoi@5420");
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password-error")));
        String mensagemErro = element.getText();

        assertEquals(mensagemErro, "Insira uma combinação de e-mail e senha válidos.");
    
        miroLoginPage.limparCampos();
    }

    @Test
    public void TC006_nãoDeixarLogarNoSistemaCOmEmailCertoESenhaErrada(){
        miroLoginPage.Login("vivianecorreasv@gmail.com", "lalala");
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password-error")));
        // Validar o texto da mensagem de erro
        String mensagemErro = element.getText();
    
        assertEquals(mensagemErro, "Insira uma combinação de e-mail e senha válidos.");
    
        miroLoginPage.limparCampos();
    }

    @Test
    public void TC007_logarNoSistemaQuandoEmailESenhaEstiveremCorretos(){
        miroLoginPage.Login("vivianecorreasv@gmail.com", "RoiRoi@5420");
        String urlEsperada = "https://miro.com/app/dashboard/";
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.urlToBe(urlEsperada));
        String urlAtual = miroLoginPage.obterURLAtual();
        assertEquals(urlEsperada, urlAtual);
    }
}
