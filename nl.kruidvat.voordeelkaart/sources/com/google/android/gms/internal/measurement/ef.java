package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ef implements df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15348a;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        d9VarB.d("measurement.gbraid_campaign.gbraid.client", true);
        f15348a = d9VarB.d("measurement.gbraid_campaign.stop_lgclid", false);
    }

    @Override // com.google.android.gms.internal.measurement.df
    public final boolean zza() {
        return ((Boolean) f15348a.d()).booleanValue();
    }
}
