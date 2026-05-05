package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t4 f15396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15397b;

    public h0(t4 t4Var, String str) {
        this.f15396a = t4Var;
        this.f15397b = str;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final t4 a(p pVar) {
        t4 t4Var = this.f15396a;
        t4Var.f(this.f15397b, pVar);
        return t4Var;
    }
}
