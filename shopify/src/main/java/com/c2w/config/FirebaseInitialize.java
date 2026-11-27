package com.c2w.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

public class FirebaseInitialize {
    static {
        initialize();
    }
    public static void initialize() {
        try{
        FirebaseOptions options =  FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.getApplicationDefault())
                .build();

        FirebaseApp.initializeApp(options);

        System.out.println("Firebase initialized!");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public static Firestore getFirestore() {
        return FirestoreClient.getFirestore();
    }
}
