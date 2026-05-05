package a;

import Izw.NbY.TEg;
import RfA.TZY;
import android.app.Application;
import android.os.SystemClock;
import android.util.Pair;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class m implements Observer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f233j = 9545;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f234k = 7740;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static String f235l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static String f236m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static String f237n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static String f238o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static TEg f239p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static String f240q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static String f241r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static String f242s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static String f243t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static String f244u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static String f245v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g0 f246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f248c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TZY f250e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f254i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList f249d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f251f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f252g = new ArrayList();

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d1<Pair<String, String>, Long, Long> call() {
            return m.this.b();
        }
    }

    static {
        c(false);
    }

    public m(Application application, b bVar) {
        x.f(f239p, f238o, new Throwable[0]);
        this.f248c = SystemClock.uptimeMillis();
        this.f246a = new g0(application, bVar);
        this.f254i = bVar;
    }

    private void a() {
        TZY tzy = this.f250e;
        if (tzy == null || tzy.isCancelled() || this.f250e.isDone()) {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
            this.f250e = executorServiceNewFixedThreadPool.submit(new a());
            executorServiceNewFixedThreadPool.shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x026f, code lost:
    
        if ((a.m.f233j ^ 9545) != 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0272, code lost:
    
        r0 = a.m.f234k;
        r3 = r0 + 91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0278, code lost:
    
        if (r3 == 81) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x027c, code lost:
    
        if (r3 == 223) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x027e, code lost:
    
        if (r3 == 310) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0281, code lost:
    
        a.m.f234k ^= 2589;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x028b, code lost:
    
        if ((a.m.f233j ^ 9545) == 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x028d, code lost:
    
        r0 = a.m.f233j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0293, code lost:
    
        if ((r0 + 143) == 16) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0296, code lost:
    
        a.m.f233j = ((a.m.f233j >> 100) + r0) >> 72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x02a0, code lost:
    
        a.m.f234k = (a.m.f234k ^ 2197) % 87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x02a9, code lost:
    
        a.m.f234k = (r0 * 47) % 24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x02b3, code lost:
    
        if ((a.m.f233j ^ 9545) == 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x02b5, code lost:
    
        r0 = a.m.f233j;
        r3 = r0 + 104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x02bb, code lost:
    
        if (r3 == 57) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x02bf, code lost:
    
        if (r3 == 147) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x02c1, code lost:
    
        if (r3 == 310) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x02c4, code lost:
    
        a.m.f233j = (r0 >> 28) ^ 2782;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x02cb, code lost:
    
        a.m.f233j = ((r0 % 25) * 15) + r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x02d2, code lost:
    
        a.m.f233j = (a.m.f233j * 27) ^ 4630;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0272, code lost:
    
        a.m.f233j = (a.m.f233j * 27) ^ 4630;
     */
    /* JADX WARN: Path cross not found for [B:89:?, B:83:?], limit reached: 91 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a.d1<android.util.Pair<java.lang.String, java.lang.String>, java.lang.Long, java.lang.Long> b() {
        /*
            Method dump skipped, instruction units count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.m.b():a.d1");
    }

    public static /* synthetic */ void c(boolean z11) {
        if (z11) {
            c(false);
        }
        f235l = CircleProgressBar.h("TjkfBG\fxfbAse\tvJG\\\u0002\u0017");
        f236m = CircleProgressBar.h(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21726k);
        f237n = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&CGW^PVP\u000ePSO[^^\u000fSCQ]nZ");
        f238o = CircleProgressBar.h("Pkv{DH@BXHNx&IMWCVV\u0017C\\RZUTB");
        f239p = CircleProgressBar.h("TjkfBGaJL@Gzt");
        f240q = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&CGWhX[\\IOSN\\UuYS[@");
        f241r = CircleProgressBar.h("TjkfBG\fnTDNk&gMVDM\u0002\u0017");
        f242s = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&iMWCVVzOS]\\WC");
        f243t = CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004OL^PWY\u000eY]OS\u000b\u0010");
        f244u = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001b_^DFY[\u0014VlLfs");
        f245v = CircleProgressBar.h("TjkfBG\fGKRTzhAP\u0003X\\_^]INZFX_A\u0016SUZvLl");
    }

    private void d() {
        TZY tzy = this.f250e;
        if (tzy != null) {
            if (!tzy.isCancelled() && !this.f250e.isDone()) {
                this.f250e.cancel(true);
            }
            this.f250e = null;
        }
    }

    public String f() {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (Pair pair : this.f252g) {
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
            x.c(f239p, f240q, e11);
            e0.c(e11);
            return "";
        }
    }

    public d1<Pair<String, String>, Long, Long> g() {
        TZY tzy;
        d1<Pair<String, String>, Long, Long> d1VarB = null;
        try {
            TZY tzy2 = this.f250e;
            if (tzy2 != null) {
                try {
                    try {
                        d1VarB = (d1) tzy2.get();
                    } catch (InterruptedException e11) {
                        x.h(f239p, f243t + e11.getMessage(), new Throwable[0]);
                    }
                } catch (ExecutionException e12) {
                    x.h(f239p, f243t + e12.getMessage(), new Throwable[0]);
                }
            }
            if (d1VarB != null) {
                return d1VarB;
            }
            m();
            d1VarB = b();
            if (d1VarB != null || (tzy = this.f250e) == null) {
                return d1VarB;
            }
            try {
                return (d1) tzy.get();
            } catch (InterruptedException e13) {
                x.h(f239p, f243t + e13.getMessage(), new Throwable[0]);
                return d1VarB;
            } catch (ExecutionException e14) {
                x.h(f239p, f243t + e14.getMessage(), new Throwable[0]);
                return d1VarB;
            }
        } catch (Exception e15) {
            x.c(f239p, f242s, e15);
            e0.c(e15);
            return d1VarB;
        }
    }

    public long h() {
        return this.f249d.size();
    }

    public boolean i() {
        return this.f247b;
    }

    public boolean j() {
        return this.f246a.c();
    }

    public void k() {
        this.f248c = SystemClock.uptimeMillis();
        this.f249d.clear();
        d();
        this.f252g.clear();
    }

    public void l() {
        if (this.f249d.size() < 128 && !this.f251f.get()) {
            if (!this.f246a.d()) {
                x.c(f239p, f245v, new Throwable[0]);
            } else {
                this.f247b = true;
                this.f246a.addObserver(this);
            }
        }
    }

    public void m() {
        this.f246a.e();
        this.f246a.deleteObservers();
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (this.f249d.size() >= 128) {
                m();
                a();
                return;
            }
            if (this.f249d.size() >= 16 && !this.f253h) {
                this.f253h = true;
                this.f254i.b();
            }
            this.f249d.add((h) obj);
        } catch (Exception e11) {
            x.h(f239p, f244u, e11);
            e0.c(e11);
        }
    }
}
