package a;

import android.app.Application;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.util.Pair;
import com.adyen.threeds2.R;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class t implements Observer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f382j = 6022;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static String f383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static String f384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static String f385m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static String f386n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static String f387o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static String f388p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static String f389q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static String f390r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static String f391s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static String f392t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static String f393u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static String f394v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f397c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Future f400f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f403i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList f398d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f399e = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AtomicBoolean f401g = new AtomicBoolean(false);

    class a implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TYi f404a;

        a(t tVar) {
            this.f404a = tVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d1<Pair<String, String>, Long, Long> call() {
            return this.f404a.b();
        }
    }

    static {
        d(false);
    }

    public t(Application application, b bVar) {
        x.f(f389q, f385m, new Throwable[0]);
        this.f397c = SystemClock.uptimeMillis();
        this.f395a = new i(application, bVar);
        this.f403i = bVar;
    }

    private void a() {
        Future future = this.f400f;
        if (future == null || future.isCancelled() || this.f400f.isDone()) {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
            this.f400f = executorServiceNewFixedThreadPool.submit(new a(this));
            executorServiceNewFixedThreadPool.shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d1<Pair<String, String>, Long, Long> b() {
        int i11;
        long jA;
        float f11;
        if (this.f398d.size() <= 1) {
            return new d1<>(new Pair("", ""), 0L, 0L);
        }
        if (!this.f401g.compareAndSet(false, true)) {
            return null;
        }
        try {
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                int iB = (int) e.b(this.f398d.size());
                float[] fArr = new float[iB];
                float[] fArr2 = new float[iB];
                float[] fArr3 = new float[iB];
                float[] fArr4 = new float[iB];
                int i12 = 0;
                try {
                    jA = this.f397c;
                    i11 = 1;
                } catch (Exception e11) {
                    e = e11;
                    i11 = 1;
                }
                try {
                    Iterator it = this.f398d.iterator();
                    int i13 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            f11 = 0.0f;
                            break;
                        }
                        k0 k0Var = (k0) it.next();
                        f11 = 0.0f;
                        float[] fArr5 = new float[9];
                        long j11 = jA;
                        if (SensorManager.getRotationMatrix(fArr5, new float[9], k0Var.c(), k0Var.d())) {
                            SensorManager.getOrientation(fArr5, new float[3]);
                            float degrees = (float) Math.toDegrees(r2[i12]);
                            float degrees2 = (float) Math.toDegrees(r2[1]);
                            float degrees3 = (float) Math.toDegrees(r2[2]);
                            float f12 = degrees * (-1.0f);
                            if (f12 < 0.0f) {
                                f12 += 360.0f;
                            }
                            fArr[i13] = f12;
                            fArr2[i13] = degrees2 * (-1.0f);
                            fArr3[i13] = degrees3;
                            long jMax = Math.max(0L, k0Var.a() - j11);
                            if (k0Var.e() && i13 != 0) {
                                long jMax2 = Math.max(0L, k0Var.b());
                                this.f399e.add(new Pair(Integer.valueOf(i13), Long.valueOf(k0Var.a() - j11)));
                                jMax = jMax2;
                            }
                            fArr4[i13] = jMax;
                            SystemClock.uptimeMillis();
                            k0Var.a();
                        } else {
                            fArr[i13] = 0.0f;
                            fArr2[i13] = 0.0f;
                            fArr3[i13] = 0.0f;
                            x.h(f389q, f393u, new Throwable[i12]);
                        }
                        jA = k0Var.a();
                        int i14 = i13 + 1;
                        if (i14 >= iB) {
                            break;
                        }
                        i13 = i14;
                        i12 = 0;
                    }
                    Pair<String, Long> pairD = r.d(fArr);
                    Pair<String, Long> pairD2 = r.d(fArr2);
                    Pair<String, Long> pairD3 = r.d(fArr3);
                    Pair pair = new Pair(((String) pairD.first) + ":" + ((String) pairD2.first) + ":" + ((String) pairD3.first), (String) r.e(fArr4, f11).first);
                    long jLongValue = ((Long) pairD.second).longValue() + ((Long) pairD2.second).longValue() + ((Long) pairD3.second).longValue();
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    x.f(f389q, f387o + iB + "/" + this.f398d.size(), new Throwable[0]);
                    x.f(f389q, f384l + jUptimeMillis2 + f392t, new Throwable[0]);
                    d1<Pair<String, String>, Long, Long> d1Var = new d1<>(pair, Long.valueOf(jLongValue), Long.valueOf((long) iB));
                    this.f401g.set(false);
                    return d1Var;
                } catch (Exception e12) {
                    e = e12;
                    String str = f389q;
                    String str2 = f394v;
                    Throwable[] thArr = new Throwable[i11];
                    thArr[0] = e;
                    x.h(str, str2, thArr);
                    e0.c(e);
                    this.f401g.set(false);
                    if ((f382j ^ 6022) == 0) {
                        return new d1<>(new Pair("", ""), 0L, 0L);
                    }
                    while (true) {
                        int i15 = f382j;
                        if (i15 + 130 == 53) {
                            f382j = ((i15 * 41) ^ 5384) >> 27;
                        }
                    }
                }
            } catch (Throwable th2) {
                this.f401g.set(false);
                throw th2;
            }
        } catch (Exception e13) {
            e = e13;
            i11 = 1;
        }
    }

    private void c() {
        int i11;
        int i12;
        Future future = this.f400f;
        if (future != null) {
            if (!future.isCancelled()) {
                boolean zIsDone = this.f400f.isDone();
                if ((f382j ^ 6022) != 0) {
                    while (true) {
                        i11 = f382j;
                        int i13 = i11 + 39;
                        if (i13 == 21) {
                            break;
                        }
                        if (i13 == 191) {
                            i12 = ((i11 >> 2) % 106) * 75;
                        } else if (i13 == 338) {
                            i12 = ((i11 >> 99) ^ 2850) + i11;
                        } else if (i13 == 345) {
                            f382j = ((i11 % 73) % 3) >> R.styleable.AppCompatTheme_windowNoTitle;
                            break;
                        }
                        f382j = i12;
                    }
                    while (true) {
                        f382j = (f382j % 56) + i11;
                    }
                } else if (!zIsDone) {
                    this.f400f.cancel(true);
                }
            }
            this.f400f = null;
        }
    }

    public static /* synthetic */ void d(boolean z11) {
        if (z11) {
            d(false);
        }
        f383k = CircleProgressBar.h("VwvjC]M_KNN?jMQWOW]E\u000eOY\\[BD]WA]\\t\tnfTEio");
        f384l = CircleProgressBar.h("VwvjC]M_KNN?U`aBFZ\u0015cGPY\u0001\u0012");
        f385m = CircleProgressBar.h("Pkv{DH@BXHNx&KPJOWLVZTSU\u0012\\QAWRQA");
        f386n = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&kPJOWLVZTSU\u007fP^NQPF");
        f387o = CircleProgressBar.h("VwvjC]M_KNN?CRGM^\u0019{X[SH\u0001\u0012");
        f388p = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001b]CYJXAUGsFf'X_iev");
        f389q = CircleProgressBar.h("VwvjC]M_KNNRgJCDOK");
        f390r = CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004MQC\\VCOIUT\\\u0011TNBT\u000e\u0013");
        f391s = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&CGWhX[\\IOSN\\UuYS[@");
        f392t = CircleProgressBar.h(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21726k);
        f393u = CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004PL^XL^AS\u001cVSEBFN");
        f394v = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&CGW^PVP\u000eRNRW_DNB\\[]:L~bS]\u007f");
    }

    public String f() {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (Pair pair : this.f399e) {
                sb2.append(pair.first);
                sb2.append(",");
                sb2.append(pair.second);
                sb2.append(";");
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return sb2.toString();
        } catch (Exception e11) {
            x.c(f389q, f391s, e11);
            e0.c(e11);
            return "";
        }
    }

    public d1<Pair<String, String>, Long, Long> g() {
        Future future;
        d1<Pair<String, String>, Long, Long> d1VarB = null;
        try {
            Future future2 = this.f400f;
            if (future2 != null) {
                try {
                    try {
                        d1VarB = (d1) future2.get();
                    } catch (InterruptedException e11) {
                        x.h(f389q, f390r + e11.getMessage(), new Throwable[0]);
                    }
                } catch (ExecutionException e12) {
                    x.h(f389q, f390r + e12.getMessage(), new Throwable[0]);
                }
            }
            if (d1VarB != null) {
                return d1VarB;
            }
            m();
            d1VarB = b();
            if (d1VarB != null || (future = this.f400f) == null) {
                return d1VarB;
            }
            try {
                return (d1) future.get();
            } catch (InterruptedException e13) {
                x.h(f389q, f390r + e13.getMessage(), new Throwable[0]);
                return d1VarB;
            } catch (ExecutionException e14) {
                x.h(f389q, f390r + e14.getMessage(), new Throwable[0]);
                return d1VarB;
            }
        } catch (Exception e15) {
            x.c(f389q, f386n, e15);
            e0.c(e15);
            return d1VarB;
        }
    }

    public long h() {
        return this.f398d.size();
    }

    public boolean i() {
        return this.f396b;
    }

    public boolean j() {
        return this.f395a.b();
    }

    public void k() {
        this.f397c = SystemClock.uptimeMillis();
        this.f398d.clear();
        c();
        this.f399e.clear();
    }

    public void l() {
        if (this.f398d.size() < 128 && !this.f401g.get()) {
            if (!this.f395a.c()) {
                x.c(f389q, f383k, new Throwable[0]);
            } else {
                this.f396b = true;
                this.f395a.addObserver(this);
            }
        }
    }

    public void m() {
        this.f395a.d();
        this.f395a.deleteObservers();
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (this.f398d.size() >= 128) {
                m();
                a();
                return;
            }
            if (this.f398d.size() >= 16 && !this.f402h) {
                this.f402h = true;
                this.f403i.b();
            }
            this.f398d.add((k0) obj);
        } catch (Exception e11) {
            x.h(f389q, f388p, e11);
            e0.c(e11);
        }
    }
}
