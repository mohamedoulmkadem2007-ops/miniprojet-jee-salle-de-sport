package ma.est.fightclub.web;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

final class RememberMe {
    private static final byte[] SECRET = secret();
    static String lire(HttpServletRequest r) throws Exception {
        Cookie[] cookies = r.getCookies(); if (cookies == null) return null;
        for (Cookie c : cookies) if (c.getName().equals("fightclub_remember")) {
            String[] p = c.getValue().split("\\."); if (p.length != 2) return null;
            byte[] data = Base64.getUrlDecoder().decode(p[0]); byte[] signature = Base64.getUrlDecoder().decode(p[1]);
            if (!MessageDigest.isEqual(signature, signer(data))) return null;
            String payload = new String(data, StandardCharsets.UTF_8); int sep = payload.lastIndexOf('\n');
            if (sep < 1 || Long.parseLong(payload.substring(sep + 1)) < System.currentTimeMillis()) return null;
            return payload.substring(0, sep);
        }
        return null;
    }
    static String creer(String nom) throws Exception {
        byte[] data = (nom + "\n" + (System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000)).getBytes(StandardCharsets.UTF_8);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(data) + "." + Base64.getUrlEncoder().withoutPadding().encodeToString(signer(data));
    }
    private static byte[] signer(byte[] data) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256"); mac.init(new SecretKeySpec(SECRET, "HmacSHA256")); return mac.doFinal(data);
    }
    private static byte[] secret() {
        String configured = System.getenv("FIGHTCLUB_COOKIE_SECRET");
        if (configured != null && configured.length() >= 32) return configured.getBytes(StandardCharsets.UTF_8);
        byte[] ephemeral = new byte[32]; new SecureRandom().nextBytes(ephemeral); return ephemeral;
    }
    private RememberMe() { }
}
