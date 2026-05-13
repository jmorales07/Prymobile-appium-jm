package com.bdd.step;

import com.bdd.view.CatalogView;
import com.mobile.Util;
import io.cucumber.java.es.Y;
import net.thucydides.core.annotations.Step;
import org.junit.Assert;

import java.util.logging.Level;


public class CatalogStep {

    private CatalogView catalogSauceView() {
        return new CatalogView();
    }

    /**
     * Valida que los productos carguen correctamente en la galería
     */
    @Step("Validar que los productos carguen correctamente en la galería")
    public void validarProductosCargados() {
        Util.logger(this.getClass()).log(Level.INFO, "Ejecutando: Validar que los productos carguen correctamente en la galería");
        boolean productosValidos = catalogSauceView().validarProductosCargados();
        Assert.assertTrue("Los productos no cargaron correctamente en la galería", productosValidos);
        Util.takeScreenShoot();
    }

    /**
     * Selecciona un producto y lo agrega al carrito con una cantidad específica
     * @param nombreProducto nombre del producto a agregar
     * @param unidades cantidad de unidades a agregar
     */
    @Step("Agregar {1} unidad(es) del producto \"{0}\" al carrito")
    public void agregarProductoAlCarrito(String nombreProducto, int unidades) {
        Util.logger(this.getClass()).log(Level.INFO, "Ejecutando: Agregar " + unidades + " unidad(es) del producto \"" + nombreProducto + "\" al carrito");

        CatalogView view = catalogSauceView();

        // Seleccionar el producto
        Util.logger(this.getClass()).log(Level.INFO, "Paso 1/3: Seleccionando producto");
        view.seleccionarProducto(nombreProducto);
        Util.takeScreenShoot();

        // Aumentar cantidad si es necesario
        Util.logger(this.getClass()).log(Level.INFO, "Paso 2/3: Aumentando cantidad a " + unidades);
        view.aumentarCantidad(unidades);
        Util.takeScreenShoot();

        // Agregar al carrito
        Util.logger(this.getClass()).log(Level.INFO, "Paso 3/3: Agregando al carrito");
        view.agregarAlCarrito();
        Util.takeScreenShoot();

//        Util.logger(this.getClass()).log(Level.INFO, "Paso 4/4: Abriendo carrito");
//        view.abrirCarrito();   // <-- agregar
//        Util.takeScreenShoot();
    }

    /**
     * Valida que el carrito se actualice correctamente con la cantidad esperada
     * @param unidades número de unidades esperadas
     * @param nombreProducto nombre del producto agregado
     */
    @Step("Validar que el carrito de compra se actualice correctamente con {0} unidad(es) de \"{1}\"")
    public void validarCarritoActualizadoConCantidad(int unidades, String nombreProducto) {
        Util.logger(this.getClass()).log(Level.INFO, "Ejecutando: Validar que el carrito de compra se actualice correctamente con " + unidades + " unidad(es) de \"" + nombreProducto + "\"");

        CatalogView view = catalogSauceView();
        boolean carritoCorrecto = view.validarCarritoActualizadoConCantidad(unidades);
        Util.logger(this.getClass()).log(Level.INFO, "Paso 4/4: Abriendo carrito");
        //view.abrirCarrito();   // <-- agregar
//        Util.takeScreenShoot();
        Assert.assertTrue("El carrito no se actualizó correctamente con " + unidades + " unidad(es)", carritoCorrecto);
        Util.takeScreenShoot();
    }

    /**
     * Valida que el contador del carrito refleja el total de unidades agregadas
     */
    @Step("Validar que el contador del carrito refleja el total de unidades agregadas")
    public void validarContadorCarrito(int cantidadEsperada) {
        Util.logger(this.getClass()).log(Level.INFO, "Ejecutando: Validar que el contador del carrito refleja el total de unidades agregadas");

        CatalogView view = catalogSauceView();
        boolean carritoValido = view.validarCarritoActualizado(cantidadEsperada);

        Assert.assertTrue("El contador del carrito no refleja las unidades agregadas", carritoValido);
        Util.takeScreenShoot();
    }
    @Y("^abro el carrito de compras para verificar los productos agregados$")
    public void abroElCarrito() {
        Util.logger(this.getClass()).log(Level.INFO, "Ejecutando: Abrir el carrito de compras");
        CatalogView view = catalogSauceView();
        view.abrirCarrito();
        Util.takeScreenShoot();

        // Automáticamente volver a la galería después de verificar el carrito
        // para que el siguiente escenario pueda continuar
        Util.logger(this.getClass()).log(Level.INFO, "Volviendo a la galería para preparar siguiente escenario");
        try {
            Thread.sleep(1000); // Dar tiempo para ver el carrito en screenshot
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        view.volverALaGaleria();
        Util.logger(this.getClass()).log(Level.INFO, "Vuelto a la galería correctamente");
    }

    /**
     * Valida que una pantalla específica está visible
     * @param sTitulo título de la pantalla
     * @return true si la pantalla es visible
     */
    @Step
    public boolean validarPantalla(String sTitulo) {
        Util.logger(this.getClass()).log(Level.INFO, "Validando pantalla: " + sTitulo);
        return catalogSauceView().validarPantalla(sTitulo);
    }

}
