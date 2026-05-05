package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t4 f15339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15340b;

    public e0(t4 t4Var, String str) {
        this.f15339a = t4Var;
        this.f15340b = str;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final t4 a(p pVar) {
        t4 t4VarC = this.f15339a.c();
        t4VarC.g(this.f15340b, pVar);
        return t4VarC;
    }
}
