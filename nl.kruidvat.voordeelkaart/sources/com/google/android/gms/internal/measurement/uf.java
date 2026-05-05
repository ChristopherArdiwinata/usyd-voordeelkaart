package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class uf implements tf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15712a;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        f15712a = d9VarB.d("measurement.add_first_launch_logging_timestamp.service", false);
        d9VarB.c("measurement.id.add_first_launch_logging_timestamp.service", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.tf
    public final boolean zza() {
        return ((Boolean) f15712a.d()).booleanValue();
    }
}
