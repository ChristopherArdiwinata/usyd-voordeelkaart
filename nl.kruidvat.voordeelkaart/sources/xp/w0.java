package xp;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: SchemaManager_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 implements rp.b<v0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f87790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<String> f87791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider<Integer> f87792c;

    public w0(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        this.f87790a = provider;
        this.f87791b = provider2;
        this.f87792c = provider3;
    }

    public static w0 a(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        return new w0(provider, provider2, provider3);
    }

    public static v0 c(Context context, String str, int i11) {
        return new v0(context, str, i11);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v0 get() {
        return c(this.f87790a.get(), this.f87791b.get(), this.f87792c.get().intValue());
    }
}
