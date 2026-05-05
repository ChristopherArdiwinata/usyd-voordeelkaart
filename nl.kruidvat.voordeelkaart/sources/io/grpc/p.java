package io.grpc;

import io.grpc.internal.v1;
import io.grpc.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: LoadBalancerRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static p f39741d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet<o> f39743a = new LinkedHashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashMap<String, o> f39744b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f39740c = Logger.getLogger(p.class.getName());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Iterable<Class<?>> f39742e = c();

    /* JADX INFO: compiled from: LoadBalancerRegistry.java */
    private static final class a implements w.b<o> {
        a() {
        }

        @Override // io.grpc.w.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int b(o oVar) {
            return oVar.c();
        }

        @Override // io.grpc.w.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(o oVar) {
            return oVar.d();
        }
    }

    private synchronized void a(o oVar) {
        ct.o.e(oVar.d(), "isAvailable() returned false");
        this.f39743a.add(oVar);
    }

    public static synchronized p b() {
        try {
            if (f39741d == null) {
                List<o> listE = w.e(o.class, f39742e, o.class.getClassLoader(), new a());
                f39741d = new p();
                for (o oVar : listE) {
                    f39740c.fine("Service loader found " + oVar);
                    f39741d.a(oVar);
                }
                f39741d.e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f39741d;
    }

    static List<Class<?>> c() {
        ArrayList arrayList = new ArrayList();
        try {
            int i11 = v1.f39573c;
            arrayList.add(v1.class);
        } catch (ClassNotFoundException e11) {
            f39740c.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e11);
        }
        try {
            int i12 = j30.k.f41144b;
            arrayList.add(j30.k.class);
        } catch (ClassNotFoundException e12) {
            f39740c.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e12);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private synchronized void e() {
        try {
            this.f39744b.clear();
            for (o oVar : this.f39743a) {
                String strB = oVar.b();
                o oVar2 = this.f39744b.get(strB);
                if (oVar2 == null || oVar2.c() < oVar.c()) {
                    this.f39744b.put(strB, oVar);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized o d(String str) {
        return this.f39744b.get(ct.o.o(str, "policy"));
    }
}
