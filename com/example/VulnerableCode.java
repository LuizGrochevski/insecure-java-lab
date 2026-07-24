package com.example;

import java.sql.*;
import java.io.*;
import java.net.URL;
import java.nio.file.Paths;
import java.util.Random;
import javax.crypto.Cipher;
import java.security.MessageDigest;
import javax.xml.parsers.DocumentBuilderFactory;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;

public class VulnerableCode {

    private static final Logger log = null;

    private String password = "SuperSecret123";
    private String apiKey = "sk_live_abcdef1234567890";
    private String debugToken = "test-token-12345"; // javasast-ignore

    public void runQuery(Connection conn, String userInput) throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM users WHERE name = '" + userInput + "'");
    }

    public Object deserialize(byte[] data) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data));
        return ois.readObject();
    }

    public byte[] weakHash(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        return md.digest(input.getBytes());
    }

    public byte[] weakCipher(byte[] data) throws Exception {
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        return cipher.doFinal(data);
    }

    public File loadUserFile(String userFileName) {
        return new File("/uploads/" + userFileName);
    }

    public java.nio.file.Path loadUserPath(String userFileName) {
        return Paths.get("/data/" + userFileName);
    }

    public void parseXml() throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.newDocumentBuilder();
    }

    @CrossOrigin(origins = "*")
    public String openEndpoint() {
        return "ok";
    }

    public void pingHost(String userHost) throws IOException {
        Runtime.getRuntime().exec("ping -c 1 " + userHost);
    }

    public void runFixedCommand() throws IOException {
        Runtime.getRuntime().exec("ls -la");
    }

    public void runFromVariable(String cmd) throws IOException {
        Runtime.getRuntime().exec(cmd);
    }

    public String generateSessionToken() {
        Random random = new Random();
        return String.valueOf(random.nextLong());
    }

    public int rollDice() {
        Random random = new Random();
        return random.nextInt(6) + 1;
    }

    public void loginAttempt(String username, String password) {
        log.info("Login attempt for user " + username + " with password " + password);
    }

    public void fetchUserAvatar(String avatarUrl) throws Exception {
        URL url = new URL(avatarUrl);
        url.openStream();
    }

    public void fetchWebhook(String base, String path) throws Exception {
        URL url = new URL(base + path);
        url.openStream();
    }

    public String callInternalService(RestTemplate restTemplate, String serviceUrl) {
        return restTemplate.getForObject(serviceUrl, String.class);
    }
}
