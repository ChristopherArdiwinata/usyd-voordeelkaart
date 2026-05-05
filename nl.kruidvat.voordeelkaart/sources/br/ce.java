package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private de f10709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f10710b;

    public final ce a(de deVar) {
        this.f10709a = deVar;
        return this;
    }

    public final ce b(Integer num) {
        this.f10710b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final fe d() {
        return new fe(this, null);
    }
}
