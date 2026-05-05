package gx;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import ex.b;
import ex.c;
import ir.c;
import ir.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kr.h;

/* JADX INFO: compiled from: DefaultClusterRenderer.java */
/* JADX INFO: loaded from: classes4.dex */
public class f<T extends ex.b> implements gx.a<T> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f32989t = {10, 20, 50, 100, 200, 500, 1000};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final TimeInterpolator f32990u = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ir.c f32991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final nx.b f32992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ex.c<T> f32993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f32994d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ShapeDrawable f32998h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e<T> f33001k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Set<? extends ex.a<T>> f33003m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e<ex.a<T>> f33004n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f33005o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f<T>.i f33006p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c.InterfaceC0384c<T> f33007q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c.f<T> f33008r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c.g<T> f33009s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f32997g = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Set<g> f32999i = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SparseArray<kr.b> f33000j = new SparseArray<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f33002l = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32995e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32996f = 300;

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    class a implements c.p {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ir.c.p
        public boolean h(@NonNull kr.h hVar) {
            return f.this.f33008r != null && f.this.f33008r.a((ex.b) f.this.f33001k.a(hVar));
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    class b implements c.j {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ir.c.j
        public void e(@NonNull kr.h hVar) {
            if (f.this.f33009s != null) {
                f.this.f33009s.a((ex.b) f.this.f33001k.a(hVar));
            }
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private class c extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f33012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kr.h f33013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final LatLng f33014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final LatLng f33015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f33016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private hx.b f33017f;

        /* synthetic */ c(f fVar, g gVar, LatLng latLng, LatLng latLng2, a aVar) {
            this(gVar, latLng, latLng2);
        }

        public void a() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(f.f32990u);
            valueAnimatorOfFloat.setDuration(f.this.f32996f);
            valueAnimatorOfFloat.addUpdateListener(this);
            valueAnimatorOfFloat.addListener(this);
            valueAnimatorOfFloat.start();
        }

        public void b(hx.b bVar) {
            this.f33017f = bVar;
            this.f33016e = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f33016e) {
                f.this.f33001k.d(this.f33013b);
                f.this.f33004n.d(this.f33013b);
                this.f33017f.i(this.f33013b);
            }
            this.f33012a.f33035b = this.f33015d;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (this.f33015d == null || this.f33014c == null || this.f33013b == null) {
                return;
            }
            float animatedFraction = valueAnimator.getAnimatedFraction();
            LatLng latLng = this.f33015d;
            double d11 = latLng.f15847a;
            LatLng latLng2 = this.f33014c;
            double d12 = latLng2.f15847a;
            double d13 = animatedFraction;
            double d14 = ((d11 - d12) * d13) + d12;
            double dSignum = latLng.f15848b - latLng2.f15848b;
            if (Math.abs(dSignum) > 180.0d) {
                dSignum -= Math.signum(dSignum) * 360.0d;
            }
            this.f33013b.l(new LatLng(d14, (dSignum * d13) + this.f33014c.f15848b));
        }

        private c(g gVar, LatLng latLng, LatLng latLng2) {
            this.f33012a = gVar;
            this.f33013b = gVar.f33034a;
            this.f33014c = latLng;
            this.f33015d = latLng2;
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ex.a<T> f33019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<g> f33020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final LatLng f33021c;

        public d(ex.a<T> aVar, Set<g> set, LatLng latLng) {
            this.f33019a = aVar;
            this.f33020b = set;
            this.f33021c = latLng;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(f<T>.HandlerC0463f handlerC0463f) {
            g gVar;
            g gVar2;
            a aVar = null;
            if (f.this.Y(this.f33019a)) {
                kr.h hVarB = f.this.f33004n.b(this.f33019a);
                if (hVarB == null) {
                    kr.i iVar = new kr.i();
                    LatLng position = this.f33021c;
                    if (position == null) {
                        position = this.f33019a.getPosition();
                    }
                    kr.i iVarF0 = iVar.f0(position);
                    f.this.S(this.f33019a, iVarF0);
                    hVarB = f.this.f32993c.i().i(iVarF0);
                    f.this.f33004n.c(this.f33019a, hVarB);
                    gVar = new g(hVarB, aVar);
                    LatLng latLng = this.f33021c;
                    if (latLng != null) {
                        handlerC0463f.b(gVar, latLng, this.f33019a.getPosition());
                    }
                } else {
                    gVar = new g(hVarB, aVar);
                    f.this.W(this.f33019a, hVarB);
                }
                f.this.V(this.f33019a, hVarB);
                this.f33020b.add(gVar);
                return;
            }
            for (T t11 : this.f33019a.b()) {
                kr.h hVarB2 = f.this.f33001k.b(t11);
                if (hVarB2 == null) {
                    kr.i iVar2 = new kr.i();
                    LatLng latLng2 = this.f33021c;
                    if (latLng2 != null) {
                        iVar2.f0(latLng2);
                    } else {
                        iVar2.f0(t11.getItemPosition());
                        if (t11.a() != null) {
                            iVar2.m0(t11.a().floatValue());
                        }
                    }
                    f.this.R(t11, iVar2);
                    hVarB2 = f.this.f32993c.j().i(iVar2);
                    gVar2 = new g(hVarB2, aVar);
                    f.this.f33001k.c(t11, hVarB2);
                    LatLng latLng3 = this.f33021c;
                    if (latLng3 != null) {
                        handlerC0463f.b(gVar2, latLng3, t11.getItemPosition());
                    }
                } else {
                    gVar2 = new g(hVarB2, aVar);
                    f.this.U(t11, hVarB2);
                }
                f.this.T(t11, hVarB2);
                this.f33020b.add(gVar2);
            }
        }
    }

    /* JADX INFO: renamed from: gx.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private class HandlerC0463f extends Handler implements MessageQueue.IdleHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lock f33025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Condition f33026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Queue<f<T>.d> f33027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Queue<f<T>.d> f33028d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Queue<kr.h> f33029e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Queue<kr.h> f33030f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Queue<f<T>.c> f33031g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f33032h;

        /* synthetic */ HandlerC0463f(f fVar, a aVar) {
            this();
        }

        private void e() {
            if (!this.f33030f.isEmpty()) {
                g(this.f33030f.poll());
                return;
            }
            if (!this.f33031g.isEmpty()) {
                this.f33031g.poll().a();
                return;
            }
            if (!this.f33028d.isEmpty()) {
                this.f33028d.poll().b(this);
            } else if (!this.f33027c.isEmpty()) {
                this.f33027c.poll().b(this);
            } else {
                if (this.f33029e.isEmpty()) {
                    return;
                }
                g(this.f33029e.poll());
            }
        }

        private void g(kr.h hVar) {
            f.this.f33001k.d(hVar);
            f.this.f33004n.d(hVar);
            f.this.f32993c.k().i(hVar);
        }

        public void a(boolean z11, f<T>.d dVar) {
            this.f33025a.lock();
            sendEmptyMessage(0);
            if (z11) {
                this.f33028d.add(dVar);
            } else {
                this.f33027c.add(dVar);
            }
            this.f33025a.unlock();
        }

        public void b(g gVar, LatLng latLng, LatLng latLng2) {
            this.f33025a.lock();
            this.f33031g.add(new c(f.this, gVar, latLng, latLng2, null));
            this.f33025a.unlock();
        }

        public void c(g gVar, LatLng latLng, LatLng latLng2) {
            this.f33025a.lock();
            f<T>.c cVar = new c(f.this, gVar, latLng, latLng2, null);
            cVar.b(f.this.f32993c.k());
            this.f33031g.add(cVar);
            this.f33025a.unlock();
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean d() {
            /*
                r2 = this;
                java.util.concurrent.locks.Lock r0 = r2.f33025a     // Catch: java.lang.Throwable -> L30
                r0.lock()     // Catch: java.lang.Throwable -> L30
                java.util.Queue<gx.f<T>$d> r0 = r2.f33027c     // Catch: java.lang.Throwable -> L30
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L30
                if (r0 == 0) goto L32
                java.util.Queue<gx.f<T>$d> r0 = r2.f33028d     // Catch: java.lang.Throwable -> L30
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L30
                if (r0 == 0) goto L32
                java.util.Queue<kr.h> r0 = r2.f33030f     // Catch: java.lang.Throwable -> L30
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L30
                if (r0 == 0) goto L32
                java.util.Queue<kr.h> r0 = r2.f33029e     // Catch: java.lang.Throwable -> L30
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L30
                if (r0 == 0) goto L32
                java.util.Queue<gx.f<T>$c> r0 = r2.f33031g     // Catch: java.lang.Throwable -> L30
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L30
                if (r0 != 0) goto L2e
                goto L32
            L2e:
                r0 = 0
                goto L33
            L30:
                r0 = move-exception
                goto L39
            L32:
                r0 = 1
            L33:
                java.util.concurrent.locks.Lock r1 = r2.f33025a
                r1.unlock()
                return r0
            L39:
                java.util.concurrent.locks.Lock r1 = r2.f33025a
                r1.unlock()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: gx.f.HandlerC0463f.d():boolean");
        }

        public void f(boolean z11, kr.h hVar) {
            this.f33025a.lock();
            sendEmptyMessage(0);
            if (z11) {
                this.f33030f.add(hVar);
            } else {
                this.f33029e.add(hVar);
            }
            this.f33025a.unlock();
        }

        public void h() {
            while (d()) {
                sendEmptyMessage(0);
                this.f33025a.lock();
                try {
                    try {
                        if (d()) {
                            this.f33026b.await();
                        }
                    } catch (InterruptedException e11) {
                        throw new RuntimeException(e11);
                    }
                } finally {
                    this.f33025a.unlock();
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!this.f33032h) {
                Looper.myQueue().addIdleHandler(this);
                this.f33032h = true;
            }
            removeMessages(0);
            this.f33025a.lock();
            for (int i11 = 0; i11 < 10; i11++) {
                try {
                    e();
                } catch (Throwable th2) {
                    this.f33025a.unlock();
                    throw th2;
                }
            }
            if (d()) {
                sendEmptyMessageDelayed(0, 10L);
            } else {
                this.f33032h = false;
                Looper.myQueue().removeIdleHandler(this);
                this.f33026b.signalAll();
            }
            this.f33025a.unlock();
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            sendEmptyMessage(0);
            return true;
        }

        private HandlerC0463f() {
            super(Looper.getMainLooper());
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f33025a = reentrantLock;
            this.f33026b = reentrantLock.newCondition();
            this.f33027c = new LinkedList();
            this.f33028d = new LinkedList();
            this.f33029e = new LinkedList();
            this.f33030f = new LinkedList();
            this.f33031g = new LinkedList();
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final kr.h f33034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LatLng f33035b;

        /* synthetic */ g(kr.h hVar, a aVar) {
            this(hVar);
        }

        public boolean equals(Object obj) {
            if (obj instanceof g) {
                return this.f33034a.equals(((g) obj).f33034a);
            }
            return false;
        }

        public int hashCode() {
            return this.f33034a.hashCode();
        }

        private g(kr.h hVar) {
            this.f33034a = hVar;
            this.f33035b = hVar.a();
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    private class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<? extends ex.a<T>> f33036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Runnable f33037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j f33038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private lx.b f33039d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f33040e;

        /* synthetic */ h(f fVar, Set set, a aVar) {
            this(set);
        }

        public void a(Runnable runnable) {
            this.f33037b = runnable;
        }

        public void b(float f11) {
            this.f33040e = f11;
            this.f33039d = new lx.b(Math.pow(2.0d, Math.min(f11, f.this.f33005o)) * 256.0d);
        }

        public void c(j jVar) {
            this.f33038c = jVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            LatLngBounds latLngBoundsA;
            ArrayList arrayList;
            f fVar = f.this;
            if (!fVar.X(fVar.O(fVar.f33003m), f.this.O(this.f33036a))) {
                this.f33037b.run();
                return;
            }
            ArrayList arrayList2 = null;
            HandlerC0463f handlerC0463f = new HandlerC0463f(f.this, 0 == true ? 1 : 0);
            float f11 = this.f33040e;
            boolean z11 = f11 > f.this.f33005o;
            float f12 = f11 - f.this.f33005o;
            Set<g> set = f.this.f32999i;
            try {
                latLngBoundsA = this.f33038c.a().f45494e;
            } catch (Exception e11) {
                e11.printStackTrace();
                latLngBoundsA = LatLngBounds.f().b(new LatLng(0.0d, 0.0d)).a();
            }
            if (f.this.f33003m == null || !f.this.f32995e) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (ex.a<T> aVar : f.this.f33003m) {
                    if (f.this.Y(aVar) && latLngBoundsA.g(aVar.getPosition())) {
                        arrayList.add(this.f33039d.b(aVar.getPosition()));
                    }
                }
            }
            Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            for (ex.a<T> aVar2 : this.f33036a) {
                boolean zG = latLngBoundsA.g(aVar2.getPosition());
                if (z11 && zG && f.this.f32995e) {
                    kx.b bVarG = f.this.G(arrayList, this.f33039d.b(aVar2.getPosition()));
                    if (bVarG != null) {
                        handlerC0463f.a(true, new d(aVar2, setNewSetFromMap, this.f33039d.a(bVarG)));
                    } else {
                        handlerC0463f.a(true, new d(aVar2, setNewSetFromMap, null));
                    }
                } else {
                    handlerC0463f.a(zG, new d(aVar2, setNewSetFromMap, null));
                }
            }
            handlerC0463f.h();
            set.removeAll(setNewSetFromMap);
            if (f.this.f32995e) {
                arrayList2 = new ArrayList();
                for (ex.a<T> aVar3 : this.f33036a) {
                    if (f.this.Y(aVar3) && latLngBoundsA.g(aVar3.getPosition())) {
                        arrayList2.add(this.f33039d.b(aVar3.getPosition()));
                    }
                }
            }
            for (g gVar : set) {
                boolean zG2 = latLngBoundsA.g(gVar.f33035b);
                if (z11 || f12 <= -3.0f || !zG2 || !f.this.f32995e) {
                    handlerC0463f.f(zG2, gVar.f33034a);
                } else {
                    kx.b bVarG2 = f.this.G(arrayList2, this.f33039d.b(gVar.f33035b));
                    if (bVarG2 != null) {
                        handlerC0463f.c(gVar, gVar.f33035b, this.f33039d.a(bVarG2));
                    } else {
                        handlerC0463f.f(true, gVar.f33034a);
                    }
                }
            }
            handlerC0463f.h();
            f.this.f32999i = setNewSetFromMap;
            f.this.f33003m = this.f33036a;
            f.this.f33005o = f11;
            this.f33037b.run();
        }

        private h(Set<? extends ex.a<T>> set) {
            this.f33036a = set;
        }
    }

    public f(Context context, ir.c cVar, ex.c<T> cVar2) {
        a aVar = null;
        this.f33001k = new e<>(aVar);
        this.f33004n = new e<>(aVar);
        this.f33006p = new i(this, aVar);
        this.f32991a = cVar;
        this.f32994d = context.getResources().getDisplayMetrics().density;
        nx.b bVar = new nx.b(context);
        this.f32992b = bVar;
        bVar.g(Q(context));
        bVar.i(dx.e.f24601c);
        bVar.e(P());
        this.f32993c = cVar2;
    }

    private static double F(kx.b bVar, kx.b bVar2) {
        double d11 = bVar.f45638a;
        double d12 = bVar2.f45638a;
        double d13 = (d11 - d12) * (d11 - d12);
        double d14 = bVar.f45639b;
        double d15 = bVar2.f45639b;
        return d13 + ((d14 - d15) * (d14 - d15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public kx.b G(List<kx.b> list, kx.b bVar) {
        kx.b bVar2 = null;
        if (list != null && !list.isEmpty()) {
            int iG = this.f32993c.g().g();
            double d11 = iG * iG;
            for (kx.b bVar3 : list) {
                double dF = F(bVar3, bVar);
                if (dF < d11) {
                    bVar2 = bVar3;
                    d11 = dF;
                }
            }
        }
        return bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<? extends ex.a<T>> O(Set<? extends ex.a<T>> set) {
        return set != null ? Collections.unmodifiableSet(set) : Collections.EMPTY_SET;
    }

    private LayerDrawable P() {
        this.f32998h = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.f32998h});
        int i11 = (int) (this.f32994d * 3.0f);
        layerDrawable.setLayerInset(1, i11, i11, i11, i11);
        return layerDrawable;
    }

    private nx.c Q(Context context) {
        nx.c cVar = new nx.c(context);
        cVar.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        cVar.setId(dx.c.f24597a);
        int i11 = (int) (this.f32994d * 12.0f);
        cVar.setPadding(i11, i11, i11, i11);
        return cVar;
    }

    public static /* synthetic */ boolean k(f fVar, kr.h hVar) {
        c.InterfaceC0384c<T> interfaceC0384c = fVar.f33007q;
        return interfaceC0384c != null && interfaceC0384c.a(fVar.f33004n.a(hVar));
    }

    protected int H(@NonNull ex.a<T> aVar) {
        int iA = aVar.a();
        int i11 = 0;
        if (iA <= f32989t[0]) {
            return iA;
        }
        while (true) {
            int[] iArr = f32989t;
            if (i11 >= iArr.length - 1) {
                return iArr[iArr.length - 1];
            }
            int i12 = i11 + 1;
            if (iA < iArr[i12]) {
                return iArr[i11];
            }
            i11 = i12;
        }
    }

    @NonNull
    protected String I(int i11) {
        if (i11 < f32989t[0]) {
            return String.valueOf(i11);
        }
        return i11 + "+";
    }

    public int J(int i11) {
        return dx.e.f24601c;
    }

    public int K(int i11) {
        float fMin = 300.0f - Math.min(i11, 300.0f);
        return Color.HSVToColor(new float[]{((fMin * fMin) / 90000.0f) * 220.0f, 1.0f, 0.6f});
    }

    @NonNull
    protected kr.b L(@NonNull ex.a<T> aVar) {
        int iH = H(aVar);
        kr.b bVar = this.f33000j.get(iH);
        if (bVar != null) {
            return bVar;
        }
        this.f32998h.getPaint().setColor(K(iH));
        this.f32992b.i(J(iH));
        kr.b bVarA = kr.c.a(this.f32992b.d(I(iH)));
        this.f33000j.put(iH, bVarA);
        return bVarA;
    }

    public kr.h M(ex.a<T> aVar) {
        return this.f33004n.b(aVar);
    }

    public kr.h N(T t11) {
        return this.f33001k.b(t11);
    }

    protected void R(@NonNull T t11, @NonNull kr.i iVar) {
        if (t11.getTitle() != null && t11.b() != null) {
            iVar.k0(t11.getTitle());
            iVar.j0(t11.b());
        } else if (t11.getTitle() != null) {
            iVar.k0(t11.getTitle());
        } else if (t11.b() != null) {
            iVar.k0(t11.b());
        }
    }

    protected void S(@NonNull ex.a<T> aVar, @NonNull kr.i iVar) {
        iVar.Y(L(aVar));
    }

    protected void U(@NonNull T t11, @NonNull kr.h hVar) {
        boolean z11 = true;
        boolean z12 = false;
        if (t11.getTitle() == null || t11.b() == null) {
            if (t11.b() != null && !t11.b().equals(hVar.c())) {
                hVar.p(t11.b());
            } else if (t11.getTitle() != null && !t11.getTitle().equals(hVar.c())) {
                hVar.p(t11.getTitle());
            }
            z12 = true;
        } else {
            if (!t11.getTitle().equals(hVar.c())) {
                hVar.p(t11.getTitle());
                z12 = true;
            }
            if (!t11.b().equals(hVar.b())) {
                hVar.n(t11.b());
                z12 = true;
            }
        }
        if (hVar.a().equals(t11.getItemPosition())) {
            z11 = z12;
        } else {
            hVar.l(t11.getItemPosition());
            if (t11.a() != null) {
                hVar.r(t11.a().floatValue());
            }
        }
        if (z11 && hVar.d()) {
            hVar.s();
        }
    }

    protected void W(@NonNull ex.a<T> aVar, @NonNull kr.h hVar) {
        hVar.j(L(aVar));
    }

    protected boolean X(@NonNull Set<? extends ex.a<T>> set, @NonNull Set<? extends ex.a<T>> set2) {
        return !set2.equals(set);
    }

    protected boolean Y(@NonNull ex.a<T> aVar) {
        return aVar.a() >= this.f33002l;
    }

    @Override // gx.a
    public void a() {
        this.f32993c.j().l(new a());
        this.f32993c.j().j(new b());
        this.f32993c.j().k(new c.l() { // from class: gx.b
            @Override // ir.c.l
            public final void d(h hVar) {
                this.f32985a.getClass();
            }
        });
        this.f32993c.i().l(new c.p() { // from class: gx.c
            @Override // ir.c.p
            public final boolean h(h hVar) {
                return f.k(this.f32986a, hVar);
            }
        });
        this.f32993c.i().j(new c.j() { // from class: gx.d
            @Override // ir.c.j
            public final void e(h hVar) {
                this.f32987a.getClass();
            }
        });
        this.f32993c.i().k(new c.l() { // from class: gx.e
            @Override // ir.c.l
            public final void d(h hVar) {
                this.f32988a.getClass();
            }
        });
    }

    @Override // gx.a
    public void c(c.InterfaceC0384c<T> interfaceC0384c) {
        this.f33007q = interfaceC0384c;
    }

    @Override // gx.a
    public void d() {
        this.f32993c.j().l(null);
        this.f32993c.j().j(null);
        this.f32993c.j().k(null);
        this.f32993c.i().l(null);
        this.f32993c.i().j(null);
        this.f32993c.i().k(null);
    }

    @Override // gx.a
    public void f(c.f<T> fVar) {
        this.f33008r = fVar;
    }

    @Override // gx.a
    public void g(c.g<T> gVar) {
        this.f33009s = gVar;
    }

    @Override // gx.a
    public void h(Set<? extends ex.a<T>> set) {
        this.f33006p.b(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    static class e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<T, kr.h> f33023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<kr.h, T> f33024b;

        private e() {
            this.f33023a = new HashMap();
            this.f33024b = new HashMap();
        }

        public T a(kr.h hVar) {
            return this.f33024b.get(hVar);
        }

        public kr.h b(T t11) {
            return this.f33023a.get(t11);
        }

        public void c(T t11, kr.h hVar) {
            this.f33023a.put(t11, hVar);
            this.f33024b.put(hVar, t11);
        }

        public void d(kr.h hVar) {
            T t11 = this.f33024b.get(hVar);
            this.f33024b.remove(hVar);
            this.f33023a.remove(t11);
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    class i extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f33042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f<T>.h f33043b;

        private i() {
            this.f33042a = false;
            this.f33043b = null;
        }

        public void b(Set<? extends ex.a<T>> set) {
            synchronized (this) {
                this.f33043b = new h(f.this, set, null);
            }
            sendEmptyMessage(0);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            f<T>.h hVar;
            if (message.what == 1) {
                this.f33042a = false;
                if (this.f33043b != null) {
                    sendEmptyMessage(0);
                    return;
                }
                return;
            }
            removeMessages(0);
            if (this.f33042a || this.f33043b == null) {
                return;
            }
            j jVarF = f.this.f32991a.f();
            synchronized (this) {
                hVar = this.f33043b;
                this.f33043b = null;
                this.f33042a = true;
            }
            hVar.a(new Runnable() { // from class: gx.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f33045a.sendEmptyMessage(1);
                }
            });
            hVar.c(jVarF);
            hVar.b(f.this.f32991a.e().f15840b);
            f.this.f32997g.execute(hVar);
        }

        /* synthetic */ i(f fVar, a aVar) {
            this();
        }
    }

    @Override // gx.a
    public void b(c.d<T> dVar) {
    }

    @Override // gx.a
    public void e(c.h<T> hVar) {
    }

    @Override // gx.a
    public void i(c.e<T> eVar) {
    }

    protected void T(@NonNull T t11, @NonNull kr.h hVar) {
    }

    protected void V(@NonNull ex.a<T> aVar, @NonNull kr.h hVar) {
    }
}
