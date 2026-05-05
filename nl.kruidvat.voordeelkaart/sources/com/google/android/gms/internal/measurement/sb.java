package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class sb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile jc f15655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile fa f15656b;

    public final jc a(jc jcVar) {
        jc jcVar2 = this.f15655a;
        this.f15656b = null;
        this.f15655a = jcVar;
        return jcVar2;
    }

    public final int b() {
        if (this.f15656b != null) {
            return ((ea) this.f15656b).f15343c.length;
        }
        if (this.f15655a != null) {
            return this.f15655a.a();
        }
        return 0;
    }

    public final fa c() {
        if (this.f15656b != null) {
            return this.f15656b;
        }
        synchronized (this) {
            try {
                if (this.f15656b != null) {
                    return this.f15656b;
                }
                if (this.f15655a == null) {
                    this.f15656b = fa.f15368b;
                } else {
                    this.f15656b = this.f15655a.b();
                }
                return this.f15656b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
