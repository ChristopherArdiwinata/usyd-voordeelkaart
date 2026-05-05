package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class tc implements gc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jc f15685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f15687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15688d;

    tc(jc jcVar, String str, Object[] objArr) {
        this.f15685a = jcVar;
        this.f15686b = str;
        this.f15687c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f15688d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 1;
        int i13 = 13;
        while (true) {
            int i14 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f15688d = i11 | (cCharAt2 << i13);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i13;
                i13 += 13;
                i12 = i14;
            }
        }
    }

    final String a() {
        return this.f15686b;
    }

    final Object[] b() {
        return this.f15687c;
    }

    @Override // com.google.android.gms.internal.measurement.gc
    public final int e() {
        int i11 = this.f15688d;
        if ((i11 & 1) != 0) {
            return 1;
        }
        return (i11 & 4) == 4 ? 3 : 2;
    }

    @Override // com.google.android.gms.internal.measurement.gc
    public final boolean zza() {
        return (this.f15688d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.gc
    public final jc zzb() {
        return this.f15685a;
    }
}
