package qt;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import jt.r;
import xt.p;

/* JADX INFO: compiled from: AndroidKeystoreKmsClient.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f63771c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f63772d = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KeyStore f63774b;

    /* JADX INFO: compiled from: AndroidKeystoreKmsClient.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f63775a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        KeyStore f63776b;

        public a() {
            this.f63776b = null;
            if (!c.g()) {
                throw new IllegalStateException("need Android Keystore on Android M or newer");
            }
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f63776b = keyStore;
                keyStore.load(null);
            } catch (IOException | GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    public c() throws GeneralSecurityException {
        this(new a());
    }

    static boolean d(String str) throws GeneralSecurityException {
        c cVar = new c();
        synchronized (f63771c) {
            try {
                if (cVar.f(str)) {
                    return false;
                }
                e(str);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static void e(String str) throws GeneralSecurityException {
        String strB = xt.r.b("android-keystore://", str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(strB, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g() {
        return true;
    }

    private static void h() {
        try {
            Thread.sleep((int) (Math.random() * 40.0d));
        } catch (InterruptedException unused) {
        }
    }

    private static jt.a i(jt.a aVar) throws GeneralSecurityException {
        byte[] bArrC = p.c(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrC, aVar.b(aVar.a(bArrC, bArr), bArr))) {
            return aVar;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
    @Override // jt.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean a(java.lang.String r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = r2.f63773a     // Catch: java.lang.Throwable -> Le
            r1 = 1
            if (r0 == 0) goto L10
            boolean r0 = r0.equals(r3)     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            monitor-exit(r2)
            return r1
        Le:
            r3 = move-exception
            goto L26
        L10:
            java.lang.String r0 = r2.f63773a     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L23
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> Le
            java.lang.String r3 = r3.toLowerCase(r0)     // Catch: java.lang.Throwable -> Le
            java.lang.String r0 = "android-keystore://"
            boolean r3 = r3.startsWith(r0)     // Catch: java.lang.Throwable -> Le
            if (r3 == 0) goto L23
            goto L24
        L23:
            r1 = 0
        L24:
            monitor-exit(r2)
            return r1
        L26:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: qt.c.a(java.lang.String):boolean");
    }

    @Override // jt.r
    public synchronized jt.a b(String str) throws GeneralSecurityException {
        try {
            String str2 = this.f63773a;
            if (str2 != null && !str2.equals(str)) {
                throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.f63773a, str));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return i(new b(xt.r.b("android-keystore://", str), this.f63774b));
    }

    synchronized boolean f(String str) throws GeneralSecurityException {
        String strB;
        strB = xt.r.b("android-keystore://", str);
        try {
        } catch (NullPointerException unused) {
            Log.w(f63772d, "Keystore is temporarily unavailable, wait, reinitialize Keystore and try again.");
            try {
                h();
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f63774b = keyStore;
                keyStore.load(null);
                return this.f63774b.containsAlias(strB);
            } catch (IOException e11) {
                throw new GeneralSecurityException(e11);
            }
        }
        return this.f63774b.containsAlias(strB);
    }

    private c(a aVar) {
        this.f63773a = aVar.f63775a;
        this.f63774b = aVar.f63776b;
    }
}
