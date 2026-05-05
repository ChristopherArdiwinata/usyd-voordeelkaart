package androidx.appcompat.widget;

/* JADX INFO: compiled from: RtlSpacingHelper.java */
/* JADX INFO: loaded from: classes.dex */
class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3617a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3618b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3619c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3620d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3621e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3622f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3623g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3624h = false;

    k0() {
    }

    public int a() {
        return this.f3623g ? this.f3617a : this.f3618b;
    }

    public int b() {
        return this.f3617a;
    }

    public int c() {
        return this.f3618b;
    }

    public int d() {
        return this.f3623g ? this.f3618b : this.f3617a;
    }

    public void e(int i11, int i12) {
        this.f3624h = false;
        if (i11 != Integer.MIN_VALUE) {
            this.f3621e = i11;
            this.f3617a = i11;
        }
        if (i12 != Integer.MIN_VALUE) {
            this.f3622f = i12;
            this.f3618b = i12;
        }
    }

    public void f(boolean z11) {
        if (z11 == this.f3623g) {
            return;
        }
        this.f3623g = z11;
        if (!this.f3624h) {
            this.f3617a = this.f3621e;
            this.f3618b = this.f3622f;
            return;
        }
        if (z11) {
            int i11 = this.f3620d;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f3621e;
            }
            this.f3617a = i11;
            int i12 = this.f3619c;
            if (i12 == Integer.MIN_VALUE) {
                i12 = this.f3622f;
            }
            this.f3618b = i12;
            return;
        }
        int i13 = this.f3619c;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f3621e;
        }
        this.f3617a = i13;
        int i14 = this.f3620d;
        if (i14 == Integer.MIN_VALUE) {
            i14 = this.f3622f;
        }
        this.f3618b = i14;
    }

    public void g(int i11, int i12) {
        this.f3619c = i11;
        this.f3620d = i12;
        this.f3624h = true;
        if (this.f3623g) {
            if (i12 != Integer.MIN_VALUE) {
                this.f3617a = i12;
            }
            if (i11 != Integer.MIN_VALUE) {
                this.f3618b = i11;
                return;
            }
            return;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f3617a = i11;
        }
        if (i12 != Integer.MIN_VALUE) {
            this.f3618b = i12;
        }
    }
}
