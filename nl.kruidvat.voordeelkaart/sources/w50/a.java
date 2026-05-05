package w50;

import d60.n;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p40.e0;
import p40.k1;
import p40.n0;

/* JADX INFO: compiled from: SealedClassInheritorsProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f83002a = new a();

    /* JADX INFO: renamed from: w50.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class C1238a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(a60.e.o((p40.e) t11).a(), a60.e.o((p40.e) t12).a());
        }
    }

    private a() {
    }

    private static final void b(p40.e eVar, LinkedHashSet<p40.e> linkedHashSet, d60.k kVar, boolean z11) {
        for (p40.m mVar : n.a.a(kVar, d60.d.f23256t, null, 2, null)) {
            if (mVar instanceof p40.e) {
                p40.e eVarS = (p40.e) mVar;
                if (eVarS.g0()) {
                    t50.f name = eVarS.getName();
                    kotlin.jvm.internal.s.h(name, "getName(...)");
                    p40.h hVarG = kVar.g(name, x40.d.WHEN_GET_ALL_DESCRIPTORS);
                    eVarS = hVarG instanceof p40.e ? (p40.e) hVarG : hVarG instanceof k1 ? ((k1) hVarG).s() : null;
                }
                if (eVarS != null) {
                    if (i.z(eVarS, eVar)) {
                        linkedHashSet.add(eVarS);
                    }
                    if (z11) {
                        d60.k kVarR = eVarS.R();
                        kotlin.jvm.internal.s.h(kVarR, "getUnsubstitutedInnerClassesScope(...)");
                        b(eVar, linkedHashSet, kVarR, z11);
                    }
                }
            }
        }
    }

    public Collection<p40.e> a(p40.e sealedClass, boolean z11) {
        p40.m next;
        p40.m mVarB;
        kotlin.jvm.internal.s.i(sealedClass, "sealedClass");
        if (sealedClass.q() != e0.SEALED) {
            return kotlin.collections.u.n();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z11) {
            Iterator<p40.m> it = a60.e.u(sealedClass).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next instanceof n0) {
                    break;
                }
            }
            mVarB = next;
        } else {
            mVarB = sealedClass.b();
        }
        if (mVarB instanceof n0) {
            b(sealedClass, linkedHashSet, ((n0) mVarB).m(), z11);
        }
        d60.k kVarR = sealedClass.R();
        kotlin.jvm.internal.s.h(kVarR, "getUnsubstitutedInnerClassesScope(...)");
        b(sealedClass, linkedHashSet, kVarR, true);
        return kotlin.collections.u.Y0(linkedHashSet, new C1238a());
    }
}
