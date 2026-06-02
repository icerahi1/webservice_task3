package lt.viko.eif.imran.Task3.config;

import lt.viko.eif.imran.Task3.resource.StudentResource;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.stereotype.Component;

/**
 * Configuration class for Jersey (JAX-RS).
 * Extends ResourceConfig to register our JAX-RS resources (endpoints).
 * @Component ensures Spring Boot picks this up during startup.
 */
@Component
public class JerseyConfig extends ResourceConfig {

    public JerseyConfig() {
        // Register the StudentResource endpoint so the server knows about it
        register(StudentResource.class);
        register(io.swagger.v3.jaxrs2.integration.resources.OpenApiResource.class);
    }
}
