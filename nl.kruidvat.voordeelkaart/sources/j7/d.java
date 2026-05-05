package j7;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: CancellationSignal.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f41458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f41459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f41460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f41461d;

    /* JADX INFO: compiled from: CancellationSignal.java */
    public interface a {
        void onCancel();
    }

    private void c() {
        while (this.f41461d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f41458a) {
                    return;
                }
                this.f41458a = true;
                this.f41461d = true;
                a aVar = this.f41459b;
                Object obj = this.f41460c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th2) {
                        synchronized (this) {
                            this.f41461d = false;
                            notifyAll();
                            throw th2;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f41461d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public void b(a aVar) {
        synchronized (this) {
            try {
                c();
                if (this.f41459b == aVar) {
                    return;
                }
                this.f41459b = aVar;
                if (this.f41458a && aVar != null) {
                    aVar.onCancel();
                }
            } finally {
            }
        }
    }
}
