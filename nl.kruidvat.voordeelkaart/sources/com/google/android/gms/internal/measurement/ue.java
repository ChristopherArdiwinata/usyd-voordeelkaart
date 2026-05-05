package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ue implements te {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j9 f15710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j9 f15711c;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        d9VarB.d("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f15709a = d9VarB.d("measurement.audience.refresh_event_count_filters_timestamp", false);
        f15710b = d9VarB.d("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f15711c = d9VarB.d("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.te
    public final boolean e() {
        return ((Boolean) f15710b.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.te
    public final boolean g() {
        return ((Boolean) f15711c.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.te
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.te
    public final boolean zzb() {
        return ((Boolean) f15709a.d()).booleanValue();
    }
}
