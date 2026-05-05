package k60;

/* JADX INFO: compiled from: AbstractStrictEqualityTypeChecker.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f43164a = new d();

    private d() {
    }

    private final boolean a(o60.s sVar, o60.j jVar, o60.j jVar2) {
        if (sVar.U(jVar) != sVar.U(jVar2) || sVar.F0(jVar) != sVar.F0(jVar2) || sVar.w(jVar) != sVar.w(jVar2) || !sVar.I(sVar.c(jVar), sVar.c(jVar2))) {
            return false;
        }
        if (sVar.l(jVar, jVar2)) {
            return true;
        }
        int iU = sVar.U(jVar);
        for (int i11 = 0; i11 < iU; i11++) {
            o60.m mVarH = sVar.H(jVar, i11);
            o60.m mVarH2 = sVar.H(jVar2, i11);
            if (sVar.e(mVarH) != sVar.e(mVarH2)) {
                return false;
            }
            if (!sVar.e(mVarH)) {
                if (sVar.G(mVarH) != sVar.G(mVarH2)) {
                    return false;
                }
                o60.i iVarP = sVar.p(mVarH);
                kotlin.jvm.internal.s.f(iVarP);
                o60.i iVarP2 = sVar.p(mVarH2);
                kotlin.jvm.internal.s.f(iVarP2);
                if (!c(sVar, iVarP, iVarP2)) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean c(o60.s sVar, o60.i iVar, o60.i iVar2) {
        if (iVar == iVar2) {
            return true;
        }
        o60.j jVarA = sVar.a(iVar);
        o60.j jVarA2 = sVar.a(iVar2);
        if (jVarA != null && jVarA2 != null) {
            return a(sVar, jVarA, jVarA2);
        }
        o60.g gVarL0 = sVar.L0(iVar);
        o60.g gVarL02 = sVar.L0(iVar2);
        return gVarL0 != null && gVarL02 != null && a(sVar, sVar.i(gVarL0), sVar.i(gVarL02)) && a(sVar, sVar.g(gVarL0), sVar.g(gVarL02));
    }

    public final boolean b(o60.s context, o60.i a11, o60.i b11) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(a11, "a");
        kotlin.jvm.internal.s.i(b11, "b");
        return c(context, a11, b11);
    }
}
