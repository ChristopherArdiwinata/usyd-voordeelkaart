package l50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k60.l2;
import k60.o2;

/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f46245a;

    public m1(h typeEnhancement) {
        kotlin.jvm.internal.s.i(typeEnhancement, "typeEnhancement");
        this.f46245a = typeEnhancement;
    }

    private final boolean f(k60.t0 t0Var) {
        return l2.c(t0Var, l1.f46240a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g(o2 o2Var) {
        p40.h hVarH = o2Var.M0().h();
        if (hVarH == null) {
            return Boolean.FALSE;
        }
        t50.f name = hVarH.getName();
        o40.c cVar = o40.c.f56150a;
        return Boolean.valueOf(kotlin.jvm.internal.s.e(name, cVar.h().f()) && kotlin.jvm.internal.s.e(a60.e.k(hVarH), cVar.h()));
    }

    private final k60.t0 h(o1 o1Var, k60.t0 t0Var, List<? extends k60.t0> list, r1 r1Var, boolean z11) {
        return this.f46245a.a(t0Var, o1Var.g(t0Var, list, r1Var, z11), o1Var.D());
    }

    private final k60.t0 i(p40.b bVar, q40.a aVar, boolean z11, g50.k kVar, d50.c cVar, r1 r1Var, boolean z12, z30.l<? super p40.b, ? extends k60.t0> lVar) {
        o1 o1Var = new o1(aVar, z11, kVar, cVar, false, 16, null);
        k60.t0 t0VarInvoke = lVar.invoke(bVar);
        Collection<? extends p40.b> collectionD = bVar.d();
        kotlin.jvm.internal.s.h(collectionD, "getOverriddenDescriptors(...)");
        Collection<? extends p40.b> collection = collectionD;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collection, 10));
        for (p40.b bVar2 : collection) {
            kotlin.jvm.internal.s.f(bVar2);
            arrayList.add(lVar.invoke(bVar2));
        }
        return h(o1Var, t0VarInvoke, arrayList, r1Var, z12);
    }

    static /* synthetic */ k60.t0 j(m1 m1Var, o1 o1Var, k60.t0 t0Var, List list, r1 r1Var, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            r1Var = null;
        }
        r1 r1Var2 = r1Var;
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        return m1Var.h(o1Var, t0Var, list, r1Var2, z11);
    }

    static /* synthetic */ k60.t0 k(m1 m1Var, p40.b bVar, q40.a aVar, boolean z11, g50.k kVar, d50.c cVar, r1 r1Var, boolean z12, z30.l lVar, int i11, Object obj) {
        return m1Var.i(bVar, aVar, z11, kVar, cVar, r1Var, (i11 & 32) != 0 ? false : z12, lVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x021a, code lost:
    
        if (r3 == null) goto L133;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <D extends p40.b> D l(D r18, g50.k r19) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l50.m1.l(p40.b, g50.k):p40.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k60.t0 m(p40.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        p40.b1 b1VarM = it.M();
        kotlin.jvm.internal.s.f(b1VarM);
        k60.t0 type = b1VarM.getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k60.t0 n(p40.s1 s1Var, p40.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        k60.t0 type = it.i().get(s1Var.getIndex()).getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k60.t0 o(p40.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        k60.t0 returnType = it.getReturnType();
        kotlin.jvm.internal.s.f(returnType);
        return returnType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(o2 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it instanceof k60.d1;
    }

    private final k60.t0 t(p40.b bVar, p40.s1 s1Var, g50.k kVar, r1 r1Var, boolean z11, z30.l<? super p40.b, ? extends k60.t0> lVar) {
        g50.k kVarK;
        return i(bVar, s1Var, false, (s1Var == null || (kVarK = g50.c.k(kVar, s1Var.getAnnotations())) == null) ? kVar : kVarK, d50.c.VALUE_PARAMETER, r1Var, z11, lVar);
    }

    private final <D extends p40.b> q40.h u(D d11, g50.k kVar) {
        p40.h hVarA = p40.s.a(d11);
        if (hVarA == null) {
            return d11.getAnnotations();
        }
        h50.n nVar = hVarA instanceof h50.n ? (h50.n) hVarA : null;
        List<k50.a> listS0 = nVar != null ? nVar.S0() : null;
        if (listS0 == null || listS0.isEmpty()) {
            return d11.getAnnotations();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listS0, 10));
        Iterator<T> it = listS0.iterator();
        while (it.hasNext()) {
            arrayList.add(new h50.j(kVar, (k50.a) it.next(), true));
        }
        return q40.h.f62446x0.a(kotlin.collections.u.N0(d11.getAnnotations(), arrayList));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <D extends p40.b> Collection<D> p(g50.k c11, Collection<? extends D> platformSignatures) {
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(platformSignatures, "platformSignatures");
        Collection<? extends D> collection = platformSignatures;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(l((p40.b) it.next(), c11));
        }
        return arrayList;
    }

    public final k60.t0 q(k60.t0 type, g50.k context) {
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(context, "context");
        k60.t0 t0VarJ = j(this, new o1(null, false, context, d50.c.TYPE_USE, true), type, kotlin.collections.u.n(), null, false, 12, null);
        return t0VarJ == null ? type : t0VarJ;
    }

    public final List<k60.t0> r(p40.l1 typeParameter, List<? extends k60.t0> bounds, g50.k context) {
        k60.t0 t0Var;
        k60.t0 t0VarJ;
        kotlin.jvm.internal.s.i(typeParameter, "typeParameter");
        kotlin.jvm.internal.s.i(bounds, "bounds");
        kotlin.jvm.internal.s.i(context, "context");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(bounds, 10));
        for (k60.t0 t0Var2 : bounds) {
            if (p60.d.e(t0Var2, k1.f46238a)) {
                t0Var = t0Var2;
            } else {
                t0Var = t0Var2;
                t0VarJ = j(this, new o1(typeParameter, false, context, d50.c.TYPE_PARAMETER_BOUNDS, false, 16, null), t0Var, kotlin.collections.u.n(), null, false, 12, null);
                if (t0VarJ == null) {
                }
                arrayList.add(t0VarJ);
            }
            t0VarJ = t0Var;
            arrayList.add(t0VarJ);
        }
        return arrayList;
    }
}
