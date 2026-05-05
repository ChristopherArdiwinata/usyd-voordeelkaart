package a;

import OMW.Khq.KRV.ORA;
import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import android.widget.EditText;
import com.adyen.threeds2.R;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class m0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f256h = 9673;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String f257i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static String f258j;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static String f259k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static String f260l;

    /* JADX INFO: Incorrect field signature: Lshort; */
    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static String f261m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static String f262n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static String f263o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f265b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Future f268e;

    /* JADX INFO: Incorrect field signature: LOMh; */
    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f270g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f266c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicBoolean f267d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f264a = new b();

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Pair<String, Long> call() {
            return m0.this.c();
        }
    }

    private class b implements Observer {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static String f272d;

        /* JADX INFO: Incorrect field signature: Lshort; */
        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static String f273e;

        /* JADX INFO: Incorrect field signature: Lshort; */
        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f274a;

        /* JADX INFO: Incorrect field signature: LLle/QXf/GPl; */
        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ORA f276c;

        static {
            a(false);
        }

        private b(m0 m0Var) {
            this.f276c = m0Var;
            this.f275b = -1;
        }

        public static /* synthetic */ void a(boolean z11) {
            if (z11) {
                a(false);
            }
            f272d = CircleProgressBar.h("M`g{nAMEEDm~hEEFX");
            f273e = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001bFTH[\u0016V\\RtNm'X_iev");
        }

        public void b() {
            this.f274a = SystemClock.uptimeMillis();
        }

        @Override // java.util.Observer
        public void update(Observable observable, Object obj) {
            try {
                m0.e(this.f276c);
                if (obj == null || ((m0) this.f276c).f266c.size() >= 50 || ((m0) this.f276c).f267d.get() || !(obj instanceof a.a)) {
                    return;
                }
                a.a aVar = (a.a) obj;
                a.a aVar2 = new a.a(aVar.d().longValue() - this.f274a, aVar.a(), aVar.b(), aVar.c());
                if (this.f275b != aVar.b()) {
                    ((m0) this.f276c).f269f = 0;
                    this.f275b = aVar.b();
                }
                if (((m0) this.f276c).f269f < 9) {
                    m0.j(this.f276c);
                    ((m0) this.f276c).f266c.add(aVar2);
                }
                this.f274a = aVar.d().longValue();
                if (((m0) this.f276c).f266c.size() >= 50) {
                    this.f276c.a();
                }
            } catch (Exception e11) {
                x.h(f272d, f273e, e11);
                e0.c(e11);
            }
        }
    }

    static {
        b(false);
    }

    public m0(Context context) {
        this.f265b = context;
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Future future = this.f268e;
        if (future == null || future.isCancelled() || this.f268e.isDone()) {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
            this.f268e = executorServiceNewFixedThreadPool.submit(new a());
            executorServiceNewFixedThreadPool.shutdown();
        }
    }

    public static /* synthetic */ void b(boolean z11) {
        if (z11) {
            b(false);
        }
        f257i = CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004vFRM\u0018SOI]\u0001\u0012");
        f258j = CircleProgressBar.h("Ull{HGEEE\u0001Oq&AFJ^\u0019LRVI\u0006\u001b");
        f259k = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001bFTH[\u0016PBVt]");
        f260l = CircleProgressBar.h("5%TjT\t\u007f_PHNx&");
        f261m = CircleProgressBar.h("M`g{nAMEEDm~hEEFX");
        f262n = CircleProgressBar.h("5%kf@L\u0004FQ\b\u001a?");
        f263o = CircleProgressBar.h("t@ijC]\fhMTNk<\u0004");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Pair<String, Long> c() {
        long jLongValue = 0;
        String str = "";
        if (this.f266c.size() == 0) {
            return new Pair<>("", 0L);
        }
        if (!this.f267d.compareAndSet(false, true)) {
            return null;
        }
        for (a.a aVar : this.f266c) {
            String str2 = aVar.a() + "," + aVar.d() + "," + aVar.b();
            if (aVar.c() != -1) {
                str2 = str2 + "," + aVar.c();
            }
            String str3 = str2 + ";";
            str = str + str3;
            jLongValue += aVar.d().longValue() + u.e(aVar.a()) + ((long) aVar.b());
            Long lValueOf = Long.valueOf((SystemClock.uptimeMillis() - z.f451c) - aVar.d().longValue());
            x.b(f261m, f263o + this.f266c.size() + f260l + str3 + f262n + lValueOf, new Throwable[0]);
            if (f256h <= 9672) {
                while (true) {
                    int i11 = f256h;
                    int i12 = i11 + 65;
                    if (i12 != 17) {
                        if (i12 != 82) {
                            if (i12 == 234) {
                                f256h = ((i11 + i11) >> 38) % R.styleable.AppCompatTheme_tooltipFrameBackground;
                                break;
                            }
                        } else {
                            while (true) {
                                f256h = f256h + i11 + i11;
                            }
                        }
                    } else {
                        f256h = ((i11 ^ 1783) + i11) * 31;
                    }
                }
            }
        }
        this.f267d.set(false);
        return new Pair<>(str, Long.valueOf(jLongValue));
    }

    private void d() {
        Future future = this.f268e;
        if (future != null) {
            if (!future.isCancelled() && !this.f268e.isDone()) {
                this.f268e.cancel(true);
            }
            this.f268e = null;
        }
    }

    static /* synthetic */ long e(m0 m0Var) {
        long j11 = m0Var.f270g;
        m0Var.f270g = 1 + j11;
        return j11;
    }

    static /* synthetic */ int j(m0 m0Var) {
        int i11 = m0Var.f269f;
        m0Var.f269f = i11 + 1;
        return i11;
    }

    public Pair<String, Long> m() {
        Future future;
        Pair<String, Long> pairC = null;
        try {
            Future future2 = this.f268e;
            if (future2 != null) {
                try {
                    try {
                        pairC = (Pair) future2.get();
                    } catch (InterruptedException e11) {
                        x.h(f261m, f257i + e11.getMessage(), new Throwable[0]);
                    }
                } catch (ExecutionException e12) {
                    x.h(f261m, f257i + e12.getMessage(), new Throwable[0]);
                }
            }
            if (pairC != null) {
                return pairC;
            }
            pairC = c();
            if (pairC != null || (future = this.f268e) == null) {
                return pairC;
            }
            try {
                return (Pair) future.get();
            } catch (InterruptedException e13) {
                x.h(f261m, f257i + e13.getMessage(), new Throwable[0]);
                return pairC;
            } catch (ExecutionException e14) {
                x.h(f261m, f257i + e14.getMessage(), new Throwable[0]);
                return pairC;
            }
        } catch (Exception e15) {
            x.h(f261m, f259k, e15);
            e0.c(e15);
            return pairC;
        }
    }

    public long n() {
        return this.f270g;
    }

    public void o(EditText editText) {
        x.f(f261m, f258j + editText.getId(), new Throwable[0]);
        int iC = u.c(editText.getId());
        o oVar = ((editText.getInputType() & 129) == 129 || (editText.getInputType() & 18) == 18 || (editText.getInputType() & 145) == 145 || (editText.getInputType() & 225) == 225) ? new o(this.f265b, iC, true) : new o(this.f265b, iC, false);
        editText.addTextChangedListener(oVar);
        oVar.addObserver(this.f264a);
    }

    public void p() {
        this.f264a.b();
        this.f269f = 0;
        this.f270g = 0L;
        this.f266c.clear();
        d();
    }

    public void q(y yVar) {
        yVar.addObserver(this.f264a);
    }
}
