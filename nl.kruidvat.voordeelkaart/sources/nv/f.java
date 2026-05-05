package nv;

/* JADX INFO: compiled from: DatabaseInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pv.f f55273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f55274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f55275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f55276d;

    public f(pv.f fVar, String str, String str2, boolean z11) {
        this.f55273a = fVar;
        this.f55274b = str;
        this.f55275c = str2;
        this.f55276d = z11;
    }

    public pv.f a() {
        return this.f55273a;
    }

    public String b() {
        return this.f55275c;
    }

    public String c() {
        return this.f55274b;
    }

    public boolean d() {
        return this.f55276d;
    }

    public String toString() {
        return "DatabaseInfo(databaseId:" + this.f55273a + " host:" + this.f55275c + ")";
    }
}
