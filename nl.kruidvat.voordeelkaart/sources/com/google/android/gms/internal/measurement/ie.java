package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ie implements he {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j9 f15435b;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        d9VarB.d("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        d9VarB.d("measurement.set_default_event_parameters_with_backfill.service", true);
        d9VarB.c("measurement.id.set_default_event_parameters.fix_service_request_ordering", 0L);
        f15434a = d9VarB.d("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f15435b = d9VarB.d("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        d9VarB.d("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    @Override // com.google.android.gms.internal.measurement.he
    public final boolean zza() {
        return ((Boolean) f15434a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.he
    public final boolean zzb() {
        return ((Boolean) f15435b.d()).booleanValue();
    }
}
