package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class hg implements gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15416a;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        f15416a = d9VarB.d("measurement.client.sessions.enable_fix_background_engagement", false);
        d9VarB.d("measurement.client.sessions.enable_pause_engagement_in_background", true);
        d9VarB.c("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.gg
    public final boolean zza() {
        return ((Boolean) f15416a.d()).booleanValue();
    }
}
