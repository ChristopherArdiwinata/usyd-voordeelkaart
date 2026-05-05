package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: AtomicIntegerDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends g0<AtomicInteger> {
    public c() {
        super((Class<?>) AtomicInteger.class);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public AtomicInteger e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (gVar.j2()) {
            return new AtomicInteger(gVar.C0());
        }
        Integer numR0 = r0(gVar, gVar2, AtomicInteger.class);
        if (numR0 == null) {
            return null;
        }
        return new AtomicInteger(numR0.intValue());
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return new AtomicInteger();
    }

    @Override // wo.g0, ro.l
    public hp.g q() {
        return hp.g.Integer;
    }
}
