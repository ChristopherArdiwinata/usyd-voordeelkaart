package cp;

import io.e0;
import ip.b0;
import java.io.IOException;

/* JADX INFO: compiled from: AsPropertyTypeDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class h extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final e0.a f21789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final boolean f21790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final String f21791k;

    public h(h hVar, ro.d dVar) {
        super(hVar, dVar);
        ro.d dVar2 = this.f21811c;
        this.f21791k = dVar2 == null ? String.format("missing type id property '%s'", this.f21813e) : String.format("missing type id property '%s' (for POJO property '%s')", this.f21813e, dVar2.getName());
        this.f21789i = hVar.f21789i;
        this.f21790j = hVar.f21790j;
    }

    @Override // cp.a, bp.e
    public Object c(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return gVar.f2(com.fasterxml.jackson.core.i.START_ARRAY) ? super.d(gVar, gVar2) : e(gVar, gVar2);
    }

    @Override // cp.a, bp.e
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strB2;
        Object objW1;
        if (gVar.k() && (objW1 = gVar.W1()) != null) {
            return m(gVar, gVar2, objW1);
        }
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        b0 b0VarY = null;
        if (iVarZ == com.fasterxml.jackson.core.i.START_OBJECT) {
            iVarZ = gVar.p2();
        } else if (iVarZ != com.fasterxml.jackson.core.i.FIELD_NAME) {
            return y(gVar, gVar2, null, this.f21791k);
        }
        boolean zU0 = gVar2.u0(ro.q.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            gVar.p2();
            if ((strU.equals(this.f21813e) || (zU0 && strU.equalsIgnoreCase(this.f21813e))) && (strB2 = gVar.b2()) != null) {
                return x(gVar, gVar2, b0VarY, strB2);
            }
            if (b0VarY == null) {
                b0VarY = gVar2.y(gVar);
            }
            b0VarY.U1(strU);
            b0VarY.R2(gVar);
            iVarZ = gVar.p2();
        }
        return y(gVar, gVar2, b0VarY, this.f21791k);
    }

    @Override // cp.a, bp.e
    public bp.e g(ro.d dVar) {
        return dVar == this.f21811c ? this : new h(this, dVar);
    }

    @Override // cp.a, bp.e
    public e0.a k() {
        return this.f21789i;
    }

    protected Object x(com.fasterxml.jackson.core.g gVar, ro.g gVar2, b0 b0Var, String str) throws IOException {
        ro.l<Object> lVarO = o(gVar2, str);
        if (this.f21814f) {
            if (b0Var == null) {
                b0Var = gVar2.y(gVar);
            }
            b0Var.U1(gVar.u());
            b0Var.v2(str);
        }
        if (b0Var != null) {
            gVar.s();
            gVar = qo.k.z2(false, b0Var.N2(gVar), gVar);
        }
        if (gVar.z() != com.fasterxml.jackson.core.i.END_OBJECT) {
            gVar.p2();
        }
        return lVarO.e(gVar, gVar2);
    }

    protected Object y(com.fasterxml.jackson.core.g gVar, ro.g gVar2, b0 b0Var, String str) throws IOException {
        if (!l()) {
            Object objB = bp.e.b(gVar, gVar2, this.f21810b);
            if (objB != null) {
                return objB;
            }
            if (gVar.k2()) {
                return super.c(gVar, gVar2);
            }
            if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_STRING) && gVar2.t0(ro.h.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) && gVar.R1().trim().isEmpty()) {
                return null;
            }
        }
        ro.l<Object> lVarN = n(gVar2);
        if (lVarN == null) {
            ro.k kVarP = this.f21790j ? p(gVar2, str) : this.f21810b;
            if (kVarP == null) {
                return null;
            }
            lVarN = gVar2.I(kVarP, this.f21811c);
        }
        if (b0Var != null) {
            b0Var.R1();
            gVar = b0Var.N2(gVar);
            gVar.p2();
        }
        return lVarN.e(gVar, gVar2);
    }

    public h(ro.k kVar, bp.f fVar, String str, boolean z11, ro.k kVar2, e0.a aVar, boolean z12) {
        String str2;
        super(kVar, fVar, str, z11, kVar2);
        ro.d dVar = this.f21811c;
        if (dVar == null) {
            str2 = String.format("missing type id property '%s'", this.f21813e);
        } else {
            str2 = String.format("missing type id property '%s' (for POJO property '%s')", this.f21813e, dVar.getName());
        }
        this.f21791k = str2;
        this.f21789i = aVar;
        this.f21790j = z12;
    }
}
