package l60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.d2;
import k60.o2;
import k60.t0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.l1;

/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements x50.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d2 f46359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z30.a<? extends List<? extends o2>> f46360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f46361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l1 f46362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l30.m f46363e;

    public n(d2 projection, z30.a<? extends List<? extends o2>> aVar, n nVar, l1 l1Var) {
        kotlin.jvm.internal.s.i(projection, "projection");
        this.f46359a = projection;
        this.f46360b = aVar;
        this.f46361c = nVar;
        this.f46362d = l1Var;
        this.f46363e = l30.n.a(l30.q.PUBLICATION, new j(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(n nVar) {
        z30.a<? extends List<? extends o2>> aVar = nVar.f46360b;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    private final List<o2> n() {
        return (List) this.f46363e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(n nVar, g gVar) {
        List<o2> listM = nVar.m();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listM, 10));
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(((o2) it.next()).R0(gVar));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.s.e(n.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        n nVar = (n) obj;
        n nVar2 = this.f46361c;
        if (nVar2 == null) {
            nVar2 = this;
        }
        n nVar3 = nVar.f46361c;
        if (nVar3 != null) {
            obj = nVar3;
        }
        return nVar2 == obj;
    }

    @Override // k60.x1
    public m40.j f() {
        t0 type = s().getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        return p60.d.n(type);
    }

    @Override // k60.x1
    public List<l1> getParameters() {
        return kotlin.collections.u.n();
    }

    @Override // k60.x1
    public p40.h h() {
        return null;
    }

    public int hashCode() {
        n nVar = this.f46361c;
        return nVar != null ? nVar.hashCode() : super.hashCode();
    }

    @Override // k60.x1
    public boolean i() {
        return false;
    }

    @Override // k60.x1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public List<o2> m() {
        List<o2> listN = n();
        return listN == null ? kotlin.collections.u.n() : listN;
    }

    public final void o(List<? extends o2> supertypes) {
        kotlin.jvm.internal.s.i(supertypes, "supertypes");
        this.f46360b = new l(supertypes);
    }

    @Override // k60.x1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public n g(g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        d2 d2VarG = s().g(kotlinTypeRefiner);
        kotlin.jvm.internal.s.h(d2VarG, "refine(...)");
        m mVar = this.f46360b != null ? new m(this, kotlinTypeRefiner) : null;
        n nVar = this.f46361c;
        if (nVar == null) {
            nVar = this;
        }
        return new n(d2VarG, mVar, nVar, this.f46362d);
    }

    @Override // x50.b
    public d2 s() {
        return this.f46359a;
    }

    public String toString() {
        return "CapturedType(" + s() + ')';
    }

    public /* synthetic */ n(d2 d2Var, z30.a aVar, n nVar, l1 l1Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(d2Var, (i11 & 2) != 0 ? null : aVar, (i11 & 4) != 0 ? null : nVar, (i11 & 8) != 0 ? null : l1Var);
    }

    public /* synthetic */ n(d2 d2Var, List list, n nVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(d2Var, list, (i11 & 4) != 0 ? null : nVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(d2 projection, List<? extends o2> supertypes, n nVar) {
        this(projection, new k(supertypes), nVar, null, 8, null);
        kotlin.jvm.internal.s.i(projection, "projection");
        kotlin.jvm.internal.s.i(supertypes, "supertypes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(List list) {
        return list;
    }
}
