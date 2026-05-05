package yo;

import java.io.Serializable;
import java.util.Map;
import yo.v;

/* JADX INFO: compiled from: SimpleMixInResolver.java */
/* JADX INFO: loaded from: classes4.dex */
public class i0 implements v.a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final v.a f91005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Map<hp.b, Class<?>> f91006b;

    public i0(v.a aVar) {
        this.f91005a = aVar;
    }

    @Override // yo.v.a
    public Class<?> a(Class<?> cls) {
        Map<hp.b, Class<?>> map;
        v.a aVar = this.f91005a;
        Class<?> clsA = aVar == null ? null : aVar.a(cls);
        return (clsA != null || (map = this.f91006b) == null) ? clsA : map.get(new hp.b(cls));
    }

    public boolean b() {
        if (this.f91006b != null) {
            return true;
        }
        v.a aVar = this.f91005a;
        if (aVar == null) {
            return false;
        }
        if (aVar instanceof i0) {
            return ((i0) aVar).b();
        }
        return true;
    }
}
