package br;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class nk {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static i1 f11033k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final k1 f11034l = k1.d("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dk f11037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final rx.n f11038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final sr.j f11039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final sr.j f11040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f11041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f11042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f11043i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f11044j = new HashMap();

    public nk(Context context, final rx.n nVar, dk dkVar, String str) {
        this.f11035a = context.getPackageName();
        this.f11036b = rx.c.a(context);
        this.f11038d = nVar;
        this.f11037c = dkVar;
        al.a();
        this.f11041g = str;
        this.f11039e = rx.g.a().b(new Callable() { // from class: br.jk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f10857a.b();
            }
        });
        rx.g gVarA = rx.g.a();
        Objects.requireNonNull(nVar);
        this.f11040f = gVarA.b(new Callable() { // from class: br.kk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        k1 k1Var = f11034l;
        this.f11042h = k1Var.containsKey(str) ? DynamiteModule.c(context, (String) k1Var.get(str)) : -1;
    }

    static long a(List list, double d11) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d11 / 100.0d) * ((double) list.size()))) - 1, 0))).longValue();
    }

    @NonNull
    private static synchronized i1 i() {
        try {
            i1 i1Var = f11033k;
            if (i1Var != null) {
                return i1Var;
            }
            LocaleListCompat localeListCompatA = j7.e.a(Resources.getSystem().getConfiguration());
            f1 f1Var = new f1();
            for (int i11 = 0; i11 < localeListCompatA.f(); i11++) {
                f1Var.e(rx.c.b(localeListCompatA.c(i11)));
            }
            i1 i1VarG = f1Var.g();
            f11033k = i1VarG;
            return i1VarG;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final String j() {
        if (this.f11039e.p()) {
            return (String) this.f11039e.l();
        }
        return kq.n.a().b(this.f11041g);
    }

    private final boolean k(ye yeVar, long j11, long j12) {
        return this.f11043i.get(yeVar) == null || j11 - ((Long) this.f11043i.get(yeVar)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    final /* synthetic */ String b() throws Exception {
        return kq.n.a().b(this.f11041g);
    }

    final /* synthetic */ void c(ck ckVar, ye yeVar, String str) {
        ckVar.j(yeVar);
        String strG = ckVar.g();
        yi yiVar = new yi();
        yiVar.b(this.f11035a);
        yiVar.c(this.f11036b);
        yiVar.h(i());
        yiVar.g(Boolean.TRUE);
        yiVar.l(strG);
        yiVar.j(str);
        yiVar.i(this.f11040f.p() ? (String) this.f11040f.l() : this.f11038d.a());
        yiVar.d(10);
        yiVar.k(Integer.valueOf(this.f11042h));
        ckVar.i(yiVar);
        this.f11037c.a(ckVar);
    }

    public final void d(ck ckVar, ye yeVar) {
        e(ckVar, yeVar, j());
    }

    public final void e(final ck ckVar, final ye yeVar, final String str) {
        rx.g.d().execute(new Runnable() { // from class: br.hk
            @Override // java.lang.Runnable
            public final void run() {
                this.f10808a.c(ckVar, yeVar, str);
            }
        });
    }

    public final void f(mk mkVar, ye yeVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(yeVar, jElapsedRealtime, 30L)) {
            this.f11043i.put(yeVar, Long.valueOf(jElapsedRealtime));
            e(mkVar.zza(), yeVar, j());
        }
    }

    final /* synthetic */ void g(ye yeVar, wx.j jVar) {
        n1 n1Var = (n1) this.f11044j.get(yeVar);
        if (n1Var != null) {
            for (Object obj : n1Var.b()) {
                ArrayList arrayList = new ArrayList(n1Var.a(obj));
                Collections.sort(arrayList);
                wd wdVar = new wd();
                Iterator it = arrayList.iterator();
                long jLongValue = 0;
                while (it.hasNext()) {
                    jLongValue += ((Long) it.next()).longValue();
                }
                wdVar.a(Long.valueOf(jLongValue / ((long) arrayList.size())));
                wdVar.c(Long.valueOf(a(arrayList, 100.0d)));
                wdVar.f(Long.valueOf(a(arrayList, 75.0d)));
                wdVar.d(Long.valueOf(a(arrayList, 50.0d)));
                wdVar.b(Long.valueOf(a(arrayList, 25.0d)));
                wdVar.e(Long.valueOf(a(arrayList, 0.0d)));
                e(jVar.a(obj, arrayList.size(), wdVar.g()), yeVar, j());
            }
            this.f11044j.remove(yeVar);
        }
    }

    final /* synthetic */ void h(final ye yeVar, Object obj, long j11, final wx.j jVar) {
        if (!this.f11044j.containsKey(yeVar)) {
            this.f11044j.put(yeVar, l0.p());
        }
        ((n1) this.f11044j.get(yeVar)).l(obj, Long.valueOf(j11));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(yeVar, jElapsedRealtime, 30L)) {
            this.f11043i.put(yeVar, Long.valueOf(jElapsedRealtime));
            rx.g.d().execute(new Runnable() { // from class: br.ik
                @Override // java.lang.Runnable
                public final void run() {
                    this.f10833a.g(yeVar, jVar);
                }
            });
        }
    }
}
