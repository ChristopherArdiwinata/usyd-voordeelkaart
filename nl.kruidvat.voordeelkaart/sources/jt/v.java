package jt;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import wt.c0;
import wt.i0;

/* JADX INFO: compiled from: PrimitiveSet.java */
/* JADX INFO: loaded from: classes4.dex */
public final class v<P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap<d, List<c<P>>> f42703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c<P> f42704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<P> f42705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ut.a f42706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f42707e;

    /* JADX INFO: compiled from: PrimitiveSet.java */
    public static class b<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<P> f42708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ConcurrentMap<d, List<c<P>>> f42709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c<P> f42710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ut.a f42711d;

        private b<P> c(P p11, P p12, c0.c cVar, boolean z11) throws GeneralSecurityException {
            if (this.f42709b == null) {
                throw new IllegalStateException("addPrimitive cannot be called after build");
            }
            if (p11 == null && p12 == null) {
                throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
            }
            if (cVar.V() != wt.z.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            c<P> cVarB = v.b(p11, p12, cVar, this.f42709b);
            if (!z11) {
                return this;
            }
            if (this.f42710c != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.f42710c = cVarB;
            return this;
        }

        public b<P> a(P p11, P p12, c0.c cVar) throws GeneralSecurityException {
            return c(p11, p12, cVar, false);
        }

        public b<P> b(P p11, P p12, c0.c cVar) throws GeneralSecurityException {
            return c(p11, p12, cVar, true);
        }

        public v<P> d() throws GeneralSecurityException {
            ConcurrentMap<d, List<c<P>>> concurrentMap = this.f42709b;
            if (concurrentMap == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            v<P> vVar = new v<>(concurrentMap, this.f42710c, this.f42711d, this.f42708a);
            this.f42709b = null;
            return vVar;
        }

        public b<P> e(ut.a aVar) {
            if (this.f42709b == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.f42711d = aVar;
            return this;
        }

        private b(Class<P> cls) {
            this.f42709b = new ConcurrentHashMap();
            this.f42708a = cls;
            this.f42711d = ut.a.f76478b;
        }
    }

    /* JADX INFO: compiled from: PrimitiveSet.java */
    public static final class c<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final P f42712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final P f42713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f42714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final wt.z f42715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final i0 f42716e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f42717f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f42718g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final g f42719h;

        c(P p11, P p12, byte[] bArr, wt.z zVar, i0 i0Var, int i11, String str, g gVar) {
            this.f42712a = p11;
            this.f42713b = p12;
            this.f42714c = Arrays.copyOf(bArr, bArr.length);
            this.f42715d = zVar;
            this.f42716e = i0Var;
            this.f42717f = i11;
            this.f42718g = str;
            this.f42719h = gVar;
        }

        public P a() {
            return this.f42712a;
        }

        public final byte[] b() {
            byte[] bArr = this.f42714c;
            if (bArr == null) {
                return null;
            }
            return Arrays.copyOf(bArr, bArr.length);
        }

        public g c() {
            return this.f42719h;
        }

        public int d() {
            return this.f42717f;
        }

        public String e() {
            return this.f42718g;
        }

        public i0 f() {
            return this.f42716e;
        }

        public P g() {
            return this.f42713b;
        }

        public wt.z h() {
            return this.f42715d;
        }
    }

    /* JADX INFO: compiled from: PrimitiveSet.java */
    private static class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f42720a;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            byte[] bArr = this.f42720a;
            int length = bArr.length;
            byte[] bArr2 = dVar.f42720a;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            int i11 = 0;
            while (true) {
                byte[] bArr3 = this.f42720a;
                if (i11 >= bArr3.length) {
                    return 0;
                }
                byte b11 = bArr3[i11];
                byte b12 = dVar.f42720a[i11];
                if (b11 != b12) {
                    return b11 - b12;
                }
                i11++;
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return Arrays.equals(this.f42720a, ((d) obj).f42720a);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f42720a);
        }

        public String toString() {
            return xt.k.b(this.f42720a);
        }

        private d(byte[] bArr) {
            this.f42720a = Arrays.copyOf(bArr, bArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <P> c<P> b(P p11, P p12, c0.c cVar, ConcurrentMap<d, List<c<P>>> concurrentMap) throws GeneralSecurityException {
        Integer numValueOf = Integer.valueOf(cVar.T());
        if (cVar.U() == i0.RAW) {
            numValueOf = null;
        }
        c<P> cVar2 = new c<>(p11, p12, jt.d.a(cVar), cVar.V(), cVar.U(), cVar.T(), cVar.S().T(), rt.i.a().d(rt.o.b(cVar.S().T(), cVar.S().U(), cVar.S().S(), cVar.U(), numValueOf), f.a()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar2);
        d dVar = new d(cVar2.b());
        List<c<P>> listPut = concurrentMap.put(dVar, Collections.unmodifiableList(arrayList));
        if (listPut != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(listPut);
            arrayList2.add(cVar2);
            concurrentMap.put(dVar, Collections.unmodifiableList(arrayList2));
        }
        return cVar2;
    }

    public static <P> b<P> j(Class<P> cls) {
        return new b<>(cls);
    }

    public Collection<List<c<P>>> c() {
        return this.f42703a.values();
    }

    public ut.a d() {
        return this.f42706d;
    }

    public c<P> e() {
        return this.f42704b;
    }

    public List<c<P>> f(byte[] bArr) {
        List<c<P>> list = this.f42703a.get(new d(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public Class<P> g() {
        return this.f42705c;
    }

    public List<c<P>> h() {
        return f(jt.d.f42678a);
    }

    public boolean i() {
        return !this.f42706d.b().isEmpty();
    }

    private v(ConcurrentMap<d, List<c<P>>> concurrentMap, c<P> cVar, ut.a aVar, Class<P> cls) {
        this.f42703a = concurrentMap;
        this.f42704b = cVar;
        this.f42705c = cls;
        this.f42706d = aVar;
        this.f42707e = false;
    }
}
