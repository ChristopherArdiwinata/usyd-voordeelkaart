package fp;

import ip.d0;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: ReadOnlyClassToSerializerMap.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a[] f30603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30605c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReadOnlyClassToSerializerMap.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ro.o<Object> f30606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f30607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final Class<?> f30608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final ro.k f30609d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final boolean f30610e;

        public a(a aVar, d0 d0Var, ro.o<Object> oVar) {
            this.f30607b = aVar;
            this.f30606a = oVar;
            this.f30610e = d0Var.c();
            this.f30608c = d0Var.a();
            this.f30609d = d0Var.b();
        }

        public boolean a(Class<?> cls) {
            return this.f30608c == cls && this.f30610e;
        }

        public boolean b(ro.k kVar) {
            return this.f30610e && kVar.equals(this.f30609d);
        }

        public boolean c(Class<?> cls) {
            return this.f30608c == cls && !this.f30610e;
        }

        public boolean d(ro.k kVar) {
            return !this.f30610e && kVar.equals(this.f30609d);
        }
    }

    public m(ip.p<d0, ro.o<Object>> pVar) {
        int iB = b(pVar.c());
        this.f30604b = iB;
        this.f30605c = iB - 1;
        final a[] aVarArr = new a[iB];
        pVar.a(new BiConsumer() { // from class: fp.l
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                m.a(this.f30601a, aVarArr, (d0) obj, (ro.o) obj2);
            }
        });
        this.f30603a = aVarArr;
    }

    public static /* synthetic */ void a(m mVar, a[] aVarArr, d0 d0Var, ro.o oVar) {
        mVar.getClass();
        int iHashCode = mVar.f30605c & d0Var.hashCode();
        aVarArr[iHashCode] = new a(aVarArr[iHashCode], d0Var, oVar);
    }

    private static final int b(int i11) {
        int i12 = 8;
        while (i12 < (i11 <= 64 ? i11 + i11 : i11 + (i11 >> 2))) {
            i12 += i12;
        }
        return i12;
    }

    public static m c(ip.p<d0, ro.o<Object>> pVar) {
        return new m(pVar);
    }

    public ro.o<Object> d(Class<?> cls) {
        a aVar = this.f30603a[d0.d(cls) & this.f30605c];
        if (aVar == null) {
            return null;
        }
        if (aVar.a(cls)) {
            return aVar.f30606a;
        }
        do {
            aVar = aVar.f30607b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.a(cls));
        return aVar.f30606a;
    }

    public ro.o<Object> e(ro.k kVar) {
        a aVar = this.f30603a[d0.e(kVar) & this.f30605c];
        if (aVar == null) {
            return null;
        }
        if (aVar.b(kVar)) {
            return aVar.f30606a;
        }
        do {
            aVar = aVar.f30607b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.b(kVar));
        return aVar.f30606a;
    }

    public ro.o<Object> f(Class<?> cls) {
        a aVar = this.f30603a[d0.f(cls) & this.f30605c];
        if (aVar == null) {
            return null;
        }
        if (aVar.c(cls)) {
            return aVar.f30606a;
        }
        do {
            aVar = aVar.f30607b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.c(cls));
        return aVar.f30606a;
    }

    public ro.o<Object> g(ro.k kVar) {
        a aVar = this.f30603a[d0.g(kVar) & this.f30605c];
        if (aVar == null) {
            return null;
        }
        if (aVar.d(kVar)) {
            return aVar.f30606a;
        }
        do {
            aVar = aVar.f30607b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.d(kVar));
        return aVar.f30606a;
    }
}
