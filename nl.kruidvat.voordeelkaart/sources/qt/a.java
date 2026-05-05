package qt;

import android.content.Context;
import android.preference.PreferenceManager;
import android.util.Log;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import jt.l;
import jt.n;
import jt.o;
import jt.q;
import xt.k;

/* JADX INFO: compiled from: AndroidKeysetManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f63756d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f63757e = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f63758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jt.a f63759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o f63760c;

    /* JADX INFO: compiled from: AndroidKeysetManager.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f63761a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f63762b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f63763c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f63764d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private jt.a f63765e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f63766f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private l f63767g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private o f63768h;

        private o g() throws GeneralSecurityException, IOException {
            if (this.f63767g == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            o oVarA = o.i().a(this.f63767g);
            o oVarH = oVarA.h(oVarA.d().i().S(0).S());
            d dVar = new d(this.f63761a, this.f63762b, this.f63763c);
            if (this.f63765e != null) {
                oVarH.d().r(dVar, this.f63765e);
                return oVarH;
            }
            jt.c.b(oVarH.d(), dVar);
            return oVarH;
        }

        private static byte[] h(Context context, String str, String str2) throws IOException {
            if (str == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            Context applicationContext = context.getApplicationContext();
            try {
                String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
                if (string == null) {
                    return null;
                }
                return k.a(string);
            } catch (ClassCastException | IllegalArgumentException unused) {
                throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", str));
            }
        }

        private o i(byte[] bArr) throws GeneralSecurityException, IOException {
            return o.j(jt.c.a(jt.b.b(bArr)));
        }

        private o j(byte[] bArr) throws GeneralSecurityException, IOException {
            try {
                this.f63765e = new c().b(this.f63764d);
                try {
                    return o.j(n.n(jt.b.b(bArr), this.f63765e));
                } catch (IOException | GeneralSecurityException e11) {
                    try {
                        return i(bArr);
                    } catch (IOException unused) {
                        throw e11;
                    }
                }
            } catch (GeneralSecurityException | ProviderException e12) {
                try {
                    o oVarI = i(bArr);
                    Log.w(a.f63757e, "cannot use Android Keystore, it'll be disabled", e12);
                    return oVarI;
                } catch (IOException unused2) {
                    throw e12;
                }
            }
        }

        private jt.a k() throws GeneralSecurityException {
            if (!a.e()) {
                Log.w(a.f63757e, "Android Keystore requires at least Android M");
                return null;
            }
            c cVar = new c();
            try {
                boolean zD = c.d(this.f63764d);
                try {
                    return cVar.b(this.f63764d);
                } catch (GeneralSecurityException | ProviderException e11) {
                    if (!zD) {
                        throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.f63764d), e11);
                    }
                    Log.w(a.f63757e, "cannot use Android Keystore, it'll be disabled", e11);
                    return null;
                }
            } catch (GeneralSecurityException | ProviderException e12) {
                Log.w(a.f63757e, "cannot use Android Keystore, it'll be disabled", e12);
                return null;
            }
        }

        public synchronized a f() throws GeneralSecurityException, IOException {
            a aVar;
            try {
                if (this.f63762b == null) {
                    throw new IllegalArgumentException("keysetName cannot be null");
                }
                synchronized (a.f63756d) {
                    try {
                        byte[] bArrH = h(this.f63761a, this.f63762b, this.f63763c);
                        if (bArrH == null) {
                            if (this.f63764d != null) {
                                this.f63765e = k();
                            }
                            this.f63768h = g();
                        } else if (this.f63764d == null || !a.e()) {
                            this.f63768h = i(bArrH);
                        } else {
                            this.f63768h = j(bArrH);
                        }
                        aVar = new a(this);
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return aVar;
        }

        public b l(l lVar) {
            this.f63767g = lVar;
            return this;
        }

        public b m(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.f63766f) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.f63764d = str;
            return this;
        }

        public b n(Context context, String str, String str2) throws IOException {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (str == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.f63761a = context;
            this.f63762b = str;
            this.f63763c = str2;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e() {
        return true;
    }

    public synchronized n d() throws GeneralSecurityException {
        return this.f63760c.d();
    }

    private a(b bVar) {
        this.f63758a = new d(bVar.f63761a, bVar.f63762b, bVar.f63763c);
        this.f63759b = bVar.f63765e;
        this.f63760c = bVar.f63768h;
    }
}
