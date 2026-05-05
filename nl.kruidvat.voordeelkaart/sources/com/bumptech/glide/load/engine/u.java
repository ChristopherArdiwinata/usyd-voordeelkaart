package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: ResourceRecycler.java */
/* JADX INFO: loaded from: classes3.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f14279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f14280b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: ResourceRecycler.java */
    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((ln.c) message.obj).b();
            return true;
        }
    }

    u() {
    }

    synchronized void a(ln.c<?> cVar, boolean z11) {
        try {
            if (this.f14279a || z11) {
                this.f14280b.obtainMessage(1, cVar).sendToTarget();
            } else {
                this.f14279a = true;
                cVar.b();
                this.f14279a = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
