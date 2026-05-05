package zp;

/* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements rp.b<zp.a> {

    /* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f93566a = new d();
    }

    public static d a() {
        return a.f93566a;
    }

    public static zp.a c() {
        return (zp.a) rp.d.d(b.b());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zp.a get() {
        return c();
    }
}
