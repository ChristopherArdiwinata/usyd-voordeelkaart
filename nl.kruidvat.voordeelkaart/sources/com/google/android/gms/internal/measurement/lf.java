package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class lf implements kf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15503a;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        d9VarB.d("measurement.sdk.collection.enable_extend_user_property_size", true);
        f15503a = d9VarB.d("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        d9VarB.c("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.kf
    public final boolean zza() {
        return ((Boolean) f15503a.d()).booleanValue();
    }
}
