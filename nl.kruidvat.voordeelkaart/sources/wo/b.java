package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AtomicBooleanDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends g0<AtomicBoolean> {
    public b() {
        super((Class<?>) AtomicBoolean.class);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public AtomicBoolean e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ == com.fasterxml.jackson.core.i.VALUE_TRUE) {
            return new AtomicBoolean(true);
        }
        if (iVarZ == com.fasterxml.jackson.core.i.VALUE_FALSE) {
            return new AtomicBoolean(false);
        }
        Boolean boolE0 = e0(gVar, gVar2, AtomicBoolean.class);
        if (boolE0 == null) {
            return null;
        }
        return new AtomicBoolean(boolE0.booleanValue());
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return new AtomicBoolean(false);
    }

    @Override // wo.g0, ro.l
    public hp.g q() {
        return hp.g.Boolean;
    }
}
