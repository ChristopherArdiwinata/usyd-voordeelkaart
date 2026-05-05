package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class je {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f10852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private xe f10853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f10854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f10855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f10856e;

    public final je a(Boolean bool) {
        this.f10855d = bool;
        return this;
    }

    public final je b(Boolean bool) {
        this.f10856e = bool;
        return this;
    }

    public final je c(Long l11) {
        this.f10852a = Long.valueOf(l11.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final je d(xe xeVar) {
        this.f10853b = xeVar;
        return this;
    }

    public final je e(Boolean bool) {
        this.f10854c = bool;
        return this;
    }

    public final le f() {
        return new le(this, null);
    }
}
