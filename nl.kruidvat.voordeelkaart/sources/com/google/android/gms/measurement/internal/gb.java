package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class gb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ae f16219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f16220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ vb f16221f;

    gb(vb vbVar, AtomicReference atomicReference, String str, String str2, String str3, ae aeVar, boolean z11) {
        this.f16216a = atomicReference;
        this.f16217b = str2;
        this.f16218c = str3;
        this.f16219d = aeVar;
        this.f16220e = z11;
        Objects.requireNonNull(vbVar);
        this.f16221f = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        vb vbVar;
        mr.d dVarN;
        AtomicReference atomicReference2 = this.f16216a;
        synchronized (atomicReference2) {
            try {
                try {
                    vbVar = this.f16221f;
                    dVarN = vbVar.N();
                } catch (RemoteException e11) {
                    this.f16221f.f16952a.a().o().d("(legacy) Failed to get user properties; remote exception", null, this.f16217b, e11);
                    this.f16216a.set(Collections.EMPTY_LIST);
                    atomicReference = this.f16216a;
                }
                if (dVarN == null) {
                    vbVar.f16952a.a().o().d("(legacy) Failed to get user properties; not connected to service", null, this.f16217b, this.f16218c);
                    atomicReference2.set(Collections.EMPTY_LIST);
                    atomicReference2.notify();
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    ae aeVar = this.f16219d;
                    kq.q.l(aeVar);
                    atomicReference2.set(dVarN.X2(this.f16217b, this.f16218c, this.f16220e, aeVar));
                } else {
                    atomicReference2.set(dVarN.F(null, this.f16217b, this.f16218c, this.f16220e));
                }
                vbVar.J();
                atomicReference = this.f16216a;
                atomicReference.notify();
            } catch (Throwable th2) {
                this.f16216a.notify();
                throw th2;
            }
        }
    }
}
