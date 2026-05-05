package cp;

import io.e0;
import ip.b0;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: compiled from: AsArrayTypeDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends r implements Serializable {
    public a(ro.k kVar, bp.f fVar, String str, boolean z11, ro.k kVar2) {
        super(kVar, fVar, str, z11, kVar2);
    }

    @Override // bp.e
    public Object c(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return t(gVar, gVar2);
    }

    @Override // bp.e
    public Object d(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return t(gVar, gVar2);
    }

    @Override // bp.e
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return t(gVar, gVar2);
    }

    @Override // bp.e
    public Object f(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return t(gVar, gVar2);
    }

    @Override // bp.e
    public bp.e g(ro.d dVar) {
        return dVar == this.f21811c ? this : new a(this, dVar);
    }

    @Override // bp.e
    public e0.a k() {
        return e0.a.WRAPPER_ARRAY;
    }

    protected Object t(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objW1;
        if (gVar.k() && (objW1 = gVar.W1()) != null) {
            return m(gVar, gVar2, objW1);
        }
        boolean zK2 = gVar.k2();
        String strU = u(gVar, gVar2);
        ro.l<Object> lVarO = o(gVar2, strU);
        if (this.f21814f && !v() && gVar.f2(com.fasterxml.jackson.core.i.START_OBJECT)) {
            b0 b0VarY = gVar2.y(gVar);
            b0VarY.r2();
            b0VarY.U1(this.f21813e);
            b0VarY.v2(strU);
            gVar.s();
            gVar = qo.k.z2(false, b0VarY.N2(gVar), gVar);
            gVar.p2();
        }
        if (zK2 && gVar.z() == com.fasterxml.jackson.core.i.END_ARRAY) {
            return lVarO.d(gVar2);
        }
        Object objE = lVarO.e(gVar, gVar2);
        if (zK2) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.END_ARRAY;
            if (iVarP2 != iVar) {
                gVar2.O0(r(), iVar, "expected closing `JsonToken.END_ARRAY` after type information and deserialized value", new Object[0]);
            }
        }
        return objE;
    }

    protected String u(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (!gVar.k2()) {
            if (this.f21812d != null) {
                return this.f21809a.f();
            }
            gVar2.O0(r(), com.fasterxml.jackson.core.i.START_ARRAY, "need Array value to contain `As.WRAPPER_ARRAY` type information for class " + s(), new Object[0]);
            return null;
        }
        com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
        com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.VALUE_STRING;
        if (iVarP2 != iVar && (iVarP2 == null || !iVarP2.h())) {
            gVar2.O0(r(), iVar, "need String, Number of Boolean value that contains type id (for subtype of %s)", s());
            return null;
        }
        String strR1 = gVar.R1();
        gVar.p2();
        return strR1;
    }

    protected boolean v() {
        return false;
    }

    public a(a aVar, ro.d dVar) {
        super(aVar, dVar);
    }
}
