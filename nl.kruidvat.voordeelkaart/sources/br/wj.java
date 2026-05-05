package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class wj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1 f11283a;

    /* synthetic */ wj(uj ujVar, vj vjVar) {
        this.f11283a = ujVar.f11230a;
    }

    @p2(zza = 1)
    public final i1 a() {
        return this.f11283a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wj) {
            return kq.p.a(this.f11283a, ((wj) obj).f11283a);
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f11283a);
    }
}
