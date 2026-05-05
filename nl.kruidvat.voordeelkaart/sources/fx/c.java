package fx;

import com.google.android.gms.maps.model.LatLng;
import ex.b;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import mx.a;

/* JADX INFO: compiled from: NonHierarchicalDistanceBasedAlgorithm.java */
/* JADX INFO: loaded from: classes4.dex */
public class c<T extends ex.b> extends fx.a<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final lx.b f30753e = new lx.b(1.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30754b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection<b<T>> f30755c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final mx.a<b<T>> f30756d = new mx.a<>(0.0d, 1.0d, 0.0d, 1.0d);

    /* JADX INFO: compiled from: NonHierarchicalDistanceBasedAlgorithm.java */
    protected static class b<T extends ex.b> implements a.InterfaceC0751a, ex.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f30757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kx.b f30758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final LatLng f30759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Set<T> f30760d;

        @Override // ex.a
        public int a() {
            return 1;
        }

        @Override // mx.a.InterfaceC0751a
        public kx.b c() {
            return this.f30758b;
        }

        @Override // ex.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Set<T> b() {
            return this.f30760d;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return ((b) obj).f30757a.equals(this.f30757a);
            }
            return false;
        }

        @Override // ex.a
        public LatLng getPosition() {
            return this.f30759c;
        }

        public int hashCode() {
            return this.f30757a.hashCode();
        }

        private b(T t11) {
            this.f30757a = t11;
            LatLng position = t11.getPosition();
            this.f30759c = position;
            this.f30758b = c.f30753e.b(position);
            this.f30760d = Collections.singleton(t11);
        }
    }

    private kx.a j(kx.b bVar, double d11) {
        double d12 = d11 / 2.0d;
        double d13 = bVar.f45638a;
        double d14 = bVar.f45639b;
        return new kx.a(d13 - d12, d13 + d12, d14 - d12, d14 + d12);
    }

    private double k(kx.b bVar, kx.b bVar2) {
        double d11 = bVar.f45638a;
        double d12 = bVar2.f45638a;
        double d13 = (d11 - d12) * (d11 - d12);
        double d14 = bVar.f45639b;
        double d15 = bVar2.f45639b;
        return d13 + ((d14 - d15) * (d14 - d15));
    }

    @Override // fx.b
    public Collection<T> b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.f30756d) {
            try {
                Iterator<b<T>> it = this.f30755c.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((b) it.next()).f30757a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return linkedHashSet;
    }

    @Override // fx.b
    public boolean c(Collection<T> collection) {
        Iterator<T> it = collection.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (i(it.next())) {
                z11 = true;
            }
        }
        return z11;
    }

    @Override // fx.b
    public void d() {
        synchronized (this.f30756d) {
            this.f30755c.clear();
            this.f30756d.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fx.b
    public Set<? extends ex.a<T>> f(float f11) {
        double dPow = (((double) this.f30754b) / Math.pow(2.0d, (int) f11)) / 256.0d;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.f30756d) {
            try {
                Iterator<b<T>> it = l(this.f30756d, f11).iterator();
                while (it.hasNext()) {
                    b<T> next = it.next();
                    if (!hashSet.contains(next)) {
                        Collection<T> collectionD = this.f30756d.d(j(next.c(), dPow));
                        if (collectionD.size() == 1) {
                            hashSet2.add(next);
                            hashSet.add(next);
                            map.put(next, Double.valueOf(0.0d));
                        } else {
                            h hVar = new h(((b) next).f30757a.getPosition());
                            hashSet2.add(hVar);
                            for (T t11 : collectionD) {
                                Double d11 = (Double) map.get(t11);
                                Iterator<b<T>> it2 = it;
                                double dK = k(t11.c(), next.c());
                                if (d11 == null) {
                                    map.put(t11, Double.valueOf(dK));
                                    hVar.c(t11.f30757a);
                                    map2.put(t11, hVar);
                                } else if (d11.doubleValue() >= dK) {
                                    ((h) map2.get(t11)).d(t11.f30757a);
                                    map.put(t11, Double.valueOf(dK));
                                    hVar.c(t11.f30757a);
                                    map2.put(t11, hVar);
                                }
                                it = it2;
                            }
                            hashSet.addAll(collectionD);
                            it = it;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hashSet2;
    }

    @Override // fx.b
    public int g() {
        return this.f30754b;
    }

    public boolean i(T t11) {
        boolean zAdd;
        b<T> bVar = new b<>(t11);
        synchronized (this.f30756d) {
            try {
                zAdd = this.f30755c.add(bVar);
                if (zAdd) {
                    this.f30756d.a(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zAdd;
    }

    protected Collection<b<T>> l(mx.a<b<T>> aVar, float f11) {
        return this.f30755c;
    }
}
