package k7;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import androidx.core.util.Consumer;
import b1.i0;
import e7.l;
import f2.c0;
import f2.l1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import k7.g;

/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c0<String, Typeface> f43333a = new c0<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f43334b = h.a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f43335c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final l1<String, ArrayList<Consumer<e>>> f43336d = new l1<>();

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class a implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f43338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k7.e f43339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f43340d;

        a(String str, Context context, k7.e eVar, int i11) {
            this.f43337a = str;
            this.f43338b = context;
            this.f43339c = eVar;
            this.f43340d = i11;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return f.c(this.f43337a, this.f43338b, i0.a(new Object[]{this.f43339c}), this.f43340d);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class b implements Consumer<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k7.a f43341a;

        b(k7.a aVar) {
            this.f43341a = aVar;
        }

        @Override // androidx.core.util.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f43341a.b(eVar);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class c implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f43343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f43344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f43345d;

        c(String str, Context context, List list, int i11) {
            this.f43342a = str;
            this.f43343b = context;
            this.f43344c = list;
            this.f43345d = i11;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return f.c(this.f43342a, this.f43343b, this.f43344c, this.f43345d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class d implements Consumer<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43346a;

        d(String str) {
            this.f43346a = str;
        }

        @Override // androidx.core.util.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (f.f43335c) {
                try {
                    l1<String, ArrayList<Consumer<e>>> l1Var = f.f43336d;
                    ArrayList<Consumer<e>> arrayList = l1Var.get(this.f43346a);
                    if (arrayList == null) {
                        return;
                    }
                    l1Var.remove(this.f43346a);
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        arrayList.get(i11).accept(eVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private static String a(List<k7.e> list, int i11) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < list.size(); i12++) {
            sb2.append(list.get(i12).d());
            sb2.append("-");
            sb2.append(i11);
            if (i12 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    private static int b(g.a aVar) {
        int i11 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        g.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i11 = 0;
            for (g.b bVar : bVarArrC) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i11;
    }

    static e c(String str, Context context, List<k7.e> list, int i11) {
        ka.a.c("getFontSync");
        try {
            c0<String, Typeface> c0Var = f43333a;
            Typeface typefaceD = c0Var.d(str);
            if (typefaceD != null) {
                return new e(typefaceD);
            }
            g.a aVarE = k7.d.e(context, list, null);
            int iB = b(aVarE);
            if (iB != 0) {
                return new e(iB);
            }
            Typeface typefaceB = (!aVarE.f() || Build.VERSION.SDK_INT < 29) ? l.b(context, null, aVarE.c(), i11) : l.c(context, null, aVarE.d(), i11);
            if (typefaceB == null) {
                return new e(-3);
            }
            c0Var.e(str, typefaceB);
            return new e(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        } finally {
            ka.a.f();
        }
    }

    static Typeface d(Context context, List<k7.e> list, int i11, Executor executor, k7.a aVar) {
        String strA = a(list, i11);
        Typeface typefaceD = f43333a.d(strA);
        if (typefaceD != null) {
            aVar.b(new e(typefaceD));
            return typefaceD;
        }
        b bVar = new b(aVar);
        synchronized (f43335c) {
            try {
                l1<String, ArrayList<Consumer<e>>> l1Var = f43336d;
                ArrayList<Consumer<e>> arrayList = l1Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList<Consumer<e>> arrayList2 = new ArrayList<>();
                arrayList2.add(bVar);
                l1Var.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i11);
                if (executor == null) {
                    executor = f43334b;
                }
                h.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static Typeface e(Context context, k7.e eVar, k7.a aVar, int i11, int i12) {
        String strA = a(i0.a(new Object[]{eVar}), i11);
        Typeface typefaceD = f43333a.d(strA);
        if (typefaceD != null) {
            aVar.b(new e(typefaceD));
            return typefaceD;
        }
        if (i12 == -1) {
            e eVarC = c(strA, context, i0.a(new Object[]{eVar}), i11);
            aVar.b(eVarC);
            return eVarC.f43347a;
        }
        try {
            e eVar2 = (e) h.d(f43334b, new a(strA, context, eVar, i11), i12);
            aVar.b(eVar2);
            return eVar2.f43347a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f43347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f43348b;

        e(int i11) {
            this.f43347a = null;
            this.f43348b = i11;
        }

        boolean a() {
            return this.f43348b == 0;
        }

        e(Typeface typeface) {
            this.f43347a = typeface;
            this.f43348b = 0;
        }
    }
}
