package u0;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import u0.n3;

/* JADX INFO: compiled from: CaptureSessionRepository.java */
/* JADX INFO: loaded from: classes.dex */
class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f74557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f74558b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Set<z4> f74559c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Set<z4> f74560d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Set<z4> f74561e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CameraDevice.StateCallback f74562f = new a();

    n3(Executor executor) {
        this.f74557a = executor;
    }

    private void a(z4 z4Var) {
        z4 next;
        Iterator<z4> it = f().iterator();
        while (it.hasNext() && (next = it.next()) != z4Var) {
            next.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Set<z4> set) {
        for (z4 z4Var : set) {
            z4Var.d().s(z4Var);
        }
    }

    CameraDevice.StateCallback c() {
        return this.f74562f;
    }

    List<z4> d() {
        ArrayList arrayList;
        synchronized (this.f74558b) {
            arrayList = new ArrayList(this.f74559c);
        }
        return arrayList;
    }

    List<z4> e() {
        ArrayList arrayList;
        synchronized (this.f74558b) {
            arrayList = new ArrayList(this.f74561e);
        }
        return arrayList;
    }

    List<z4> f() {
        ArrayList arrayList;
        synchronized (this.f74558b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(e());
        }
        return arrayList;
    }

    void g(z4 z4Var) {
        synchronized (this.f74558b) {
            this.f74559c.remove(z4Var);
            this.f74560d.remove(z4Var);
        }
    }

    void h(z4 z4Var) {
        synchronized (this.f74558b) {
            this.f74560d.add(z4Var);
        }
    }

    void i(z4 z4Var) {
        a(z4Var);
        synchronized (this.f74558b) {
            this.f74561e.remove(z4Var);
        }
    }

    void j(z4 z4Var) {
        synchronized (this.f74558b) {
            this.f74559c.add(z4Var);
            this.f74561e.remove(z4Var);
        }
        a(z4Var);
    }

    void k(z4 z4Var) {
        synchronized (this.f74558b) {
            this.f74561e.add(z4Var);
        }
    }

    /* JADX INFO: compiled from: CaptureSessionRepository.java */
    class a extends CameraDevice.StateCallback {
        a() {
        }

        public static /* synthetic */ void a(LinkedHashSet linkedHashSet, int i11) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((z4) it.next()).f(i11);
            }
        }

        private void c() {
            List<z4> listF;
            synchronized (n3.this.f74558b) {
                listF = n3.this.f();
                n3.this.f74561e.clear();
                n3.this.f74559c.clear();
                n3.this.f74560d.clear();
            }
            Iterator<z4> it = listF.iterator();
            while (it.hasNext()) {
                it.next().e();
            }
        }

        private void d(final int i11) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (n3.this.f74558b) {
                linkedHashSet.addAll(n3.this.f74561e);
                linkedHashSet.addAll(n3.this.f74559c);
            }
            n3.this.f74557a.execute(new Runnable() { // from class: u0.m3
                @Override // java.lang.Runnable
                public final void run() {
                    n3.a.a(linkedHashSet, i11);
                }
            });
        }

        private void e() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (n3.this.f74558b) {
                linkedHashSet.addAll(n3.this.f74561e);
                linkedHashSet.addAll(n3.this.f74559c);
            }
            n3.this.f74557a.execute(new Runnable() { // from class: u0.l3
                @Override // java.lang.Runnable
                public final void run() {
                    n3.b(linkedHashSet);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i11) {
            e();
            d(i11);
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }
}
