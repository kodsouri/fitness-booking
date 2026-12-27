package tn.fitness.fitnessbooking.security;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

@WebListener
public class CookieSecurityListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        Properties properties = new Properties();
        try (InputStream in = getClass().getResourceAsStream("/app.properties")) {
            if (in != null) {
                properties.load(in);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        if ("prod".equals(properties.getProperty("app.profile"))) {
            event.getServletContext().getSessionCookieConfig().setSecure(true);
        }
    }
}