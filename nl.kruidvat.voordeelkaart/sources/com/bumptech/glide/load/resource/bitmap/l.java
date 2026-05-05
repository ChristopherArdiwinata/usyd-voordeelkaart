package com.bumptech.glide.load.resource.bitmap;

/* JADX INFO: compiled from: DownsampleStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f14345a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f14346b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f14347c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f14348d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f14349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f14350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f14351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final jn.f<l> f14352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final boolean f14353i;

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class a extends l {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i11, int i12, int i13, int i14) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i11, int i12, int i13, int i14) {
            if (Math.min(i12 / i14, i11 / i13) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class b extends l {
        b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i11, int i12, int i13, int i14) {
            return g.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i11, int i12, int i13, int i14) {
            int iCeil = (int) Math.ceil(Math.max(i12 / i14, i11 / i13));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class c extends l {
        c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i11, int i12, int i13, int i14) {
            return b(i11, i12, i13, i14) == 1.0f ? g.QUALITY : l.f14347c.a(i11, i12, i13, i14);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i11, int i12, int i13, int i14) {
            return Math.min(1.0f, l.f14347c.b(i11, i12, i13, i14));
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class d extends l {
        d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i11, int i12, int i13, int i14) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i11, int i12, int i13, int i14) {
            return Math.max(i13 / i11, i14 / i12);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class e extends l {
        e() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i11, int i12, int i13, int i14) {
            return l.f14353i ? g.QUALITY : g.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i11, int i12, int i13, int i14) {
            if (l.f14353i) {
                return Math.min(i13 / i11, i14 / i12);
            }
            if (Math.max(i12 / i14, i11 / i13) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class f extends l {
        f() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public g a(int i11, int i12, int i13, int i14) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l
        public float b(int i11, int i12, int i13, int i14) {
            return 1.0f;
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f14349e = dVar;
        f14350f = new f();
        f14351g = dVar;
        f14352h = jn.f.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f14353i = true;
    }

    public abstract g a(int i11, int i12, int i13, int i14);

    public abstract float b(int i11, int i12, int i13, int i14);
}
