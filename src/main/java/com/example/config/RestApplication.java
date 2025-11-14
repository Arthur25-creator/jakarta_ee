package com.example.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

@ApplicationPath("/api")  // All JAX-RS resources will be available under /api
public class RestApplication extends Application {
    // No need to add anything here as it's automatically discovered
}
