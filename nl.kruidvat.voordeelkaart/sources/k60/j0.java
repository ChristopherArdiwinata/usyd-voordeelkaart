package k60;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: expandedTypeUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 {

    /* JADX INFO: compiled from: expandedTypeUtils.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43206a;

        static {
            int[] iArr = new int[o60.y.values().length];
            try {
                iArr[o60.y.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f43206a = iArr;
        }
    }

    private static final o60.q a(j2 j2Var, o60.i iVar) {
        return j2Var.T(j2Var.Q0(iVar));
    }

    private static final o60.q b(j2 j2Var, o60.i iVar) {
        o60.i iVarP;
        o60.q qVarA = a(j2Var, iVar);
        if (qVarA != null) {
            return qVarA;
        }
        if (j2Var.m(iVar) && (iVarP = j2Var.p((o60.m) kotlin.collections.u.T0(j2Var.o(iVar)))) != null) {
            return b(j2Var, iVarP);
        }
        return null;
    }

    public static final o60.i c(j2 j2Var, o60.i inlineClassType) {
        kotlin.jvm.internal.s.i(j2Var, "<this>");
        kotlin.jvm.internal.s.i(inlineClassType, "inlineClassType");
        return d(j2Var, inlineClassType, new HashSet());
    }

    private static final o60.i d(j2 j2Var, o60.i iVar, HashSet<o60.p> hashSet) {
        o60.i iVarD;
        o60.p pVarQ0 = j2Var.Q0(iVar);
        if (!hashSet.add(pVarQ0)) {
            return null;
        }
        o60.q qVarT = j2Var.T(pVarQ0);
        if (qVarT != null) {
            o60.i iVarC0 = j2Var.C0(qVarT);
            o60.i iVarD2 = d(j2Var, iVarC0, hashSet);
            if (iVarD2 != null) {
                return ((iVarD2 instanceof o60.k) && j2Var.q((o60.k) iVarD2) && j2Var.P(iVar) && (j2Var.O0(j2Var.Q0(iVarC0)) || ((iVarC0 instanceof o60.k) && j2Var.q((o60.k) iVarC0)))) ? j2Var.k0(iVarC0) : (j2Var.P(iVarD2) || !j2Var.F0(iVar)) ? iVarD2 : j2Var.k0(iVarD2);
            }
            return null;
        }
        if (j2Var.O0(pVarQ0)) {
            o60.i iVarE = e(j2Var, iVar);
            if (iVarE == null || (iVarD = d(j2Var, iVarE, hashSet)) == null) {
                return null;
            }
            if (!j2Var.P(iVar)) {
                return iVarD;
            }
            if (!j2Var.P(iVarD) && (!(iVarD instanceof o60.k) || !j2Var.q((o60.k) iVarD))) {
                return j2Var.k0(iVarD);
            }
        }
        return iVar;
    }

    private static final o60.i e(j2 j2Var, o60.i iVar) {
        List<o60.q> listV0 = j2Var.v0(j2Var.Q0(iVar));
        List<o60.m> listO = j2Var.o(iVar);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listO, 10));
        int i11 = 0;
        for (Object obj : listO) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            o60.i iVarP = j2Var.p((o60.m) obj);
            if (iVarP == null) {
                iVarP = j2Var.C0(listV0.get(i11));
            }
            arrayList.add(iVarP);
            i11 = i12;
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(listV0, 10));
        Iterator<T> it = listV0.iterator();
        while (it.hasNext()) {
            arrayList2.add(j2Var.P0((o60.q) it.next()));
        }
        o60.r rVarM = j2Var.M(kotlin.collections.r0.s(kotlin.collections.u.u1(arrayList2, arrayList)));
        o60.i iVarR0 = j2Var.R0(iVar);
        if (iVarR0 == null) {
            return null;
        }
        o60.q qVarB = b(j2Var, iVarR0);
        return qVarB == null ? j2Var.p0(rVarM, iVarR0) : f(j2Var, iVarR0, j2Var.p0(rVarM, j2Var.C0(qVarB)));
    }

    private static final o60.i f(j2 j2Var, o60.i iVar, o60.i iVar2) {
        o60.i iVarF;
        if (a(j2Var, iVar) != null) {
            return j2Var.P(iVar) ? j2Var.k0(iVar2) : iVar2;
        }
        o60.m mVar = (o60.m) kotlin.collections.u.T0(j2Var.o(iVar));
        if (a.f43206a[j2Var.G(mVar).ordinal()] == 1) {
            iVarF = j2Var.d0();
        } else {
            o60.i iVarP = j2Var.p(mVar);
            kotlin.jvm.internal.s.f(iVarP);
            iVarF = f(j2Var, iVarP, iVar2);
        }
        o60.k kVarG0 = j2Var.G0(iVarF);
        return j2Var.P(iVar) ? j2Var.k0(kVarG0) : kVarG0;
    }
}
