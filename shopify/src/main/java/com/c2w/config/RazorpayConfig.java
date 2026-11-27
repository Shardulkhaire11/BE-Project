package com.c2w.config;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

public class RazorpayConfig {
    private static final String API_KEY = requireEnvironmentVariable("RAZORPAY_KEY_ID");
    private static final String SECRET_API_KEY = requireEnvironmentVariable("RAZORPAY_KEY_SECRET");
    static RazorpayClient razorpayClient;

    public static RazorpayClient getRazorpayClient(){

    try {
         razorpayClient=new RazorpayClient(API_KEY, SECRET_API_KEY);
    } catch (RazorpayException e) {
        e.printStackTrace();
    }
    return razorpayClient;
    }

    private static String requireEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required environment variable: " + name);
        }
        return value;
    }
}
