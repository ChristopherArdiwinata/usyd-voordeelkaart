package r1;

import java.util.List;
import r1.v0;

/* JADX INFO: compiled from: AutoValue_SurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends v0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f64284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<t1.f> f64285b;

    c(n0 n0Var, List<t1.f> list) {
        if (n0Var == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f64284a = n0Var;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f64285b = list;
    }

    @Override // r1.v0.b
    public List<t1.f> a() {
        return this.f64285b;
    }

    @Override // r1.v0.b
    public n0 b() {
        return this.f64284a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v0.b) {
            v0.b bVar = (v0.b) obj;
            if (this.f64284a.equals(bVar.b()) && this.f64285b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f64284a.hashCode() ^ 1000003) * 1000003) ^ this.f64285b.hashCode();
    }

    public String toString() {
        return "In{surfaceEdge=" + this.f64284a + ", outConfigs=" + this.f64285b + "}";
    }
}
