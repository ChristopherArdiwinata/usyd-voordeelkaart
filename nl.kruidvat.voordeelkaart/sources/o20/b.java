package o20;

/* JADX INFO: compiled from: CIDSystemInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f55545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f55546c;

    public b(String str, String str2, int i11) {
        this.f55544a = str;
        this.f55545b = str2;
        this.f55546c = i11;
    }

    public String a() {
        return this.f55545b;
    }

    public String b() {
        return this.f55544a;
    }

    public int c() {
        return this.f55546c;
    }

    public String toString() {
        return b() + "-" + a() + "-" + c();
    }
}
