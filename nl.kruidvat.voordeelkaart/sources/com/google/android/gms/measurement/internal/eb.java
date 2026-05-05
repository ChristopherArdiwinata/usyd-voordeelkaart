package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class eb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ae f16138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ vb f16139e;

    eb(vb vbVar, AtomicReference atomicReference, String str, String str2, String str3, ae aeVar) {
        this.f16135a = atomicReference;
        this.f16136b = str2;
        this.f16137c = str3;
        this.f16138d = aeVar;
        Objects.requireNonNull(vbVar);
        this.f16139e = vbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        vb vbVar;
        mr.d dVarN;
        AtomicReference atomicReference2 = this.f16135a;
        synchronized (atomicReference2) {
            try {
                try {
                    vbVar = this.f16139e;
                    dVarN = vbVar.N();
                } catch (RemoteException e11) {
                    this.f16139e.f16952a.a().o().d("(legacy) Failed to get conditional properties; remote exception", null, this.f16136b, e11);
                    this.f16135a.set(Collections.EMPTY_LIST);
                    atomicReference = this.f16135a;
                }
                if (dVarN == null) {
                    vbVar.f16952a.a().o().d("(legacy) Failed to get conditional properties; not connected to service", null, this.f16136b, this.f16137c);
                    atomicReference2.set(Collections.EMPTY_LIST);
                    atomicReference2.notify();
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    ae aeVar = this.f16138d;
                    kq.q.l(aeVar);
                    atomicReference2.set(dVarN.g3(this.f16136b, this.f16137c, aeVar));
                } else {
                    atomicReference2.set(dVarN.n0(null, this.f16136b, this.f16137c));
                }
                vbVar.J();
                atomicReference = this.f16135a;
                atomicReference.notify();
            } catch (Throwable th2) {
                this.f16135a.notify();
                throw th2;
            }
        }
    }
}
