package gp;

import java.io.IOException;
import java.util.TimeZone;

/* JADX INFO: compiled from: TimeZoneSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class l0 extends i0<TimeZone> {
    public l0() {
        super(TimeZone.class);
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void f(TimeZone timeZone, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        eVar.v2(timeZone.getID());
    }

    @Override // gp.i0, ro.o
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void g(TimeZone timeZone, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.f(timeZone, TimeZone.class, com.fasterxml.jackson.core.i.VALUE_STRING));
        f(timeZone, eVar, a0Var);
        hVar.h(eVar, bVarG);
    }
}
