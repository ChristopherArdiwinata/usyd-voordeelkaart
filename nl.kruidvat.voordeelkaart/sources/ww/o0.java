package ww;

import javax.inject.Provider;

/* JADX INFO: compiled from: SessionGenerator_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 implements yw.b<n0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<w0> f84835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<y0> f84836b;

    public o0(Provider<w0> provider, Provider<y0> provider2) {
        this.f84835a = provider;
        this.f84836b = provider2;
    }

    public static o0 a(Provider<w0> provider, Provider<y0> provider2) {
        return new o0(provider, provider2);
    }

    public static n0 c(w0 w0Var, y0 y0Var) {
        return new n0(w0Var, y0Var);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n0 get() {
        return c(this.f84835a.get(), this.f84836b.get());
    }
}
