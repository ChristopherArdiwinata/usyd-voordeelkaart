package ch0;

/* JADX INFO: loaded from: classes6.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f13027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f13028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f13030j;

    public a(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f13021a = i11;
        this.f13022b = i12;
        this.f13024d = i13;
        this.f13025e = i15;
        this.f13026f = i16;
        this.f13023c = i12 / 2;
        this.f13028h = i14 / 8;
        this.f13029i = (i11 + 7) >>> 3;
        this.f13030j = ((i11 * 2) + 7) >>> 3;
        this.f13027g = new f(i11);
    }
}
