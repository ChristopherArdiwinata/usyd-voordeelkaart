package wp;

import java.util.Map;
import wp.f;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zp.a f84555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<np.f, f.b> f84556b;

    b(zp.a aVar, Map<np.f, f.b> map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f84555a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f84556b = map;
    }

    @Override // wp.f
    zp.a e() {
        return this.f84555a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f84555a.equals(fVar.e()) && this.f84556b.equals(fVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // wp.f
    Map<np.f, f.b> h() {
        return this.f84556b;
    }

    public int hashCode() {
        return ((this.f84555a.hashCode() ^ 1000003) * 1000003) ^ this.f84556b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f84555a + ", values=" + this.f84556b + "}";
    }
}
