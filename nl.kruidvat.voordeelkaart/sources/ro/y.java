package ro;

import com.fasterxml.jackson.core.e;
import java.io.Serializable;
import yo.i0;

/* JADX INFO: compiled from: SerializationConfig.java */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends to.r<z, y> implements Serializable {
    protected static final com.fasterxml.jackson.core.k B = new qo.e();
    private static final int C = to.q.c(z.class);
    protected final int A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.k f66196p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final int f66197q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final int f66198r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final int f66199x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected final int f66200y;

    public y(to.a aVar, bp.d dVar, i0 i0Var, ip.y yVar, to.h hVar, to.l lVar) {
        super(aVar, dVar, i0Var, yVar, hVar, lVar);
        this.f66197q = C;
        this.f66196p = B;
        this.f66198r = 0;
        this.f66199x = 0;
        this.f66200y = 0;
        this.A = 0;
    }

    @Override // to.q
    public final boolean F(to.k kVar) {
        return this.f74046l.b(kVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // to.r
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final y J(long j11) {
        return new y(this, j11, this.f66197q, this.f66198r, this.f66199x, this.f66200y, this.A);
    }

    public com.fasterxml.jackson.core.k a0() {
        com.fasterxml.jackson.core.k kVar = this.f66196p;
        return kVar instanceof qo.f ? (com.fasterxml.jackson.core.k) ((qo.f) kVar).i() : kVar;
    }

    public com.fasterxml.jackson.core.k b0() {
        return this.f66196p;
    }

    public ep.k c0() {
        return null;
    }

    public void d0(com.fasterxml.jackson.core.e eVar) {
        com.fasterxml.jackson.core.k kVarA0;
        if (z.INDENT_OUTPUT.c(this.f66197q) && eVar.a0() == null && (kVarA0 = a0()) != null) {
            eVar.p0(kVarA0);
        }
        boolean zC = z.WRITE_BIGDECIMAL_AS_PLAIN.c(this.f66197q);
        int i11 = this.f66199x;
        if (i11 != 0 || zC) {
            int i12 = this.f66198r;
            if (zC) {
                int iD = e.b.WRITE_BIGDECIMAL_AS_PLAIN.d();
                i12 |= iD;
                i11 |= iD;
            }
            eVar.h0(i12, i11);
        }
        int i13 = this.A;
        if (i13 != 0) {
            eVar.d0(this.f66200y, i13);
        }
    }

    public c e0(k kVar) {
        return i().e(this, kVar, this);
    }

    public final boolean f0(z zVar) {
        return (zVar.b() & this.f66197q) != 0;
    }

    private y(y yVar, long j11, int i11, int i12, int i13, int i14, int i15) {
        super(yVar, j11);
        this.f66197q = i11;
        yVar.getClass();
        this.f66196p = yVar.f66196p;
        this.f66198r = i12;
        this.f66199x = i13;
        this.f66200y = i14;
        this.A = i15;
    }
}
