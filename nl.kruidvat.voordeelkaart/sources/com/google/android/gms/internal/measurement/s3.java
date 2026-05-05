package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final x f15648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final t4 f15649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final t4 f15650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final w7 f15651d;

    public s3() {
        x xVar = new x();
        this.f15648a = xVar;
        t4 t4Var = new t4(null, xVar);
        this.f15650c = t4Var;
        this.f15649b = t4Var.c();
        w7 w7Var = new w7();
        this.f15651d = w7Var;
        t4Var.e("require", new yg(w7Var));
        w7Var.a("internal.platform", a3.f15215a);
        t4Var.e("runtime.counter", new i(Double.valueOf(0.0d)));
    }

    public final p a(t4 t4Var, b8... b8VarArr) {
        p pVarB = p.f15590w;
        for (b8 b8Var : b8VarArr) {
            pVarB = v6.b(b8Var);
            u5.l(this.f15650c);
            if ((pVarB instanceof q) || (pVarB instanceof o)) {
                pVarB = this.f15648a.b(t4Var, pVarB);
            }
        }
        return pVarB;
    }
}
