package p40;

/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w1 f60937a;

    public r(w1 delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        this.f60937a = delegate;
    }

    @Override // p40.u
    public w1 b() {
        return this.f60937a;
    }

    @Override // p40.u
    public String c() {
        return b().b();
    }

    @Override // p40.u
    public u f() {
        u uVarJ = t.j(b().d());
        kotlin.jvm.internal.s.h(uVarJ, "toDescriptorVisibility(...)");
        return uVarJ;
    }
}
