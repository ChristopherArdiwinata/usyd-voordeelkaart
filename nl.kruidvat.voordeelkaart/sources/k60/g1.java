package k60;

/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
final class g1 extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t1 f43188c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(e1 delegate, t1 attributes) {
        super(delegate);
        kotlin.jvm.internal.s.i(delegate, "delegate");
        kotlin.jvm.internal.s.i(attributes, "attributes");
        this.f43188c = attributes;
    }

    @Override // k60.b0, k60.t0
    public t1 L0() {
        return this.f43188c;
    }

    @Override // k60.b0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public g1 X0(e1 delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        return new g1(delegate, L0());
    }
}
