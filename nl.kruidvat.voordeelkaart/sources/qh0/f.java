package qh0;

/* JADX INFO: loaded from: classes6.dex */
public class f implements cg0.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f63247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f63248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f63249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final f f63250m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final f f63251n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f63252o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f63253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f63254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f63255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f63256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f63257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f63258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final cg0.j f63259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j f63260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f63261i;

    static {
        j jVar = j.CLASSIC;
        f63247j = new f("rainbow-III-classic", 3, jVar);
        j jVar2 = j.CIRCUMZENITHAL;
        f63248k = new f("rainbow-III-circumzenithal", 3, jVar2);
        j jVar3 = j.COMPRESSED;
        f63249l = new f("rainbow-III-compressed", 3, jVar3);
        f63250m = new f("rainbow-V-classic", 5, jVar);
        f63251n = new f("rainbow-V-circumzenithal", 5, jVar2);
        f63252o = new f("rainbow-V-compressed", 5, jVar3);
    }

    private f(String str, int i11, j jVar) {
        cg0.j hVar;
        this.f63261i = str;
        if (i11 == 3) {
            this.f63253a = 68;
            this.f63255c = 32;
            this.f63256d = 48;
            hVar = new eg0.h();
        } else {
            if (i11 != 5) {
                throw new IllegalArgumentException("No valid version. Please choose one of the following: 3, 5");
            }
            this.f63253a = 96;
            this.f63255c = 36;
            this.f63256d = 64;
            hVar = new eg0.j();
        }
        this.f63259g = hVar;
        int i12 = this.f63253a;
        int i13 = this.f63255c;
        this.f63254b = i12 + i13;
        int i14 = this.f63256d;
        this.f63257e = i12 + i13 + i14;
        this.f63258f = i13 + i14;
        this.f63260h = jVar;
    }

    cg0.j a() {
        return this.f63259g;
    }

    int b() {
        return 32;
    }

    int c() {
        return 32;
    }

    int d() {
        return this.f63258f;
    }

    int e() {
        return this.f63257e;
    }

    int f() {
        return this.f63255c;
    }

    int g() {
        return this.f63256d;
    }

    int h() {
        return this.f63253a;
    }

    j i() {
        return this.f63260h;
    }
}
