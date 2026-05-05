package com.cyberfend.cyfsecurity;

import a.u0;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
class a implements u0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CCADialogActivity f14731a;

    /* JADX INFO: renamed from: com.cyberfend.cyfsecurity.a$a, reason: collision with other inner class name */
    class RunnableC0239a implements Runnable {

        /* JADX INFO: Incorrect field signature: LRPR/Hmp/LAm; */
        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f14732a;

        RunnableC0239a(float f11) {
            this.f14732a = f11;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f14731a.f14712d.setProgress(this.f14732a);
        }
    }

    a(CCADialogActivity cCADialogActivity) {
        this.f14731a = cCADialogActivity;
    }

    @Override // a.u0.b
    public void a(float f11) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0239a(f11));
    }

    @Override // a.u0.b
    public void b() {
        this.f14731a.f14712d.g();
        this.f14731a.finish();
    }
}
