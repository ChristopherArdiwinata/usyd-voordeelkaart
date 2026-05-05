package k60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 implements x1, o60.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t0 f43254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet<t0> f43255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f43256c;

    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class a<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f43257a;

        public a(z30.l lVar) {
            this.f43257a = lVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            t0 t0Var = (t0) t11;
            z30.l lVar = this.f43257a;
            kotlin.jvm.internal.s.f(t0Var);
            String string = lVar.invoke(t0Var).toString();
            t0 t0Var2 = (t0) t12;
            z30.l lVar2 = this.f43257a;
            kotlin.jvm.internal.s.f(t0Var2);
            return o30.a.e(string, lVar2.invoke(t0Var2).toString());
        }
    }

    public s0(Collection<? extends t0> typesToIntersect) {
        kotlin.jvm.internal.s.i(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet<t0> linkedHashSet = new LinkedHashSet<>(typesToIntersect);
        this.f43255b = linkedHashSet;
        this.f43256c = linkedHashSet.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 k(s0 s0Var, l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return s0Var.g(kotlinTypeRefiner).j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String o(s0 s0Var, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lVar = q0.f43251a;
        }
        return s0Var.n(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p(t0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence q(z30.l lVar, t0 t0Var) {
        kotlin.jvm.internal.s.f(t0Var);
        return lVar.invoke(t0Var).toString();
    }

    public final d60.k e() {
        return d60.x.f23298d.a("member scope for intersection type", this.f43255b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s0) {
            return kotlin.jvm.internal.s.e(this.f43255b, ((s0) obj).f43255b);
        }
        return false;
    }

    @Override // k60.x1
    public m40.j f() {
        m40.j jVarF = this.f43255b.iterator().next().M0().f();
        kotlin.jvm.internal.s.h(jVarF, "getBuiltIns(...)");
        return jVarF;
    }

    @Override // k60.x1
    public List<p40.l1> getParameters() {
        return kotlin.collections.u.n();
    }

    @Override // k60.x1
    public p40.h h() {
        return null;
    }

    public int hashCode() {
        return this.f43256c;
    }

    @Override // k60.x1
    public boolean i() {
        return false;
    }

    public final e1 j() {
        return w0.n(t1.f43260b.k(), this, kotlin.collections.u.n(), false, e(), new r0(this));
    }

    public final t0 l() {
        return this.f43254a;
    }

    @Override // k60.x1
    public Collection<t0> m() {
        return this.f43255b;
    }

    public final String n(z30.l<? super t0, ? extends Object> getProperTypeRelatedToStringify) {
        kotlin.jvm.internal.s.i(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return kotlin.collections.u.C0(kotlin.collections.u.Y0(this.f43255b, new a(getProperTypeRelatedToStringify)), " & ", "{", "}", 0, null, new p0(getProperTypeRelatedToStringify), 24, null);
    }

    @Override // k60.x1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public s0 g(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        Collection<t0> collectionM = m();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collectionM, 10));
        Iterator<T> it = collectionM.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            arrayList.add(((t0) it.next()).W0(kotlinTypeRefiner));
            z11 = true;
        }
        s0 s0VarT = null;
        if (z11) {
            t0 t0VarL = l();
            s0VarT = new s0(arrayList).t(t0VarL != null ? t0VarL.W0(kotlinTypeRefiner) : null);
        }
        return s0VarT == null ? this : s0VarT;
    }

    public final s0 t(t0 t0Var) {
        return new s0(this.f43255b, t0Var);
    }

    public String toString() {
        return o(this, null, 1, null);
    }

    private s0(Collection<? extends t0> collection, t0 t0Var) {
        this(collection);
        this.f43254a = t0Var;
    }
}
