package com.bdd.glue;

import com.bdd.step.CatalogStep;
import com.bdd.view.CatalogView;
import com.mobile.ManageScenario;
import com.mobile.MobileDriverManager;
import com.mobile.Util;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.es.*;
import net.thucydides.core.annotations.Steps;

import java.util.logging.Level;


public class CatalogGlue {

    @Steps
    private CatalogStep catalogStep;



    private Scenario scenario;

    @Before
    public void beforeScenario(Scenario scenario) {
        this.scenario = scenario;
        ManageScenario.setScenario(this.scenario);
        Util.logger(this.getClass()).log(Level.INFO, "=== INICIANDO ESCENARIO: " + scenario.getName() + " ===");
    }

    @After
    public void afterScenario() {
        Util.logger(this.getClass()).log(Level.INFO, "=== FINALIZANDO ESCENARIO ===");
        if(this.scenario.isFailed()) {
            Util.logger(this.getClass()).log(Level.SEVERE, "Escenario FALLÓ - tomando screenshot");
            Util.takeScreenShoot();
        }
        MobileDriverManager.quitDriver();
    }

    // ==================== BACKGROUND / ANTECEDENTES ====================

    /**
     * Paso: Dado que estoy en la aplicación de SauceLabs
     */
    @Dado("^que estoy en la aplicación de SauceLabs$")
    public void queEstoyEnLaAplicacionDeSauceLabs() {
        Util.logger(this.getClass()).log(Level.INFO, "PASO: Que estoy en la aplicación de SauceLabs");
        MobileDriverManager.setMobileDriver();
        Util.logger(this.getClass()).log(Level.INFO, "Aplicación SauceLabs iniciada correctamente");
        Util.takeScreenShoot();
    }

    /**
     * Paso: He iniciado sesión con credenciales válidas
     */
//    @Y("^he iniciado sesión con credenciales válidas$")
//    public void heIniciadorSesionConCredencialesValidas() {
//        Util.logger(this.getClass()).log(Level.INFO, "PASO: He iniciado sesión con credenciales válidas");
//        // Este paso se puede implementar con el flujo de login si es necesario
//        // Por ahora, asumimos que el usuario está logueado después de abrir la app
//        try {
//            Thread.sleep(2000); // Dar tiempo a que cargue
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//    }

    // ==================== PASOS DE ESCENARIO ====================

    /**
     * Paso: Y valido que carguen correctamente los productos en la galería
     */
    @Y("^valido que carguen correctamente los productos en la galería$")
    public void validoQueCarguentCorrectamenteLosProductos() {
        Util.logger(this.getClass()).log(Level.INFO, "PASO: Valido que carguen correctamente los productos en la galería");
        catalogStep.validarProductosCargados();
    }

    /**
     * Paso: Cuando agrego <UNIDADES> unidad(es) del producto "<PRODUCTO>" al carrito
     * Este paso maneja los placeholders del Scenario Outline
     */
    @Cuando("^agrego (\\d+) unidad\\(es\\) del producto \"([^\"]+)\" al carrito$")
    public void agregoUnidadesDelProductoAlCarrito(int unidades, String nombreProducto) {
        Util.logger(this.getClass()).log(Level.INFO, "PASO: Agrego " + unidades + " unidad(es) del producto \"" + nombreProducto + "\" al carrito");
        catalogStep.agregarProductoAlCarrito(nombreProducto, unidades);
    }

    /**
     * Paso: Entonces valido que el carrito de compra se actualice correctamente con <UNIDADES> unidad(es) de "<PRODUCTO>"
     */
    @Entonces("^valido que el carrito de compra se actualice correctamente con (\\d+) unidad\\(es\\) de \"([^\"]+)\"$")
    public void validoQueElCarritoDeCompraSeActualiceCorrectamente(int unidades, String nombreProducto) {
        Util.logger(this.getClass()).log(Level.INFO, "PASO: Valido que el carrito de compra se actualice correctamente con " + unidades + " unidad(es) de \"" + nombreProducto + "\"");
        catalogStep.validarCarritoActualizadoConCantidad(unidades, nombreProducto);
    }

    /**
     * Paso: Y el contador del carrito refleja el total de unidades agregadas
     */
    @Y("^el contador del carrito refleja (\\d+) unidad\\(es\\)$")
    public void elContadorDelCarritoRefleja(int unidades) {
        Util.logger(this.getClass()).log(Level.INFO, "PASO: El contador del carrito refleja el total de unidades agregadas");
        catalogStep.validarContadorCarrito(unidades);
    }
    @Y("^abro el carrito de compras para verificar los productos agregados$")
    public void abroElCarritoDeCompras() {
        new CatalogView().abrirCarrito();
    }
}
