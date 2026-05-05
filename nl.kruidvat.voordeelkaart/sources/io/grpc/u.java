package io.grpc;

import io.grpc.internal.e0;
import io.grpc.s;
import io.grpc.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: NameResolverRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f39787e = Logger.getLogger(u.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static u f39788f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s.d f39789a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f39790b = "unknown";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedHashSet<t> f39791c = new LinkedHashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private dt.l<String, t> f39792d = dt.l.l();

    /* JADX INFO: compiled from: NameResolverRegistry.java */
    private final class b extends s.d {
        private b() {
        }
    }

    /* JADX INFO: compiled from: NameResolverRegistry.java */
    private static final class c implements w.b<t> {
        private c() {
        }

        @Override // io.grpc.w.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int b(t tVar) {
            return tVar.f();
        }

        @Override // io.grpc.w.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(t tVar) {
            return tVar.e();
        }
    }

    private synchronized void a(t tVar) {
        ct.o.e(tVar.e(), "isAvailable() returned false");
        this.f39791c.add(tVar);
    }

    public static synchronized u b() {
        try {
            if (f39788f == null) {
                List<t> listE = w.e(t.class, d(), t.class.getClassLoader(), new c());
                if (listE.isEmpty()) {
                    f39787e.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                f39788f = new u();
                for (t tVar : listE) {
                    f39787e.fine("Service loader found " + tVar);
                    f39788f.a(tVar);
                }
                f39788f.g();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f39788f;
    }

    static List<Class<?>> d() {
        ArrayList arrayList = new ArrayList();
        try {
            int i11 = e0.f39023b;
            arrayList.add(e0.class);
        } catch (ClassNotFoundException e11) {
            f39787e.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e11);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private synchronized void g() {
        try {
            HashMap map = new HashMap();
            String strD = "unknown";
            int iF = Integer.MIN_VALUE;
            for (t tVar : this.f39791c) {
                String strD2 = tVar.d();
                t tVar2 = (t) map.get(strD2);
                if (tVar2 == null || tVar2.f() < tVar.f()) {
                    map.put(strD2, tVar);
                }
                if (iF < tVar.f()) {
                    iF = tVar.f();
                    strD = tVar.d();
                }
            }
            this.f39792d = dt.l.d(map);
            this.f39790b = strD;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized String c() {
        return this.f39790b;
    }

    public t e(String str) {
        if (str == null) {
            return null;
        }
        return f().get(str.toLowerCase(Locale.US));
    }

    synchronized Map<String, t> f() {
        return this.f39792d;
    }
}
