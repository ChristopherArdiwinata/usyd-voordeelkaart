package k60;

/* JADX INFO: compiled from: ClassifierBasedTypeConstructor.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f43276a;

    private final boolean c(p40.h hVar) {
        return (m60.l.m(hVar) || w50.i.E(hVar)) ? false : true;
    }

    protected final boolean b(p40.h first, p40.h second) {
        kotlin.jvm.internal.s.i(first, "first");
        kotlin.jvm.internal.s.i(second, "second");
        if (!kotlin.jvm.internal.s.e(first.getName(), second.getName())) {
            return false;
        }
        p40.m mVarB = first.b();
        for (p40.m mVarB2 = second.b(); mVarB != null && mVarB2 != null; mVarB2 = mVarB2.b()) {
            if (mVarB instanceof p40.h0) {
                return mVarB2 instanceof p40.h0;
            }
            if (mVarB2 instanceof p40.h0) {
                return false;
            }
            if (mVarB instanceof p40.n0) {
                return (mVarB2 instanceof p40.n0) && kotlin.jvm.internal.s.e(((p40.n0) mVarB).e(), ((p40.n0) mVarB2).e());
            }
            if ((mVarB2 instanceof p40.n0) || !kotlin.jvm.internal.s.e(mVarB.getName(), mVarB2.getName())) {
                return false;
            }
            mVarB = mVarB.b();
        }
        return true;
    }

    protected abstract boolean d(p40.h hVar);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1) || obj.hashCode() != hashCode()) {
            return false;
        }
        x1 x1Var = (x1) obj;
        if (x1Var.getParameters().size() != getParameters().size()) {
            return false;
        }
        p40.h hVarH = h();
        p40.h hVarH2 = x1Var.h();
        if (hVarH2 != null && c(hVarH) && c(hVarH2)) {
            return d(hVarH2);
        }
        return false;
    }

    @Override // k60.x1
    public abstract p40.h h();

    public int hashCode() {
        int i11 = this.f43276a;
        if (i11 != 0) {
            return i11;
        }
        p40.h hVarH = h();
        int iHashCode = c(hVarH) ? w50.i.m(hVarH).hashCode() : System.identityHashCode(this);
        this.f43276a = iHashCode;
        return iHashCode;
    }
}
