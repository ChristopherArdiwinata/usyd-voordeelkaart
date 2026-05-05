package wf0;

import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class g extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    z f84154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    o f84155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    o f84156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    a f84157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    uf0.c f84158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    i f84159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    uf0.c f84160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    f f84161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    org.bouncycastle.asn1.b f84162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    org.bouncycastle.asn1.b f84163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    d f84164k;

    private g(z zVar) {
        int i11;
        boolean z11;
        boolean z12;
        this.f84154a = zVar;
        if (zVar.y(0) instanceof f0) {
            this.f84155b = o.w((f0) zVar.y(0), true);
            i11 = 0;
        } else {
            this.f84155b = new o(0L);
            i11 = -1;
        }
        if (this.f84155b.y(0)) {
            z12 = false;
            z11 = true;
        } else if (this.f84155b.y(1)) {
            z11 = false;
            z12 = true;
        } else {
            if (!this.f84155b.y(2)) {
                throw new IllegalArgumentException("version number not recognised");
            }
            z11 = false;
            z12 = false;
        }
        this.f84156c = o.v(zVar.y(i11 + 1));
        this.f84157d = a.i(zVar.y(i11 + 2));
        this.f84158e = uf0.c.h(zVar.y(i11 + 3));
        this.f84159f = i.h(zVar.y(i11 + 4));
        this.f84160g = uf0.c.h(zVar.y(i11 + 5));
        int i12 = i11 + 6;
        this.f84161h = f.i(zVar.y(i12));
        int size = (zVar.size() - i12) - 1;
        if (size != 0 && z11) {
            throw new IllegalArgumentException("version 1 certificate contains extra data");
        }
        while (size > 0) {
            f0 f0Var = (f0) zVar.y(i12 + size);
            int iD = f0Var.D();
            if (iD == 1) {
                this.f84162i = org.bouncycastle.asn1.b.x(f0Var, false);
            } else if (iD == 2) {
                this.f84163j = org.bouncycastle.asn1.b.x(f0Var, false);
            } else {
                if (iD != 3) {
                    throw new IllegalArgumentException("Unknown tag encountered in structure: " + f0Var.D());
                }
                if (z12) {
                    throw new IllegalArgumentException("version 2 certificate cannot contain extensions");
                }
                this.f84164k = d.i(z.x(f0Var, true));
            }
            size--;
        }
    }

    public static g i(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        if (this.f84154a != null) {
            if (ti0.h.b("org.bouncycastle.x509.allow_non-der_tbscert") == null) {
                return this.f84154a;
            }
            if (ti0.h.c("org.bouncycastle.x509.allow_non-der_tbscert")) {
                return this.f84154a;
            }
        }
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(10);
        if (!this.f84155b.y(0)) {
            gVar.a(new s1(true, 0, this.f84155b));
        }
        gVar.a(this.f84156c);
        gVar.a(this.f84157d);
        gVar.a(this.f84158e);
        gVar.a(this.f84159f);
        gVar.a(this.f84160g);
        gVar.a(this.f84161h);
        org.bouncycastle.asn1.b bVar = this.f84162i;
        if (bVar != null) {
            gVar.a(new s1(false, 1, bVar));
        }
        org.bouncycastle.asn1.b bVar2 = this.f84163j;
        if (bVar2 != null) {
            gVar.a(new s1(false, 2, bVar2));
        }
        d dVar = this.f84164k;
        if (dVar != null) {
            gVar.a(new s1(true, 3, dVar));
        }
        return new p1(gVar);
    }

    public d h() {
        return this.f84164k;
    }

    public uf0.c j() {
        return this.f84158e;
    }

    public o l() {
        return this.f84156c;
    }

    public f m() {
        return this.f84161h;
    }
}
