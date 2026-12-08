package ar.edu.utn.frc.tup.piii.configs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

class CorsConfigTest {

    private CorsConfig config;

    @BeforeEach
    void setUp() {
        config = new CorsConfig();
        // El @Value no se inyecta sin contexto Spring; lo seteamos a mano.
        ReflectionTestUtils.setField(config, "allowedOrigins",
                new String[]{"http://localhost:4200", "https://mrx3lk40-4200.brs.devtunnels.ms"});
    }

    private CorsConfiguration buildConfig() {
        CorsFilter filter = config.corsFilter();
        UrlBasedCorsConfigurationSource source =
                (UrlBasedCorsConfigurationSource) ReflectionTestUtils.getField(filter, "configSource");
        Map<String, CorsConfiguration> configs = source.getCorsConfigurations();
        return configs.get("/**");
    }

    @Test
    void corsFilter_AppliesToAllRoutes() {
        assertThat(buildConfig()).isNotNull();
    }

    @Test
    void corsFilter_RestrictsAllowedOriginPatternsToConfiguredOrigins() {
        assertThat(buildConfig().getAllowedOriginPatterns())
                .containsExactly("http://localhost:4200", "https://mrx3lk40-4200.brs.devtunnels.ms");
    }

    // Regresion: registry.addMapping() sembraba allowedOrigins=["*"] via
    // applyPermitDefaultValues(), y con allowCredentials(true) checkOrigin lanzaba 400
    // antes de mirar los patterns. Construyendo el CorsConfiguration a mano debe quedar null.
    @Test
    void corsFilter_DoesNotLeaveWildcardAllowedOrigins() {
        assertThat(buildConfig().getAllowedOrigins()).isNull();
    }

    // Regresion del 400 "allowedOrigins cannot contain the special value *": un origin
    // permitido debe resolver sin excepcion y devolverse tal cual.
    @Test
    void corsFilter_AllowsConfiguredOriginWithCredentialsWithoutThrowing() {
        CorsConfiguration cfg = buildConfig();
        assertThatCode(() ->
                assertThat(cfg.checkOrigin("http://localhost:4200")).isEqualTo("http://localhost:4200"))
                .doesNotThrowAnyException();
    }

    @Test
    void corsFilter_AllowsExpectedHttpMethods() {
        assertThat(buildConfig().getAllowedMethods())
                .containsExactly("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS");
    }

    @Test
    void corsFilter_AllowsAllRequestHeaders() {
        assertThat(buildConfig().getAllowedHeaders()).containsExactly("*");
    }

    @Test
    void corsFilter_ExposesSetCookieHeader() {
        assertThat(buildConfig().getExposedHeaders()).containsExactly("Set-Cookie");
    }

    @Test
    void corsFilter_AllowsCredentialsForCookieBasedAuth() {
        assertThat(buildConfig().getAllowCredentials()).isTrue();
    }

    @Test
    void corsFilter_SetsOneHourPreflightCache() {
        assertThat(buildConfig().getMaxAge()).isEqualTo(3600L);
    }
}
