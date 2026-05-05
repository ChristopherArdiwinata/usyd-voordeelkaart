package s1;

import java.util.List;
import r1.n0;
import s1.r;

/* JADX INFO: compiled from: AutoValue_DualSurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends r.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f66906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n0 f66907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<d> f66908c;

    b(n0 n0Var, n0 n0Var2, List<d> list) {
        if (n0Var == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.f66906a = n0Var;
        if (n0Var2 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.f66907b = n0Var2;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f66908c = list;
    }

    @Override // s1.r.b
    public List<d> a() {
        return this.f66908c;
    }

    @Override // s1.r.b
    public n0 b() {
        return this.f66906a;
    }

    @Override // s1.r.b
    public n0 c() {
        return this.f66907b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r.b) {
            r.b bVar = (r.b) obj;
            if (this.f66906a.equals(bVar.b()) && this.f66907b.equals(bVar.c()) && this.f66908c.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f66906a.hashCode() ^ 1000003) * 1000003) ^ this.f66907b.hashCode()) * 1000003) ^ this.f66908c.hashCode();
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.f66906a + ", secondarySurfaceEdge=" + this.f66907b + ", outConfigs=" + this.f66908c + "}";
    }
}
