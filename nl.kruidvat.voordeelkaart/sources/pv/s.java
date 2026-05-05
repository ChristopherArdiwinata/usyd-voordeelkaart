package pv;

import androidx.annotation.NonNull;
import cx.q;
import cx.x;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ObjectValue.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f61975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile x f61976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x f61977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, Object> f61978d;

    public s(x xVar) {
        this.f61975a = new Object();
        this.f61978d = new HashMap();
        vv.b.c(xVar.E0(), "ObjectValues should be backed by a MapValue", new Object[0]);
        vv.b.c(!u.c(xVar), "ServerTimestamps should not be used as an ObjectValue", new Object[0]);
        this.f61976b = xVar;
    }

    private static cx.q a(x xVar, q qVar, Map<String, Object> map) {
        x xVarI = i(xVar, qVar);
        q.b builder = w.R(xVarI) ? xVarI.w0().toBuilder() : cx.q.j0();
        boolean z11 = false;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                cx.q qVarA = a(xVar, qVar.a(key), (Map) value);
                if (qVarA != null) {
                    builder.D(key, x.I0().M(qVarA).build());
                    z11 = true;
                }
            } else {
                if (value instanceof x) {
                    builder.D(key, (x) value);
                } else if (builder.B(key)) {
                    vv.b.c(value == null, "Expected entry to be a Map, a Value or null", new Object[0]);
                    builder.E(key);
                }
                z11 = true;
            }
        }
        if (z11) {
            return builder.build();
        }
        return null;
    }

    private x b() {
        x xVarBuild;
        cx.q qVarA;
        x xVar = this.f61976b;
        if (xVar != null) {
            return xVar;
        }
        synchronized (this.f61975a) {
            try {
                xVarBuild = this.f61976b;
                if (xVarBuild == null) {
                    xVarBuild = (this.f61978d.isEmpty() || (qVarA = a(this.f61977c, q.f61967e, this.f61978d)) == null) ? this.f61977c : x.I0().M(qVarA).build();
                    this.f61976b = xVarBuild;
                    this.f61977c = null;
                    this.f61978d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xVarBuild;
    }

    private qv.d e(cx.q qVar) {
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, x> entry : qVar.d0().entrySet()) {
            q qVarW = q.w(entry.getKey());
            if (w.R(entry.getValue())) {
                Set<q> setC = e(entry.getValue().w0()).c();
                if (setC.isEmpty()) {
                    hashSet.add(qVarW);
                } else {
                    Iterator<q> it = setC.iterator();
                    while (it.hasNext()) {
                        hashSet.add(qVarW.b(it.next()));
                    }
                }
            } else {
                hashSet.add(qVarW);
            }
        }
        return qv.d.b(hashSet);
    }

    private static x i(x xVar, q qVar) {
        if (qVar.isEmpty()) {
            return xVar;
        }
        for (int i11 = 0; i11 < qVar.p() - 1; i11++) {
            xVar = xVar.w0().e0(qVar.m(i11), null);
            if (!w.R(xVar)) {
                return null;
            }
        }
        return xVar.w0().e0(qVar.l(), null);
    }

    public static s j(Map<String, x> map) {
        return new s(w.I(map));
    }

    private static void p(Map<String, Object> map, q qVar, x xVar) {
        Map<String, Object> map2;
        for (int i11 = 0; i11 < qVar.p() - 1; i11++) {
            String strM = qVar.m(i11);
            Object obj = map.get(strM);
            if (obj instanceof Map) {
                map2 = (Map) obj;
            } else {
                if (obj instanceof x) {
                    x xVar2 = (x) obj;
                    if (xVar2.E0()) {
                        HashMap map3 = new HashMap(xVar2.w0().d0());
                        map.put(strM, map3);
                        map = map3;
                    }
                }
                map2 = new HashMap<>();
                map.put(strM, map2);
            }
            map = map2;
        }
        map.put(qVar.l(), xVar);
    }

    private void q(q qVar, x xVar) {
        synchronized (this.f61975a) {
            try {
                if (this.f61976b != null) {
                    this.f61977c = this.f61976b;
                    this.f61976b = null;
                }
                p(this.f61978d, qVar, xVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public s clone() {
        return new s(b());
    }

    public void d(q qVar) {
        vv.b.c(!qVar.isEmpty(), "Cannot delete field for empty path on ObjectValue", new Object[0]);
        q(qVar, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return b().equals(((s) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return b().hashCode();
    }

    public x k(q qVar) {
        return i(b(), qVar);
    }

    public qv.d l() {
        return e(b().w0());
    }

    public Map<String, x> m() {
        return b().w0().d0();
    }

    public void n(q qVar, x xVar) {
        vv.b.c(!qVar.isEmpty(), "Cannot set field for empty path on ObjectValue", new Object[0]);
        q(qVar, xVar);
    }

    public void o(Map<q, x> map) {
        for (Map.Entry<q, x> entry : map.entrySet()) {
            q key = entry.getKey();
            if (entry.getValue() == null) {
                d(key);
            } else {
                n(key, entry.getValue());
            }
        }
    }

    @NonNull
    public String toString() {
        return "ObjectValue{internalValue=" + w.c(b()) + '}';
    }

    public s() {
        this(x.I0().M(cx.q.Z()).build());
    }
}
