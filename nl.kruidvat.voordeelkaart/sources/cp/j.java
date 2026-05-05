package cp;

import io.e0;
import ip.b0;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: compiled from: AsWrapperTypeDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class j extends r implements Serializable {
    public j(ro.k kVar, bp.f fVar, String str, boolean z11, ro.k kVar2) {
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
        return dVar == this.f21811c ? this : new j(this, dVar);
    }

    @Override // bp.e
    public e0.a k() {
        return e0.a.WRAPPER_OBJECT;
    }

    protected Object t(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objW1;
        if (gVar.k() && (objW1 = gVar.W1()) != null) {
            return m(gVar, gVar2, objW1);
        }
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.START_OBJECT;
        if (iVarZ == iVar) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            com.fasterxml.jackson.core.i iVar2 = com.fasterxml.jackson.core.i.FIELD_NAME;
            if (iVarP2 != iVar2) {
                gVar2.O0(r(), iVar2, "need JSON String that contains type id (for subtype of " + s() + ")", new Object[0]);
            }
        } else if (iVarZ != com.fasterxml.jackson.core.i.FIELD_NAME) {
            gVar2.O0(r(), iVar, "need JSON Object to contain As.WRAPPER_OBJECT type information for class " + s(), new Object[0]);
        }
        String strR1 = gVar.R1();
        ro.l<Object> lVarO = o(gVar2, strR1);
        gVar.p2();
        if (this.f21814f && gVar.f2(iVar)) {
            b0 b0VarY = gVar2.y(gVar);
            b0VarY.r2();
            b0VarY.U1(this.f21813e);
            b0VarY.v2(strR1);
            gVar.s();
            gVar = qo.k.z2(false, b0VarY.N2(gVar), gVar);
            gVar.p2();
        }
        Object objE = lVarO.e(gVar, gVar2);
        com.fasterxml.jackson.core.i iVarP22 = gVar.p2();
        com.fasterxml.jackson.core.i iVar3 = com.fasterxml.jackson.core.i.END_OBJECT;
        if (iVarP22 != iVar3) {
            gVar2.O0(r(), iVar3, "expected closing END_OBJECT after type information and deserialized value", new Object[0]);
        }
        return objE;
    }

    protected j(j jVar, ro.d dVar) {
        super(jVar, dVar);
    }
}
