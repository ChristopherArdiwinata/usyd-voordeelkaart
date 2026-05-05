package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class rf implements qf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j9 f15635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j9 f15636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j9 f15637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j9 f15638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j9 f15639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j9 f15640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j9 f15641h;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        d9VarB.d("measurement.rb.attribution.ad_campaign_info", true);
        d9VarB.d("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        f15634a = d9VarB.d("measurement.rb.attribution.client2", true);
        f15635b = d9VarB.d("measurement.rb.attribution.followup1.service", false);
        d9VarB.d("measurement.rb.attribution.client.get_trigger_uris_async", true);
        f15636c = d9VarB.d("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        d9VarB.d("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f15637d = d9VarB.d("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        f15638e = d9VarB.d("measurement.rb.attribution.retry_disposition", false);
        f15639f = d9VarB.d("measurement.rb.attribution.service", true);
        f15640g = d9VarB.d("measurement.rb.attribution.enable_trigger_redaction", true);
        f15641h = d9VarB.d("measurement.rb.attribution.uuid_generation", true);
        d9VarB.c("measurement.id.rb.attribution.retry_disposition", 0L);
        d9VarB.d("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.google.android.gms.internal.measurement.qf
    public final boolean c() {
        return ((Boolean) f15641h.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.qf
    public final boolean d() {
        return ((Boolean) f15640g.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.qf
    public final boolean e() {
        return ((Boolean) f15635b.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.qf
    public final boolean f() {
        return ((Boolean) f15637d.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.qf
    public final boolean g() {
        return ((Boolean) f15636c.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.qf
    public final boolean h() {
        return ((Boolean) f15638e.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.qf
    public final boolean i() {
        return ((Boolean) f15639f.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.qf
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.qf
    public final boolean zzb() {
        return ((Boolean) f15634a.d()).booleanValue();
    }
}
