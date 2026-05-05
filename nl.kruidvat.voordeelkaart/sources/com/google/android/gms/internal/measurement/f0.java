package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class f0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t4 f15352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15353b;

    public f0(t4 t4Var, String str) {
        this.f15352a = t4Var;
        this.f15353b = str;
    }

    @Override // com.google.android.gms.internal.measurement.g0
    public final t4 a(p pVar) {
        t4 t4VarC = this.f15352a.c();
        t4VarC.f(this.f15353b, pVar);
        return t4VarC;
    }
}
