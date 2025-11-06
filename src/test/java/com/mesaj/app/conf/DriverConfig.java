package com.mesaj.app.conf;

import com.mesaj.app.enums.Browser;
import com.mesaj.app.util.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.net.MalformedURLException;
import java.time.Duration;

@Configuration
@ComponentScan(basePackages = "com.mesaj.app")//Scane todos as clases mas arriba
@PropertySource("classpath:/application-${environment:dev}.properties")//si no se envia el valor tomar el valor DEV
public class DriverConfig {
    @Value("${driver.type}") //Este va a ser inyectado por un @properties
    private Browser driverType;
    @Value("${element.wait.timeout.seconds}")
    private  int webDriverTimeOut;
    @Autowired
    private DriverFactory driverFactory;
    @Bean //Es una objecto POJO que sera utilizado en varias clases
    //Si no le indico un valor(por defcto e ssingleton) al Bean creara una unica instancia por contexto
    public WebDriver webDriver() throws MalformedURLException {
        return driverFactory.get(driverType);
    }
    @Bean
    public WebDriverWait waitFor() throws MalformedURLException {
        return new WebDriverWait(webDriver(), Duration.ofSeconds(webDriverTimeOut));
    }
}
