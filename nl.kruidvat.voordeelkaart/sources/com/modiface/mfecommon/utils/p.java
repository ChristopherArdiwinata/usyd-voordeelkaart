package com.modiface.mfecommon.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class p extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20801c = "MFEThread";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected WeakReference<c> f20802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Handler f20803b;

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f20805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f20806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f20807c;

        b(Object obj, Runnable runnable, AtomicBoolean atomicBoolean) {
            this.f20805a = obj;
            this.f20806b = runnable;
            this.f20807c = atomicBoolean;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f20805a) {
                this.f20806b.run();
                this.f20807c.set(true);
                this.f20805a.notify();
            }
        }
    }

    public interface c {
        boolean handleMessage(Message message);
    }

    public p(String str) {
        super(str);
        this.f20802a = new WeakReference<>(null);
        this.f20803b = null;
        start();
        this.f20803b = new Handler(getLooper(), this);
    }

    public void a(c cVar) {
        this.f20802a = new WeakReference<>(cVar);
    }

    public boolean b(Runnable runnable) {
        return b(runnable, false);
    }

    public void finalize() throws Throwable {
        a();
        super.finalize();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        c cVar = this.f20802a.get();
        if (cVar != null) {
            return cVar.handleMessage(message);
        }
        return false;
    }

    public void a() {
        b(new a());
        quitSafely();
        this.f20803b = null;
    }

    public boolean b(Runnable runnable, boolean z11) {
        if (runnable == null) {
            throw new IllegalArgumentException("cannot run null runnable in runSynchronously in MFEThread");
        }
        boolean z12 = false;
        if (this.f20803b == null) {
            return false;
        }
        Object obj = new Object();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        boolean zA = a(new b(obj, runnable, atomicBoolean), z11);
        if (!zA) {
            atomicBoolean.set(true);
        }
        synchronized (obj) {
            try {
                if (!atomicBoolean.get()) {
                    obj.wait();
                }
                z12 = zA;
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        return z12;
    }

    public boolean a(Runnable runnable) {
        return a(runnable, false);
    }

    public boolean a(Runnable runnable, boolean z11) {
        if (runnable != null) {
            Handler handler = this.f20803b;
            if (handler == null) {
                return false;
            }
            return z11 ? handler.postAtFrontOfQueue(runnable) : handler.post(runnable);
        }
        throw new IllegalArgumentException("cannot run null runnable in runAsync in MFEThread");
    }

    public Handler b() {
        return this.f20803b;
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }
}
