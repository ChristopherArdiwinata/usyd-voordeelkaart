package xo;

import ro.l;
import ro.o;

/* JADX INFO: compiled from: Java7HandlersImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f87703b = b.a();

    @Override // xo.a
    public l<?> a(Class<?> cls) {
        if (cls == this.f87703b) {
            return new i();
        }
        return null;
    }

    @Override // xo.a
    public o<?> b(Class<?> cls) {
        if (this.f87703b.isAssignableFrom(cls)) {
            return new j();
        }
        return null;
    }
}
