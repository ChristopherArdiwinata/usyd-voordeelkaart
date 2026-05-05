package a;

import Mlz.IIT.NiC;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Window;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class s0 implements Observer {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final NiC f370k = Locale.US;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f373c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Future f377g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f379i;

    /* JADX INFO: Incorrect field signature: Lint; */
    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DecimalFormat f380j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f371a = 0;

    /* JADX INFO: Incorrect field signature: LLwa/KAz/LsQ; */
    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f374d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f375e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f376f = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AtomicBoolean f378h = new AtomicBoolean(false);

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Pair<String, Long> call() {
            return s0.this.b();
        }
    }

    public s0() {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(f370k);
        this.f380j = decimalFormat;
        decimalFormat.applyPattern("#");
    }

    private void a() {
        Future future = this.f377g;
        if (future == null || future.isCancelled() || this.f377g.isDone()) {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
            this.f377g = executorServiceNewFixedThreadPool.submit(new a());
            executorServiceNewFixedThreadPool.shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Pair<String, Long> b() {
        if (this.f376f.isEmpty()) {
            return new Pair<>("", 0L);
        }
        try {
            if (!this.f378h.compareAndSet(false, true)) {
                return null;
            }
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                for (f fVar : this.f376f) {
                    this.f375e += (fVar.b() + "," + fVar.a() + "," + this.f380j.format(fVar.c()) + "," + this.f380j.format(fVar.d()) + "," + fVar.e() + CircleProgressBar.h("543") + fVar.f() + CircleProgressBar.h("5(.4"));
                    this.f379i += fVar.a() + ((long) fVar.b()) + u.e(this.f380j.format(fVar.c())) + u.e(this.f380j.format(fVar.d()));
                    jUptimeMillis = jUptimeMillis;
                }
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                x.f(CircleProgressBar.h("MjjlEdMECFEm"), CircleProgressBar.h("MjjlE\ti]GOT?EKWM^\u0003\u0018") + this.f376f.size() + CircleProgressBar.h("9-r`[L\u0016\u000b") + this.f372b + CircleProgressBar.h("5%j\u007fIF[E\u0018\u0001") + this.f373c + ")", new Throwable[0]);
                String strH = CircleProgressBar.h("MjjlEdMECFEm");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(CircleProgressBar.h("MjjlE\t\u007foa@L|+pKNO\u0003\u0018"));
                sb2.append(jUptimeMillis2 - jUptimeMillis);
                sb2.append(CircleProgressBar.h(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21726k));
                x.f(strH, sb2.toString(), new Throwable[0]);
                Pair<String, Long> pair = new Pair<>(this.f375e, Long.valueOf(this.f379i));
                this.f378h.set(false);
                return pair;
            } catch (Exception e11) {
                x.h(CircleProgressBar.h("MjjlEdMECFEm"), CircleProgressBar.h("\\}|j]]EDL\u0001Iq&CGW^PVP\u000eISNQY\u0010J@PZGi"), e11);
                e0.c(e11);
                this.f378h.set(false);
                return new Pair<>("", 0L);
            }
        } catch (Throwable th2) {
            this.f378h.set(false);
            throw th2;
        }
    }

    private void c() {
        Future future = this.f377g;
        if (future != null) {
            if (!future.isCancelled() && !this.f377g.isDone()) {
                this.f377g.cancel(true);
            }
            this.f377g = null;
        }
    }

    public Pair<String, Long> e() {
        Pair<String, Long> pair;
        Future future;
        Future future2 = this.f377g;
        if (future2 != null) {
            try {
                pair = (Pair) future2.get();
            } catch (InterruptedException e11) {
                x.h(CircleProgressBar.h("MjjlEdMECFEm"), CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004VL_ZP\u0017J\\HZ\b\u0011") + e11.getMessage(), new Throwable[0]);
                pair = null;
            } catch (ExecutionException e12) {
                x.h(CircleProgressBar.h("MjjlEdMECFEm"), CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004VL_ZP\u0017J\\HZ\b\u0011") + e12.getMessage(), new Throwable[0]);
                pair = null;
            }
        } else {
            pair = null;
        }
        if (pair != null) {
            return pair;
        }
        Pair<String, Long> pairB = b();
        if (pairB != null || (future = this.f377g) == null) {
            return pairB;
        }
        try {
            return (Pair) future.get();
        } catch (InterruptedException e13) {
            x.h(CircleProgressBar.h("MjjlEdMECFEm"), CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004VL_ZP\u0017J\\HZ\b\u0011") + e13.getMessage(), new Throwable[0]);
            return pairB;
        } catch (ExecutionException e14) {
            x.h(CircleProgressBar.h("MjjlEdMECFEm"), CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004VL_ZP\u0017J\\HZ\b\u0011") + e14.getMessage(), new Throwable[0]);
            return pairB;
        }
    }

    public long f() {
        return this.f374d;
    }

    public void g(Window window) {
        x.f(CircleProgressBar.h("MjjlEdMECFEm"), CircleProgressBar.h("Ull{HGEEE\u0001Oq&SKMNVO"), new Throwable[0]);
        this.f371a = SystemClock.uptimeMillis();
        a0 a0Var = new a0(window.getCallback());
        window.setCallback(a0Var);
        a0Var.addObserver(this);
    }

    public void h() {
        this.f372b = 0;
        this.f373c = 0;
        this.f374d = 0L;
        this.f375e = "";
        this.f379i = 0L;
        this.f371a = SystemClock.uptimeMillis();
        this.f376f.clear();
        c();
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (obj != null) {
            try {
                if (this.f378h.get()) {
                    return;
                }
                this.f374d++;
                l0 l0Var = (l0) obj;
                int pointerCount = l0Var.a().getPointerCount();
                if (l0Var.c() != 1 || this.f372b >= 50) {
                    if (l0Var.c() == 1 || this.f373c >= 50) {
                        return;
                    }
                }
                if (l0Var.c() == 1) {
                    for (int i11 = 0; i11 < pointerCount; i11++) {
                        if (this.f372b < 50) {
                            this.f376f.add(new f(l0Var.b(), l0Var.a().getEventTime() - this.f371a, l0Var.c(), pointerCount, l0Var.a().getY(i11), l0Var.a().getX(i11), l0Var.a().getToolType(i11)));
                            this.f372b++;
                        }
                    }
                }
                if (l0Var.c() != 1) {
                    this.f376f.add(new f(l0Var.b(), l0Var.a().getEventTime() - this.f371a, l0Var.c(), pointerCount, l0Var.a().getY(), l0Var.a().getX(), l0Var.a().getToolType(l0Var.a().getActionIndex())));
                    this.f373c++;
                }
                if (this.f372b >= 50 && this.f373c >= 50) {
                    a();
                }
                this.f371a = l0Var.a().getEventTime();
            } catch (Exception e11) {
                x.h(CircleProgressBar.h("MjjlEdMECFEm"), CircleProgressBar.h("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001bF^EL^\u0015QE\u007fG|"), e11);
                e0.c(e11);
            }
        }
    }
}
