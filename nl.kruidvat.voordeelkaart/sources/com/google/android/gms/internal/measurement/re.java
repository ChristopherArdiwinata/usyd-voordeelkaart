package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class re implements qe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j9 f15633b;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        d9VarB.d("measurement.collection.event_safelist", true);
        f15632a = d9VarB.d("measurement.service.store_null_safelist", true);
        f15633b = d9VarB.d("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.qe
    public final boolean e() {
        return ((Boolean) f15633b.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.qe
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.qe
    public final boolean zzb() {
        return ((Boolean) f15632a.d()).booleanValue();
    }
}
