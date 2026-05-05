package a;

import android.app.Application;
import android.os.SystemClock;
import android.util.Pair;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static String f296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static String f297n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static String f298o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static String f299p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static String f300q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f301a = f296m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c1 f302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f305e;

    /* JADX INFO: Incorrect field signature: Lshort; */
    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f312l;

    class a implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static Ruc f313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static String f314d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static String f315e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static String f316f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f317a;

        static {
            a(false);
        }

        a(Application application) {
            this.f317a = application;
        }

        public static /* synthetic */ void a(boolean z11) {
            if (z11) {
                a(false);
            }
            f313c = CircleProgressBar.h("]`ifNLeEDN\r?uPCQ^\\\\");
            f314d = CircleProgressBar.h(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21726k);
            f315e = CircleProgressBar.h("Z\\Y\\TZXNOhNyiiCMK^]E");
            f316f = CircleProgressBar.h("]`ifNLeEDN\rKoIG\u0019\n");
        }

        @Override // java.lang.Runnable
        public void run() {
            x.f(f315e, f313c, new Throwable[0]);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                q qVar = q.this;
                qVar.f303c = qVar.f302b.j(this.f317a);
                q qVar2 = q.this;
                qVar2.f304d = qVar2.f302b.m(this.f317a);
                q qVar3 = q.this;
                qVar3.f305e = qVar3.f302b.l(this.f317a);
                q qVar4 = q.this;
                qVar4.f306f = qVar4.f302b.h(this.f317a);
                q qVar5 = q.this;
                qVar5.f307g = qVar5.f302b.k();
                q.this.f309i = o0.b();
                q.this.f308h = o0.c(this.f317a);
                q qVar6 = q.this;
                qVar6.f312l = qVar6.t();
                z.f454f = SystemClock.uptimeMillis() - jUptimeMillis;
                q qVar7 = q.this;
                qVar7.f310j = qVar7.f302b.o(this.f317a);
                q qVar8 = q.this;
                qVar8.f311k = qVar8.f302b.p(this.f317a);
                x.f(f315e, f316f + z.f454f + f314d, new Throwable[0]);
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    static {
        a(false);
    }

    public q() {
        String str = f299p;
        this.f303c = str;
        this.f304d = str;
        this.f305e = str;
        this.f306f = str;
        this.f307g = str;
        this.f308h = str;
        this.f309i = str;
        this.f312l = f298o;
        this.f302b = new c1();
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f296m = CircleProgressBar.h("Z\\Y\\TZXNOhNyiiCMK^]E");
        f297n = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&CGWd\\OsKKUXWx^IY");
        f298o = CircleProgressBar.h("}`ynXEX\u0006KOFp");
        f299p = CircleProgressBar.h("44");
        f300q = CircleProgressBar.h("473<\u0001\u0004\u0019\u001b\u000e\f\u0013/7");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String t() {
        try {
            ArrayList<Pair> arrayList = new ArrayList();
            arrayList.add(new Pair(f300q, this.f302b.i()));
            StringBuilder sb2 = new StringBuilder();
            for (Pair pair : arrayList) {
                sb2.append(pair.first);
                sb2.append(",");
                sb2.append(pair.second);
            }
            return sb2.toString();
        } catch (Exception e11) {
            x.c(f296m, f297n, e11);
            e0.c(e11);
            return f298o;
        }
    }

    public void n(Application application) {
        new Thread(new a(application)).start();
    }

    public String o() {
        return this.f304d + "," + this.f305e + "," + this.f306f + "," + this.f307g + "," + this.f308h + "," + this.f309i;
    }

    public String p() {
        return this.f312l;
    }

    public String q() {
        return this.f303c;
    }

    public boolean r() {
        return this.f310j;
    }

    public boolean s() {
        return this.f311k;
    }

    public void u(Application application) {
        try {
            n(application);
        } catch (Exception unused) {
        }
    }
}
