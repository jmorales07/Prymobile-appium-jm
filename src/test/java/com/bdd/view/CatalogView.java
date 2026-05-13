package com.bdd.view;

import com.mobile.MobileBase;
import com.mobile.MobileDriverManager;
import com.mobile.Util;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.logging.Level;


public class CatalogView extends MobileBase {

    // Locators para Android específicos de SauceLabs Mobile App
    @AndroidFindBy(xpath= "//android.widget.ImageView[@content-desc='Displays number of items in your cart']")
    //@iOSXCUITFindBy(accessibility = "tab bar option cart")
    private MobileElement btnCarrito;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noTV")
    @iOSXCUITFindBy(accessibility = "cart badge")
    private MobileElement txtCantidadCarrito;

    @AndroidFindBy(accessibility = "Tap to add product to cart")
    @iOSXCUITFindBy(accessibility = "Tap to add product to cart")
    private MobileElement btnAgregarCarrito;

    @AndroidFindBy(accessibility = "Increase item quantity")
    @iOSXCUITFindBy(accessibility = "Increase item quantity")
    private MobileElement btnIncrementarCantidad;

    /**
     * Valida que los productos estén cargados correctamente en la galería
     * @return true si al menos un producto está visible
     */
    public boolean validarProductosCargados() {
        Util.logger(this.getClass())
                .log(Level.INFO,
                        "Validando productos en la galería");

        try {

            MobileElement producto =
                    waitUntilVisibilityElement(
                            20,
                            getMobileElementByAccessibility(
                                    "Sauce Labs Backpack"
                            )
                    );

            boolean visible = producto.isDisplayed();

            Util.logger(this.getClass())
                    .log(Level.INFO,
                            "Producto visible: " + visible);

            return visible;

        } catch (Exception exception) {

            Util.logger(this.getClass())
                    .log(Level.SEVERE,
                            "Error validando galería: "
                                    + exception.getMessage());

            return false;
        }
    }

    /**
     * Selecciona un producto por su nombre/accessibility
     * @param nombreProducto nombre del producto a seleccionar
     */
    public void seleccionarProducto(String nombreProducto) {
        Util.logger(this.getClass()).log(Level.INFO, "Seleccionando producto: " + nombreProducto);
        try {
            // Estrategia 1: Buscar por accessibility exacto
            try {
                MobileElement elemento = getMobileElementByAccessibility(nombreProducto);
                scrollToElement(elemento);
                explicitWaiting(5000, driver -> ExpectedConditions.elementToBeClickable(elemento));
                clickElement(elemento);
                Util.logger(this.getClass()).log(Level.INFO, "Producto seleccionado por accessibility: " + nombreProducto);
                Thread.sleep(500);
                return;
            } catch (Exception e) {
                Util.logger(this.getClass()).log(Level.INFO, "No se encontró por accessibility, intentando por texto exacto");
            }

            // Estrategia 2: Buscar por texto exacto en TextView (CORRECTAMENTE FORMADO)
            String xpathExacto = String.format("//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/titleTV' and @text='%s']", nombreProducto);
            try {
                MobileElement elemento = getMobileElementByXPath(xpathExacto);
                scrollToElement(elemento);
                explicitWaiting(5000, driver -> ExpectedConditions.elementToBeClickable(elemento));
                clickElement(elemento);
                Util.logger(this.getClass()).log(Level.INFO, "Producto seleccionado por texto exacto: " + nombreProducto);
                Thread.sleep(500);
                return;
            } catch (Exception e) {
                Util.logger(this.getClass()).log(Level.INFO, "XPath exacto no funcionó, intentando contains");
            }

            // Estrategia 3: Buscar usando contains en TextView
            String xpathContains = String.format("//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/titleTV'][contains(@text, '%s')]", nombreProducto);
            try {
                MobileElement elemento = getMobileElementByXPath(xpathContains);
                scrollToElement(elemento);
                explicitWaiting(5000, driver -> ExpectedConditions.elementToBeClickable(elemento));
                clickElement(elemento);
                Util.logger(this.getClass()).log(Level.INFO, "Producto seleccionado por contains: " + nombreProducto);
                Thread.sleep(500);
                return;
            } catch (Exception e) {
                Util.logger(this.getClass()).log(Level.INFO, "Contains XPath no funcionó, intentando con texto general");
            }

            // Estrategia 4: Buscar cualquier TextView que contenga el texto
            String xpathTextView = String.format("//android.widget.TextView[contains(@text, '%s')]", nombreProducto);
            try {
                MobileElement elemento = getMobileElementByXPath(xpathTextView);
                scrollToElement(elemento);
                explicitWaiting(5000, driver -> ExpectedConditions.elementToBeClickable(elemento));
                clickElement(elemento);
                Util.logger(this.getClass()).log(Level.INFO, "Producto seleccionado por búsqueda de texto general: " + nombreProducto);
                Thread.sleep(500);
                return;
            } catch (Exception e) {
                Util.logger(this.getClass()).log(Level.WARNING, "Búsqueda de texto general también falló");
            }

            throw new RuntimeException("No se pudo seleccionar el producto: " + nombreProducto);

        } catch (Exception e) {
            Util.logger(this.getClass()).log(Level.SEVERE, "Error al seleccionar producto: " + e.getMessage());
            throw new RuntimeException("No se pudo seleccionar el producto: " + nombreProducto);
        }
    }

    /**
     * Aumenta la cantidad de unidades del producto actual
     * @param unidades número de unidades a agregar
     */
    public void aumentarCantidad(int unidades) {
        Util.logger(this.getClass()).log(Level.INFO, "Aumentando cantidad a: " + unidades + " unidad(es)");

        if (unidades < 1) {
            Util.logger(this.getClass()).log(Level.WARNING, "Las unidades deben ser mayor a 0");
            return;
        }

        try {
            // Si la cantidad es 1, la cantidad por defecto ya es 1
            if (unidades > 1) {
                for (int i = 1; i < unidades; i++) {
                    this.incrementarCantidad();
                    Util.logger(this.getClass()).log(Level.INFO, "Cantidad incrementada a: " + (i + 1));
                }
            } else {
                Util.logger(this.getClass()).log(Level.INFO, "Cantidad por defecto: 1 unidad");
            }
        } catch (Exception e) {
            Util.logger(this.getClass()).log(Level.SEVERE, "Error al aumentar cantidad: " + e.getMessage());
            throw new RuntimeException("No se pudo aumentar la cantidad de unidades");
        }
    }

    /**
     * Incrementa la cantidad en 1 unidad
     */
    private void incrementarCantidad() {
        try {
            // Intenta usar el botón anotado
            explicitWaiting(3000, driver -> ExpectedConditions.elementToBeClickable(btnIncrementarCantidad));
            clickElement(btnIncrementarCantidad);
            Util.logger(this.getClass()).log(Level.INFO, "Cantidad incrementada usando botón anotado");
        } catch (Exception e) {
            // Fallback: Buscar por XPath
            String accessibilityid = "Increase item quantity";
            try {
                MobileElement btnAlternativo = getMobileElementByXPath(accessibilityid);
                explicitWaiting(3000, driver -> ExpectedConditions.elementToBeClickable(btnAlternativo));
                clickElement(btnAlternativo);
                Util.logger(this.getClass()).log(Level.INFO, "Cantidad incrementada usando XPath fallback");
            } catch (Exception ex) {
                Util.logger(this.getClass()).log(Level.SEVERE, "Error incrementando cantidad: " + ex.getMessage());
                throw new RuntimeException("No se pudo incrementar la cantidad");
            }
        }
    }

    /**
     * Agrega el producto actual al carrito
     */
    public void agregarAlCarrito() {
        Util.logger(this.getClass()).log(Level.INFO, "Agregando producto al carrito");

        // Estrategia 1: Buscar por accessibility dinámicamente
        String[] accessibilityOptions = {
            "Tap to add product to cart",
            "Add To Cart",
            "Add to cart"
        };

        boolean agregado = false;

        // Primero intentar con las opciones de accessibility (más robustas)
        for (String accessibility : accessibilityOptions) {
            try {
                MobileElement btn = getMobileElementByAccessibility(accessibility);

                // Validar que el elemento existe y es clickable
                if (isObjectVisibleBySeconds(btn, 2)) {
                    WebDriverWait wait = new WebDriverWait(
                        MobileDriverManager.getDriver(),
                        3  // segundos
                    );
                    wait.until(ExpectedConditions.elementToBeClickable(btn));
                    clickElement(btn);

                    Util.logger(this.getClass()).log(Level.INFO,
                        "Producto agregado correctamente usando accessibility: " + accessibility);
                    Thread.sleep(1500); // Esperar a que se actualice
                    agregado = true;
                    break;
                }
            } catch (StaleElementReferenceException e) {
                Util.logger(this.getClass()).log(Level.WARNING,
                    "Elemento stale para accessibility " + accessibility + ", reintentando");
            } catch (Exception e) {
                Util.logger(this.getClass()).log(Level.WARNING,
                    "Accessibility no encontrada o no clickable: " + accessibility);
            }
        }

        // Estrategia 2: Si las opciones de accessibility fallan, intentar con XPath
        if (!agregado) {
            try {
                String[] xpathOptions = {
                    "//android.widget.Button[@content-desc='Tap to add product to cart']",
                    "//*[@text='Add To Cart' or @text='Add to cart']",
                    "//android.widget.Button[contains(@content-desc, 'add product')]",
                    "//*[@resource-id='com.saucelabs.mydemoapp.android:id/addBtn']"
                };

                for (String xpath : xpathOptions) {
                    try {
                        MobileElement btn = getMobileElementByXPath(xpath);

                        if (isObjectVisibleBySeconds(btn, 2)) {
                            WebDriverWait wait = new WebDriverWait(
                                MobileDriverManager.getDriver(),
                                3  // segundos
                            );
                            wait.until(ExpectedConditions.elementToBeClickable(btn));
                            clickElement(btn);

                            Util.logger(this.getClass()).log(Level.INFO,
                                "Producto agregado correctamente usando XPath: " + xpath);
                            Thread.sleep(1500);
                            agregado = true;
                            break;
                        }
                    } catch (StaleElementReferenceException e) {
                        Util.logger(this.getClass()).log(Level.WARNING,
                            "Elemento stale para XPath, reintentando");
                    } catch (Exception e) {
                        Util.logger(this.getClass()).log(Level.WARNING,
                            "XPath no funcionó: " + xpath);
                    }
                }
            } catch (Exception e) {
                Util.logger(this.getClass()).log(Level.SEVERE,
                    "Error en búsqueda XPath: " + e.getMessage());
            }
        }

        // Si todas las estrategias fallan
        if (!agregado) {
            Util.logger(this.getClass()).log(Level.SEVERE,
                "No se pudo encontrar el botón 'Agregar al carrito' con ninguna estrategia");
            Util.takeScreenShoot();
            throw new RuntimeException("No se pudo agregar el producto al carrito - Elemento no encontrado");
        }
    }

    /**
     * Abre el carrito de compras
     */
    public void abrirCarrito() {
        Util.logger(this.getClass()).log(Level.INFO, "Abriendo carrito de compras");
        try {
            explicitWaiting(3000, driver -> ExpectedConditions.elementToBeClickable(btnCarrito));
            clickElement(btnCarrito);
            Util.logger(this.getClass()).log(Level.INFO, "Carrito abierto exitosamente");
            Thread.sleep(1500); // Esperar a que se abra la pantalla del carrito
        } catch (Exception e) {
            Util.logger(this.getClass()).log(Level.SEVERE, "Error al abrir carrito: " + e.getMessage());
            throw new RuntimeException("No se pudo abrir el carrito");
        }
    }

    /**
     * Valida que el carrito se actualizo correctamente con la cantidad esperada
     * @param unidadesEsperadas número de unidades esperadas
     * @return true si la cantidad en el carrito coincide con la esperada
     */
    public boolean validarCarritoActualizadoConCantidad(int unidadesEsperadas) {
        Util.logger(this.getClass()).log(Level.INFO, "Validando que el carrito tenga " + unidadesEsperadas + " unidad(es)");
        try {
            // Obtener el texto de cantidad del carrito
            String cantidadActual = obtenerCantidadCarrito();

            if (cantidadActual != null && !cantidadActual.isEmpty()) {
                try {
                    int cantidad = Integer.parseInt(cantidadActual.trim());
                    if (cantidad == unidadesEsperadas) {
                        Util.logger(this.getClass()).log(Level.INFO, "Carrito validado correctamente con " + cantidad + " unidad(es)");
                        return true;
                    } else {
                        Util.logger(this.getClass()).log(Level.WARNING,
                            "Cantidad en carrito no coincide. Esperado: " + unidadesEsperadas + ", Actual: " + cantidad);
                        return false;
                    }
                } catch (NumberFormatException e) {
                    Util.logger(this.getClass()).log(Level.WARNING, "No se pudo parsear la cantidad: " + cantidadActual);
                    return false;
                }
            } else {
                Util.logger(this.getClass()).log(Level.WARNING, "No se obtuvo cantidad del carrito");
                return false;
            }

        } catch (Exception e) {
            Util.logger(this.getClass()).log(Level.SEVERE, "Error al validar carrito: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene la cantidad actual del carrito
     * @return cantidad como String
     */
    private String obtenerCantidadCarrito() {
        Util.logger(this.getClass()).log(Level.INFO, "Obteniendo cantidad del carrito");
        try {
            // Intenta usar el elemento anotado
            try {
                String cantidad = getText(txtCantidadCarrito);
                Util.logger(this.getClass()).log(Level.INFO, "Cantidad obtenida del elemento anotado: " + cantidad);
                return cantidad;
            } catch (Exception e) {
                Util.logger(this.getClass()).log(Level.INFO, "Elemento anotado no disponible, intentando por ID");
            }

            // Fallback: Buscar por ID específico
            String accesibilityid= "//android.widget.RelativeLayout[@content-desc=\"Displays number of items in your cart\"]/android.widget.ImageView";
            try {
                MobileElement elemento = getMobileElementByXPath(accesibilityid);
                String cantidad = getText(elemento);
                Util.logger(this.getClass()).log(Level.INFO, "Cantidad obtenida por ID: " + cantidad);
                return cantidad;
            } catch (Exception e) {
                Util.logger(this.getClass()).log(Level.WARNING, "ID directo no funcionó");
            }

            // Fallback: Buscar por content-desc
            String[] xpathStrategies = {
                "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/cartTV\"]",
                "//android.widget.TextView[contains(@resource-id, 'noTV')]",
                "//android.widget.FrameLayout//android.widget.TextView[@index='0']"

            };

            for (String xpath : xpathStrategies) {
                try {
                    MobileElement elemento = getMobileElementByXPath(xpath);
                    if (isObjectVisibleBySeconds(elemento, 2)) {
                        String cantidad = getText(elemento);
                        Util.logger(this.getClass()).log(Level.INFO, "Cantidad obtenida por XPath: " + cantidad);
                        return cantidad;
                    }
                } catch (Exception e) {
                    Util.logger(this.getClass()).log(Level.WARNING, "XPath strategy failed: " + xpath);
                }
            }

            Util.logger(this.getClass()).log(Level.WARNING, "No se pudo obtener la cantidad del carrito");
            return null;

        } catch (Exception e) {
            Util.logger(this.getClass()).log(Level.SEVERE, "Error obteniendo cantidad: " + e.getMessage());
            return null;
        }
    }

    /**
     * Valida que el carrito tenga items (genérico)
     * @return true si el carrito contiene items
     */
    public boolean validarCarritoActualizado(int cantidadEsperada) {

        Util.logger(this.getClass())
                .log(Level.INFO,
                        "Validando cantidad exacta carrito");

        try {

            String cantidadTexto =
                    obtenerCantidadCarrito();

            int cantidadActual =
                    Integer.parseInt(
                            cantidadTexto.trim()
                    );

            boolean resultado =
                    cantidadActual == cantidadEsperada;

            Util.logger(this.getClass())
                    .log(Level.INFO,
                            "Esperado: "
                                    + cantidadEsperada
                                    + " | Actual: "
                                    + cantidadActual);

            return resultado;

        } catch (Exception exception) {

            Util.logger(this.getClass())
                    .log(Level.SEVERE,
                            "Error validando carrito: "
                                    + exception.getMessage());

            return false;
        }
    }

    /**
     * Valida que una pantalla específica esté visible
     * @param sTitulo título de la pantalla a validar
     * @return true si el título está visible
     */
    public boolean validarPantalla(String sTitulo) {
        String sXPath = "//android.widget.TextView[@text='%s']";
        return isObjectVisibleBySeconds(getMobileElementByXPath(String.format(sXPath, sTitulo)), 2);
    }

     /**
      * Obtiene un MobileElement por su accessibility id
      * @param accessibility accessibility id del elemento
      * @return MobileElement encontrado
      */
     private MobileElement getMobileElementByAccessibility(String accessibility) {
         return getMobileElementByXPath("//*[@content-desc='" + accessibility + "']");
     }

    /**
     * Realiza scroll hasta que el elemento sea visible
     * @param elemento elemento a hacer scroll
     */
    private void scrollToElement(MobileElement elemento) {
        try {
            // Usar JavaScript executor o scroll para hacer visible el elemento
            for (int i = 0; i < 3; i++) {
                try {
                    if (elemento.isDisplayed()) {
                        break;
                    }
                } catch (Exception e) {
                    // Realizar scroll hacia abajo
                    try {
                        getMobileElementByXPath("//android.widget.FrameLayout").sendKeys("keycode_page_down");
                        Thread.sleep(300);
                    } catch (Exception ex) {
                        // Ignorar
                    }
                }
            }
        } catch (Exception e) {
            Util.logger(this.getClass()).log(Level.WARNING, "Error al scrollear: " + e.getMessage());
        }
    }

    /**
     * Cierra el carrito y regresa a la galería
     */
    public void cerrarCarrito() {
        Util.logger(this.getClass()).log(Level.INFO, "Cerrando carrito y volviendo a galería");
        try {
            volverALaGaleria();
            Util.logger(this.getClass()).log(Level.INFO, "Vuelto a la galería correctamente");
        } catch (Exception e) {
            Util.logger(this.getClass()).log(Level.WARNING, "Error al cerrar carrito: " + e.getMessage());
        }
    }

    /**
     * Retorna a la galería de productos desde la pantalla de detalle del producto
     */
    public void volverALaGaleria() {
        Util.logger(this.getClass()).log(Level.INFO, "Volviendo a la galería de productos");

        boolean vueltoAGaleria = false;

        // Estrategia 1: Buscar botón Back por content-desc
        try {
            String[] backButtonXpaths = {
                "//android.widget.ImageButton[@content-desc='Back']",
                "//android.widget.ImageButton[@content-desc='back']",
                "//*[@content-desc='Back Navigation']"
            };

            for (String xpath : backButtonXpaths) {
                try {
                    MobileElement backBtn = getMobileElementByXPath(xpath);
                    if (isObjectVisibleBySeconds(backBtn, 2)) {
                        clickElement(backBtn);
                        Thread.sleep(1000);
                        Util.logger(this.getClass()).log(Level.INFO,
                            "Vuelto a la galería usando botón Back: " + xpath);
                        vueltoAGaleria = true;
                        break;
                    }
                } catch (Exception e) {
                    Util.logger(this.getClass()).log(Level.WARNING,
                        "Back button no encontrado con XPath: " + xpath);
                }
            }
        } catch (Exception e) {
            Util.logger(this.getClass()).log(Level.WARNING,
                "Error buscando botón Back: " + e.getMessage());
        }

        // Estrategia 2: Si el botón Back no funciona, usar keycode_back del dispositivo
        if (!vueltoAGaleria) {
            try {
                Util.logger(this.getClass()).log(Level.INFO,
                    "Botón Back no disponible, intentando keycode_back");

                // Usar driver para presionar tecla atrás
                try {
                    ((AndroidDriver<?>) MobileDriverManager.getDriver()).pressKey(
                        new KeyEvent(AndroidKey.BACK)
                    );
                } catch (Exception e1) {
                    // Fallback: intentar con sendKeys
                    getMobileElementByXPath("//android.widget.FrameLayout")
                        .sendKeys("keycode_back");
                }

                Thread.sleep(1000);
                Util.logger(this.getClass()).log(Level.INFO,
                    "Vuelto usando keycode_back");
                vueltoAGaleria = true;
            } catch (Exception e) {
                Util.logger(this.getClass()).log(Level.SEVERE,
                    "Error con keycode_back: " + e.getMessage());
            }
        }

        // Estrategia 3: Si nada funciona, tomar screenshot para debugging
        if (!vueltoAGaleria) {
            Util.logger(this.getClass()).log(Level.SEVERE,
                "No se pudo volver a la galería");
            Util.takeScreenShoot();
            throw new RuntimeException("No se pudo volver a la galería de productos");
        }
    }

 }
