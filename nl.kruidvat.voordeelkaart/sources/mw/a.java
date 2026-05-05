package mw;

/* JADX INFO: compiled from: FirebasePerfApplicationInfoValidator.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final kw.a f50102c = kw.a.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final qw.c f50103b;

    a(qw.c cVar) {
        this.f50103b = cVar;
    }

    private boolean g() {
        qw.c cVar = this.f50103b;
        if (cVar == null) {
            f50102c.j("ApplicationInfo is null");
            return false;
        }
        if (!cVar.l0()) {
            f50102c.j("GoogleAppId is null");
            return false;
        }
        if (!this.f50103b.j0()) {
            f50102c.j("AppInstanceId is null");
            return false;
        }
        if (!this.f50103b.k0()) {
            f50102c.j("ApplicationProcessState is null");
            return false;
        }
        if (!this.f50103b.i0()) {
            return true;
        }
        if (!this.f50103b.f0().e0()) {
            f50102c.j("AndroidAppInfo.packageName is null");
            return false;
        }
        if (this.f50103b.f0().f0()) {
            return true;
        }
        f50102c.j("AndroidAppInfo.sdkVersion is null");
        return false;
    }

    @Override // mw.e
    public boolean c() {
        if (g()) {
            return true;
        }
        f50102c.j("ApplicationInfo is invalid");
        return false;
    }
}
