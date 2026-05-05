package jt;

import com.google.crypto.tink.shaded.protobuf.p0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import rt.d;
import wt.a0;

/* JADX INFO: compiled from: Registry.java */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f42721a = Logger.getLogger(x.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference<j> f42722b = new AtomicReference<>(new j());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentMap<String, b> f42723c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentMap<String, Boolean> f42724d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentMap<String, Object> f42725e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentMap<String, l> f42726f = new ConcurrentHashMap();

    /* JADX INFO: compiled from: Registry.java */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ rt.d f42727a;

        a(rt.d dVar) {
            this.f42727a = dVar;
        }
    }

    /* JADX INFO: compiled from: Registry.java */
    private interface b {
    }

    private x() {
    }

    private static <KeyProtoT extends p0> b a(rt.d<KeyProtoT> dVar) {
        return new a(dVar);
    }

    private static synchronized <KeyProtoT extends p0, KeyFormatProtoT extends p0> void b(String str, Map<String, d.a.C1035a<KeyFormatProtoT>> map, boolean z11) throws GeneralSecurityException {
        if (z11) {
            try {
                ConcurrentMap<String, Boolean> concurrentMap = f42724d;
                if (concurrentMap.containsKey(str) && !concurrentMap.get(str).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                }
            } finally {
            }
        }
        if (z11) {
            if (f42722b.get().j(str)) {
                for (Map.Entry<String, d.a.C1035a<KeyFormatProtoT>> entry : map.entrySet()) {
                    if (!f42726f.containsKey(entry.getKey())) {
                        throw new GeneralSecurityException("Attempted to register a new key template " + entry.getKey() + " from an existing key manager of type " + str);
                    }
                }
            } else {
                for (Map.Entry<String, d.a.C1035a<KeyFormatProtoT>> entry2 : map.entrySet()) {
                    if (f42726f.containsKey(entry2.getKey())) {
                        throw new GeneralSecurityException("Attempted overwrite of a registered key template " + entry2.getKey());
                    }
                }
            }
        }
    }

    static <KeyT extends g, P> P c(KeyT keyt, Class<P> cls) throws GeneralSecurityException {
        return (P) rt.h.c().b(keyt, cls);
    }

    public static Class<?> d(Class<?> cls) {
        try {
            return rt.h.c().a(cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    public static <P> P e(String str, com.google.crypto.tink.shaded.protobuf.h hVar, Class<P> cls) throws GeneralSecurityException {
        return f42722b.get().c(str, cls).c(hVar);
    }

    public static <P> P f(String str, byte[] bArr, Class<P> cls) throws GeneralSecurityException {
        return (P) e(str, com.google.crypto.tink.shaded.protobuf.h.f(bArr), cls);
    }

    public static <P> P g(wt.y yVar, Class<P> cls) throws GeneralSecurityException {
        return (P) e(yVar.T(), yVar.U(), cls);
    }

    public static h<?> h(String str) throws GeneralSecurityException {
        return f42722b.get().f(str);
    }

    static synchronized Map<String, l> i() {
        return Collections.unmodifiableMap(f42726f);
    }

    public static synchronized p0 j(a0 a0Var) throws GeneralSecurityException {
        h<?> hVarH;
        hVarH = h(a0Var.T());
        if (!f42724d.get(a0Var.T()).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + a0Var.T());
        }
        return hVarH.d(a0Var.U());
    }

    public static synchronized wt.y k(a0 a0Var) throws GeneralSecurityException {
        h<?> hVarH;
        hVarH = h(a0Var.T());
        if (!f42724d.get(a0Var.T()).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + a0Var.T());
        }
        return hVarH.a(a0Var.U());
    }

    public static synchronized <KeyProtoT extends p0> void l(rt.d<KeyProtoT> dVar, boolean z11) throws GeneralSecurityException {
        try {
            if (dVar == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            AtomicReference<j> atomicReference = f42722b;
            j jVar = new j(atomicReference.get());
            jVar.g(dVar);
            String strD = dVar.d();
            b(strD, z11 ? dVar.f().c() : Collections.EMPTY_MAP, z11);
            if (!atomicReference.get().j(strD)) {
                f42723c.put(strD, a(dVar));
                if (z11) {
                    m(strD, dVar.f().c());
                }
            }
            f42724d.put(strD, Boolean.valueOf(z11));
            atomicReference.set(jVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static <KeyFormatProtoT extends p0> void m(String str, Map<String, d.a.C1035a<KeyFormatProtoT>> map) {
        for (Map.Entry<String, d.a.C1035a<KeyFormatProtoT>> entry : map.entrySet()) {
            f42726f.put(entry.getKey(), l.a(str, entry.getValue().f66253a.toByteArray(), entry.getValue().f66254b));
        }
    }

    public static synchronized <B, P> void n(w<B, P> wVar) throws GeneralSecurityException {
        rt.h.c().e(wVar);
    }

    public static <B, P> P o(v<B> vVar, Class<P> cls) throws GeneralSecurityException {
        return (P) rt.h.c().f(vVar, cls);
    }
}
