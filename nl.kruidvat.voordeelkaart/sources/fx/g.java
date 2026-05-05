package fx;

import com.google.android.gms.maps.model.CameraPosition;
import ex.b;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: ScreenBasedAlgorithmAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
public class g<T extends ex.b> extends a<T> implements f<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b<T> f30771b;

    public g(b<T> bVar) {
        this.f30771b = bVar;
    }

    @Override // fx.b
    public Collection<T> b() {
        return this.f30771b.b();
    }

    @Override // fx.b
    public boolean c(Collection<T> collection) {
        return this.f30771b.c(collection);
    }

    @Override // fx.b
    public void d() {
        this.f30771b.d();
    }

    @Override // fx.f
    public boolean e() {
        return false;
    }

    @Override // fx.b
    public Set<? extends ex.a<T>> f(float f11) {
        return this.f30771b.f(f11);
    }

    @Override // fx.b
    public int g() {
        return this.f30771b.g();
    }

    @Override // fx.f
    public void a(CameraPosition cameraPosition) {
    }
}
