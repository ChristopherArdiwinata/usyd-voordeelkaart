package zw;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: LocalOverrideSettings_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements yw.b<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<Context> f93624a;

    public c(Provider<Context> provider) {
        this.f93624a = provider;
    }

    public static c a(Provider<Context> provider) {
        return new c(provider);
    }

    public static b c(Context context) {
        return new b(context);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.f93624a.get());
    }
}
