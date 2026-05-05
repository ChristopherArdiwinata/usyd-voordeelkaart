package su;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import vu.f0;

/* JADX INFO: compiled from: CrashlyticsReportDataCapture.java */
/* JADX INFO: loaded from: classes4.dex */
public class z {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, Integer> f69607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f69608h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f69609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i0 f69610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f69611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bv.d f69612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final av.j f69613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final pu.i f69614f = pu.i.f61934a;

    static {
        HashMap map = new HashMap();
        f69607g = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f69608h = String.format(Locale.US, "Crashlytics Android SDK/%s", "20.0.4");
    }

    public z(Context context, i0 i0Var, a aVar, bv.d dVar, av.j jVar) {
        this.f69609a = context;
        this.f69610b = i0Var;
        this.f69611c = aVar;
        this.f69612d = dVar;
        this.f69613e = jVar;
    }

    private f0.e.d.a.c A(f0.a aVar) {
        return this.f69614f.a(aVar.e(), aVar.d(), aVar.c());
    }

    private f0.a a(f0.a aVar) {
        List<f0.a.AbstractC1207a> listUnmodifiableList;
        if (!this.f69613e.b().f9269b.f9278c || this.f69611c.f69452c.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f69611c.f69452c) {
                arrayList.add(f0.a.AbstractC1207a.a().d(fVar.c()).b(fVar.a()).c(fVar.b()).a());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return f0.a.a().c(aVar.c()).e(aVar.e()).g(aVar.g()).i(aVar.i()).d(aVar.d()).f(aVar.f()).h(aVar.h()).j(aVar.j()).b(listUnmodifiableList).a();
    }

    private f0.b b() {
        return vu.f0.b().l("20.0.4").h(this.f69611c.f69450a).i(this.f69610b.a().c()).g(this.f69610b.a().e()).f(this.f69610b.a().d()).d(this.f69611c.f69455f).e(this.f69611c.f69456g).k(4);
    }

    private static long f(long j11) {
        if (j11 > 0) {
            return j11;
        }
        return 0L;
    }

    private static int g() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = f69607g.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    private f0.e.d.a.b.AbstractC1211a h() {
        return f0.e.d.a.b.AbstractC1211a.a().b(0L).d(0L).c(this.f69611c.f69454e).e(this.f69611c.f69451b).a();
    }

    private List<f0.e.d.a.b.AbstractC1211a> i() {
        return Collections.singletonList(h());
    }

    private f0.e.d.a j(int i11, bv.e eVar, Thread thread, int i12, int i13, boolean z11) {
        Boolean boolValueOf;
        f0.e.d.a.c cVarE = this.f69614f.e(this.f69609a);
        if (cVarE.b() > 0) {
            boolValueOf = Boolean.valueOf(cVarE.b() != 100);
        } else {
            boolValueOf = null;
        }
        return f0.e.d.a.a().c(boolValueOf).d(cVarE).b(this.f69614f.d(this.f69609a)).h(i11).f(o(eVar, thread, i12, i13, z11)).a();
    }

    private f0.e.d.a k(int i11, f0.a aVar) {
        return f0.e.d.a.a().c(Boolean.valueOf(aVar.c() != 100)).d(A(aVar)).h(i11).f(p(aVar)).a();
    }

    private f0.e.d.c l(int i11) {
        e eVarA = e.a(this.f69609a);
        Float fB = eVarA.b();
        Double dValueOf = fB != null ? Double.valueOf(fB.doubleValue()) : null;
        int iC = eVarA.c();
        boolean zN = i.n(this.f69609a);
        return f0.e.d.c.a().b(dValueOf).c(iC).f(zN).e(i11).g(f(i.b(this.f69609a) - i.a(this.f69609a))).d(i.c(Environment.getDataDirectory().getPath())).a();
    }

    private f0.e.d.a.b.c m(bv.e eVar, int i11, int i12) {
        return n(eVar, i11, i12, 0);
    }

    private f0.e.d.a.b.c n(bv.e eVar, int i11, int i12, int i13) {
        String str = eVar.f11420b;
        String str2 = eVar.f11419a;
        StackTraceElement[] stackTraceElementArr = eVar.f11421c;
        int i14 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        bv.e eVar2 = eVar.f11422d;
        if (i13 >= i12) {
            bv.e eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.f11422d;
                i14++;
            }
        }
        f0.e.d.a.b.c.AbstractC1214a abstractC1214aD = f0.e.d.a.b.c.a().f(str).e(str2).c(r(stackTraceElementArr, i11)).d(i14);
        if (eVar2 != null && i14 == 0) {
            abstractC1214aD.b(n(eVar2, i11, i12, i13 + 1));
        }
        return abstractC1214aD.a();
    }

    private f0.e.d.a.b o(bv.e eVar, Thread thread, int i11, int i12, boolean z11) {
        return f0.e.d.a.b.a().f(z(eVar, thread, i11, z11)).d(m(eVar, i11, i12)).e(w()).c(i()).a();
    }

    private f0.e.d.a.b p(f0.a aVar) {
        return f0.e.d.a.b.a().b(aVar).e(w()).c(i()).a();
    }

    private f0.e.d.a.b.AbstractC1217e.AbstractC1219b q(StackTraceElement stackTraceElement, f0.e.d.a.b.AbstractC1217e.AbstractC1219b.AbstractC1220a abstractC1220a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC1220a.e(jMax).f(str).b(fileName).d(lineNumber).a();
    }

    private List<f0.e.d.a.b.AbstractC1217e.AbstractC1219b> r(StackTraceElement[] stackTraceElementArr, int i11) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(q(stackTraceElement, f0.e.d.a.b.AbstractC1217e.AbstractC1219b.a().c(i11)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private f0.e.a s() {
        return f0.e.a.a().e(this.f69610b.f()).g(this.f69611c.f69455f).d(this.f69611c.f69456g).f(this.f69610b.a().c()).b(this.f69611c.f69457h.d()).c(this.f69611c.f69457h.e()).a();
    }

    private f0.e t(String str, long j11) {
        return f0.e.a().m(j11).j(str).h(f69608h).b(s()).l(v()).e(u()).i(3).a();
    }

    private f0.e.c u() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iG = g();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jB = i.b(this.f69609a);
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zX = i.x();
        int iL = i.l();
        String str = Build.MANUFACTURER;
        return f0.e.c.a().b(iG).f(Build.MODEL).c(iAvailableProcessors).h(jB).d(blockCount).i(zX).j(iL).e(str).g(Build.PRODUCT).a();
    }

    private f0.e.AbstractC1224e v() {
        return f0.e.AbstractC1224e.a().d(3).e(Build.VERSION.RELEASE).b(Build.VERSION.CODENAME).c(i.y()).a();
    }

    private f0.e.d.a.b.AbstractC1215d w() {
        return f0.e.d.a.b.AbstractC1215d.a().d(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2).c(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2).b(0L).a();
    }

    private f0.e.d.a.b.AbstractC1217e x(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return y(thread, stackTraceElementArr, 0);
    }

    private f0.e.d.a.b.AbstractC1217e y(Thread thread, StackTraceElement[] stackTraceElementArr, int i11) {
        return f0.e.d.a.b.AbstractC1217e.a().d(thread.getName()).c(i11).b(r(stackTraceElementArr, i11)).a();
    }

    private List<f0.e.d.a.b.AbstractC1217e> z(bv.e eVar, Thread thread, int i11, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(y(thread, eVar.f11421c, i11));
        if (z11) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(x(key, this.f69612d.a(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public f0.e.d c(f0.a aVar) {
        int i11 = this.f69609a.getResources().getConfiguration().orientation;
        return f0.e.d.a().g("anr").f(aVar.i()).b(k(i11, a(aVar))).c(l(i11)).a();
    }

    public f0.e.d d(Throwable th2, Thread thread, String str, long j11, int i11, int i12, boolean z11) {
        int i13 = this.f69609a.getResources().getConfiguration().orientation;
        return f0.e.d.a().g(str).f(j11).b(j(i13, bv.e.a(th2, this.f69612d), thread, i11, i12, z11)).c(l(i13)).a();
    }

    public vu.f0 e(String str, long j11) {
        return b().m(t(str, j11)).a();
    }
}
