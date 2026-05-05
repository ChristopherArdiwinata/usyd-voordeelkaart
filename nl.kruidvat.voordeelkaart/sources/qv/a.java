package qv;

import com.google.firebase.Timestamp;
import cx.a;
import cx.x;
import java.util.Collections;
import java.util.List;
import pv.w;

/* JADX INFO: compiled from: ArrayTransformOperation.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<x> f63787a;

    /* JADX INFO: renamed from: qv.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayTransformOperation.java */
    public static class C0989a extends a {
        public C0989a(List<x> list) {
            super(list);
        }

        @Override // qv.a
        protected x d(x xVar) {
            a.b bVarE = a.e(xVar);
            for (x xVar2 : f()) {
                int i11 = 0;
                while (i11 < bVarE.E()) {
                    if (bVarE.D(i11).equals(xVar2)) {
                        bVarE.F(i11);
                    } else {
                        i11++;
                    }
                }
            }
            return x.I0().B(bVarE).build();
        }
    }

    /* JADX INFO: compiled from: ArrayTransformOperation.java */
    public static class b extends a {
        public b(List<x> list) {
            super(list);
        }

        @Override // qv.a
        protected x d(x xVar) {
            a.b bVarE = a.e(xVar);
            for (x xVar2 : f()) {
                if (!w.s(bVarE, xVar2)) {
                    bVarE.C(xVar2);
                }
            }
            return x.I0().B(bVarE).build();
        }
    }

    a(List<x> list) {
        this.f63787a = Collections.unmodifiableList(list);
    }

    static a.b e(x xVar) {
        return w.O(xVar) ? xVar.n0().toBuilder() : cx.a.j0();
    }

    @Override // qv.p
    public x a(x xVar, x xVar2) {
        return d(xVar);
    }

    @Override // qv.p
    public x b(x xVar, Timestamp timestamp) {
        return d(xVar);
    }

    @Override // qv.p
    public x c(x xVar) {
        return null;
    }

    protected abstract x d(x xVar);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f63787a.equals(((a) obj).f63787a);
    }

    public List<x> f() {
        return this.f63787a;
    }

    public int hashCode() {
        return (getClass().hashCode() * 31) + this.f63787a.hashCode();
    }
}
