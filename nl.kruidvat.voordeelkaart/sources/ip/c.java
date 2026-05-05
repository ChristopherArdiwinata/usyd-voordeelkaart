package ip;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: ArrayBuilders.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f39893a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0566c f39894b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f39895c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f39896d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f39897e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f39898f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f39899g = null;

    /* JADX INFO: compiled from: ArrayBuilders.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f39900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f39901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f39902c;

        a(Class cls, int i11, Object obj) {
            this.f39900a = cls;
            this.f39901b = i11;
            this.f39902c = obj;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!ip.h.H(obj, this.f39900a) || Array.getLength(obj) != this.f39901b) {
                return false;
            }
            for (int i11 = 0; i11 < this.f39901b; i11++) {
                Object obj2 = Array.get(this.f39902c, i11);
                Object obj3 = Array.get(obj, i11);
                if (obj2 != obj3 && obj2 != null && !obj2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: ArrayBuilders.java */
    public static final class b extends w<boolean[]> {
        @Override // ip.w
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final boolean[] a(int i11) {
            return new boolean[i11];
        }
    }

    /* JADX INFO: renamed from: ip.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayBuilders.java */
    public static final class C0566c extends w<byte[]> {
        @Override // ip.w
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final byte[] a(int i11) {
            return new byte[i11];
        }
    }

    /* JADX INFO: compiled from: ArrayBuilders.java */
    public static final class d extends w<double[]> {
        @Override // ip.w
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final double[] a(int i11) {
            return new double[i11];
        }
    }

    /* JADX INFO: compiled from: ArrayBuilders.java */
    public static final class e extends w<float[]> {
        @Override // ip.w
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final float[] a(int i11) {
            return new float[i11];
        }
    }

    /* JADX INFO: compiled from: ArrayBuilders.java */
    public static final class f extends w<int[]> {
        @Override // ip.w
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final int[] a(int i11) {
            return new int[i11];
        }
    }

    /* JADX INFO: compiled from: ArrayBuilders.java */
    public static final class g extends w<long[]> {
        @Override // ip.w
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final long[] a(int i11) {
            return new long[i11];
        }
    }

    /* JADX INFO: compiled from: ArrayBuilders.java */
    public static final class h extends w<short[]> {
        @Override // ip.w
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final short[] a(int i11) {
            return new short[i11];
        }
    }

    public static Object a(Object obj) {
        return new a(obj.getClass(), Array.getLength(obj), obj);
    }

    public b b() {
        if (this.f39893a == null) {
            this.f39893a = new b();
        }
        return this.f39893a;
    }

    public C0566c c() {
        if (this.f39894b == null) {
            this.f39894b = new C0566c();
        }
        return this.f39894b;
    }

    public d d() {
        if (this.f39899g == null) {
            this.f39899g = new d();
        }
        return this.f39899g;
    }

    public e e() {
        if (this.f39898f == null) {
            this.f39898f = new e();
        }
        return this.f39898f;
    }

    public f f() {
        if (this.f39896d == null) {
            this.f39896d = new f();
        }
        return this.f39896d;
    }

    public g g() {
        if (this.f39897e == null) {
            this.f39897e = new g();
        }
        return this.f39897e;
    }

    public h h() {
        if (this.f39895c == null) {
            this.f39895c = new h();
        }
        return this.f39895c;
    }
}
