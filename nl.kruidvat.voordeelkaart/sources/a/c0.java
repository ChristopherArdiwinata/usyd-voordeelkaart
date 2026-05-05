package a;

import Iax.FYP.QWM.IKC;
import Qdl.QHg;
import android.app.Application;
import android.os.SystemClock;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c0 {
    private static final Locale A = Locale.US;
    private static final c0 B = new c0();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f56y = 6031;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f57z = 1958;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f58a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f62e;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f63f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f64g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f65h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f66i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f67j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f68k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f69l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f70m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f71n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f72o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f73p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f74q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61d = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ArrayList f75r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList f76s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private QHg f77t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f78u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private IKC f79v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f80w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f81x = "";

    /* JADX INFO: Incorrect field signature: LObI/Nmj; */
    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f59b = 0;

    /* JADX INFO: Incorrect field signature: LGAz/ImJ/Ptz/PKF; */
    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f60c = 0;

    class a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f82a;

        /* JADX INFO: renamed from: a.c0$a$a, reason: collision with other inner class name */
        class RunnableC0000a implements Runnable {
            RunnableC0000a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                c0.this.a(aVar.f82a);
            }
        }

        a(int i11) {
            this.f82a = i11;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            new Thread(new RunnableC0000a()).start();
        }
    }

    class b extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f85a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                b bVar = b.this;
                c0.this.c(bVar.f85a);
            }
        }

        b(int i11) {
            this.f85a = i11;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            new Thread(new a()).start();
        }
    }

    c0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0176, code lost:
    
        if (r14 != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x017a, code lost:
    
        r25.f72o++;
        r25.f74q = android.os.SystemClock.uptimeMillis();
        v(r25.f72o);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0190, code lost:
    
        if (r25.f72o >= 10) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0192, code lost:
    
        r25.f73p = 0;
        w(r25.f65h + r15, r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x019a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x019b, code lost:
    
        r25.f73p = 0;
        p();
        r25.f75r = new java.util.ArrayList();
        r25.f76s = new java.util.ArrayList();
        r25.f77t = new java.util.ArrayList();
        x(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01c6, code lost:
    
        if ((android.os.SystemClock.uptimeMillis() - r25.f70m) <= (r25.f63f * 1000)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01c8, code lost:
    
        if (r26 != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01ca, code lost:
    
        j(100, r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01cf, code lost:
    
        u();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01d2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r26) {
        /*
            Method dump skipped, instruction units count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.c0.a(int):void");
    }

    private long b(byte[] bArr, long j11) {
        int i11;
        long j12 = 0;
        int i12 = 0;
        while (i12 < bArr.length) {
            j12 = ((j12 << 8) | ((long) (bArr[i12] & 255))) % j11;
            i12++;
            if (f57z <= 1957) {
                if ((f56y ^ 6031) != 0) {
                    while (true) {
                        int i13 = f56y;
                        int i14 = i13 + 39;
                        if (i14 == 75) {
                            break;
                        }
                        if (i14 == 114) {
                            f56y = (i13 % 38) ^ 5332;
                        } else if (i14 == 204) {
                            f56y = (i13 ^ 2305) % 27;
                            break;
                        }
                    }
                    while (true) {
                        f56y = (f56y % 27) ^ 3482;
                    }
                } else {
                    do {
                        i11 = f57z;
                    } while (i11 + 26 != 96);
                    f57z = ((i11 + i11) ^ 4899) + i11;
                    if ((f56y ^ 6031) != 0) {
                        while (true) {
                            int i15 = f56y;
                            if (i15 + 26 == 49) {
                                f56y = (i15 >> 65) + i15;
                            }
                        }
                    }
                }
            }
        }
        return j12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x008f: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:144), block:B:21:0x008f */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(int r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.c0.c(int):void");
    }

    public static c0 i() {
        return B;
    }

    private Boolean o(JSONObject jSONObject, int i11) {
        try {
            this.f61d = jSONObject.getInt(CircleProgressBar.h("tj{j"));
            this.f62e = jSONObject.getString(CircleProgressBar.h("wjqlH"));
            this.f63f = jSONObject.getLong(CircleProgressBar.h("mqs"));
            this.f64g = jSONObject.getLong(CircleProgressBar.h("}lyiDJYGVX"));
            this.f65h = jSONObject.getLong(CircleProgressBar.h("mlrjB\\X"));
            if (i11 == 0) {
                this.f66i = jSONObject.getLong("n");
            }
            this.f67j = jSONObject.getLong(CircleProgressBar.h("jZkf@LC^V"));
            this.f68k = jSONObject.getString(CircleProgressBar.h("zmzlFZYF"));
            x.b(CircleProgressBar.h("IjH"), CircleProgressBar.h("IjH/}H^JOR\u001a?kKFF\u0017") + this.f61d + CircleProgressBar.h("5%q`CJI\u0016") + this.f62e + CircleProgressBar.h("5%k{A\u0014") + this.f63f + CircleProgressBar.h("5%{fKOEHWMTf;") + this.f64g + CircleProgressBar.h("5%kf@LC^V\u001c") + this.f65h + CircleProgressBar.h("5%q2") + this.f66i + CircleProgressBar.h("5%lPY@ANMTT\"") + this.f67j + CircleProgressBar.h("5%|gHJGXWL\u001d") + this.f68k, new Throwable[0]);
            if (this.f61d != 0) {
                this.f81x = CircleProgressBar.h("\\k~mALH");
                this.f60c = 0;
                this.f70m = SystemClock.uptimeMillis();
                this.f71n = this.f69l + this.f70m + this.f62e;
                this.f78u = this.f69l + ";" + this.f70m + ";" + this.f62e + ";" + this.f64g + ";" + this.f68k;
                this.f74q = SystemClock.uptimeMillis();
                this.f72o = 0;
                if (this.f59b == 2) {
                    x.h(CircleProgressBar.h("IjH"), CircleProgressBar.h("ZdqlHE\flGU\u0000OgVCNY"), new Throwable[0]);
                    t();
                    return Boolean.TRUE;
                }
                w(100L, i11);
            } else {
                x(0);
                this.f81x = CircleProgressBar.h("]llnOEIO");
            }
            if (i11 == 0) {
                j(this.f63f * 1000, i11);
            }
            return Boolean.TRUE;
        } catch (Exception e11) {
            x.c(CircleProgressBar.h("IjH"), CircleProgressBar.h("\\}|j]]EDL\u001b") + e11, new Throwable[0]);
            e11.printStackTrace();
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a3 -> B:33:0x00b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void p() {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.c0.p():void");
    }

    private void r() {
        this.f72o = 0;
        this.f73p = 0;
        this.f75r = new ArrayList();
        this.f76s = new ArrayList();
        this.f77t = new ArrayList();
        t();
    }

    private void w(long j11, int i11) {
        if (j11 > 0) {
            try {
                new Timer().schedule(new a(i11), j11);
            } catch (IllegalArgumentException e11) {
                x.c(CircleProgressBar.h("IjH"), CircleProgressBar.h("\\}|j]]EDL\u001b") + e11, new Throwable[0]);
            }
        }
    }

    String f() {
        return this.f58a + CircleProgressBar.h("6Z}b\u0002NI_}QAmgIQ\u001c^@HR\u0013NXP\u001fA_X");
    }

    void g(Application application, String str) {
        this.f58a = str;
        this.f69l = c1.g(application);
    }

    String h() {
        return this.f58a;
    }

    void j(long j11, int i11) {
        if (j11 > 0) {
            try {
                new Timer().schedule(new b(i11), j11);
            } catch (IllegalArgumentException e11) {
                x.c(CircleProgressBar.h("IjH"), CircleProgressBar.h("\\}|j]]EDL\u001b") + e11, new Throwable[0]);
            }
        }
    }

    String k() {
        return this.f79v;
    }

    public synchronized String l() {
        if (this.f61d == 0) {
            return "";
        }
        if (this.f79v.length() == 0) {
            if (this.f78u.length() == 0) {
                return d0.f().h();
            }
            return this.f78u;
        }
        int i11 = this.f80w + 1;
        this.f80w = i11;
        if (i11 >= this.f66i * 0.9d) {
            j(100L, 0);
        }
        return this.f79v;
    }

    int m() {
        return this.f59b;
    }

    long n() {
        return this.f63f;
    }

    public void q(Application application, String str, JSONObject jSONObject) {
        g(application, str);
        if (jSONObject == null) {
            j(1000L, 0);
        } else {
            o(jSONObject, 0);
        }
    }

    protected void s(String str) {
        x.c(CircleProgressBar.h("IjH"), CircleProgressBar.h("\\wm`_\u0013\f") + str, new Throwable[0]);
    }

    protected void u() {
        d0.f().m(this.f79v);
    }

    void x(int i11) {
        synchronized (this) {
            this.f59b = i11;
        }
    }

    protected void t() {
    }

    protected void v(int i11) {
    }
}
