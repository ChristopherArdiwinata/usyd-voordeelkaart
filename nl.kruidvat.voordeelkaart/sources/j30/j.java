package j30;

import ct.o;
import io.grpc.n;
import j30.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: RoundRobinLoadBalancer.java */
/* JADX INFO: loaded from: classes5.dex */
public class j extends g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicInteger f41139m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected n.j f41140n;

    /* JADX INFO: compiled from: RoundRobinLoadBalancer.java */
    static final class a extends n.j {
        a() {
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            return n.f.g();
        }

        public boolean equals(Object obj) {
            return obj instanceof a;
        }

        public int hashCode() {
            return a.class.hashCode();
        }
    }

    /* JADX INFO: compiled from: RoundRobinLoadBalancer.java */
    static class b extends n.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<n.j> f41141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicInteger f41142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f41143c;

        public b(List<n.j> list, AtomicInteger atomicInteger) {
            o.e(!list.isEmpty(), "empty list");
            this.f41141a = list;
            this.f41142b = (AtomicInteger) o.o(atomicInteger, "index");
            Iterator<n.j> it = list.iterator();
            int iHashCode = 0;
            while (it.hasNext()) {
                iHashCode += it.next().hashCode();
            }
            this.f41143c = iHashCode;
        }

        private int c() {
            return (this.f41142b.getAndIncrement() & Integer.MAX_VALUE) % this.f41141a.size();
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            return this.f41141a.get(c()).a(gVar);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (bVar == this) {
                return true;
            }
            return this.f41143c == bVar.f41143c && this.f41142b == bVar.f41142b && this.f41141a.size() == bVar.f41141a.size() && new HashSet(this.f41141a).containsAll(bVar.f41141a);
        }

        public int hashCode() {
            return this.f41143c;
        }

        public String toString() {
            return ct.i.b(b.class).d("subchannelPickers", this.f41141a).toString();
        }
    }

    public j(n.e eVar) {
        super(eVar);
        this.f41139m = new AtomicInteger(new Random().nextInt());
        this.f41140n = new a();
    }

    private void z(c30.n nVar, n.j jVar) {
        if (nVar == this.f41049k && jVar.equals(this.f41140n)) {
            return;
        }
        q().f(nVar, jVar);
        this.f41049k = nVar;
        this.f41140n = jVar;
    }

    @Override // j30.g
    protected n.j t(Map<Object, n.j> map) {
        throw new UnsupportedOperationException();
    }

    @Override // j30.g
    protected void x() {
        List<g.c> listS = s();
        if (!listS.isEmpty()) {
            z(c30.n.READY, y(listS));
            return;
        }
        Iterator<g.c> it = o().iterator();
        while (it.hasNext()) {
            c30.n nVarK = it.next().k();
            c30.n nVar = c30.n.CONNECTING;
            if (nVarK == nVar || nVarK == c30.n.IDLE) {
                z(nVar, new a());
                return;
            }
        }
        z(c30.n.TRANSIENT_FAILURE, y(o()));
    }

    protected n.j y(Collection<g.c> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<g.c> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().j());
        }
        return new b(arrayList, this.f41139m);
    }
}
