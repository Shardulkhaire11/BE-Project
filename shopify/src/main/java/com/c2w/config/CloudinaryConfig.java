package com.c2w.config;

import java.util.Map;

import com.cloudinary.Cloudinary;

public class CloudinaryConfig {
    static {
        initializeCloudinary();
    }
    public static Cloudinary cloudinary;
    public static void initializeCloudinary() {
        cloudinary = new Cloudinary(Map.of(
                "cloud_name", requireEnvironmentVariable("CLOUDINARY_CLOUD_NAME"),
                "api_key", requireEnvironmentVariable("CLOUDINARY_API_KEY"),
                "api_secret", requireEnvironmentVariable("CLOUDINARY_API_SECRET")));

    }

    private static String requireEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required environment variable: " + name);
        }
        return value;
    }
    public static Cloudinary getCloudinaryInstance() {
        return cloudinary;
    }
}
