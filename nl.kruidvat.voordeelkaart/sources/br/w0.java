package br;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class w0 extends j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f11262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y0 f11264c;

    w0(y0 y0Var, int i11) {
        this.f11264c = y0Var;
        this.f11262a = y0.l(y0Var, i11);
        this.f11263b = i11;
    }

    private final void a() {
        int i11 = this.f11263b;
        if (i11 == -1 || i11 >= this.f11264c.size() || !r.a(this.f11262a, y0.l(this.f11264c, this.f11263b))) {
            this.f11263b = this.f11264c.D(this.f11262a);
        }
    }

    @Override // br.j0, java.util.Map.Entry
    public final Object getKey() {
        return this.f11262a;
    }

    @Override // br.j0, java.util.Map.Entry
    public final Object getValue() {
        Map mapQ = this.f11264c.q();
        if (mapQ != null) {
            return mapQ.get(this.f11262a);
        }
        a();
        int i11 = this.f11263b;
        if (i11 == -1) {
            return null;
        }
        return y0.o(this.f11264c, i11);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapQ = this.f11264c.q();
        if (mapQ != null) {
            return mapQ.put(this.f11262a, obj);
        }
        a();
        int i11 = this.f11263b;
        if (i11 == -1) {
            this.f11264c.put(this.f11262a, obj);
            return null;
        }
        y0 y0Var = this.f11264c;
        Object objO = y0.o(y0Var, i11);
        y0.s(y0Var, this.f11263b, obj);
        return objO;
    }
}
