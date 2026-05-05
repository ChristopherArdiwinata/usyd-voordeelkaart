package ww;

import javax.inject.Provider;

/* JADX INFO: compiled from: SessionDataSerializer_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements yw.b<f0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<n0> f84787a;

    public g0(Provider<n0> provider) {
        this.f84787a = provider;
    }

    public static g0 a(Provider<n0> provider) {
        return new g0(provider);
    }

    public static f0 c(n0 n0Var) {
        return new f0(n0Var);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f0 get() {
        return c(this.f84787a.get());
    }
}
