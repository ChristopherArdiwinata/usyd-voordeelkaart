package a;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f2a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5d;

    a(long j11, String str, int i11, int i12) {
        this.f2a = j11;
        this.f3b = str;
        this.f4c = i11;
        this.f5d = i12;
    }

    public String a() {
        return this.f3b;
    }

    public int b() {
        return this.f4c;
    }

    public int c() {
        return this.f5d;
    }

    public Long d() {
        return Long.valueOf(this.f2a);
    }
}
