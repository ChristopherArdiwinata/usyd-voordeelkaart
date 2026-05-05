package h50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k60.e1;
import k60.k2;
import k60.p2;
import p40.g1;

/* JADX INFO: compiled from: LazyJavaTypeParameterDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends s40.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g50.k f34503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final k50.y f34504l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(g50.k c11, k50.y javaTypeParameter, int i11, p40.m containingDeclaration) {
        super(c11.e(), containingDeclaration, new g50.g(c11, javaTypeParameter, false, 4, null), javaTypeParameter.getName(), p2.INVARIANT, false, i11, g1.f60915a, c11.a().v());
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(javaTypeParameter, "javaTypeParameter");
        kotlin.jvm.internal.s.i(containingDeclaration, "containingDeclaration");
        this.f34503k = c11;
        this.f34504l = javaTypeParameter;
    }

    private final List<k60.t0> L0() {
        Collection<k50.j> upperBounds = this.f34504l.getUpperBounds();
        if (upperBounds.isEmpty()) {
            e1 e1VarI = this.f34503k.d().f().i();
            kotlin.jvm.internal.s.h(e1VarI, "getAnyType(...)");
            e1 e1VarJ = this.f34503k.d().f().J();
            kotlin.jvm.internal.s.h(e1VarJ, "getNullableAnyType(...)");
            return kotlin.collections.u.e(k60.w0.e(e1VarI, e1VarJ));
        }
        Collection<k50.j> collection = upperBounds;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f34503k.g().p((k50.j) it.next(), i50.b.b(k2.COMMON, false, false, this, 3, null)));
        }
        return arrayList;
    }

    @Override // s40.h
    protected List<k60.t0> F0(List<? extends k60.t0> bounds) {
        kotlin.jvm.internal.s.i(bounds, "bounds");
        return this.f34503k.a().r().r(this, bounds, this.f34503k);
    }

    @Override // s40.h
    protected void J0(k60.t0 type) {
        kotlin.jvm.internal.s.i(type, "type");
    }

    @Override // s40.h
    protected List<k60.t0> K0() {
        return L0();
    }
}
