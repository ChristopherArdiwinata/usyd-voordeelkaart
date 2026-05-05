package jt;

import com.google.crypto.tink.shaded.protobuf.p0;
import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: KeyManagerRegistry.java */
/* JADX INFO: loaded from: classes4.dex */
final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f42683b = Logger.getLogger(j.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap<String, b> f42684a;

    /* JADX INFO: compiled from: KeyManagerRegistry.java */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ rt.d f42685a;

        a(rt.d dVar) {
            this.f42685a = dVar;
        }

        @Override // jt.j.b
        public Class<?> a() {
            return this.f42685a.getClass();
        }

        @Override // jt.j.b
        public Set<Class<?>> b() {
            return this.f42685a.i();
        }

        @Override // jt.j.b
        public <Q> h<Q> c(Class<Q> cls) throws GeneralSecurityException {
            try {
                return new i(this.f42685a, cls);
            } catch (IllegalArgumentException e11) {
                throw new GeneralSecurityException("Primitive type not supported", e11);
            }
        }

        @Override // jt.j.b
        public h<?> d() {
            rt.d dVar = this.f42685a;
            return new i(dVar, dVar.b());
        }
    }

    /* JADX INFO: compiled from: KeyManagerRegistry.java */
    private interface b {
        Class<?> a();

        Set<Class<?>> b();

        <P> h<P> c(Class<P> cls) throws GeneralSecurityException;

        h<?> d();
    }

    j(j jVar) {
        this.f42684a = new ConcurrentHashMap(jVar.f42684a);
    }

    private static <T> T a(T t11) {
        t11.getClass();
        return t11;
    }

    private static <KeyProtoT extends p0> b b(rt.d<KeyProtoT> dVar) {
        return new a(dVar);
    }

    private synchronized b d(String str) throws GeneralSecurityException {
        if (!this.f42684a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return this.f42684a.get(str);
    }

    private <P> h<P> e(String str, Class<P> cls) throws GeneralSecurityException {
        b bVarD = d(str);
        if (cls == null) {
            return (h<P>) bVarD.d();
        }
        if (bVarD.b().contains(cls)) {
            return bVarD.c(cls);
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + bVarD.a() + ", supported primitives: " + i(bVarD.b()));
    }

    private synchronized <P> void h(b bVar, boolean z11) throws GeneralSecurityException {
        try {
            String strB = bVar.d().b();
            b bVar2 = this.f42684a.get(strB);
            if (bVar2 != null && !bVar2.a().equals(bVar.a())) {
                f42683b.warning("Attempted overwrite of a registered key manager for key type " + strB);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strB, bVar2.a().getName(), bVar.a().getName()));
            }
            if (z11) {
                this.f42684a.put(strB, bVar);
            } else {
                this.f42684a.putIfAbsent(strB, bVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static String i(Set<Class<?>> set) {
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        for (Class<?> cls : set) {
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append(cls.getCanonicalName());
            z11 = false;
        }
        return sb2.toString();
    }

    <P> h<P> c(String str, Class<P> cls) throws GeneralSecurityException {
        return e(str, (Class) a(cls));
    }

    h<?> f(String str) throws GeneralSecurityException {
        return d(str).d();
    }

    synchronized <KeyProtoT extends p0> void g(rt.d<KeyProtoT> dVar) throws GeneralSecurityException {
        if (!dVar.a().a()) {
            throw new GeneralSecurityException("failed to register key manager " + dVar.getClass() + " as it is not FIPS compatible.");
        }
        h(b(dVar), false);
    }

    boolean j(String str) {
        return this.f42684a.containsKey(str);
    }

    j() {
        this.f42684a = new ConcurrentHashMap();
    }
}
