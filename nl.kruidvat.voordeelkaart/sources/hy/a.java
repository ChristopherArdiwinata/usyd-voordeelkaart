package hy;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* JADX INFO: compiled from: GenericGF.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f35734h = new a(4201, 4096, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f35735i = new a(1033, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f35736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f35737k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f35738l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f35739m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f35740n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f35741o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f35742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f35743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f35744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f35745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f35747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f35748g;

    static {
        a aVar = new a(67, 64, 1);
        f35736j = aVar;
        f35737k = new a(19, 16, 1);
        f35738l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f35739m = aVar2;
        f35740n = aVar2;
        f35741o = aVar;
    }

    public a(int i11, int i12, int i13) {
        this.f35747f = i11;
        this.f35746e = i12;
        this.f35748g = i13;
        this.f35742a = new int[i12];
        this.f35743b = new int[i12];
        int i14 = 1;
        for (int i15 = 0; i15 < i12; i15++) {
            this.f35742a[i15] = i14;
            i14 <<= 1;
            if (i14 >= i12) {
                i14 = (i14 ^ i11) & (i12 - 1);
            }
        }
        for (int i16 = 0; i16 < i12 - 1; i16++) {
            this.f35743b[this.f35742a[i16]] = i16;
        }
        this.f35744c = new b(this, new int[]{0});
        this.f35745d = new b(this, new int[]{1});
    }

    static int a(int i11, int i12) {
        return i11 ^ i12;
    }

    b b(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f35744c;
        }
        int[] iArr = new int[i11 + 1];
        iArr[0] = i12;
        return new b(this, iArr);
    }

    int c(int i11) {
        return this.f35742a[i11];
    }

    public int d() {
        return this.f35748g;
    }

    b e() {
        return this.f35744c;
    }

    int f(int i11) {
        if (i11 != 0) {
            return this.f35742a[(this.f35746e - this.f35743b[i11]) - 1];
        }
        throw new ArithmeticException();
    }

    int g(int i11) {
        if (i11 != 0) {
            return this.f35743b[i11];
        }
        throw new IllegalArgumentException();
    }

    int h(int i11, int i12) {
        if (i11 == 0 || i12 == 0) {
            return 0;
        }
        int[] iArr = this.f35742a;
        int[] iArr2 = this.f35743b;
        return iArr[(iArr2[i11] + iArr2[i12]) % (this.f35746e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f35747f) + ',' + this.f35746e + ')';
    }
}
