package note.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Contains the starting method for the server application. Configures Springs ObjectMapper for JSON
 * to parse classes from the core-module.
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class RestServerApplication {
  public static void main(String[] args) {
    SpringApplication.run(RestServerApplication.class, args);
  }

  
}