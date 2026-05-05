package xt;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import xt.j;

/* JADX INFO: compiled from: EngineFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i<T_WRAPPER extends j<JcePrimitiveT>, JcePrimitiveT> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i<j.a, Cipher> f88358b = new i<>(new j.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i<j.e, Mac> f88359c = new i<>(new j.e());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i<j.g, Signature> f88360d = new i<>(new j.g());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i<j.f, MessageDigest> f88361e = new i<>(new j.f());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i<j.b, KeyAgreement> f88362f = new i<>(new j.b());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i<j.d, KeyPairGenerator> f88363g = new i<>(new j.d());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i<j.c, KeyFactory> f88364h = new i<>(new j.c());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e<JcePrimitiveT> f88365a;

    /* JADX INFO: compiled from: EngineFactory.java */
    private static class b<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j<JcePrimitiveT> f88366a;

        @Override // xt.i.e
        public JcePrimitiveT a(String str) throws GeneralSecurityException {
            Iterator<Provider> it = i.b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f88366a.a(str, it.next());
                } catch (Exception e11) {
                    if (exc == null) {
                        exc = e11;
                    }
                }
            }
            return this.f88366a.a(str, null);
        }

        private b(j<JcePrimitiveT> jVar) {
            this.f88366a = jVar;
        }
    }

    /* JADX INFO: compiled from: EngineFactory.java */
    private static class c<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j<JcePrimitiveT> f88367a;

        @Override // xt.i.e
        public JcePrimitiveT a(String str) throws GeneralSecurityException {
            return this.f88367a.a(str, null);
        }

        private c(j<JcePrimitiveT> jVar) {
            this.f88367a = jVar;
        }
    }

    /* JADX INFO: compiled from: EngineFactory.java */
    private static class d<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j<JcePrimitiveT> f88368a;

        @Override // xt.i.e
        public JcePrimitiveT a(String str) throws GeneralSecurityException {
            Iterator<Provider> it = i.b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f88368a.a(str, it.next());
                } catch (Exception e11) {
                    if (exc == null) {
                        exc = e11;
                    }
                }
            }
            throw new GeneralSecurityException("No good Provider found.", exc);
        }

        private d(j<JcePrimitiveT> jVar) {
            this.f88368a = jVar;
        }
    }

    /* JADX INFO: compiled from: EngineFactory.java */
    private interface e<JcePrimitiveT> {
        JcePrimitiveT a(String str) throws GeneralSecurityException;
    }

    public i(T_WRAPPER t_wrapper) {
        if (ot.b.c()) {
            this.f88365a = new d(t_wrapper);
        } else if (q.b()) {
            this.f88365a = new b(t_wrapper);
        } else {
            this.f88365a = new c(t_wrapper);
        }
    }

    public static List<Provider> b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    public JcePrimitiveT a(String str) throws GeneralSecurityException {
        return this.f88365a.a(str);
    }
}
