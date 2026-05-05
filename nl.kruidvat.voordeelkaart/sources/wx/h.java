package wx;

import android.content.Context;
import br.nk;
import br.zk;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends rx.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final rx.i f84933b;

    public h(rx.i iVar) {
        this.f84933b = iVar;
    }

    @Override // rx.e
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        tx.b bVar = (tx.b) obj;
        Context contextB = this.f84933b.b();
        nk nkVarB = zk.b(b.d());
        return new k(this.f84933b, bVar, (n.b(contextB) || com.google.android.gms.common.b.f().a(contextB) >= 204500000) ? new n(contextB, bVar, nkVarB) : new p(contextB, bVar, nkVarB), nkVarB);
    }
}
