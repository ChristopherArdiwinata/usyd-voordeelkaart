package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class vd implements ud {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15730a;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        f15730a = d9VarB.d("measurement.service.ad_impression.convert_value_to_double", true);
        d9VarB.d("measurement.service.separate_public_internal_event_blacklisting", true);
        d9VarB.d("measurement.service.ad_impression", true);
    }

    @Override // com.google.android.gms.internal.measurement.ud
    public final boolean zza() {
        return ((Boolean) f15730a.d()).booleanValue();
    }
}
