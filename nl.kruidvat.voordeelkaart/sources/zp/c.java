package zp;

/* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements rp.b<zp.a> {

    /* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f93565a = new c();
    }

    public static c a() {
        return a.f93565a;
    }

    public static zp.a b() {
        return (zp.a) rp.d.d(b.a());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public zp.a get() {
        return b();
    }
}
