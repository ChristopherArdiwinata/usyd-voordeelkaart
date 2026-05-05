package k60;

import java.util.List;

/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
final class f1 extends e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x1 f43177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<d2> f43178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f43179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d60.k f43180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z30.l<l60.g, e1> f43181f;

    /* JADX WARN: Multi-variable type inference failed */
    public f1(x1 constructor, List<? extends d2> arguments, boolean z11, d60.k memberScope, z30.l<? super l60.g, ? extends e1> refinedTypeFactory) {
        kotlin.jvm.internal.s.i(constructor, "constructor");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        kotlin.jvm.internal.s.i(memberScope, "memberScope");
        kotlin.jvm.internal.s.i(refinedTypeFactory, "refinedTypeFactory");
        this.f43177b = constructor;
        this.f43178c = arguments;
        this.f43179d = z11;
        this.f43180e = memberScope;
        this.f43181f = refinedTypeFactory;
        if (!(m() instanceof m60.g) || (m() instanceof m60.m)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + m() + '\n' + M0());
    }

    @Override // k60.t0
    public List<d2> K0() {
        return this.f43178c;
    }

    @Override // k60.t0
    public t1 L0() {
        return t1.f43260b.k();
    }

    @Override // k60.t0
    public x1 M0() {
        return this.f43177b;
    }

    @Override // k60.t0
    public boolean N0() {
        return this.f43179d;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: T0 */
    public e1 Q0(boolean z11) {
        return z11 == N0() ? this : z11 ? new c1(this) : new a1(this);
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: U0 */
    public e1 S0(t1 newAttributes) {
        kotlin.jvm.internal.s.i(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new g1(this, newAttributes);
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public e1 W0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        e1 e1VarInvoke = this.f43181f.invoke(kotlinTypeRefiner);
        return e1VarInvoke == null ? this : e1VarInvoke;
    }

    @Override // k60.t0
    public d60.k m() {
        return this.f43180e;
    }
}
