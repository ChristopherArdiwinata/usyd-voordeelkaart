package rt;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;
import jt.v;
import jt.w;
import rt.n;

/* JADX INFO: compiled from: MutablePrimitiveRegistry.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static h f66263b = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<n> f66264a = new AtomicReference<>(new n.b().c());

    h() {
    }

    public static h c() {
        return f66263b;
    }

    public <WrapperPrimitiveT> Class<?> a(Class<WrapperPrimitiveT> cls) throws GeneralSecurityException {
        return this.f66264a.get().c(cls);
    }

    public <KeyT extends jt.g, PrimitiveT> PrimitiveT b(KeyT keyt, Class<PrimitiveT> cls) throws GeneralSecurityException {
        return (PrimitiveT) this.f66264a.get().d(keyt, cls);
    }

    public synchronized <KeyT extends jt.g, PrimitiveT> void d(l<KeyT, PrimitiveT> lVar) throws GeneralSecurityException {
        this.f66264a.set(new n.b(this.f66264a.get()).d(lVar).c());
    }

    public synchronized <InputPrimitiveT, WrapperPrimitiveT> void e(w<InputPrimitiveT, WrapperPrimitiveT> wVar) throws GeneralSecurityException {
        this.f66264a.set(new n.b(this.f66264a.get()).e(wVar).c());
    }

    public <InputPrimitiveT, WrapperPrimitiveT> WrapperPrimitiveT f(v<InputPrimitiveT> vVar, Class<WrapperPrimitiveT> cls) throws GeneralSecurityException {
        return (WrapperPrimitiveT) this.f66264a.get().e(vVar, cls);
    }
}
