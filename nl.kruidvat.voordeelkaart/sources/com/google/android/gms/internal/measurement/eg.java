package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class eg implements dg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15349a;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        f15349a = d9VarB.d("measurement.session_stitching_token_enabled", false);
        d9VarB.d("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.dg
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.dg
    public final boolean zzb() {
        return ((Boolean) f15349a.d()).booleanValue();
    }
}
