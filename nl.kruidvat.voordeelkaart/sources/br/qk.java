package br;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class qk implements ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ze f11135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private yi f11136b = new yi();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11137c;

    private qk(ze zeVar, int i11) {
        this.f11135a = zeVar;
        al.a();
        this.f11137c = i11;
    }

    public static ck a(ze zeVar) {
        return new qk(zeVar, 0);
    }

    public static ck b(ze zeVar, int i11) {
        return new qk(zeVar, 1);
    }

    @Override // br.ck
    public final String g() {
        aj ajVarG = this.f11135a.j().g();
        return (ajVarG == null || v.b(ajVarG.k())) ? "NA" : (String) kq.q.l(ajVarG.k());
    }

    @Override // br.ck
    public final byte[] h(int i11, boolean z11) {
        this.f11136b.f(Boolean.valueOf(1 == (i11 ^ 1)));
        this.f11136b.e(Boolean.FALSE);
        this.f11135a.i(this.f11136b.m());
        try {
            al.a();
            if (i11 == 0) {
                return new iv.d().j(qc.f11134a).k(true).i().b(this.f11135a.j()).getBytes("utf-8");
            }
            bf bfVarJ = this.f11135a.j();
            t2 t2Var = new t2();
            qc.f11134a.a(t2Var);
            return t2Var.b().a(bfVarJ);
        } catch (UnsupportedEncodingException e11) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e11);
        }
    }

    @Override // br.ck
    public final ck i(yi yiVar) {
        this.f11136b = yiVar;
        return this;
    }

    @Override // br.ck
    public final ck j(ye yeVar) {
        this.f11135a.f(yeVar);
        return this;
    }

    @Override // br.ck
    public final int zza() {
        return this.f11137c;
    }
}
