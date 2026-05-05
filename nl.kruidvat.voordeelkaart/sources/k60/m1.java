package k60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m1 {

    /* JADX INFO: compiled from: StarProjectionImpl.kt */
    public static final class a extends y1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<x1> f43226d;

        /* JADX WARN: Multi-variable type inference failed */
        a(List<? extends x1> list) {
            this.f43226d = list;
        }

        @Override // k60.y1
        public d2 k(x1 key) {
            kotlin.jvm.internal.s.i(key, "key");
            if (!this.f43226d.contains(key)) {
                return null;
            }
            p40.h hVarH = key.h();
            kotlin.jvm.internal.s.g(hVarH, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            return l2.s((p40.l1) hVarH);
        }
    }

    private static final t0 a(List<? extends x1> list, List<? extends t0> list2, m40.j jVar) {
        t0 t0VarQ = i2.h(new a(list)).q((t0) kotlin.collections.u.s0(list2), p2.OUT_VARIANCE);
        if (t0VarQ != null) {
            return t0VarQ;
        }
        e1 e1VarZ = jVar.z();
        kotlin.jvm.internal.s.h(e1VarZ, "getDefaultBound(...)");
        return e1VarZ;
    }

    public static final t0 b(p40.l1 l1Var) {
        kotlin.jvm.internal.s.i(l1Var, "<this>");
        p40.m mVarB = l1Var.b();
        kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
        if (mVarB instanceof p40.i) {
            List<p40.l1> parameters = ((p40.i) mVarB).j().getParameters();
            kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(parameters, 10));
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                x1 x1VarJ = ((p40.l1) it.next()).j();
                kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
                arrayList.add(x1VarJ);
            }
            List<t0> upperBounds = l1Var.getUpperBounds();
            kotlin.jvm.internal.s.h(upperBounds, "getUpperBounds(...)");
            return a(arrayList, upperBounds, a60.e.m(l1Var));
        }
        if (!(mVarB instanceof p40.z)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<p40.l1> typeParameters = ((p40.z) mVarB).getTypeParameters();
        kotlin.jvm.internal.s.h(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(typeParameters, 10));
        Iterator<T> it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            x1 x1VarJ2 = ((p40.l1) it2.next()).j();
            kotlin.jvm.internal.s.h(x1VarJ2, "getTypeConstructor(...)");
            arrayList2.add(x1VarJ2);
        }
        List<t0> upperBounds2 = l1Var.getUpperBounds();
        kotlin.jvm.internal.s.h(upperBounds2, "getUpperBounds(...)");
        return a(arrayList2, upperBounds2, a60.e.m(l1Var));
    }
}
