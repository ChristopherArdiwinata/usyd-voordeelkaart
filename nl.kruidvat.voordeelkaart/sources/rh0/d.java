package rh0;

/* JADX INFO: loaded from: classes6.dex */
public class d implements cg0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f65887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f65889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f65890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f65871e = new d("lightsaberkem128r3", 2, 128, false, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f65872f = new d("saberkem128r3", 3, 128, false, false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f65873g = new d("firesaberkem128r3", 4, 128, false, false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f65874h = new d("lightsaberkem192r3", 2, 192, false, false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f65875i = new d("saberkem192r3", 3, 192, false, false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f65876j = new d("firesaberkem192r3", 4, 192, false, false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f65877k = new d("lightsaberkem256r3", 2, 256, false, false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f65878l = new d("saberkem256r3", 3, 256, false, false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f65879m = new d("firesaberkem256r3", 4, 256, false, false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f65880n = new d("lightsaberkem90sr3", 2, 256, true, false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f65881o = new d("saberkem90sr3", 3, 256, true, false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f65882p = new d("firesaberkem90sr3", 4, 256, true, false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f65883q = new d("ulightsaberkemr3", 2, 256, false, true);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f65884r = new d("usaberkemr3", 3, 256, false, true);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d f65885x = new d("ufiresaberkemr3", 4, 256, false, true);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final d f65886y = new d("ulightsaberkem90sr3", 2, 256, true, true);
    public static final d A = new d("usaberkem90sr3", 3, 256, true, true);
    public static final d B = new d("ufiresaberkem90sr3", 4, 256, true, true);

    public d(String str, int i11, int i12, boolean z11, boolean z12) {
        this.f65887a = str;
        this.f65888b = i11;
        this.f65889c = i12;
        this.f65890d = new b(i11, i12, z11, z12);
    }
}
