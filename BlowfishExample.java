import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class BlowfishExample {

    public static String bytesToHex(byte[] bytes) {
        StringBuilder hex = new StringBuilder();

        for (byte b : bytes) {
            hex.append(String.format("%02x", b));
        }

        return hex.toString();
    }

    public static void main(String[] args) throws Exception {

        String message = "Hello, World!";
        String key = "mysecretkey";

        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "Blowfish");

        Cipher cipher = Cipher.getInstance("Blowfish");

        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encrypted = cipher.doFinal(message.getBytes());

        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decrypted = cipher.doFinal(encrypted);

        System.out.println("Original message: " + message);
        System.out.println("Key: " + key);
        System.out.println();

        System.out.println("Encrypted message: " + bytesToHex(encrypted));
        System.out.println("Decrypted message: " + new String(decrypted));
    }
}