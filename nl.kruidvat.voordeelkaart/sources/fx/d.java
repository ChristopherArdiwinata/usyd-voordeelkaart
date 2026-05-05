package fx;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import ex.b;
import fx.c;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: NonHierarchicalViewBasedAlgorithm.java */
/* JADX INFO: loaded from: classes4.dex */
public class d<T extends ex.b> extends c<T> implements f<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final lx.b f30761i = new lx.b(1.0d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LatLng f30764h;

    public d(int i11, int i12) {
        this.f30762f = i11;
        this.f30763g = i12;
    }

    private kx.a m(float f11) {
        LatLng latLng = this.f30764h;
        if (latLng == null) {
            return new kx.a(0.0d, 0.0d, 0.0d, 0.0d);
        }
        lx.a aVarB = f30761i.b(latLng);
        double d11 = f11;
        double dPow = ((((double) this.f30762f) / Math.pow(2.0d, d11)) / 256.0d) / 2.0d;
        double dPow2 = ((((double) this.f30763g) / Math.pow(2.0d, d11)) / 256.0d) / 2.0d;
        double d12 = aVarB.f45638a;
        double d13 = aVarB.f45639b;
        return new kx.a(d12 - dPow, d12 + dPow, d13 - dPow2, d13 + dPow2);
    }

    @Override // fx.f
    public void a(CameraPosition cameraPosition) {
        this.f30764h = cameraPosition.f15839a;
    }

    @Override // fx.f
    public boolean e() {
        return true;
    }

    @Override // fx.c
    protected Collection<c.b<T>> l(mx.a<c.b<T>> aVar, float f11) {
        kx.a aVarM = m(f11);
        ArrayList arrayList = new ArrayList();
        double d11 = aVarM.f45632a;
        if (d11 < 0.0d) {
            arrayList.addAll(aVar.d(new kx.a(d11 + 1.0d, 1.0d, aVarM.f45633b, aVarM.f45635d)));
            aVarM = new kx.a(0.0d, aVarM.f45634c, aVarM.f45633b, aVarM.f45635d);
        }
        double d12 = aVarM.f45634c;
        if (d12 > 1.0d) {
            arrayList.addAll(aVar.d(new kx.a(0.0d, d12 - 1.0d, aVarM.f45633b, aVarM.f45635d)));
            aVarM = new kx.a(aVarM.f45632a, 1.0d, aVarM.f45633b, aVarM.f45635d);
        }
        arrayList.addAll(aVar.d(aVarM));
        return arrayList;
    }
}
