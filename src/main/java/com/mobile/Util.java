package com.mobile;

import io.appium.java_client.functions.ExpectedCondition;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.logging.Logger;


public class Util {

    public static void takeScreenShoot() {

        try {

            // Valida que el driver exista y la sesión siga activa
            if (MobileDriverManager.getDriver() != null) {

                // Captura la pantalla en formato byte[]
                byte[] screenshot = MobileDriverManager
                        .getDriver()
                        .getScreenshotAs(OutputType.BYTES);

                // Valida que exista un escenario activo de Cucumber
                if (ManageScenario.getScenario() != null) {

                    // Adjunta la captura al reporte de Cucumber/Serenity
                    ManageScenario.getScenario()
                            .attach(
                                    screenshot,
                                    "image/jpeg",
                                    "evidencia"
                            );
                }
            }

        } catch (Exception exception) {

            // Evita que falle el escenario si no se puede tomar la captura
            System.out.println(
                    "No se pudo capturar screenshot: "
                            + exception.getMessage()
            );
        }
    }


    public static Logger logger(Class aClass) {
        return Logger.getLogger(aClass.getName());
    }
    public static void explicitWait(int timeOnSeconds) {
        try {
            Thread.sleep((long) (timeOnSeconds * 1000));
        } catch (Exception exec) {
        }
    }
}
