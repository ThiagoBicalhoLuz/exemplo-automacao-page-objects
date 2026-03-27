import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TestaPaginas {

        private WebDriver driver ;
        private static final String baseUrl = "https://automacao.testerglobal.com/";

        Home homePage;
    @Test
    @DisplayName("Quando pesquisar produto por nome, deve exibir pagina do produto.")
    public void pesquisaProdutoPorNome () {

        // (Preparação / Arrange) Entrar no site do teste
        driver.get(baseUrl);

        //(Instanciar o Objeto) Insanciar o page objects
        homePage = new Home(driver);

        // (Ação / Act) Realizar a busca por um produto. Exemplo: Camera
        String nomeProduto = "Camera";
        homePage.insereNomeProdutoCampoPesquisa(nomeProduto);

        // (Ação / Act) Clicar no botão de busca
        homePage.clicaBotaoPesquisa();

        // (Asserção Verificação / Assert) Verificação se o titulo esperado é igual ao encontrado.
        String tituloPaginaEsperada = "Camera – Praticar Automação CTG – ESTUDOS";
        String tituloPaginaEncontrada = driver.getTitle();
        assertEquals (tituloPaginaEsperada, tituloPaginaEncontrada);

    }

    @Test
    @DisplayName("Quando clicar no botão pesquisar sem inserir nada, deve mostrar todos os produtos.")
    public void pesquisarCampoVazio () {

        // (Preparação / Arrange)
        driver.get(baseUrl);

        //(Instanciar o Objeto)
        homePage = new Home(driver);

        // (Ação / Act)
        homePage.clicaBotaoPesquisa();

        // (Asserção Verificação / Assert)
        String tituloPaginaEsperada = "Resultados da pesquisa por “” – Praticar Automação CTG – ESTUDOS";
        String tituloPaginaEncontrada = driver.getTitle();
        assertEquals(tituloPaginaEsperada,tituloPaginaEncontrada);
    }

    @BeforeAll
    public void setup () {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10));
        }



    @AfterAll
    public void tearDown () {
        driver.quit();
    }



}
