package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AtomicReferenceDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class e extends z<AtomicReference<Object>> {
    public e(ro.k kVar, uo.w wVar, bp.e eVar, ro.l<?> lVar) {
        super(kVar, wVar, eVar, lVar);
    }

    @Override // wo.z, ro.l, uo.r
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public AtomicReference<Object> d(ro.g gVar) throws JsonMappingException {
        return new AtomicReference<>(this.f84554h.d(gVar));
    }

    @Override // wo.z
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public Object T0(AtomicReference<Object> atomicReference) {
        return atomicReference.get();
    }

    @Override // wo.z
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public AtomicReference<Object> U0(Object obj) {
        return new AtomicReference<>(obj);
    }

    @Override // wo.z
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public AtomicReference<Object> V0(AtomicReference<Object> atomicReference, Object obj) {
        atomicReference.set(obj);
        return atomicReference;
    }

    @Override // ro.l, uo.r
    public Object b(ro.g gVar) throws JsonMappingException {
        return null;
    }

    @Override // wo.z
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public e W0(bp.e eVar, ro.l<?> lVar) {
        return new e(this.f84551e, this.f84552f, eVar, lVar);
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return d(gVar);
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return Boolean.TRUE;
    }
}
