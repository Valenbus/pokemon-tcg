package ar.edu.utn.frc.tup.piii.configs;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Value("${app.websocket.allowed-origins}")
    private String[] allowedOrigins;

    /**
     * CORS para los endpoints REST.
     *
     * <p>Se construye el {@link CorsConfiguration} con {@code new CorsConfiguration()}
     * (sin {@code applyPermitDefaultValues()}) a propósito: ese helper —que aplica
     * {@code WebMvcConfigurer#addCorsMappings} vía {@code registry.addMapping(...)}—
     * siembra {@code allowedOrigins = ["*"]}. Como {@code setAllowedOriginPatterns}
     * no limpia ese campo, al combinarlo con {@code allowCredentials(true)} Spring
     * lanza un 400 en {@code checkOrigin} ("allowedOrigins cannot contain the special
     * value \"*\"") antes de mirar los patterns. Construyéndolo a mano dejamos
     * {@code allowedOrigins} en null y Spring resuelve directo contra los patterns.
     */
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(Arrays.asList(allowedOrigins));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setExposedHeaders(List.of("Set-Cookie"));
        config.setAllowCredentials(true);
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
