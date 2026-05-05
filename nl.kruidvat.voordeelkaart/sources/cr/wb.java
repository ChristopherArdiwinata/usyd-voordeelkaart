package cr;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class wb {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static mc f22593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final oc f22594l = oc.d("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pb f22597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final rx.n f22598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final sr.j f22599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final sr.j f22600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f22601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f22602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f22603i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f22604j = new HashMap();

    public wb(Context context, final rx.n nVar, pb pbVar, String str) {
        this.f22595a = context.getPackageName();
        this.f22596b = rx.c.a(context);
        this.f22598d = nVar;
        this.f22597c = pbVar;
        jc.a();
        this.f22601g = str;
        this.f22599e = rx.g.a().b(new Callable() { // from class: cr.tb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f22468a.a();
            }
        });
        rx.g gVarA = rx.g.a();
        nVar.getClass();
        this.f22600f = gVarA.b(new Callable() { // from class: cr.ub
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        oc ocVar = f22594l;
        this.f22602h = ocVar.containsKey(str) ? DynamiteModule.c(context, (String) ocVar.get(str)) : -1;
    }

    @NonNull
    private static synchronized mc d() {
        try {
            mc mcVar = f22593k;
            if (mcVar != null) {
                return mcVar;
            }
            LocaleListCompat localeListCompatA = j7.e.a(Resources.getSystem().getConfiguration());
            mb mbVar = new mb();
            for (int i11 = 0; i11 < localeListCompatA.f(); i11++) {
                mbVar.c(rx.c.b(localeListCompatA.c(i11)));
            }
            mc mcVarD = mbVar.d();
            f22593k = mcVarD;
            return mcVarD;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final /* synthetic */ String a() throws Exception {
        return kq.n.a().b(this.f22601g);
    }

    final /* synthetic */ void b(ob obVar, e8 e8Var, String str) {
        obVar.b(e8Var);
        String strE = obVar.e();
        ja jaVar = new ja();
        jaVar.b(this.f22595a);
        jaVar.c(this.f22596b);
        jaVar.h(d());
        jaVar.g(Boolean.TRUE);
        jaVar.l(strE);
        jaVar.j(str);
        jaVar.i(this.f22600f.p() ? (String) this.f22600f.l() : this.f22598d.a());
        jaVar.d(10);
        jaVar.k(Integer.valueOf(this.f22602h));
        obVar.c(jaVar);
        this.f22597c.a(obVar);
    }

    public final void c(gc gcVar, final e8 e8Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f22603i.get(e8Var) != null && jElapsedRealtime - ((Long) this.f22603i.get(e8Var)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.f22603i.put(e8Var, Long.valueOf(jElapsedRealtime));
        int i11 = gcVar.f22030a;
        int i12 = gcVar.f22031b;
        int i13 = gcVar.f22032c;
        int i14 = gcVar.f22033d;
        int i15 = gcVar.f22034e;
        long j11 = gcVar.f22035f;
        int i16 = gcVar.f22036g;
        w7 w7Var = new w7();
        w7Var.d(i11 != -1 ? i11 != 35 ? i11 != 842094169 ? i11 != 16 ? i11 != 17 ? r7.UNKNOWN_FORMAT : r7.NV21 : r7.NV16 : r7.YV12 : r7.YUV_420_888 : r7.BITMAP);
        w7Var.f(i12 != 1 ? i12 != 2 ? i12 != 3 ? i12 != 4 ? x7.ANDROID_MEDIA_IMAGE : x7.FILEPATH : x7.BYTEBUFFER : x7.BYTEARRAY : x7.BITMAP);
        w7Var.c(Integer.valueOf(i13));
        w7Var.e(Integer.valueOf(i14));
        w7Var.g(Integer.valueOf(i15));
        w7Var.b(Long.valueOf(j11));
        w7Var.h(Integer.valueOf(i16));
        z7 z7VarJ = w7Var.j();
        f8 f8Var = new f8();
        f8Var.d(z7VarJ);
        final ob obVarD = xb.d(f8Var);
        final String strB = this.f22599e.p() ? (String) this.f22599e.l() : kq.n.a().b(this.f22601g);
        rx.g.d().execute(new Runnable() { // from class: cr.vb
            @Override // java.lang.Runnable
            public final void run() {
                this.f22544a.b(obVarD, e8Var, strB);
            }
        });
    }
}
