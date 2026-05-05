package ea;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* JADX INFO: compiled from: MasterKey.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KeyGenParameterSpec f25321b;

    /* JADX INFO: compiled from: MasterKey.java */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f25322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        KeyGenParameterSpec f25323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        EnumC0365b f25324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f25325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f25327f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Context f25328g;

        /* JADX INFO: renamed from: ea.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MasterKey.java */
        static class C0362a {

            /* JADX INFO: renamed from: ea.b$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MasterKey.java */
            static class C0363a {
                static void a(KeyGenParameterSpec.Builder builder) {
                    builder.setIsStrongBoxBacked(true);
                }
            }

            /* JADX INFO: renamed from: ea.b$a$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MasterKey.java */
            static class C0364b {
                static void a(KeyGenParameterSpec.Builder builder, int i11, int i12) {
                    builder.setUserAuthenticationParameters(i11, i12);
                }
            }

            static b a(a aVar) throws GeneralSecurityException, IOException {
                EnumC0365b enumC0365b = aVar.f25324c;
                if (enumC0365b == null && aVar.f25323b == null) {
                    throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
                }
                if (enumC0365b == EnumC0365b.AES256_GCM) {
                    KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(aVar.f25322a, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256);
                    if (aVar.f25325d) {
                        keySize.setUserAuthenticationRequired(true);
                        if (Build.VERSION.SDK_INT >= 30) {
                            C0364b.a(keySize, aVar.f25326e, 3);
                        } else {
                            keySize.setUserAuthenticationValidityDurationSeconds(aVar.f25326e);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 28 && aVar.f25327f && aVar.f25328g.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
                        C0363a.a(keySize);
                    }
                    aVar.f25323b = keySize.build();
                }
                KeyGenParameterSpec keyGenParameterSpec = aVar.f25323b;
                if (keyGenParameterSpec != null) {
                    return new b(d.c(keyGenParameterSpec), aVar.f25323b);
                }
                throw new NullPointerException("KeyGenParameterSpec was null after build() check");
            }
        }

        public a(Context context, String str) {
            this.f25328g = context.getApplicationContext();
            this.f25322a = str;
        }

        public b a() throws GeneralSecurityException, IOException {
            return C0362a.a(this);
        }

        public a b(EnumC0365b enumC0365b) {
            if (enumC0365b.ordinal() == 0) {
                if (this.f25323b != null) {
                    throw new IllegalArgumentException("KeyScheme set after setting a KeyGenParamSpec");
                }
                this.f25324c = enumC0365b;
                return this;
            }
            throw new IllegalArgumentException("Unsupported scheme: " + enumC0365b);
        }

        public a c(boolean z11) {
            this.f25327f = z11;
            return this;
        }

        public a d(boolean z11, int i11) {
            this.f25325d = z11;
            this.f25326e = i11;
            return this;
        }
    }

    /* JADX INFO: renamed from: ea.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MasterKey.java */
    @Deprecated
    public enum EnumC0365b {
        AES256_GCM
    }

    b(String str, Object obj) {
        this.f25320a = str;
        this.f25321b = (KeyGenParameterSpec) obj;
    }

    public static int a() {
        return 300;
    }

    String b() {
        return this.f25320a;
    }

    public boolean c() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.containsAlias(this.f25320a);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
            return false;
        }
    }

    public String toString() {
        return "MasterKey{keyAlias=" + this.f25320a + ", isKeyStoreBacked=" + c() + "}";
    }
}
