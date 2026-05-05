package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class nd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pd f16443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16444b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16445c = d();

    public nd(pd pdVar) {
        this.f16443a = pdVar;
    }

    private final long d() {
        pd pdVar = this.f16443a;
        kq.q.l(pdVar);
        long jLongValue = ((Long) c5.f16029v.b(null)).longValue();
        long jLongValue2 = ((Long) c5.f16031w.b(null)).longValue();
        for (int i11 = 1; i11 < this.f16444b; i11++) {
            jLongValue += jLongValue;
            if (jLongValue >= jLongValue2) {
                break;
            }
        }
        return pdVar.e().a() + Math.min(jLongValue, jLongValue2);
    }

    public final void a() {
        this.f16444b++;
        this.f16445c = d();
    }

    public final boolean b() {
        return this.f16443a.e().a() >= this.f16445c;
    }

    final /* synthetic */ long c() {
        return this.f16445c;
    }
}
