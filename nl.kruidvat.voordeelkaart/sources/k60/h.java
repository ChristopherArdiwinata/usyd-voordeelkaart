package k60;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k60.w1;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f43192a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f43193b;

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43195b;

        static {
            int[] iArr = new int[o60.y.values().length];
            try {
                iArr[o60.y.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o60.y.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o60.y.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43194a = iArr;
            int[] iArr2 = new int[w1.b.values().length];
            try {
                iArr2[w1.b.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[w1.b.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[w1.b.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f43195b = iArr2;
        }
    }

    private h() {
    }

    private final boolean A(o60.s sVar, o60.i iVar, o60.i iVar2, o60.p pVar) {
        o60.q qVarN;
        o60.j jVarE = o60.t.e(sVar, iVar);
        if (jVarE instanceof o60.d) {
            o60.d dVar = (o60.d) jVarE;
            if (o60.t.J(sVar, dVar) || !o60.t.L(sVar, o60.t.V(sVar, o60.t.Y(sVar, dVar))) || o60.t.g(sVar, dVar) != o60.b.FOR_SUBTYPING) {
                return false;
            }
            o60.p pVarZ = o60.t.Z(sVar, iVar2);
            o60.x xVar = pVarZ instanceof o60.x ? (o60.x) pVarZ : null;
            if (xVar != null && (qVarN = o60.t.n(sVar, xVar)) != null && o60.t.q(sVar, qVarN, pVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<o60.j> B(o60.s sVar, List<? extends o60.j> list) {
        int i11;
        if (list.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                o60.l lVarB = o60.t.b(sVar, (o60.j) obj);
                int iY = sVar.Y(lVarB);
                while (true) {
                    if (i11 >= iY) {
                        arrayList.add(obj);
                        break;
                    }
                    o60.i iVarM = o60.t.m(sVar, sVar.C(lVarB, i11));
                    i11 = (iVarM != null ? o60.t.d(sVar, iVarM) : null) == null ? i11 + 1 : 0;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return list;
    }

    private final Boolean c(w1 w1Var, o60.s sVar, o60.j jVar, o60.j jVar2) {
        if (!o60.t.D(sVar, jVar) && !o60.t.D(sVar, jVar2)) {
            return null;
        }
        if (f(sVar, jVar) && f(sVar, jVar2)) {
            return Boolean.TRUE;
        }
        if (o60.t.D(sVar, jVar)) {
            if (g(sVar, w1Var, jVar, jVar2, false)) {
                return Boolean.TRUE;
            }
        } else if (o60.t.D(sVar, jVar2) && (e(sVar, jVar) || g(sVar, w1Var, jVar2, jVar, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    private static final boolean d(o60.s sVar, o60.j jVar) {
        o60.i iVarM;
        o60.j jVarB0;
        return (jVar instanceof o60.d) && (iVarM = o60.t.m(sVar, o60.t.V(sVar, o60.t.Y(sVar, (o60.d) jVar)))) != null && (jVarB0 = o60.t.b0(sVar, iVarM)) != null && o60.t.D(sVar, jVarB0);
    }

    private static final boolean e(o60.s sVar, o60.j jVar) {
        o60.p pVarA0 = o60.t.a0(sVar, jVar);
        if (!(pVarA0 instanceof o60.h)) {
            return false;
        }
        Collection<o60.i> collectionX = o60.t.X(sVar, pVarA0);
        if ((collectionX instanceof Collection) && collectionX.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionX.iterator();
        while (it.hasNext()) {
            o60.j jVarE = o60.t.e(sVar, (o60.i) it.next());
            if (jVarE != null && o60.t.D(sVar, jVarE)) {
                return true;
            }
        }
        return false;
    }

    private static final boolean f(o60.s sVar, o60.j jVar) {
        return o60.t.D(sVar, jVar) || d(sVar, jVar);
    }

    private static final boolean g(o60.s sVar, w1 w1Var, o60.j jVar, o60.j jVar2, boolean z11) {
        w1 w1Var2;
        o60.j jVar3;
        Collection<o60.i> collectionU = o60.t.U(sVar, jVar);
        if ((collectionU instanceof Collection) && collectionU.isEmpty()) {
            return false;
        }
        for (o60.i iVar : collectionU) {
            if (kotlin.jvm.internal.s.e(o60.t.Z(sVar, iVar), o60.t.a0(sVar, jVar2))) {
                return true;
            }
            if (z11) {
                w1Var2 = w1Var;
                jVar3 = jVar2;
                if (w(f43192a, w1Var2, jVar3, iVar, false, 8, null)) {
                    return true;
                }
            } else {
                w1Var2 = w1Var;
                jVar3 = jVar2;
            }
            w1Var = w1Var2;
            jVar2 = jVar3;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Boolean h(k60.w1 r13, o60.s r14, o60.j r15, o60.j r16) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k60.h.h(k60.w1, o60.s, o60.j, o60.j):java.lang.Boolean");
    }

    private final List<o60.j> i(w1 w1Var, o60.s sVar, o60.j jVar, o60.p pVar) {
        w1.c cVarE0;
        List<o60.k> listH = o60.t.h(sVar, jVar, pVar);
        if (listH != null) {
            return listH;
        }
        if (!o60.t.u(sVar, pVar) && o60.t.t(sVar, jVar)) {
            return kotlin.collections.u.n();
        }
        if (o60.t.v(sVar, pVar)) {
            if (!sVar.I(o60.t.a0(sVar, jVar), pVar)) {
                return kotlin.collections.u.n();
            }
            o60.j jVarB0 = sVar.B0(jVar, o60.b.FOR_SUBTYPING);
            if (jVarB0 != null) {
                jVar = jVarB0;
            }
            return kotlin.collections.u.e(jVar);
        }
        u60.j jVar2 = new u60.j();
        w1Var.k();
        ArrayDeque<o60.j> arrayDequeH = w1Var.h();
        kotlin.jvm.internal.s.f(arrayDequeH);
        Set<o60.j> setI = w1Var.i();
        kotlin.jvm.internal.s.f(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            o60.j jVarPop = arrayDequeH.pop();
            kotlin.jvm.internal.s.f(jVarPop);
            if (setI.add(jVarPop)) {
                o60.j jVarB02 = sVar.B0(jVarPop, o60.b.FOR_SUBTYPING);
                if (jVarB02 == null) {
                    jVarB02 = jVarPop;
                }
                if (sVar.I(o60.t.a0(sVar, jVarB02), pVar)) {
                    jVar2.add(jVarB02);
                    cVarE0 = w1.c.C0617c.f43295a;
                } else {
                    cVarE0 = o60.t.a(sVar, jVarB02) == 0 ? w1.c.b.f43294a : w1Var.j().E0(jVarB02);
                }
                if (kotlin.jvm.internal.s.e(cVarE0, w1.c.C0617c.f43295a)) {
                    cVarE0 = null;
                }
                if (cVarE0 != null) {
                    o60.s sVarJ = w1Var.j();
                    Iterator<o60.i> it = sVarJ.l0(sVarJ.c(jVarPop)).iterator();
                    while (it.hasNext()) {
                        arrayDequeH.add(cVarE0.a(w1Var, it.next()));
                    }
                }
            }
        }
        w1Var.e();
        return jVar2;
    }

    private final List<o60.j> j(w1 w1Var, o60.s sVar, o60.j jVar, o60.p pVar) {
        return B(sVar, i(w1Var, sVar, jVar, pVar));
    }

    private final boolean k(w1 w1Var, o60.s sVar, o60.i iVar, o60.i iVar2, boolean z11) {
        o60.i iVarP = w1Var.p(w1Var.q(iVar));
        o60.i iVarP2 = w1Var.p(w1Var.q(iVar2));
        if (w1Var.m() && o60.t.B(sVar, iVarP) && o60.t.w(sVar, iVarP2)) {
            o60.g gVarD = o60.t.d(sVar, iVarP);
            kotlin.jvm.internal.s.f(gVarD);
            o60.j jVarO = o60.t.O(sVar, gVarD);
            o60.j jVarE = o60.t.e(sVar, iVarP2);
            kotlin.jvm.internal.s.f(jVarE);
            return k(w1Var, sVar, jVarO, o60.t.S(sVar, jVarE), z11);
        }
        Boolean boolH = h(w1Var, sVar, o60.t.P(sVar, iVarP), o60.t.b0(sVar, iVarP2));
        if (boolH == null) {
            Boolean boolC = w1Var.c(iVarP, iVarP2, z11);
            return boolC != null ? boolC.booleanValue() : x(w1Var, sVar, o60.t.P(sVar, iVarP), o60.t.b0(sVar, iVarP2));
        }
        boolean zBooleanValue = boolH.booleanValue();
        w1Var.c(iVarP, iVarP2, z11);
        return zBooleanValue;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        return o60.t.l(r7, o60.t.Z(r7, r8), r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final o60.q p(o60.s r7, o60.i r8, o60.i r9) {
        /*
            r6 = this;
            int r0 = o60.t.a(r7, r8)
            r1 = 0
            r2 = r1
        L6:
            r3 = 0
            if (r2 >= r0) goto L5e
            o60.m r4 = o60.t.j(r7, r8, r2)
            boolean r5 = o60.t.L(r7, r4)
            if (r5 != 0) goto L14
            r3 = r4
        L14:
            if (r3 == 0) goto L5b
            o60.i r3 = o60.t.m(r7, r3)
            if (r3 != 0) goto L1d
            goto L5b
        L1d:
            o60.j r4 = o60.t.P(r7, r3)
            boolean r4 = o60.t.s(r7, r4)
            if (r4 == 0) goto L33
            o60.j r4 = o60.t.P(r7, r9)
            boolean r4 = o60.t.s(r7, r4)
            if (r4 == 0) goto L33
            r4 = 1
            goto L34
        L33:
            r4 = r1
        L34:
            boolean r5 = kotlin.jvm.internal.s.e(r3, r9)
            if (r5 != 0) goto L52
            if (r4 == 0) goto L4b
            o60.p r4 = o60.t.Z(r7, r3)
            o60.p r5 = o60.t.Z(r7, r9)
            boolean r4 = kotlin.jvm.internal.s.e(r4, r5)
            if (r4 == 0) goto L4b
            goto L52
        L4b:
            o60.q r3 = r6.p(r7, r3, r9)
            if (r3 == 0) goto L5b
            return r3
        L52:
            o60.p r8 = o60.t.Z(r7, r8)
            o60.q r7 = o60.t.l(r7, r8, r2)
            return r7
        L5b:
            int r2 = r2 + 1
            goto L6
        L5e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: k60.h.p(o60.s, o60.i, o60.i):o60.q");
    }

    private final boolean q(w1 w1Var, o60.s sVar, o60.j jVar) {
        o60.p pVarA0 = o60.t.a0(sVar, jVar);
        if (o60.t.u(sVar, pVarA0)) {
            return o60.t.I(sVar, pVarA0);
        }
        if (o60.t.I(sVar, o60.t.a0(sVar, jVar))) {
            return true;
        }
        w1Var.k();
        ArrayDeque<o60.j> arrayDequeH = w1Var.h();
        kotlin.jvm.internal.s.f(arrayDequeH);
        Set<o60.j> setI = w1Var.i();
        kotlin.jvm.internal.s.f(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            o60.j jVarPop = arrayDequeH.pop();
            kotlin.jvm.internal.s.f(jVarPop);
            if (setI.add(jVarPop)) {
                w1.c cVar = o60.t.t(sVar, jVarPop) ? w1.c.C0617c.f43295a : w1.c.b.f43294a;
                if (kotlin.jvm.internal.s.e(cVar, w1.c.C0617c.f43295a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    o60.s sVarJ = w1Var.j();
                    Iterator<o60.i> it = sVarJ.l0(sVarJ.c(jVarPop)).iterator();
                    while (it.hasNext()) {
                        o60.j jVarA = cVar.a(w1Var, it.next());
                        if (o60.t.I(sVar, o60.t.a0(sVar, jVarA))) {
                            w1Var.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        w1Var.e();
        return false;
    }

    private final boolean r(o60.s sVar, o60.i iVar) {
        return (!o60.t.y(sVar, o60.t.Z(sVar, iVar)) || o60.t.z(sVar, iVar) || o60.t.w(sVar, iVar) || o60.t.H(sVar, iVar) || o60.t.C(sVar, iVar)) ? false : true;
    }

    private final boolean s(o60.s sVar, o60.j jVar, o60.j jVar2) {
        if (o60.t.a0(sVar, jVar) != o60.t.a0(sVar, jVar2)) {
            return false;
        }
        if (o60.t.x(sVar, jVar) || !o60.t.x(sVar, jVar2)) {
            return !o60.t.G(sVar, jVar) || o60.t.G(sVar, jVar2);
        }
        return false;
    }

    public static /* synthetic */ boolean w(h hVar, w1 w1Var, o60.i iVar, o60.i iVar2, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        return hVar.v(w1Var, iVar, iVar2, z11);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean x(k60.w1 r20, o60.s r21, o60.j r22, o60.j r23) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k60.h.x(k60.w1, o60.s, o60.j, o60.j):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(Collection collection, w1 w1Var, o60.s sVar, o60.j jVar, w1.a runForkingPoint) {
        kotlin.jvm.internal.s.i(runForkingPoint, "$this$runForkingPoint");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            runForkingPoint.a(new g(w1Var, sVar, (o60.j) it.next(), jVar));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(w1 w1Var, o60.s sVar, o60.j jVar, o60.j jVar2) {
        return f43192a.t(w1Var, sVar, o60.t.b(sVar, jVar), jVar2);
    }

    public final o60.y l(o60.y declared, o60.y useSite) {
        kotlin.jvm.internal.s.i(declared, "declared");
        kotlin.jvm.internal.s.i(useSite, "useSite");
        o60.y yVar = o60.y.INV;
        if (declared == yVar) {
            return useSite;
        }
        if (useSite == yVar || declared == useSite) {
            return declared;
        }
        return null;
    }

    public final boolean m(w1 state, o60.i a11, o60.i b11) {
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(a11, "a");
        kotlin.jvm.internal.s.i(b11, "b");
        o60.s sVarJ = state.j();
        if (a11 == b11) {
            return true;
        }
        h hVar = f43192a;
        if (hVar.r(sVarJ, a11) && hVar.r(sVarJ, b11)) {
            o60.i iVarP = state.p(state.q(a11));
            o60.i iVarP2 = state.p(state.q(b11));
            o60.j jVarX0 = sVarJ.x0(iVarP);
            if (!sVarJ.I(sVarJ.Q0(iVarP), sVarJ.Q0(iVarP2))) {
                return false;
            }
            if (sVarJ.U(jVarX0) == 0) {
                return sVarJ.N(iVarP) || sVarJ.N(iVarP2) || sVarJ.F0(jVarX0) == sVarJ.F0(sVarJ.x0(iVarP2));
            }
        }
        return w(hVar, state, a11, b11, false, 8, null) && w(hVar, state, b11, a11, false, 8, null);
    }

    public final List<o60.j> n(w1 state, o60.j subType, o60.p superConstructor) {
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(subType, "subType");
        kotlin.jvm.internal.s.i(superConstructor, "superConstructor");
        return f43192a.o(state, state.j(), subType, superConstructor);
    }

    public final List<o60.j> o(w1 state, o60.s c11, o60.j subType, o60.p superConstructor) {
        w1.c cVar;
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(subType, "subType");
        kotlin.jvm.internal.s.i(superConstructor, "superConstructor");
        if (o60.t.t(c11, subType)) {
            return j(state, c11, subType, superConstructor);
        }
        if (!o60.t.u(c11, superConstructor) && !o60.t.E(c11, superConstructor)) {
            return i(state, c11, subType, superConstructor);
        }
        u60.j<o60.j> jVar = new u60.j();
        state.k();
        ArrayDeque<o60.j> arrayDequeH = state.h();
        kotlin.jvm.internal.s.f(arrayDequeH);
        Set<o60.j> setI = state.i();
        kotlin.jvm.internal.s.f(setI);
        arrayDequeH.push(subType);
        while (!arrayDequeH.isEmpty()) {
            o60.j jVarPop = arrayDequeH.pop();
            kotlin.jvm.internal.s.f(jVarPop);
            if (setI.add(jVarPop)) {
                if (o60.t.t(c11, jVarPop)) {
                    jVar.add(jVarPop);
                    cVar = w1.c.C0617c.f43295a;
                } else {
                    cVar = w1.c.b.f43294a;
                }
                if (kotlin.jvm.internal.s.e(cVar, w1.c.C0617c.f43295a)) {
                    cVar = null;
                }
                if (cVar != null) {
                    o60.s sVarJ = state.j();
                    Iterator<o60.i> it = sVarJ.l0(sVarJ.c(jVarPop)).iterator();
                    while (it.hasNext()) {
                        arrayDequeH.add(cVar.a(state, it.next()));
                    }
                }
            }
        }
        state.e();
        ArrayList arrayList = new ArrayList();
        for (o60.j jVar2 : jVar) {
            h hVar = f43192a;
            kotlin.jvm.internal.s.f(jVar2);
            kotlin.collections.u.D(arrayList, hVar.j(state, c11, jVar2, superConstructor));
        }
        return arrayList;
    }

    public final boolean t(w1 w1Var, o60.s c11, o60.l capturedSubArguments, o60.j superType) {
        boolean zM;
        w1 state = w1Var;
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(capturedSubArguments, "capturedSubArguments");
        kotlin.jvm.internal.s.i(superType, "superType");
        o60.p pVarA0 = o60.t.a0(c11, superType);
        int iW = o60.t.W(c11, capturedSubArguments);
        int iT = o60.t.T(c11, pVarA0);
        if (iW != iT || iW != o60.t.a(c11, superType)) {
            return false;
        }
        for (int i11 = 0; i11 < iT; i11++) {
            o60.m mVarJ = o60.t.j(c11, superType, i11);
            o60.i iVarM = o60.t.m(c11, mVarJ);
            if (iVarM != null) {
                o60.m mVarI = o60.t.i(c11, capturedSubArguments, i11);
                o60.t.o(c11, mVarI);
                o60.y yVar = o60.y.INV;
                o60.i iVarM2 = o60.t.m(c11, mVarI);
                kotlin.jvm.internal.s.f(iVarM2);
                o60.y yVarL = l(o60.t.p(c11, o60.t.l(c11, pVarA0, i11)), o60.t.o(c11, mVarJ));
                if (yVarL == null) {
                    return state.n();
                }
                if (yVarL != yVar || (!A(c11, iVarM2, iVarM, pVarA0) && !A(c11, iVarM, iVarM2, pVarA0))) {
                    if (state.f43289h > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + iVarM2).toString());
                    }
                    state.f43289h++;
                    int i12 = a.f43194a[yVarL.ordinal()];
                    if (i12 == 1) {
                        zM = f43192a.m(state, iVarM2, iVarM);
                    } else if (i12 == 2) {
                        state = w1Var;
                        zM = w(f43192a, state, iVarM2, iVarM, false, 8, null);
                    } else {
                        if (i12 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zM = w(f43192a, state, iVarM, iVarM2, false, 8, null);
                        state = w1Var;
                    }
                    state.f43289h--;
                    if (!zM) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean u(w1 state, o60.i subType, o60.i superType) {
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(subType, "subType");
        kotlin.jvm.internal.s.i(superType, "superType");
        return w(this, state, subType, superType, false, 8, null);
    }

    public final boolean v(w1 state, o60.i subType, o60.i superType, boolean z11) {
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(subType, "subType");
        kotlin.jvm.internal.s.i(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (!state.f(subType, superType)) {
            return false;
        }
        return f43192a.k(state, state.j(), subType, superType, z11);
    }
}
