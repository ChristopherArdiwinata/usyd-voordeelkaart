package b1;

/* JADX INFO: compiled from: DynamicRange.java */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f9408c = new f0(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f0 f9409d = new f0(1, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f0 f9410e = new f0(2, 10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f0 f9411f = new f0(3, 10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f0 f9412g = new f0(4, 10);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f0 f9413h = new f0(5, 10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f0 f9414i = new f0(6, 10);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f0 f9415j = new f0(6, 8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9417b;

    public f0(int i11, int i12) {
        this.f9416a = i11;
        this.f9417b = i12;
    }

    private static String c(int i11) {
        switch (i11) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    public int a() {
        return this.f9417b;
    }

    public int b() {
        return this.f9416a;
    }

    public boolean d() {
        return e() && b() != 1 && a() == 10;
    }

    public boolean e() {
        return (b() == 0 || b() == 2 || a() == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (this.f9416a == f0Var.b() && this.f9417b == f0Var.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f9416a ^ 1000003) * 1000003) ^ this.f9417b;
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + c(this.f9416a) + ", bitDepth=" + this.f9417b + "}";
    }
}
