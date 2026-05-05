package v1;

import i1.p2;
import i1.r;
import i1.s;
import i1.t;
import i1.u;
import i1.v;

/* JADX INFO: compiled from: VirtualCameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f77131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p2 f77132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f77133c;

    public l(p2 p2Var, v vVar) {
        this(vVar, p2Var, -1L);
    }

    @Override // i1.v
    public u a() {
        v vVar = this.f77131a;
        return vVar != null ? vVar.a() : u.UNKNOWN;
    }

    @Override // i1.v
    public p2 c() {
        return this.f77132b;
    }

    @Override // i1.v
    public long d() {
        v vVar = this.f77131a;
        if (vVar != null) {
            return vVar.d();
        }
        long j11 = this.f77133c;
        if (j11 != -1) {
            return j11;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // i1.v
    public s e() {
        v vVar = this.f77131a;
        return vVar != null ? vVar.e() : s.UNKNOWN;
    }

    @Override // i1.v
    public i1.o g() {
        v vVar = this.f77131a;
        return vVar != null ? vVar.g() : i1.o.UNKNOWN;
    }

    @Override // i1.v
    public r h() {
        v vVar = this.f77131a;
        return vVar != null ? vVar.h() : r.UNKNOWN;
    }

    @Override // i1.v
    public t i() {
        v vVar = this.f77131a;
        return vVar != null ? vVar.i() : t.UNKNOWN;
    }

    @Override // i1.v
    public i1.q j() {
        v vVar = this.f77131a;
        return vVar != null ? vVar.j() : i1.q.UNKNOWN;
    }

    @Override // i1.v
    public i1.p k() {
        v vVar = this.f77131a;
        return vVar != null ? vVar.k() : i1.p.UNKNOWN;
    }

    public l(p2 p2Var, long j11) {
        this(null, p2Var, j11);
    }

    private l(v vVar, p2 p2Var, long j11) {
        this.f77131a = vVar;
        this.f77132b = p2Var;
        this.f77133c = j11;
    }
}
