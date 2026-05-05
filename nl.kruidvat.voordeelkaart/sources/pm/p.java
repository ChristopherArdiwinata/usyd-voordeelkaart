package pm;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: BaseAnimatableValue.java */
/* JADX INFO: loaded from: classes3.dex */
abstract class p<V, O> implements o<V, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<wm.a<V>> f61661a;

    p(List<wm.a<V>> list) {
        this.f61661a = list;
    }

    @Override // pm.o
    public List<wm.a<V>> b() {
        return this.f61661a;
    }

    @Override // pm.o
    public boolean g() {
        return this.f61661a.isEmpty() || (this.f61661a.size() == 1 && this.f61661a.get(0).i());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f61661a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f61661a.toArray()));
        }
        return sb2.toString();
    }
}
