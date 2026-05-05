package ww;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: ProcessDataManagerImpl_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements yw.b<a0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f84732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<y0> f84733b;

    public b0(Provider<Context> provider, Provider<y0> provider2) {
        this.f84732a = provider;
        this.f84733b = provider2;
    }

    public static b0 a(Provider<Context> provider, Provider<y0> provider2) {
        return new b0(provider, provider2);
    }

    public static a0 c(Context context, y0 y0Var) {
        return new a0(context, y0Var);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c(this.f84732a.get(), this.f84733b.get());
    }
}
