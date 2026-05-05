package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class fe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final de f10754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f10755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f10756c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f10757d = null;

    /* synthetic */ fe(ce ceVar, ee eeVar) {
        this.f10754a = ceVar.f10709a;
        this.f10755b = ceVar.f10710b;
    }

    @p2(zza = 1)
    public final de a() {
        return this.f10754a;
    }

    @p2(zza = 2)
    public final Integer b() {
        return this.f10755b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fe)) {
            return false;
        }
        fe feVar = (fe) obj;
        return kq.p.a(this.f10754a, feVar.f10754a) && kq.p.a(this.f10755b, feVar.f10755b) && kq.p.a(null, null) && kq.p.a(null, null);
    }

    public final int hashCode() {
        return kq.p.b(this.f10754a, this.f10755b, null, null);
    }
}
