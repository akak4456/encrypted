package org.example;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.salt.StringFixedSaltGenerator;

import java.io.*;

public class FileEncryptionExample {
    public static void main(String[] args) throws IOException {
        String encryptedOutputFilePath = "encrypted_abc.txt";
        String decryptedOutputFilePath = "decrypted_abc.txt";

        final String PW = "12341234";
        final String ALGORITHM = "PBEWithMD5AndDES";
        final String SALT_GENERATOR = "someFixedSalt";

        // TODO: 위 정보를 이용해서 "encryptedOutputFilePath" 파일을 읽고 복호화 하영합니다.
        String encrypted = readTextFile(encryptedOutputFilePath);
        StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
        encryptor.setPassword(PW);
        encryptor.setAlgorithm(ALGORITHM);

        encryptor.setSaltGenerator(new StringFixedSaltGenerator("someFixedSalt"));

        encryptor.setKeyObtentionIterations(1000);

        String decrypted = encryptor.decrypt(encrypted);
        writeTextFile(decryptedOutputFilePath, decrypted);
        System.out.println("Decryption completed successfully.");
    }

    private static String readTextFile(String filePath) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        return content.toString();
    }

    private static void writeTextFile(String filePath, String content) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write(content);
        }
    }
}
