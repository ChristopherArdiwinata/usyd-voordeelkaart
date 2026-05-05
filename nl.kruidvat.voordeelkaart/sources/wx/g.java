package wx;

import androidx.annotation.NonNull;
import br.cl;
import br.mf;
import br.nk;
import br.of;
import br.qk;
import br.we;
import br.ye;
import br.ze;
import java.util.List;
import java.util.concurrent.Executor;
import tx.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends yx.e implements tx.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final tx.b f84927m = new b.a().a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f84928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final tx.b f84929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final cl f84930j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f84931k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f84932l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(@NonNull tx.b bVar, @NonNull k kVar, @NonNull Executor executor, @NonNull nk nkVar, @NonNull rx.i iVar) {
        super(kVar, executor);
        bVar.b();
        this.f84929i = bVar;
        boolean zF = b.f();
        this.f84928h = zF;
        mf mfVar = new mf();
        mfVar.i(b.c(bVar));
        of ofVarJ = mfVar.j();
        ze zeVar = new ze();
        zeVar.e(zF ? we.TYPE_THICK : we.TYPE_THIN);
        zeVar.g(ofVarJ);
        nkVar.d(qk.b(zeVar, 1), ye.ON_DEVICE_BARCODE_CREATE);
        this.f84930j = null;
    }

    private final sr.j E(@NonNull sr.j jVar, final int i11, final int i12) {
        return jVar.r(new sr.i() { // from class: wx.e
            @Override // sr.i
            public final sr.j a(Object obj) {
                return this.f84921a.z(i11, i12, (List) obj);
            }
        });
    }

    @Override // yx.e, java.io.Closeable, java.lang.AutoCloseable, tx.a
    public final synchronized void close() {
        super.close();
    }

    @Override // iq.b
    public final hq.c[] e() {
        return this.f84928h ? rx.m.f66383a : new hq.c[]{rx.m.f66384b};
    }

    @Override // tx.a
    @NonNull
    public final sr.j<List<ux.a>> k1(@NonNull xx.a aVar) {
        return E(super.k(aVar), aVar.j(), aVar.f());
    }

    final /* synthetic */ sr.j z(int i11, int i12, List list) throws Exception {
        return sr.m.f(list);
    }
}
