package com.bnb;

import org.jasypt.encryption.pbe.PooledPBEStringEncryptor;
import org.jasypt.encryption.pbe.config.SimpleStringPBEConfig;

public class JasyptEncryptorUtil {

    private static final String SECRET_KEY = "secretkeycami"; // La misma clave que usarás en tu configuración
    private static final String ALGORITHM = "PBEWITHHMACSHA512ANDAES_256";

    public static String encrypt(String input) {
        PooledPBEStringEncryptor encryptor = new PooledPBEStringEncryptor();
        SimpleStringPBEConfig config = new SimpleStringPBEConfig();
        config.setPassword(SECRET_KEY);
        config.setAlgorithm(ALGORITHM);
        config.setKeyObtentionIterations("1000");
        config.setPoolSize("1");
        config.setProviderName("SunJCE");
        config.setSaltGeneratorClassName("org.jasypt.salt.RandomSaltGenerator");
        config.setStringOutputType("base64");
        encryptor.setConfig(config);
        
        return encryptor.encrypt(input);
    }

    public static void main(String[] args) {
        String encryptedUsername = encrypt("postgres");
        String encryptedPassword = encrypt("admin");

        System.out.println("Encrypted Username: " + encryptedUsername);
        System.out.println("Encrypted Password: " + encryptedPassword);
    }
}
