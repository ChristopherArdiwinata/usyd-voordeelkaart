package wx;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import br.b3;
import br.c3;
import br.ce;
import br.ck;
import br.de;
import br.e3;
import br.f1;
import br.je;
import br.mf;
import br.mk;
import br.nk;
import br.pk;
import br.qk;
import br.we;
import br.xe;
import br.yd;
import br.ye;
import br.ze;
import com.google.mlkit.common.MlKitException;
import java.util.Iterator;
import java.util.List;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends rx.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final yx.d f84941j = yx.d.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static boolean f84942k = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final tx.b f84943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f84944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final nk f84945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final pk f84946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final yx.a f84947h = new yx.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f84948i;

    public k(rx.i iVar, tx.b bVar, l lVar, nk nkVar) {
        q.m(iVar, "MlKitContext can not be null");
        q.m(bVar, "BarcodeScannerOptions can not be null");
        this.f84943d = bVar;
        this.f84944e = lVar;
        this.f84945f = nkVar;
        this.f84946g = pk.a(iVar.b());
    }

    private final void m(final xe xeVar, long j11, @NonNull final xx.a aVar, List list) {
        final f1 f1Var = new f1();
        final f1 f1Var2 = new f1();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ux.a aVar2 = (ux.a) it.next();
                f1Var.e(b.a(aVar2.b()));
                f1Var2.e(b.b(aVar2.d()));
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j11;
        this.f84945f.f(new mk() { // from class: wx.i
            @Override // br.mk
            public final ck zza() {
                return this.f84934a.j(jElapsedRealtime, xeVar, f1Var, f1Var2, aVar);
            }
        }, ye.ON_DEVICE_BARCODE_DETECT);
        c3 c3Var = new c3();
        c3Var.e(xeVar);
        c3Var.f(Boolean.valueOf(f84942k));
        c3Var.g(b.c(this.f84943d));
        c3Var.c(f1Var.g());
        c3Var.d(f1Var2.g());
        final e3 e3VarH = c3Var.h();
        final j jVar = new j(this);
        final nk nkVar = this.f84945f;
        final ye yeVar = ye.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
        rx.g.d().execute(new Runnable() { // from class: br.lk
            @Override // java.lang.Runnable
            public final void run() {
                nkVar.h(yeVar, e3VarH, jElapsedRealtime, jVar);
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f84946g.c(true != this.f84948i ? 24301 : 24302, xeVar.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }

    @Override // rx.k
    public final synchronized void b() throws MlKitException {
        this.f84948i = this.f84944e.e();
    }

    @Override // rx.k
    public final synchronized void d() {
        try {
            this.f84944e.zzb();
            f84942k = true;
            ze zeVar = new ze();
            we weVar = this.f84948i ? we.TYPE_THICK : we.TYPE_THIN;
            nk nkVar = this.f84945f;
            zeVar.e(weVar);
            mf mfVar = new mf();
            mfVar.i(b.c(this.f84943d));
            zeVar.g(mfVar.j());
            nkVar.d(qk.a(zeVar), ye.ON_DEVICE_BARCODE_CLOSE);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final /* synthetic */ ck j(long j11, xe xeVar, f1 f1Var, f1 f1Var2, xx.a aVar) {
        mf mfVar = new mf();
        je jeVar = new je();
        jeVar.c(Long.valueOf(j11));
        jeVar.d(xeVar);
        jeVar.e(Boolean.valueOf(f84942k));
        Boolean bool = Boolean.TRUE;
        jeVar.a(bool);
        jeVar.b(bool);
        mfVar.h(jeVar.f());
        mfVar.i(b.c(this.f84943d));
        mfVar.e(f1Var.g());
        mfVar.f(f1Var2.g());
        int iE = aVar.e();
        int iC = f84941j.c(aVar);
        ce ceVar = new ce();
        ceVar.a(iE != -1 ? iE != 35 ? iE != 842094169 ? iE != 16 ? iE != 17 ? de.UNKNOWN_FORMAT : de.NV21 : de.NV16 : de.YV12 : de.YUV_420_888 : de.BITMAP);
        ceVar.b(Integer.valueOf(iC));
        mfVar.g(ceVar.d());
        ze zeVar = new ze();
        zeVar.e(this.f84948i ? we.TYPE_THICK : we.TYPE_THIN);
        zeVar.g(mfVar.j());
        return qk.a(zeVar);
    }

    final /* synthetic */ ck k(e3 e3Var, int i11, yd ydVar) {
        ze zeVar = new ze();
        zeVar.e(this.f84948i ? we.TYPE_THICK : we.TYPE_THIN);
        b3 b3Var = new b3();
        b3Var.a(Integer.valueOf(i11));
        b3Var.c(e3Var);
        b3Var.b(ydVar);
        zeVar.d(b3Var.e());
        return qk.a(zeVar);
    }

    @Override // rx.f
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final synchronized List i(@NonNull xx.a aVar) throws Throwable {
        k kVar;
        xx.a aVar2;
        try {
            try {
                yx.a aVar3 = this.f84947h;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                aVar3.a(aVar);
                try {
                    List listA = this.f84944e.a(aVar);
                    kVar = this;
                    aVar2 = aVar;
                    try {
                        kVar.m(xe.NO_ERROR, jElapsedRealtime, aVar2, listA);
                        f84942k = false;
                        return listA;
                    } catch (MlKitException e11) {
                        e = e11;
                        MlKitException mlKitException = e;
                        kVar.m(mlKitException.a() == 14 ? xe.MODEL_NOT_DOWNLOADED : xe.UNKNOWN_ERROR, jElapsedRealtime, aVar2, null);
                        throw mlKitException;
                    }
                } catch (MlKitException e12) {
                    e = e12;
                    kVar = this;
                    aVar2 = aVar;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
