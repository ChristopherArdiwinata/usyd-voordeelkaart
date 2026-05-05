package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;

/* JADX INFO: compiled from: StringDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class k0 extends g0<String> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k0 f84440e = new k0();

    public k0() {
        super((Class<?>) String.class);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public String e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return gVar.f2(com.fasterxml.jackson.core.i.VALUE_STRING) ? gVar.R1() : gVar.f2(com.fasterxml.jackson.core.i.START_ARRAY) ? L(gVar, gVar2) : y0(gVar, gVar2, this);
    }

    @Override // wo.g0, wo.c0, ro.l
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public String g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return e(gVar, gVar2);
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return "";
    }

    @Override // ro.l
    public boolean p() {
        return true;
    }

    @Override // wo.g0, ro.l
    public hp.g q() {
        return hp.g.Textual;
    }
}
