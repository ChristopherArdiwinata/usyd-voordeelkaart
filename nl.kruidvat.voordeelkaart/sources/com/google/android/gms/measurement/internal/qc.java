package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class qc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f16573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16574b;

    public qc(com.google.android.gms.common.util.e eVar) {
        kq.q.l(eVar);
        this.f16573a = eVar;
    }

    public final void a() {
        this.f16574b = this.f16573a.c();
    }

    public final void b() {
        this.f16574b = 0L;
    }

    public final boolean c(long j11) {
        return this.f16574b == 0 || this.f16573a.c() - this.f16574b >= 3600000;
    }
}
