package ww;

import javax.inject.Provider;

/* JADX INFO: compiled from: SessionsActivityLifecycleCallbacks_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r0 implements yw.b<q0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<s0> f84847a;

    public r0(Provider<s0> provider) {
        this.f84847a = provider;
    }

    public static r0 a(Provider<s0> provider) {
        return new r0(provider);
    }

    public static q0 c(s0 s0Var) {
        return new q0(s0Var);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q0 get() {
        return c(this.f84847a.get());
    }
}
