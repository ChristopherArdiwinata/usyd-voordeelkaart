package n20;

import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.X509Certificate;

/* JADX INFO: compiled from: PublicKeyDecryptionMaterial.java */
/* JADX INFO: loaded from: classes5.dex */
public class f extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f50874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KeyStore f50875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f50876c;

    public f(KeyStore keyStore, String str, String str2) {
        this.f50875b = keyStore;
        this.f50876c = str;
        this.f50874a = str2;
    }

    public X509Certificate a() throws KeyStoreException {
        if (this.f50875b.size() == 1) {
            return (X509Certificate) this.f50875b.getCertificate(this.f50875b.aliases().nextElement());
        }
        if (this.f50875b.containsAlias(this.f50876c)) {
            return (X509Certificate) this.f50875b.getCertificate(this.f50876c);
        }
        throw new KeyStoreException("the keystore does not contain the given alias");
    }

    public Key b() throws KeyStoreException {
        try {
            if (this.f50875b.size() == 1) {
                return this.f50875b.getKey(this.f50875b.aliases().nextElement(), this.f50874a.toCharArray());
            }
            if (this.f50875b.containsAlias(this.f50876c)) {
                return this.f50875b.getKey(this.f50876c, this.f50874a.toCharArray());
            }
            throw new KeyStoreException("the keystore does not contain the given alias");
        } catch (NoSuchAlgorithmException e11) {
            throw new KeyStoreException("the algorithm necessary to recover the key is not available", e11);
        } catch (UnrecoverableKeyException e12) {
            throw new KeyStoreException("the private key is not recoverable", e12);
        }
    }
}
