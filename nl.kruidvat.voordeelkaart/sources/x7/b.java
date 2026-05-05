package x7;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import f2.l1;
import java.util.ArrayList;

/* JADX INFO: compiled from: AnimationHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadLocal<b> f86165j = new ThreadLocal<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f86170e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f86174i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1<c, Long> f86166a = new l1<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<c> f86167b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1274b f86168c = new C1274b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f86169d = new Runnable() { // from class: x7.a
        @Override // java.lang.Runnable
        public final void run() {
            this.f86164a.f86168c.a();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f86171f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f86172g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f86173h = 1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimationHandler.java */
    class C1274b {
        private C1274b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            b.this.f86171f = SystemClock.uptimeMillis();
            b bVar = b.this;
            bVar.f(bVar.f86171f);
            if (b.this.f86167b.size() > 0) {
                b.this.f86170e.a(b.this.f86169d);
            }
        }
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    interface c {
        boolean a(long j11);
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    public class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueAnimator.DurationScaleChangeListener f86176a;

        public d() {
        }

        @Override // x7.b.e
        public boolean a() {
            boolean zUnregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f86176a);
            this.f86176a = null;
            return zUnregisterDurationScaleChangeListener;
        }

        @Override // x7.b.e
        public boolean b() {
            if (this.f86176a != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: x7.c
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f11) {
                    b.this.f86173h = f11;
                }
            };
            this.f86176a = durationScaleChangeListener;
            return ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
        }
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    public interface e {
        boolean a();

        boolean b();
    }

    /* JADX INFO: compiled from: AnimationHandler.java */
    static final class f implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Choreographer f86178a = Choreographer.getInstance();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Looper f86179b = Looper.myLooper();

        f() {
        }

        @Override // x7.h
        public void a(final Runnable runnable) {
            this.f86178a.postFrameCallback(new Choreographer.FrameCallback() { // from class: x7.d
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j11) {
                    runnable.run();
                }
            });
        }

        @Override // x7.h
        public boolean b() {
            return Thread.currentThread() == this.f86179b.getThread();
        }
    }

    public b(h hVar) {
        this.f86170e = hVar;
    }

    private void e() {
        if (this.f86172g) {
            for (int size = this.f86167b.size() - 1; size >= 0; size--) {
                if (this.f86167b.get(size) == null) {
                    this.f86167b.remove(size);
                }
            }
            if (this.f86167b.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.f86174i.a();
            }
            this.f86172g = false;
        }
    }

    static b h() {
        ThreadLocal<b> threadLocal = f86165j;
        if (threadLocal.get() == null) {
            threadLocal.set(new b(new f()));
        }
        return threadLocal.get();
    }

    private boolean i(c cVar, long j11) {
        Long l11 = this.f86166a.get(cVar);
        if (l11 == null) {
            return true;
        }
        if (l11.longValue() >= j11) {
            return false;
        }
        this.f86166a.remove(cVar);
        return true;
    }

    void d(c cVar, long j11) {
        if (this.f86167b.size() == 0) {
            this.f86170e.a(this.f86169d);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f86173h = ValueAnimator.getDurationScale();
                if (this.f86174i == null) {
                    this.f86174i = new d();
                }
                this.f86174i.b();
            }
        }
        if (!this.f86167b.contains(cVar)) {
            this.f86167b.add(cVar);
        }
        if (j11 > 0) {
            this.f86166a.put(cVar, Long.valueOf(SystemClock.uptimeMillis() + j11));
        }
    }

    void f(long j11) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i11 = 0; i11 < this.f86167b.size(); i11++) {
            c cVar = this.f86167b.get(i11);
            if (cVar != null && i(cVar, jUptimeMillis)) {
                cVar.a(j11);
            }
        }
        e();
    }

    public float g() {
        return this.f86173h;
    }

    boolean j() {
        return this.f86170e.b();
    }

    void k(c cVar) {
        this.f86166a.remove(cVar);
        int iIndexOf = this.f86167b.indexOf(cVar);
        if (iIndexOf >= 0) {
            this.f86167b.set(iIndexOf, null);
            this.f86172g = true;
        }
    }
}
