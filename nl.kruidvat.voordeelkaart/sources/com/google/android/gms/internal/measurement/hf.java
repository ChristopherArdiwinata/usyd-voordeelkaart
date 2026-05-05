package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class hf implements gf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15415a;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        d9VarB.d("measurement.gmscore_feature_tracking", true);
        f15415a = d9VarB.d("measurement.gmscore_client_telemetry", false);
    }

    @Override // com.google.android.gms.internal.measurement.gf
    public final boolean zza() {
        return ((Boolean) f15415a.d()).booleanValue();
    }
}
