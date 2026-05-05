package lh0;

/* JADX INFO: loaded from: classes6.dex */
public class e implements cg0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f48427d = new e("ML-KEM-512", 2, 256);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f48428e = new e("ML-KEM-768", 3, 256);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f48429f = new e("ML-KEM-1024", 4, 256);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48432c;

    private e(String str, int i11, int i12) {
        this.f48430a = str;
        this.f48431b = i11;
        this.f48432c = i12;
    }

    public b a() {
        return new b(this.f48431b);
    }

    public String b() {
        return this.f48430a;
    }
}
