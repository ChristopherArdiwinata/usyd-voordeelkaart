package dh0;

import com.adyen.threeds2.R;

/* JADX INFO: loaded from: classes6.dex */
public class f implements cg0.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int[] f24284h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final f f24289m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final f f24290n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f24301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f24302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f24303g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int[] f24285i = {10, 9, 6, 0};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int[] f24286j = {7, 2, 1, 0};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f24287k = {8, 0};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int[] f24288l = {7, 2, 1, 0};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f24291o = new f("mceliece460896", 13, 4608, 96, f24285i, false, 192);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f f24292p = new f("mceliece460896f", 13, 4608, 96, f24285i, true, 192);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final f f24293q = new f("mceliece6688128", 13, 6688, 128, f24286j, false, 256);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final f f24294r = new f("mceliece6688128f", 13, 6688, 128, f24286j, true, 256);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final f f24295x = new f("mceliece6960119", 13, 6960, R.styleable.AppCompatTheme_windowActionModeOverlay, f24287k, false, 256);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final f f24296y = new f("mceliece6960119f", 13, 6960, R.styleable.AppCompatTheme_windowActionModeOverlay, f24287k, true, 256);
    public static final f A = new f("mceliece8192128", 13, 8192, 128, f24288l, false, 256);
    public static final f B = new f("mceliece8192128f", 13, 8192, 128, f24288l, true, 256);

    static {
        int[] iArr = {3, 1, 0};
        f24284h = iArr;
        f24289m = new f("mceliece348864", 12, 3488, 64, iArr, false, 128);
        f24290n = new f("mceliece348864f", 12, 3488, 64, f24284h, true, 128);
    }

    private f(String str, int i11, int i12, int i13, int[] iArr, boolean z11, int i14) {
        this.f24297a = str;
        this.f24298b = i11;
        this.f24299c = i12;
        this.f24300d = i13;
        this.f24301e = z11;
        this.f24302f = i14;
        this.f24303g = new d(i11, i12, i13, iArr, z11, i14);
    }

    d a() {
        return this.f24303g;
    }

    public String b() {
        return this.f24297a;
    }

    public int c() {
        return this.f24300d;
    }
}
