package qv;

import com.google.firebase.Timestamp;
import cx.x;
import pv.w;

/* JADX INFO: compiled from: NumericIncrementTransformOperation.java */
/* JADX INFO: loaded from: classes4.dex */
public class j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private x f63808a;

    public j(x xVar) {
        vv.b.c(w.V(xVar), "NumericIncrementTransformOperation expects a NumberValue operand", new Object[0]);
        this.f63808a = xVar;
    }

    private double e() {
        if (w.P(this.f63808a)) {
            return this.f63808a.r0();
        }
        if (w.Q(this.f63808a)) {
            return this.f63808a.v0();
        }
        throw vv.b.a("Expected 'operand' to be of Number type, but was " + this.f63808a.getClass().getCanonicalName(), new Object[0]);
    }

    private long f() {
        if (w.P(this.f63808a)) {
            return (long) this.f63808a.r0();
        }
        if (w.Q(this.f63808a)) {
            return this.f63808a.v0();
        }
        throw vv.b.a("Expected 'operand' to be of Number type, but was " + this.f63808a.getClass().getCanonicalName(), new Object[0]);
    }

    private long g(long j11, long j12) {
        long j13 = j11 + j12;
        return ((j11 ^ j13) & (j12 ^ j13)) >= 0 ? j13 : j13 >= 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
    }

    @Override // qv.p
    public x b(x xVar, Timestamp timestamp) {
        x xVarC = c(xVar);
        if (w.Q(xVarC) && w.Q(this.f63808a)) {
            return x.I0().K(g(xVarC.v0(), f())).build();
        }
        if (w.Q(xVarC)) {
            return x.I0().F(xVarC.v0() + e()).build();
        }
        vv.b.c(w.P(xVarC), "Expected NumberValue to be of type DoubleValue, but was ", xVar.getClass().getCanonicalName());
        return x.I0().F(xVarC.r0() + e()).build();
    }

    @Override // qv.p
    public x c(x xVar) {
        return w.V(xVar) ? xVar : x.I0().K(0L).build();
    }

    public x d() {
        return this.f63808a;
    }

    @Override // qv.p
    public x a(x xVar, x xVar2) {
        return xVar2;
    }
}
