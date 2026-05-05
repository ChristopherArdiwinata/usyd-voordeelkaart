package s40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k60.i2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.g1;
import p40.s1;
import p40.t1;

/* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public class u0 extends w0 implements s1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f67277l = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f67278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f67279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f67280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f67281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k60.t0 f67282j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final s1 f67283k;

    /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u0 a(p40.a containingDeclaration, s1 s1Var, int i11, q40.h annotations, t50.f name, k60.t0 outType, boolean z11, boolean z12, boolean z13, k60.t0 t0Var, g1 source, z30.a<? extends List<? extends t1>> aVar) {
            kotlin.jvm.internal.s.i(containingDeclaration, "containingDeclaration");
            kotlin.jvm.internal.s.i(annotations, "annotations");
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(outType, "outType");
            kotlin.jvm.internal.s.i(source, "source");
            return aVar == null ? new u0(containingDeclaration, s1Var, i11, annotations, name, outType, z11, z12, z13, t0Var, source) : new b(containingDeclaration, s1Var, i11, annotations, name, outType, z11, z12, z13, t0Var, source, aVar);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
    public static final class b extends u0 {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final l30.m f67284m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p40.a containingDeclaration, s1 s1Var, int i11, q40.h annotations, t50.f name, k60.t0 outType, boolean z11, boolean z12, boolean z13, k60.t0 t0Var, g1 source, z30.a<? extends List<? extends t1>> destructuringVariables) {
            super(containingDeclaration, s1Var, i11, annotations, name, outType, z11, z12, z13, t0Var, source);
            kotlin.jvm.internal.s.i(containingDeclaration, "containingDeclaration");
            kotlin.jvm.internal.s.i(annotations, "annotations");
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(outType, "outType");
            kotlin.jvm.internal.s.i(source, "source");
            kotlin.jvm.internal.s.i(destructuringVariables, "destructuringVariables");
            this.f67284m = l30.n.b(destructuringVariables);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List N0(b bVar) {
            return bVar.O0();
        }

        @Override // s40.u0, p40.s1
        public s1 L(p40.a newOwner, t50.f newName, int i11) {
            kotlin.jvm.internal.s.i(newOwner, "newOwner");
            kotlin.jvm.internal.s.i(newName, "newName");
            q40.h annotations = getAnnotations();
            kotlin.jvm.internal.s.h(annotations, "<get-annotations>(...)");
            k60.t0 type = getType();
            kotlin.jvm.internal.s.h(type, "getType(...)");
            boolean zY0 = y0();
            boolean zM0 = m0();
            boolean zL0 = l0();
            k60.t0 t0VarQ0 = q0();
            g1 NO_SOURCE = g1.f60915a;
            kotlin.jvm.internal.s.h(NO_SOURCE, "NO_SOURCE");
            return new b(newOwner, null, i11, annotations, newName, type, zY0, zM0, zL0, t0VarQ0, NO_SOURCE, new v0(this));
        }

        public final List<t1> O0() {
            return (List) this.f67284m.getValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(p40.a containingDeclaration, s1 s1Var, int i11, q40.h annotations, t50.f name, k60.t0 outType, boolean z11, boolean z12, boolean z13, k60.t0 t0Var, g1 source) {
        super(containingDeclaration, annotations, name, outType, source);
        kotlin.jvm.internal.s.i(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.s.i(annotations, "annotations");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(outType, "outType");
        kotlin.jvm.internal.s.i(source, "source");
        this.f67278f = i11;
        this.f67279g = z11;
        this.f67280h = z12;
        this.f67281i = z13;
        this.f67282j = t0Var;
        this.f67283k = s1Var == null ? this : s1Var;
    }

    public static final u0 J0(p40.a aVar, s1 s1Var, int i11, q40.h hVar, t50.f fVar, k60.t0 t0Var, boolean z11, boolean z12, boolean z13, k60.t0 t0Var2, g1 g1Var, z30.a<? extends List<? extends t1>> aVar2) {
        return f67277l.a(aVar, s1Var, i11, hVar, fVar, t0Var, z11, z12, z13, t0Var2, g1Var, aVar2);
    }

    @Override // p40.t1
    public boolean K() {
        return false;
    }

    public Void K0() {
        return null;
    }

    @Override // p40.s1
    public s1 L(p40.a newOwner, t50.f newName, int i11) {
        kotlin.jvm.internal.s.i(newOwner, "newOwner");
        kotlin.jvm.internal.s.i(newName, "newName");
        q40.h annotations = getAnnotations();
        kotlin.jvm.internal.s.h(annotations, "<get-annotations>(...)");
        k60.t0 type = getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        boolean zY0 = y0();
        boolean zM0 = m0();
        boolean zL0 = l0();
        k60.t0 t0VarQ0 = q0();
        g1 NO_SOURCE = g1.f60915a;
        kotlin.jvm.internal.s.h(NO_SOURCE, "NO_SOURCE");
        return new u0(newOwner, null, i11, annotations, newName, type, zY0, zM0, zL0, t0VarQ0, NO_SOURCE);
    }

    @Override // p40.i1
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public s1 c(i2 substitutor) {
        kotlin.jvm.internal.s.i(substitutor, "substitutor");
        if (substitutor.l()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // p40.a
    public Collection<s1> d() {
        Collection<? extends p40.a> collectionD = b().d();
        kotlin.jvm.internal.s.h(collectionD, "getOverriddenDescriptors(...)");
        Collection<? extends p40.a> collection = collectionD;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((p40.a) it.next()).i().get(getIndex()));
        }
        return arrayList;
    }

    @Override // p40.s1
    public int getIndex() {
        return this.f67278f;
    }

    @Override // p40.q
    public p40.u getVisibility() {
        p40.u LOCAL = p40.t.f60944f;
        kotlin.jvm.internal.s.h(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // p40.t1
    public /* bridge */ /* synthetic */ y50.g k0() {
        return (y50.g) K0();
    }

    @Override // p40.s1
    public boolean l0() {
        return this.f67281i;
    }

    @Override // p40.s1
    public boolean m0() {
        return this.f67280h;
    }

    @Override // p40.s1
    public k60.t0 q0() {
        return this.f67282j;
    }

    @Override // p40.m
    public <R, D> R r0(p40.o<R, D> visitor, D d11) {
        kotlin.jvm.internal.s.i(visitor, "visitor");
        return visitor.a(this, d11);
    }

    @Override // p40.s1
    public boolean y0() {
        if (!this.f67279g) {
            return false;
        }
        p40.a aVarB = b();
        kotlin.jvm.internal.s.g(aVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
        return ((p40.b) aVarB).getKind().a();
    }

    @Override // s40.n, p40.m
    public p40.a b() {
        p40.m mVarB = super.b();
        kotlin.jvm.internal.s.g(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (p40.a) mVarB;
    }

    @Override // s40.n, s40.m, p40.m
    public s1 a() {
        s1 s1Var = this.f67283k;
        return s1Var == this ? this : s1Var.a();
    }
}
