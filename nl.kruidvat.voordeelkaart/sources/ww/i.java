package ww;

import javax.inject.Provider;

/* JADX INFO: compiled from: EventGDTLogger_Factory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements yw.b<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider<yv.b<np.j>> f84793a;

    public i(Provider<yv.b<np.j>> provider) {
        this.f84793a = provider;
    }

    public static i a(Provider<yv.b<np.j>> provider) {
        return new i(provider);
    }

    public static g c(yv.b<np.j> bVar) {
        return new g(bVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.f84793a.get());
    }
}
