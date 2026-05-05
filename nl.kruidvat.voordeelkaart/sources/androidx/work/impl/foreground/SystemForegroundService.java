package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import androidx.view.ServiceC1392d0;
import androidx.work.impl.foreground.a;
import ra.w;

/* JADX INFO: loaded from: classes3.dex */
public class SystemForegroundService extends ServiceC1392d0 implements a.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f8726e = w.i("SystemFgService");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static SystemForegroundService f8727f = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    androidx.work.impl.foreground.a f8729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    NotificationManager f8730d;

    static class a {
        static void a(Service service, int i11, Notification notification, int i12) {
            service.startForeground(i11, notification, i12);
        }
    }

    static class b {
        static void a(Service service, int i11, Notification notification, int i12) {
            try {
                service.startForeground(i11, notification, i12);
            } catch (ForegroundServiceStartNotAllowedException e11) {
                w.e().l(SystemForegroundService.f8726e, "Unable to start foreground service", e11);
            } catch (SecurityException e12) {
                w.e().l(SystemForegroundService.f8726e, "Unable to start foreground service", e12);
            }
        }
    }

    private void f() {
        this.f8730d = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.f8729c = aVar;
        aVar.o(this);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void a(int i11, Notification notification) {
        this.f8730d.notify(i11, notification);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void b(int i11) {
        this.f8728b = true;
        w.e().a(f8726e, "Shutting down.");
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f8727f = null;
        stopSelf(i11);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void c(int i11, int i12, Notification notification) {
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 31) {
            b.a(this, i11, notification, i12);
        } else if (i13 >= 29) {
            a.a(this, i11, notification, i12);
        } else {
            startForeground(i11, notification);
        }
    }

    @Override // androidx.work.impl.foreground.a.b
    public void d(int i11) {
        this.f8730d.cancel(i11);
    }

    @Override // androidx.view.ServiceC1392d0, android.app.Service
    public void onCreate() {
        super.onCreate();
        f8727f = this;
        f();
    }

    @Override // androidx.view.ServiceC1392d0, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f8729c.l();
    }

    @Override // androidx.view.ServiceC1392d0, android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        super.onStartCommand(intent, i11, i12);
        if (this.f8728b) {
            w.e().f(f8726e, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f8729c.l();
            f();
            this.f8728b = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f8729c.m(intent, i12);
        return 3;
    }

    @Override // android.app.Service
    public void onTimeout(int i11) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f8729c.n(i11, 2048);
    }

    public void onTimeout(int i11, int i12) {
        this.f8729c.n(i11, i12);
    }
}
