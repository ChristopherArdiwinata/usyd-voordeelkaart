package zf0;

import java.math.BigInteger;
import nf0.e;
import org.bouncycastle.asn1.u;
import ti0.i;
import uf0.c;

/* JADX INFO: loaded from: classes6.dex */
public class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f93380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f93381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f93382c;

    public b(c cVar, BigInteger bigInteger, byte[] bArr) {
        this.f93381b = cVar;
        this.f93382c = bigInteger;
        this.f93380a = bArr;
    }

    private boolean a(Object obj, Object obj2) {
        return obj != null ? obj.equals(obj2) : obj2 == null;
    }

    @Override // ti0.i
    public boolean W0(Object obj) {
        if (obj instanceof yf0.b) {
            yf0.b bVar = (yf0.b) obj;
            if (c() != null) {
                e eVar = new e(bVar.f());
                return eVar.i().equals(this.f93381b) && eVar.j().A(this.f93382c);
            }
            if (this.f93380a != null) {
                wf0.c cVarA = bVar.a(wf0.c.f84127e);
                if (cVarA == null) {
                    return ti0.a.c(this.f93380a, a.a(bVar.c()));
                }
                return ti0.a.c(this.f93380a, u.v(cVarA.m()).x());
            }
        } else if (obj instanceof byte[]) {
            return ti0.a.c(this.f93380a, (byte[]) obj);
        }
        return false;
    }

    public c b() {
        return this.f93381b;
    }

    public BigInteger c() {
        return this.f93382c;
    }

    public Object clone() {
        return new b(this.f93381b, this.f93382c, this.f93380a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return ti0.a.c(this.f93380a, bVar.f93380a) && a(this.f93382c, bVar.f93382c) && a(this.f93381b, bVar.f93381b);
    }

    public int hashCode() {
        int iR = ti0.a.r(this.f93380a);
        BigInteger bigInteger = this.f93382c;
        if (bigInteger != null) {
            iR ^= bigInteger.hashCode();
        }
        c cVar = this.f93381b;
        return cVar != null ? iR ^ cVar.hashCode() : iR;
    }
}
