import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Home {
    private WebDriver driver;

    // Campo pesquisa
    private By campoPesquisa = By.cssSelector("#blog > div.page-wrap > div.site-header.container-fluid.woo-heading > div > div > div.header-search-widget > div.head-form.hidden-xs > div > form > input.header-search-input");

    // Botão pesquisa
    private By botaoPesquisa = By.cssSelector("#blog > div.page-wrap > div.site-header.container-fluid.woo-heading > div > div > div.header-search-widget > div.head-form.hidden-xs > div > form > button");


    // inserir nome de produto que quero quero pesquisar
    public void insereNomeProdutoCampoPesquisa (String nomeDoProdutoParaBuscar){
        driver.findElement(campoPesquisa).sendKeys(nomeDoProdutoParaBuscar);
    }

    // Clicar no botao pesquisa para realizar a açao
    public void clicaBotaoPesquisa () {
        driver.findElement(botaoPesquisa).click();
    }

    // CONSTRUTOR
    public Home (WebDriver driver) {
        this.driver = driver;
        }

}
