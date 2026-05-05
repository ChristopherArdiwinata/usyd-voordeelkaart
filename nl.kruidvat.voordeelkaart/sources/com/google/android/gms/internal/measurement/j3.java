package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class j3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f15446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f15447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f15448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ u3 f15449d;

    j3(u3 u3Var, boolean z11) {
        Objects.requireNonNull(u3Var);
        this.f15449d = u3Var;
        this.f15446a = u3Var.f15695b.a();
        this.f15447b = u3Var.f15695b.c();
        this.f15448c = z11;
    }

    abstract void a() throws RemoteException;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f15449d.j()) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e11) {
            this.f15449d.h(e11, false, this.f15448c);
            b();
        }
    }

    protected void b() {
    }
}
