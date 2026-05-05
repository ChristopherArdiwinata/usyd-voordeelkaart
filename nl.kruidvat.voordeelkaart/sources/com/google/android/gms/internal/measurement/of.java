package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class of implements nf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j9 f15582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j9 f15583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j9 f15584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j9 f15585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j9 f15586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j9 f15587f;

    static {
        d9 d9VarB = new d9(y8.a("com.google.android.gms.measurement")).a().b();
        f15582a = d9VarB.d("measurement.test.boolean_flag", false);
        f15583b = d9VarB.c("measurement.test.cached_long_flag", -1L);
        f15584c = d9VarB.e("measurement.test.double_flag", -3.0d);
        f15585d = d9VarB.c("measurement.test.int_flag", -2L);
        f15586e = d9VarB.c("measurement.test.long_flag", -1L);
        f15587f = d9VarB.f("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.nf
    public final double e() {
        return ((Double) f15584c.d()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.nf
    public final long f() {
        return ((Long) f15586e.d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.nf
    public final long g() {
        return ((Long) f15585d.d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.nf
    public final String h() {
        return (String) f15587f.d();
    }

    @Override // com.google.android.gms.internal.measurement.nf
    public final boolean zza() {
        return ((Boolean) f15582a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.nf
    public final long zzb() {
        return ((Long) f15583b.d()).longValue();
    }
}
