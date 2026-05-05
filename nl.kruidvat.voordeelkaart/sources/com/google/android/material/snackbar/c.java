package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: SnackbarManager.java */
/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f18320e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Object f18321a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final Handler f18322b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0260c f18323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0260c f18324d;

    /* JADX INFO: compiled from: SnackbarManager.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (message.what != 0) {
                return false;
            }
            c.this.d((C0260c) message.obj);
            return true;
        }
    }

    /* JADX INFO: compiled from: SnackbarManager.java */
    interface b {
        void a(int i11);

        void show();
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SnackbarManager.java */
    private static class C0260c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        final WeakReference<b> f18326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f18328c;

        C0260c(int i11, b bVar) {
            this.f18326a = new WeakReference<>(bVar);
            this.f18327b = i11;
        }

        boolean a(b bVar) {
            return bVar != null && this.f18326a.get() == bVar;
        }
    }

    private c() {
    }

    private boolean a(@NonNull C0260c c0260c, int i11) {
        b bVar = c0260c.f18326a.get();
        if (bVar == null) {
            return false;
        }
        this.f18322b.removeCallbacksAndMessages(c0260c);
        bVar.a(i11);
        return true;
    }

    static c c() {
        if (f18320e == null) {
            f18320e = new c();
        }
        return f18320e;
    }

    private boolean f(b bVar) {
        C0260c c0260c = this.f18323c;
        return c0260c != null && c0260c.a(bVar);
    }

    private boolean g(b bVar) {
        C0260c c0260c = this.f18324d;
        return c0260c != null && c0260c.a(bVar);
    }

    private void l(@NonNull C0260c c0260c) {
        int i11 = c0260c.f18327b;
        if (i11 == -2) {
            return;
        }
        if (i11 <= 0) {
            i11 = i11 == -1 ? 1500 : 2750;
        }
        this.f18322b.removeCallbacksAndMessages(c0260c);
        Handler handler = this.f18322b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c0260c), i11);
    }

    private void n() {
        C0260c c0260c = this.f18324d;
        if (c0260c != null) {
            this.f18323c = c0260c;
            this.f18324d = null;
            b bVar = c0260c.f18326a.get();
            if (bVar != null) {
                bVar.show();
            } else {
                this.f18323c = null;
            }
        }
    }

    public void b(b bVar, int i11) {
        synchronized (this.f18321a) {
            try {
                if (f(bVar)) {
                    a(this.f18323c, i11);
                } else if (g(bVar)) {
                    a(this.f18324d, i11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void d(@NonNull C0260c c0260c) {
        synchronized (this.f18321a) {
            try {
                if (this.f18323c == c0260c || this.f18324d == c0260c) {
                    a(c0260c, 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean e(b bVar) {
        boolean z11;
        synchronized (this.f18321a) {
            try {
                z11 = f(bVar) || g(bVar);
            } finally {
            }
        }
        return z11;
    }

    public void h(b bVar) {
        synchronized (this.f18321a) {
            try {
                if (f(bVar)) {
                    this.f18323c = null;
                    if (this.f18324d != null) {
                        n();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void i(b bVar) {
        synchronized (this.f18321a) {
            try {
                if (f(bVar)) {
                    l(this.f18323c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void j(b bVar) {
        synchronized (this.f18321a) {
            try {
                if (f(bVar)) {
                    C0260c c0260c = this.f18323c;
                    if (!c0260c.f18328c) {
                        c0260c.f18328c = true;
                        this.f18322b.removeCallbacksAndMessages(c0260c);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void k(b bVar) {
        synchronized (this.f18321a) {
            try {
                if (f(bVar)) {
                    C0260c c0260c = this.f18323c;
                    if (c0260c.f18328c) {
                        c0260c.f18328c = false;
                        l(c0260c);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void m(int i11, b bVar) {
        synchronized (this.f18321a) {
            try {
                if (f(bVar)) {
                    C0260c c0260c = this.f18323c;
                    c0260c.f18327b = i11;
                    this.f18322b.removeCallbacksAndMessages(c0260c);
                    l(this.f18323c);
                    return;
                }
                if (g(bVar)) {
                    this.f18324d.f18327b = i11;
                } else {
                    this.f18324d = new C0260c(i11, bVar);
                }
                C0260c c0260c2 = this.f18323c;
                if (c0260c2 == null || !a(c0260c2, 4)) {
                    this.f18323c = null;
                    n();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
