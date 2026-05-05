package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xe f10725a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f10727c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final wj f10729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i1 f10730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i1 f10731g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f10726b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final fe f10728d = null;

    /* synthetic */ e3(c3 c3Var, d3 d3Var) {
        this.f10725a = c3Var.f10696a;
        this.f10727c = c3Var.f10697b;
        this.f10729e = c3Var.f10698c;
        this.f10730f = c3Var.f10699d;
        this.f10731g = c3Var.f10700e;
    }

    @p2(zza = 6)
    public final i1 a() {
        return this.f10730f;
    }

    @p2(zza = 7)
    public final i1 b() {
        return this.f10731g;
    }

    @p2(zza = 1)
    public final xe c() {
        return this.f10725a;
    }

    @p2(zza = 5)
    public final wj d() {
        return this.f10729e;
    }

    @p2(zza = 3)
    public final Boolean e() {
        return this.f10727c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e3)) {
            return false;
        }
        e3 e3Var = (e3) obj;
        return kq.p.a(this.f10725a, e3Var.f10725a) && kq.p.a(null, null) && kq.p.a(this.f10727c, e3Var.f10727c) && kq.p.a(null, null) && kq.p.a(this.f10729e, e3Var.f10729e) && kq.p.a(this.f10730f, e3Var.f10730f) && kq.p.a(this.f10731g, e3Var.f10731g);
    }

    public final int hashCode() {
        return kq.p.b(this.f10725a, null, this.f10727c, null, this.f10729e, this.f10730f, this.f10731g);
    }
}
