package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class qg implements pg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15618a = new d9(y8.a("com.google.android.gms.measurement")).a().b().d("measurement.integration.disable_firebase_instance_id", false);

    @Override // com.google.android.gms.internal.measurement.pg
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.pg
    public final boolean zzb() {
        return ((Boolean) f15618a.d()).booleanValue();
    }
}
