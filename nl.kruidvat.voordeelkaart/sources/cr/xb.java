package cr;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class xb implements ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f8 f22638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ja f22639b = new ja();

    private xb(f8 f8Var, int i11) {
        this.f22638a = f8Var;
        jc.a();
    }

    public static ob d(f8 f8Var) {
        return new xb(f8Var, 0);
    }

    @Override // cr.ob
    public final byte[] a(int i11, boolean z11) {
        this.f22639b.f(Boolean.valueOf(1 == (i11 ^ 1)));
        this.f22639b.e(Boolean.FALSE);
        this.f22638a.e(this.f22639b.m());
        try {
            jc.a();
            if (i11 == 0) {
                return new iv.d().j(m6.f22237a).k(true).i().b(this.f22638a.f()).getBytes("utf-8");
            }
            h8 h8VarF = this.f22638a.f();
            n nVar = new n();
            m6.f22237a.a(nVar);
            return nVar.b().a(h8VarF);
        } catch (UnsupportedEncodingException e11) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e11);
        }
    }

    @Override // cr.ob
    public final ob b(e8 e8Var) {
        this.f22638a.c(e8Var);
        return this;
    }

    @Override // cr.ob
    public final ob c(ja jaVar) {
        this.f22639b = jaVar;
        return this;
    }

    @Override // cr.ob
    public final String e() {
        ma maVarC = this.f22638a.f().c();
        return (maVarC == null || g5.b(maVarC.k())) ? "NA" : (String) kq.q.l(maVarC.k());
    }
}
