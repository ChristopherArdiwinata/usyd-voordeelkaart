package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class q1 extends v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f15608a = new AtomicReference();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15609f;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0003, code lost:
    
        r2 = r2.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object u3(android.os.Bundle r2, java.lang.Class r3) {
        /*
            r0 = 0
            if (r2 == 0) goto L2d
            java.lang.String r1 = "r"
            java.lang.Object r2 = r2.get(r1)
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r3.cast(r2)     // Catch: java.lang.ClassCastException -> L10
            return r2
        L10:
            r0 = move-exception
            java.lang.String r3 = r3.getCanonicalName()
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getCanonicalName()
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r2}
            java.lang.String r3 = "Unexpected object type. Expected, Received: %s, %s"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            java.lang.String r3 = "AM"
            android.util.Log.w(r3, r2, r0)
            throw r0
        L2d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.q1.u3(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    public final String A(long j11) {
        return (String) u3(t3(j11), String.class);
    }

    @Override // com.google.android.gms.internal.measurement.w1
    public final void B(Bundle bundle) {
        AtomicReference atomicReference = this.f15608a;
        synchronized (atomicReference) {
            try {
                try {
                    atomicReference.set(bundle);
                    this.f15609f = true;
                } finally {
                    this.f15608a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Long C(long j11) {
        return (Long) u3(t3(j11), Long.class);
    }

    public final Bundle t3(long j11) {
        Bundle bundle;
        AtomicReference atomicReference = this.f15608a;
        synchronized (atomicReference) {
            if (!this.f15609f) {
                try {
                    atomicReference.wait(j11);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f15608a.get();
        }
        return bundle;
    }
}
