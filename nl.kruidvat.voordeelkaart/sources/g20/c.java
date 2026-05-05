package g20;

/* JADX INFO: compiled from: COSBoolean.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f30852c = {116, 114, 117, 101};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f30853d = {102, 97, 108, 115, 101};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f30854e = new c(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f30855f = new c(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f30856b;

    private c(boolean z11) {
        this.f30856b = z11;
    }

    public static c r0(boolean z11) {
        return z11 ? f30854e : f30855f;
    }

    public boolean A0() {
        return this.f30856b;
    }

    public String toString() {
        return String.valueOf(this.f30856b);
    }
}
