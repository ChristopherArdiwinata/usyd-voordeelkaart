package wo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: compiled from: ArrayBlockingQueueDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends i {
    public a(ro.k kVar, ro.l<Object> lVar, bp.e eVar, uo.w wVar) {
        super(kVar, lVar, eVar, wVar);
    }

    @Override // wo.i
    protected Collection<Object> V0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Collection<Object> collection) throws IOException {
        if (collection == null) {
            collection = new ArrayList<>();
        }
        Collection<Object> collectionV0 = super.V0(gVar, gVar2, collection);
        return collectionV0.isEmpty() ? new ArrayBlockingQueue(1, false) : new ArrayBlockingQueue(collectionV0.size(), false, collectionV0);
    }

    @Override // wo.i
    protected Collection<Object> Z0(ro.g gVar) throws IOException {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // wo.i
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public a d1(ro.l<?> lVar, ro.l<?> lVar2, bp.e eVar, uo.r rVar, Boolean bool) {
        return new a(this.f84427e, lVar2, eVar, this.f84414k, lVar, rVar, bool);
    }

    @Override // wo.i, wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.d(gVar, gVar2);
    }

    protected a(ro.k kVar, ro.l<Object> lVar, bp.e eVar, uo.w wVar, ro.l<Object> lVar2, uo.r rVar, Boolean bool) {
        super(kVar, lVar, eVar, wVar, lVar2, rVar, bool);
    }
}
