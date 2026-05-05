package gp;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AtomicReferenceSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends a0<AtomicReference<?>> {
    public c(hp.k kVar, boolean z11, bp.h hVar, ro.o<Object> oVar) {
        super(kVar, z11, hVar, oVar);
    }

    @Override // gp.a0
    public a0<AtomicReference<?>> C(Object obj, boolean z11) {
        return new c(this, this.f32811d, this.f32812e, this.f32813f, this.f32814g, obj, z11);
    }

    @Override // gp.a0
    protected a0<AtomicReference<?>> D(ro.d dVar, bp.h hVar, ro.o<?> oVar, ip.s sVar) {
        return new c(this, dVar, hVar, oVar, sVar, this.f32816i, this.f32817j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gp.a0
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Object y(AtomicReference<?> atomicReference) {
        return atomicReference.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gp.a0
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public Object z(AtomicReference<?> atomicReference) {
        return atomicReference.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gp.a0
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public boolean A(AtomicReference<?> atomicReference) {
        return atomicReference.get() != null;
    }

    protected c(c cVar, ro.d dVar, bp.h hVar, ro.o<?> oVar, ip.s sVar, Object obj, boolean z11) {
        super(cVar, dVar, hVar, oVar, sVar, obj, z11);
    }
}
