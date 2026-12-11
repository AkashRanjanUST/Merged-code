//package com.costco.replatform.foundation.printrouter.util;
////
////import java.net.Authenticator;
////import java.net.PasswordAuthentication;
////import java.net.URI;
////import java.net.http.HttpClient;
////import java.net.http.HttpRequest;
////import java.net.http.HttpResponse;
////import java.time.Duration;
////
////public class UtilityTest {
////
////    public static void main(String[] args) {
////
////        String username = "NP\\"+"COSTCO_NP_USERNAME";
////        String password = "COSTCO_NP_PWD";
////        String url = "http://10.20.70.68";//Laser1
////
////        try {
////            HttpClient client = HttpClient.newBuilder()
////                    .connectTimeout(Duration.ofSeconds(10))
////                    .followRedirects(HttpClient.Redirect.ALWAYS)
////                    .authenticator(new Authenticator() {
////                        @Override
////                        protected PasswordAuthentication getPasswordAuthentication() {
////                            System.out.println("Authentication requested:");
////                            System.out.println("  Host   : " + getRequestingHost());
////                            System.out.println("  Scheme : " + getRequestingScheme());
////                            System.out.println("  Prompt : " + getRequestingPrompt());
////
////                            return new PasswordAuthentication(
////                                    username,
////                                    password.toCharArray());
////                        }
////                    })
////                    .build();
////
////            HttpRequest request = HttpRequest.newBuilder()
////                    .uri(URI.create(url))
////                    .timeout(Duration.ofSeconds(10))
////                    .GET()
////                    .build();
////
////            System.out.println("Sending request to: " + url);
////
////            HttpResponse<String> response =
////                    client.send(request, HttpResponse.BodyHandlers.ofString());
////
////            System.out.println("\n===== RESPONSE =====");
////            System.out.println("Final URI          : " + response.uri());
////            System.out.println("Status Code        : " + response.statusCode());
////
////            System.out.println("\n===== HEADERS =====");
////            response.headers().map().forEach((k, v) ->
////                    System.out.println(k + " = " + v));
////
////            System.out.println("\n===== BODY INFO =====");
////            System.out.println("Response Length    : " + response.body().length());
////
////            String body = response.body();
////            if (body.length() > 500) {
////                System.out.println("First 500 chars:");
////                System.out.println(body.substring(0, 500));
////            } else {
////                System.out.println(body);
////            }
////
////        } catch (Exception e) {
////            System.err.println("\n===== ERROR =====");
////            System.err.println("Connection failed: " + e.getMessage());
////            e.printStackTrace();
////        }
////    }
////}
//
//
//
//
//
////import java.nio.charset.StandardCharsets;
////import java.util.Base64;
////
////public class UtilityTest {
////    public static void main(String[] args) {
////        String originalInput = "";
////
////        // 1. Convert the string to a byte array using UTF-8
////        byte[] inputBytes = originalInput.getBytes(StandardCharsets.UTF_8);
////
////        // 2. Encode the byte array into a Base64 string
////        String encodedString = Base64.getEncoder().encodeToString(inputBytes);
////
////        System.out.println("Original: " + originalInput);
////        System.out.println("Encoded:  " + encodedString);
////    }
////}
//
//
//
//
//
//
//public final class UtilityTest {
//
//	 public static void main(String[] args) {
//
//	        // Master key used for encryption/decryption
//	        String masterKey = "gH7#xL2@Qp9!sV4$Nm8^Ty1&Kz6*Rc3%Fd7@Wa5!Ju2#Pb9$Xe4^Mg8&Hs1";
//
//	        // Plain text credentials
//	        String username = "uanme@np.costco.com";
//	        String password = "pwd";
//	        String domainName = "NP";
//
//	        // Encrypt
//	        String encryptedUsername = JasyptUtil.encrypt(username, masterKey);
//	        String encryptedPassword = JasyptUtil.encrypt(password, masterKey);
//	        String encrypteDomain = JasyptUtil.encrypt(domainName, masterKey);
//
//	        System.out.println("===== ENCRYPTED VALUES =====");
//	        System.out.println("ACTUATOR_USERNAME_ENC=" + encryptedUsername);
//	        System.out.println("ACTUATOR_PASSWORD_ENC=" + encryptedPassword);
//	        System.out.println("ACTUATOR_PASSWORD_ENC=" + encrypteDomain);
//
//
//	        // Decrypt
//	        String decryptedUsername =
//	                JasyptUtil.decrypt(encryptedUsername, masterKey);
//
//	        String decryptedPassword =
//	                JasyptUtil.decrypt(encryptedPassword, masterKey);
//
//	        System.out.println("\n===== DECRYPTED VALUES =====");
//	        System.out.println("Username: " + decryptedUsername);
//	        System.out.println("Password: " + decryptedPassword);
//
//	        // Verify
//	        System.out.println("\n===== VERIFICATION =====");
//	        System.out.println("Username Match: "
//	                + username.equals(decryptedUsername));
//
//	        System.out.println("Password Match: "
//	                + password.equals(decryptedPassword));
//	    }
//}
