package j30;

import dt.d0;
import io.grpc.internal.v1;
import io.grpc.n;
import io.grpc.o;
import io.grpc.x;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MultiChildLoadBalancer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g extends n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Logger f41044l = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n.e f41046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f41047i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected c30.n f41049k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Object, c> f41045g = new LinkedHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final o f41048j = new v1();

    /* JADX INFO: compiled from: MultiChildLoadBalancer.java */
    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x f41050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<c> f41051b;

        public b(x xVar, List<c> list) {
            this.f41050a = xVar;
            this.f41051b = list;
        }
    }

    /* JADX INFO: compiled from: MultiChildLoadBalancer.java */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f41052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n.h f41053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f41054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e f41055d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final o f41056e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c30.n f41057f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private n.j f41058g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f41059h;

        /* JADX INFO: compiled from: MultiChildLoadBalancer.java */
        private final class a extends j30.c {
            private a() {
            }

            @Override // j30.c, io.grpc.n.e
            public void f(c30.n nVar, n.j jVar) {
                if (g.this.f41045g.containsKey(c.this.f41052a)) {
                    c.this.f41057f = nVar;
                    c.this.f41058g = jVar;
                    if (c.this.f41059h) {
                        return;
                    }
                    g gVar = g.this;
                    if (gVar.f41047i) {
                        return;
                    }
                    if (nVar == c30.n.IDLE && gVar.v()) {
                        c.this.f41055d.e();
                    }
                    g.this.x();
                }
            }

            @Override // j30.c
            protected n.e g() {
                return g.this.f41046h;
            }
        }

        public c(g gVar, Object obj, o oVar, Object obj2, n.j jVar) {
            this(obj, oVar, obj2, jVar, null, false);
        }

        protected void h() {
            if (this.f41059h) {
                return;
            }
            g.this.f41045g.remove(this.f41052a);
            this.f41059h = true;
            g.f41044l.log(Level.FINE, "Child balancer {0} deactivated", this.f41052a);
        }

        Object i() {
            return this.f41054c;
        }

        public n.j j() {
            return this.f41058g;
        }

        public c30.n k() {
            return this.f41057f;
        }

        public o l() {
            return this.f41056e;
        }

        public boolean m() {
            return this.f41059h;
        }

        protected void n(o oVar) {
            this.f41059h = false;
        }

        protected void o(n.h hVar) {
            ct.o.o(hVar, "Missing address list for child");
            this.f41053b = hVar;
        }

        protected void p() {
            this.f41055d.f();
            this.f41057f = c30.n.SHUTDOWN;
            g.f41044l.log(Level.FINE, "Child balancer {0} deleted", this.f41052a);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Address = ");
            sb2.append(this.f41052a);
            sb2.append(", state = ");
            sb2.append(this.f41057f);
            sb2.append(", picker type: ");
            sb2.append(this.f41058g.getClass());
            sb2.append(", lb: ");
            sb2.append(this.f41055d.g().getClass());
            sb2.append(this.f41059h ? ", deactivated" : "");
            return sb2.toString();
        }

        public c(Object obj, o oVar, Object obj2, n.j jVar, n.h hVar, boolean z11) {
            this.f41052a = obj;
            this.f41056e = oVar;
            this.f41059h = z11;
            this.f41058g = jVar;
            this.f41054c = obj2;
            e eVar = new e(new a());
            this.f41055d = eVar;
            this.f41057f = z11 ? c30.n.IDLE : c30.n.CONNECTING;
            this.f41053b = hVar;
            if (z11) {
                return;
            }
            eVar.r(oVar);
        }
    }

    /* JADX INFO: compiled from: MultiChildLoadBalancer.java */
    protected static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f41062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f41063b;

        public d(io.grpc.e eVar) {
            ct.o.o(eVar, "eag");
            this.f41062a = new String[eVar.a().size()];
            Iterator<SocketAddress> it = eVar.a().iterator();
            int i11 = 0;
            while (it.hasNext()) {
                this.f41062a[i11] = it.next().toString();
                i11++;
            }
            Arrays.sort(this.f41062a);
            this.f41063b = Arrays.hashCode(this.f41062a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (dVar.f41063b == this.f41063b) {
                String[] strArr = dVar.f41062a;
                int length = strArr.length;
                String[] strArr2 = this.f41062a;
                if (length == strArr2.length) {
                    return Arrays.equals(strArr, strArr2);
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f41063b;
        }

        public String toString() {
            return Arrays.toString(this.f41062a);
        }
    }

    protected g(n.e eVar) {
        this.f41046h = (n.e) ct.o.o(eVar, "helper");
        f41044l.log(Level.FINE, "Created");
    }

    protected static c30.n k(c30.n nVar, c30.n nVar2) {
        if (nVar == null) {
            return nVar2;
        }
        c30.n nVar3 = c30.n.READY;
        return (nVar == nVar3 || nVar2 == nVar3 || nVar == (nVar3 = c30.n.CONNECTING) || nVar2 == nVar3 || nVar == (nVar3 = c30.n.IDLE) || nVar2 == nVar3) ? nVar3 : nVar;
    }

    @Override // io.grpc.n
    public x a(n.h hVar) {
        try {
            this.f41047i = true;
            b bVarG = g(hVar);
            if (!bVarG.f41050a.o()) {
                return bVarG.f41050a;
            }
            x();
            w(bVarG.f41051b);
            return bVarG.f41050a;
        } finally {
            this.f41047i = false;
        }
    }

    @Override // io.grpc.n
    public void c(x xVar) {
        if (this.f41049k != c30.n.READY) {
            this.f41046h.f(c30.n.TRANSIENT_FAILURE, p(xVar));
        }
    }

    @Override // io.grpc.n
    public void f() {
        f41044l.log(Level.FINE, "Shutdown");
        Iterator<c> it = this.f41045g.values().iterator();
        while (it.hasNext()) {
            it.next().p();
        }
        this.f41045g.clear();
    }

    protected b g(n.h hVar) {
        f41044l.log(Level.FINE, "Received resolution result: {0}", hVar);
        Map<Object, c> mapL = l(hVar);
        if (mapL.isEmpty()) {
            x xVarQ = x.f39811t.q("NameResolver returned no usable address. " + hVar);
            c(xVarQ);
            return new b(xVarQ, null);
        }
        for (Map.Entry<Object, c> entry : mapL.entrySet()) {
            Object key = entry.getKey();
            o oVarL = entry.getValue().l();
            Object objI = entry.getValue().i();
            if (this.f41045g.containsKey(key)) {
                c cVar = this.f41045g.get(key);
                if (cVar.m() && u()) {
                    cVar.n(oVarL);
                }
            } else {
                this.f41045g.put(key, entry.getValue());
            }
            c cVar2 = this.f41045g.get(key);
            n.h hVarN = n(key, hVar, objI);
            this.f41045g.get(key).o(hVarN);
            if (!cVar2.f41059h) {
                cVar2.f41055d.d(hVarN);
            }
        }
        ArrayList arrayList = new ArrayList();
        d0 it = dt.k.n(this.f41045g.keySet()).iterator();
        while (it.hasNext()) {
            E next = it.next();
            if (!mapL.containsKey(next)) {
                c cVar3 = this.f41045g.get(next);
                cVar3.h();
                arrayList.add(cVar3);
            }
        }
        return new b(x.f39796e, arrayList);
    }

    protected Map<Object, c> l(n.h hVar) {
        HashMap map = new HashMap();
        Iterator<io.grpc.e> it = hVar.a().iterator();
        while (it.hasNext()) {
            d dVar = new d(it.next());
            c cVar = this.f41045g.get(dVar);
            if (cVar != null) {
                map.put(dVar, cVar);
            } else {
                map.put(dVar, m(dVar, null, r(), hVar));
            }
        }
        return map;
    }

    protected c m(Object obj, Object obj2, n.j jVar, n.h hVar) {
        return new c(this, obj, this.f41048j, obj2, jVar);
    }

    protected n.h n(Object obj, n.h hVar, Object obj2) {
        d dVar;
        io.grpc.e next;
        if (obj instanceof io.grpc.e) {
            dVar = new d((io.grpc.e) obj);
        } else {
            ct.o.e(obj instanceof d, "key is wrong type");
            dVar = (d) obj;
        }
        Iterator<io.grpc.e> it = hVar.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (dVar.equals(new d(next))) {
                break;
            }
        }
        ct.o.o(next, obj + " no longer present in load balancer children");
        return hVar.e().b(Collections.singletonList(next)).c(io.grpc.a.c().d(n.f39664e, Boolean.TRUE).a()).d(obj2).a();
    }

    protected Collection<c> o() {
        return this.f41045g.values();
    }

    protected n.j p(x xVar) {
        return new n.d(n.f.f(xVar));
    }

    protected n.e q() {
        return this.f41046h;
    }

    protected n.j r() {
        return new n.d(n.f.g());
    }

    protected List<c> s() {
        ArrayList arrayList = new ArrayList();
        for (c cVar : o()) {
            if (!cVar.m() && cVar.k() == c30.n.READY) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    protected abstract n.j t(Map<Object, n.j> map);

    protected boolean u() {
        return true;
    }

    protected boolean v() {
        return true;
    }

    protected void w(List<c> list) {
        Iterator<c> it = list.iterator();
        while (it.hasNext()) {
            it.next().p();
        }
    }

    protected void x() {
        HashMap map = new HashMap();
        c30.n nVarK = null;
        for (c cVar : o()) {
            if (!cVar.f41059h) {
                map.put(cVar.f41052a, cVar.f41058g);
                nVarK = k(nVarK, cVar.f41057f);
            }
        }
        if (nVarK != null) {
            this.f41046h.f(nVarK, t(map));
            this.f41049k = nVarK;
        }
    }
}
