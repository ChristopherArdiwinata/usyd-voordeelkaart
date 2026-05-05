package oo;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ByteQuadsCanonicalizer.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final AtomicReference<C0901a> f58313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f58314c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int[] f58317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f58318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f58319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f58320i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f58322k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f58312a = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f58321j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f58323l = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final boolean f58315d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final boolean f58316e = true;

    /* JADX INFO: renamed from: oo.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteQuadsCanonicalizer.java */
    private static final class C0901a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58326c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f58327d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String[] f58328e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f58329f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f58330g;

        public C0901a(int i11, int i12, int i13, int[] iArr, String[] strArr, int i14, int i15) {
            this.f58324a = i11;
            this.f58325b = i12;
            this.f58326c = i13;
            this.f58327d = iArr;
            this.f58328e = strArr;
            this.f58329f = i14;
            this.f58330g = i15;
        }

        public static C0901a a(int i11) {
            int i12 = i11 << 3;
            return new C0901a(i11, 0, a.a(i11), new int[i12], new String[i11 << 1], i12 - i11, i12);
        }
    }

    private a(int i11, int i12) {
        this.f58314c = i12;
        int i13 = 16;
        if (i11 < 16) {
            i11 = i13;
        } else if (((i11 - 1) & i11) != 0) {
            while (i13 < i11) {
                i13 += i13;
            }
            i11 = i13;
        }
        this.f58313b = new AtomicReference<>(C0901a.a(i11));
    }

    static int a(int i11) {
        int i12 = i11 >> 2;
        if (i12 < 64) {
            return 4;
        }
        if (i12 <= 256) {
            return 5;
        }
        return i12 <= 1024 ? 6 : 7;
    }

    private final int b() {
        int i11 = this.f58318g;
        return (i11 << 3) - i11;
    }

    public static a c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return d((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    protected static a d(int i11) {
        return new a(64, i11);
    }

    public int e() {
        int i11 = this.f58319h;
        int i12 = 0;
        for (int i13 = 3; i13 < i11; i13 += 4) {
            if (this.f58317f[i13] != 0) {
                i12++;
            }
        }
        return i12;
    }

    public int f() {
        int i11 = this.f58320i;
        int i12 = 0;
        for (int i13 = this.f58319h + 3; i13 < i11; i13 += 4) {
            if (this.f58317f[i13] != 0) {
                i12++;
            }
        }
        return i12;
    }

    public int g() {
        return (this.f58322k - b()) >> 2;
    }

    public int h() {
        int i11 = this.f58320i + 3;
        int i12 = this.f58318g + i11;
        int i13 = 0;
        while (i11 < i12) {
            if (this.f58317f[i11] != 0) {
                i13++;
            }
            i11 += 4;
        }
        return i13;
    }

    public int i() {
        int i11 = this.f58318g << 3;
        int i12 = 0;
        for (int i13 = 3; i13 < i11; i13 += 4) {
            if (this.f58317f[i13] != 0) {
                i12++;
            }
        }
        return i12;
    }

    public String toString() {
        int iE = e();
        int iF = f();
        int iH = h();
        int iG = g();
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", a.class.getName(), Integer.valueOf(this.f58321j), Integer.valueOf(this.f58318g), Integer.valueOf(iE), Integer.valueOf(iF), Integer.valueOf(iH), Integer.valueOf(iG), Integer.valueOf(iE + iF + iH + iG), Integer.valueOf(i()));
    }
}
