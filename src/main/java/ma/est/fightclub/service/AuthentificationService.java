package ma.est.fightclub.service;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import ma.est.fightclub.dao.UtilisateurRepository;
import ma.est.fightclub.model.Utilisateur;

public class AuthentificationService {
    private final UtilisateurRepository dao;
    public AuthentificationService(UtilisateurRepository dao) { this.dao = dao; }
    public Utilisateur chercherUtilisateur(String nom) throws Exception { return dao.parNom(nom); }
    private static final int ITERATIONS = 120_000;
    private static final int TAILLE = 256;

    public void inscrire(String nom, String motDePasse) throws Exception {
        if (nom == null || !nom.matches("[A-Za-z0-9_.-]{3,40}")) throw new IllegalArgumentException("Nom invalide (3 à 40 caractères).");
        if (motDePasse == null || motDePasse.length() < 6) throw new IllegalArgumentException("Le mot de passe doit contenir au moins 6 caractères.");
        if (dao.parNom(nom) != null) throw new IllegalArgumentException("Ce nom d'utilisateur existe déjà.");
        byte[] sel = new byte[16]; new SecureRandom().nextBytes(sel);
        byte[] hash = hacher(motDePasse.toCharArray(), sel);
        dao.inscrire(nom, "pbkdf2$" + ITERATIONS + "$" + Base64.getEncoder().encodeToString(sel) + "$" + Base64.getEncoder().encodeToString(hash));
    }

    public Utilisateur connecter(String nom, String motDePasse) throws Exception {
        Utilisateur u = dao.parNom(nom == null ? "" : nom.trim());
        if (u == null || !verifier(motDePasse == null ? "" : motDePasse, u.getMotDePasse())) return null;
        u.setMotDePasse(null);
        return u;
    }

    private boolean verifier(String mot, String stocke) throws Exception {
        String[] p = stocke.split("\\$"); if (p.length != 4 || !p[0].equals("pbkdf2")) return false;
        byte[] sel = Base64.getDecoder().decode(p[2]); byte[] attendu = Base64.getDecoder().decode(p[3]);
        return MessageDigest.isEqual(attendu, hacher(mot.toCharArray(), sel, Integer.parseInt(p[1])));
    }
    private byte[] hacher(char[] mot, byte[] sel) throws Exception { return hacher(mot, sel, ITERATIONS); }
    private byte[] hacher(char[] mot, byte[] sel, int iterations) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(mot, sel, iterations, TAILLE);
        try { return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); }
        finally { spec.clearPassword(); }
    }
}
