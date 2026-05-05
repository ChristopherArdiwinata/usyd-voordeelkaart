package fh0;

/* JADX INFO: loaded from: classes6.dex */
public class b implements cg0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f30456d = new b("falcon-512", 9, 40);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f30457e = new b("falcon-1024", 10, 40);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30460c;

    private b(String str, int i11, int i12) {
        if (i11 < 1 || i11 > 10) {
            throw new IllegalArgumentException("Log N degree should be between 1 and 10");
        }
        this.f30458a = str;
        this.f30459b = i11;
        this.f30460c = i12;
    }

    public int a() {
        return this.f30459b;
    }

    public String b() {
        return this.f30458a;
    }
}
