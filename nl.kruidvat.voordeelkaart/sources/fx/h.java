package fx;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import ex.b;
import java.util.Collection;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: StaticCluster.java */
/* JADX INFO: loaded from: classes4.dex */
public class h<T extends ex.b> implements ex.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LatLng f30772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection<T> f30773b = new LinkedHashSet();

    public h(LatLng latLng) {
        this.f30772a = latLng;
    }

    @Override // ex.a
    public int a() {
        return this.f30773b.size();
    }

    @Override // ex.a
    public Collection<T> b() {
        return this.f30773b;
    }

    public boolean c(T t11) {
        return this.f30773b.add(t11);
    }

    public boolean d(T t11) {
        return this.f30773b.remove(t11);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return hVar.f30772a.equals(this.f30772a) && hVar.f30773b.equals(this.f30773b);
    }

    @Override // ex.a
    public LatLng getPosition() {
        return this.f30772a;
    }

    public int hashCode() {
        return this.f30772a.hashCode() + this.f30773b.hashCode();
    }

    @NonNull
    public String toString() {
        return "StaticCluster{mCenter=" + this.f30772a + ", mItems.size=" + this.f30773b.size() + '}';
    }
}
