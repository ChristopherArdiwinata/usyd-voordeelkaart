package dp;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import ro.a0;
import ro.n;
import ro.u;

/* JADX INFO: compiled from: InternalNodeMapper.java */
/* JADX INFO: loaded from: classes4.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ap.a f24414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u f24415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u f24416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ro.t f24417d;

    /* JADX INFO: compiled from: InternalNodeMapper.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<?>[] f24418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f24419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24420c;

        public Iterator<?> a() {
            int i11 = this.f24419b;
            if (i11 == 0) {
                return null;
            }
            Iterator<?>[] itArr = this.f24418a;
            int i12 = i11 - 1;
            this.f24419b = i12;
            return itArr[i12];
        }

        public void b(Iterator<?> it) {
            int i11 = this.f24419b;
            int i12 = this.f24420c;
            if (i11 < i12) {
                Iterator<?>[] itArr = this.f24418a;
                this.f24419b = i11 + 1;
                itArr[i11] = it;
                return;
            }
            if (this.f24418a == null) {
                this.f24420c = 10;
                this.f24418a = new Iterator[10];
            } else {
                int iMin = i12 + Math.min(4000, Math.max(20, i12 >> 1));
                this.f24420c = iMin;
                this.f24418a = (Iterator[]) Arrays.copyOf(this.f24418a, iMin);
            }
            Iterator<?>[] itArr2 = this.f24418a;
            int i13 = this.f24419b;
            this.f24419b = i13 + 1;
            itArr2[i13] = it;
        }
    }

    /* JADX INFO: compiled from: InternalNodeMapper.java */
    protected static class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final dp.b f24421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected a0 f24422b;

        public b(dp.b bVar) {
            this.f24421a = bVar;
        }

        @Override // ro.n
        public void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
            this.f24422b = a0Var;
            f(eVar, this.f24421a);
        }

        @Override // ro.n
        public void b(com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
            a(eVar, a0Var);
        }

        protected void d(com.fasterxml.jackson.core.e eVar, a aVar, Iterator<?> it) throws IOException {
            ro.m mVar;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) next;
                        eVar.U1((String) entry.getKey());
                        mVar = (ro.m) entry.getValue();
                    } else {
                        mVar = (ro.m) next;
                    }
                    if (mVar instanceof q) {
                        aVar.b(it);
                        it = mVar.f();
                        eVar.t2(mVar, mVar.size());
                    } else if (mVar instanceof dp.a) {
                        aVar.b(it);
                        it = mVar.d();
                        eVar.q2(mVar, mVar.size());
                    } else if (mVar instanceof r) {
                        try {
                            mVar.a(eVar, this.f24422b);
                        } catch (IOException | RuntimeException e11) {
                            eVar.v2(String.format("[ERROR: (%s) %s]", e11.getClass().getName(), e11.getMessage()));
                        }
                    } else {
                        mVar.a(eVar, this.f24422b);
                    }
                } else {
                    if (eVar.S().g()) {
                        eVar.d1();
                    } else {
                        eVar.R1();
                    }
                    it = aVar.a();
                    if (it == null) {
                        return;
                    }
                }
            }
        }

        protected void f(com.fasterxml.jackson.core.e eVar, ro.m mVar) throws IOException {
            if (mVar instanceof q) {
                eVar.t2(this, mVar.size());
                d(eVar, new a(), mVar.f());
            } else if (!(mVar instanceof dp.a)) {
                mVar.a(eVar, this.f24422b);
            } else {
                eVar.q2(this, mVar.size());
                d(eVar, new a(), mVar.d());
            }
        }
    }

    static {
        ap.a aVar = new ap.a();
        f24414a = aVar;
        f24415b = aVar.x();
        f24416c = aVar.x().i();
        f24417d = aVar.u(ro.m.class);
    }

    private static ro.n a(dp.b bVar) {
        return new b(bVar);
    }

    public static String b(dp.b bVar) {
        try {
            return f24415b.j(a(bVar));
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }
}
