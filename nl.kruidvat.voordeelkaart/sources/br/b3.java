package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e3 f10669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f10670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private yd f10671c;

    public final b3 a(Integer num) {
        this.f10670b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final b3 b(yd ydVar) {
        this.f10671c = ydVar;
        return this;
    }

    public final b3 c(e3 e3Var) {
        this.f10669a = e3Var;
        return this;
    }

    public final g3 e() {
        return new g3(this, null);
    }
}
