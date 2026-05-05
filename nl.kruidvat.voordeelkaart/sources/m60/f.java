package m60;

import java.util.Collection;
import java.util.List;
import k60.i2;
import k60.t0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.a;
import p40.a1;
import p40.b;
import p40.b1;
import p40.e0;
import p40.g1;
import p40.l1;
import p40.o;
import p40.s1;
import p40.t;
import p40.w;
import p40.x0;
import p40.y0;
import p40.z0;
import s40.k0;

/* JADX INFO: compiled from: ErrorPropertyDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ k0 f49470a;

    public f() {
        l lVar = l.f49483a;
        k0 k0VarN0 = k0.N0(lVar.h(), q40.h.f62446x0.b(), e0.OPEN, t.f60943e, true, t50.f.l(b.ERROR_PROPERTY.b()), b.a.DECLARATION, g1.f60915a, false, false, false, false, false, false);
        k0VarN0.a1(lVar.k(), u.n(), null, null, u.n());
        this.f49470a = k0VarN0;
    }

    @Override // p40.b
    public void C0(Collection<? extends p40.b> overriddenDescriptors) {
        s.i(overriddenDescriptors, "overriddenDescriptors");
        this.f49470a.C0(overriddenDescriptors);
    }

    @Override // p40.a
    public <V> V H(a.InterfaceC0933a<V> interfaceC0933a) {
        return (V) this.f49470a.H(interfaceC0933a);
    }

    @Override // p40.a
    public b1 I() {
        return this.f49470a.I();
    }

    @Override // p40.t1
    public boolean K() {
        return this.f49470a.K();
    }

    @Override // p40.a
    public b1 M() {
        return this.f49470a.M();
    }

    @Override // p40.y0
    public w N() {
        return this.f49470a.N();
    }

    @Override // p40.b
    public p40.b Q(p40.m mVar, e0 e0Var, p40.u uVar, b.a aVar, boolean z11) {
        y0 y0VarM0 = this.f49470a.Q(mVar, e0Var, uVar, aVar, z11);
        s.h(y0VarM0, "copy(...)");
        return y0VarM0;
    }

    @Override // p40.d0
    public boolean V() {
        return this.f49470a.V();
    }

    @Override // p40.d0
    public boolean X() {
        return this.f49470a.X();
    }

    @Override // p40.m
    /* JADX INFO: renamed from: a */
    public y0 J0() {
        y0 y0VarJ0 = this.f49470a.J0();
        s.h(y0VarJ0, "getOriginal(...)");
        return y0VarJ0;
    }

    @Override // p40.n, p40.m
    public p40.m b() {
        p40.m mVarB = this.f49470a.b();
        s.h(mVarB, "getContainingDeclaration(...)");
        return mVarB;
    }

    @Override // p40.i1
    public y0 c(i2 substitutor) {
        s.i(substitutor, "substitutor");
        return this.f49470a.c(substitutor);
    }

    @Override // p40.y0, p40.b, p40.a
    public Collection<? extends y0> d() {
        Collection<? extends y0> collectionD = this.f49470a.d();
        s.h(collectionD, "getOverriddenDescriptors(...)");
        return collectionD;
    }

    @Override // p40.a
    public boolean d0() {
        return this.f49470a.d0();
    }

    @Override // p40.p
    public g1 g() {
        g1 g1VarG = this.f49470a.g();
        s.h(g1VarG, "getSource(...)");
        return g1VarG;
    }

    @Override // p40.d0
    public boolean g0() {
        return this.f49470a.g0();
    }

    @Override // q40.a
    public q40.h getAnnotations() {
        q40.h annotations = this.f49470a.getAnnotations();
        s.h(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // p40.y0
    public z0 getGetter() {
        return this.f49470a.getGetter();
    }

    @Override // p40.b
    public b.a getKind() {
        b.a kind = this.f49470a.getKind();
        s.h(kind, "getKind(...)");
        return kind;
    }

    @Override // p40.j0
    public t50.f getName() {
        t50.f name = this.f49470a.getName();
        s.h(name, "getName(...)");
        return name;
    }

    @Override // p40.a
    public t0 getReturnType() {
        return this.f49470a.getReturnType();
    }

    @Override // p40.y0
    public a1 getSetter() {
        return this.f49470a.getSetter();
    }

    @Override // p40.r1
    public t0 getType() {
        t0 type = this.f49470a.getType();
        s.h(type, "getType(...)");
        return type;
    }

    @Override // p40.a
    public List<l1> getTypeParameters() {
        List<l1> typeParameters = this.f49470a.getTypeParameters();
        s.h(typeParameters, "getTypeParameters(...)");
        return typeParameters;
    }

    @Override // p40.q
    public p40.u getVisibility() {
        p40.u visibility = this.f49470a.getVisibility();
        s.h(visibility, "getVisibility(...)");
        return visibility;
    }

    @Override // p40.a
    public List<s1> i() {
        List<s1> listI = this.f49470a.i();
        s.h(listI, "getValueParameters(...)");
        return listI;
    }

    @Override // p40.t1
    public boolean isConst() {
        return this.f49470a.isConst();
    }

    @Override // p40.t1
    public y50.g<?> k0() {
        return this.f49470a.k0();
    }

    @Override // p40.d0
    public e0 q() {
        e0 e0VarQ = this.f49470a.q();
        s.h(e0VarQ, "getModality(...)");
        return e0VarQ;
    }

    @Override // p40.m
    public <R, D> R r0(o<R, D> oVar, D d11) {
        return (R) this.f49470a.r0(oVar, d11);
    }

    @Override // p40.y0
    public w t0() {
        return this.f49470a.t0();
    }

    @Override // p40.y0
    public List<x0> u() {
        List<x0> listU = this.f49470a.u();
        s.h(listU, "getAccessors(...)");
        return listU;
    }

    @Override // p40.a
    public List<b1> u0() {
        List<b1> listU0 = this.f49470a.u0();
        s.h(listU0, "getContextReceiverParameters(...)");
        return listU0;
    }

    @Override // p40.t1
    public boolean w0() {
        return this.f49470a.w0();
    }

    @Override // p40.u1
    public boolean x() {
        return this.f49470a.x();
    }
}
