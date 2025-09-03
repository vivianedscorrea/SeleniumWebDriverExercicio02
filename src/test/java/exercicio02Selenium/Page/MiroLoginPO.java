package exercicio02Selenium.Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class MiroLoginPO extends BasePO {

    public MiroLoginPO(WebDriver driver) {
        super(driver);
        //TODO Auto-generated constructor stub
    }
    
    @FindBy(id = "email")
    public WebElement inputEmail;

    @FindBy(id = "password")
    public WebElement inputSenha;

    @FindBy(how = How.CSS, using = "button[data-testid='mr-form-login-btn-signin-1']")
    private WebElement continueWithEmailButton;

    @FindBy(id = "email-error")
    public WebElement mensagemEmailErro;

    @FindBy(id = "password-error")
    public WebElement mensagemSenhaErro;

    @FindBy(id = "onetrust-reject-btn-handler")
    public WebElement cookiesReject;

    public void Login(String email, String senha){
        escrever(inputEmail, email);
        escrever(inputSenha, senha);

        continueWithEmailButton.click();
    }

    public String obterMensagemEmailErro() {
        return mensagemEmailErro.getText();
    }

    public String obterMensagemSenhaErro() {
        return mensagemSenhaErro.getText();
    }

    public String obterURLAtual(){
        return driver.getCurrentUrl();
    }

    public void limparCampos(){
        inputEmail.clear();
        inputSenha.clear();
    }

    public void cookies(){
        cookiesReject.click();
    }
}
