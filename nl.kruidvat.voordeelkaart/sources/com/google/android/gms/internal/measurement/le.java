package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class le implements ke {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j9 f15502b;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        f15501a = d9VarB.d("measurement.set_default_event_parameters_propagate_clear.client.dev", true);
        f15502b = d9VarB.d("measurement.set_default_event_parameters_propagate_clear.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.ke
    public final boolean zza() {
        return ((Boolean) f15501a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ke
    public final boolean zzb() {
        return ((Boolean) f15502b.d()).booleanValue();
    }
}
