package Test;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.time.Duration;

public class miprimerasimulacion {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        ChromeOptions co = new ChromeOptions();
        co.addArguments("--remote-allow-origins=*");

        System.setProperty("webdriver.chrome.driver", "./src/test/resources/Driver/chromedriver.exe");
        driver = new ChromeDriver(co);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://automationexercise.com/");
    }
    
	@Test
	public void miPrimeraPrueba() {
		// Clic en Sign up /Login
		driver.findElement(By.xpath("//a[@href='/login']")).click();
		
		//Llenar el campo name
		driver.findElement(By.name("name")).sendKeys("UsuarioPrueba");
		
		//LLenar el campo email
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("Leo@sisenor.com");
		
		// hacer click en el botón signUp
		driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
		
		// Seleccionar título(Mr)
		driver.findElement(By.id("id_gender1")).click();
		
		//Lenar campo contraseña
		driver.findElement(By.id("password")).sendKeys("user1234");
		
		//Seleccionar día, mes y año
		driver.findElement(By.id("days")).sendKeys("10");
		driver.findElement(By.id("months")).sendKeys("May");
		driver.findElement(By.id("years")).sendKeys("1995");
		//Llenar datos personales
		driver.findElement(By.id("first_name")).sendKeys("Leo");
		driver.findElement(By.id("last_name")).sendKeys("Ramírez");
		driver.findElement(By.id("company")).sendKeys("EmpresaTest");
		driver.findElement(By.id("address1")).sendKeys("Calle Principal 123");
		driver.findElement(By.id("address2")).sendKeys("Apartamento1 4B");
		driver.findElement(By.id("country")).sendKeys("United States");
		driver.findElement(By.id("state")).sendKeys("California");
		driver.findElement(By.id("city")).sendKeys("Los Angeles");
		driver.findElement(By.id("zipcode")).sendKeys("90001");
		driver.findElement(By.id("mobile_number")).sendKeys("5551234567");

		//Crear cuenta
		driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();

		//Verificar mensaje de confirmación
		WebElement mensaje = driver.findElement(By.xpath("//b[contains(text(),'Account Created!')]"));
		if (mensaje.isDisplayed()) {
			System.out.println(" Prueba exitosa: Cuenta creada correctamente.");
		} else {
			System.out.println(" Error: No se mostró el mensaje de confirmación.");
		}
		//precionar continue
		driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();
		try {
		    driver.findElement(By.cssSelector(".modal-footer .btn")).click();
		} catch (Exception e) {}
	}

	
	@Test
	public void miSegundoTest() {
		//Acceder directamente al login
		driver.get("https://automationexercise.com/login");
		// Llenar el cuadro de texto email address 
	    driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("Leo@sisenor.com");

	    //Llenar el cuadro de texto Password
	    driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("user1234");

	    //Hacer clic en el botón Login
	    driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

	    //Validar que el usuario fue autenticado
	    // En la página principal aparece un texto: "Logged in as <username>"

	    try {
	        WebElement loggedIn = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));
	        if (loggedIn.isDisplayed()) {
	            System.out.println(" Inicio de sesión exitoso.");
	        }
	    } catch (Exception e) {
	        System.out.println(" Error: No se pudo iniciar sesión.");
	    }
	}
	
  
	@Test
	public void miTercerTest() {
        try {
            //  Ir a Login
            driver.get("https://automationexercise.com/login");

            // Hacer login
            WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
            email.sendKeys("Leo@sisenor.com");

            WebElement password = driver.findElement(By.name("password"));
            password.sendKeys("user1234");

            WebElement loginBtn = driver.findElement(By.xpath("//button[@data-qa='login-button']"));
            loginBtn.click();
            //Hacer clic en el botón Logout
            WebElement btnLogout = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/logout']"))
            );
            btnLogout.click();

            //Validar redirección a login
            // En la página de login siempre aparece este texto:
            //     "Login to your account"
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h2[text()='Login to your account']")));

            System.out.println("TC_003 completado correctamente: El usuario fue redirigido a la página de inicio de sesión.");

        } catch (Exception e) {
            System.out.println("Error al ejecutar TC_003. El botón de logout no apareció o no se redirigió correctamente.");
            e.printStackTrace();
        }
		
	}
	
	@Test
	public void miCuartoTest() {
	    // Página principal
	    driver.get("https://automationexercise.com/");

	    // Clic en Products
	    WebElement btnProducts = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/products']"))
	    );
	    btnProducts.click();

	    // Verificar lista de productos
	    wait.until(
	            ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='features_items']"))
	    );

	    // --- Cerrar modal si aparece (muy común en esta página) ---
	    try {
	        WebElement closeModal = driver.findElement(By.cssSelector(".modal-footer .btn"));
	        if (closeModal.isDisplayed()) {
	            closeModal.click();
	        }
	    } catch (Exception e) {
	        // Si no aparece, continuar sin error
	    }

	    // Localizar el primer "View Product"
	    WebElement viewPrimerProducto = wait.until(
	            ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@href='/product_details/1']"))
	    );

	    // --- Hacer clic con JavaScript (garantizado) ---
	    try {
	        viewPrimerProducto.click();
	    } catch (Exception e) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewPrimerProducto);
	    }

	    // Validar info del producto
	    try {
	        WebElement nombre = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='product-name']"))
	        );

	        System.out.println("Producto encontrado: " + nombre.getText());
	        System.out.println("TC_004 exitoso.");
	    } catch (Exception e) {
	        System.out.println("Error: no se pudo visualizar el producto.");
	    }
	}
	
    @Test
    public void miQuintoTest() {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://automationexercise.com/");
            driver.manage().window().maximize();

            WebElement btnProducts = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[@href='/products']")));
            btnProducts.click();

            // Campo de búsqueda
            WebElement txtSearch = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("search_product")));
            txtSearch.sendKeys("men Tshirt");

            // Botón Buscar
            WebElement btnBuscar = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("submit_search")));

            // --- CLIC GARANTIZADO ---
            try {
                btnBuscar.click();
            } catch (Exception e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnBuscar);
            }

            // Encontrar el botón View Product correcto
            WebElement btnViewProduct = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'View Product')]")));

            // --- Clic garantizado en View Product ---
            try {
                btnViewProduct.click();
            } catch (Exception e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnViewProduct);
            }

            // Validar que estamos en página de producto
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@class='product-information']")));

            System.out.println("miQuintoTest ejecutado con éxito.");

        } catch (Exception e) {
            System.out.println("Error en miQuintoTest: " + e.getMessage());
        }
    }
	
    @Test
    public void miSextoTest() {

        //  Acceder a la página principal
        driver.get("https://automationexercise.com/");

        //  Clic en PRODUCTS
        WebElement productsBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/products']"))
        );
        productsBtn.click();

        //  Buscar el producto "men Tshirt"
        WebElement campoBusqueda = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("search_product"))
        );
        campoBusqueda.sendKeys("men Tshirt");

        WebElement btnBuscar = driver.findElement(By.id("submit_search"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnBuscar);

        // Click en View Product
        WebElement btnView = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(@href,'product_details')]")
                )
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnView);

        // Llenar formulario de reseña

        // Campo nombre
        WebElement inputName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("name"))
        );
        inputName.sendKeys("Leo");

        // Validación con assertEquals
        String valName = inputName.getAttribute("value");
        assertEquals("Validación del nombre", "Leo", valName);

        // Campo email
        WebElement inputEmail = driver.findElement(By.id("email"));
        inputEmail.sendKeys("Leo@sisenor.com");

        // Validar email
        String valEmail = inputEmail.getAttribute("value");
        assertEquals("Validación del email", "Leo@sisenor.com", valEmail);

        // Campo reseña
        WebElement inputReview = driver.findElement(By.id("review"));
        String textoResena = "Me encantan las camisetas con rayas verdes";
        inputReview.sendKeys(textoResena);

        // Validar reseña
        String valReview = inputReview.getAttribute("value");
        assertEquals("Validación de la reseña", textoResena, valReview);

        // Enviar reseña
        WebElement btnSubmit = driver.findElement(By.id("button-review"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnSubmit);

        // Validar mensaje de éxito
        WebElement mensajeExito = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(text(),'Thank you for your review')]")
                )
        );
        assertTrue("La reseña fue enviada correctamente", mensajeExito.isDisplayed());

        System.out.println("TC_006 exitoso: Mensaje recibido -> " + mensajeExito.getText());
    }	
}
