package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: AtomicLongDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends g0<AtomicLong> {
    public d() {
        super((Class<?>) AtomicLong.class);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public AtomicLong e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (gVar.j2()) {
            return new AtomicLong(gVar.D0());
        }
        if (t0(gVar, gVar2, AtomicLong.class) == null) {
            return null;
        }
        return new AtomicLong(r3.intValue());
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return new AtomicLong();
    }

    @Override // wo.g0, ro.l
    public hp.g q() {
        return hp.g.Integer;
    }
}
