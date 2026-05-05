package xs;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
final class i extends ys.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ sr.k f88308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ l f88309c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(l lVar, sr.k kVar, sr.k kVar2) {
        super(kVar);
        this.f88308b = kVar2;
        this.f88309c = lVar;
    }

    @Override // ys.j
    protected final void a() {
        try {
            ys.f fVar = (ys.f) this.f88309c.f88314a.e();
            String str = this.f88309c.f88315b;
            Bundle bundle = new Bundle();
            Map mapA = m.a();
            bundle.putInt("playcore_version_code", ((Integer) mapA.get("java")).intValue());
            if (mapA.containsKey("native")) {
                bundle.putInt("playcore_native_version", ((Integer) mapA.get("native")).intValue());
            }
            if (mapA.containsKey("unity")) {
                bundle.putInt("playcore_unity_version", ((Integer) mapA.get("unity")).intValue());
            }
            l lVar = this.f88309c;
            fVar.c1(str, bundle, new k(lVar, this.f88308b, lVar.f88315b));
        } catch (RemoteException e11) {
            l.f88313c.b(e11, "error requesting in-app review for %s", this.f88309c.f88315b);
            this.f88308b.d(new RuntimeException(e11));
        }
    }
}
