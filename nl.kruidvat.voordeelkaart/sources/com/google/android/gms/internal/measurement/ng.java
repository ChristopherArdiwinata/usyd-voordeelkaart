package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ng implements mg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15566a;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        f15566a = d9VarB.d("measurement.tcf.consent_fix", true);
        d9VarB.d("measurement.tcf.client", true);
        d9VarB.d("measurement.tcf.empty_pref_fix", true);
    }

    @Override // com.google.android.gms.internal.measurement.mg
    public final boolean zza() {
        return ((Boolean) f15566a.d()).booleanValue();
    }
}
