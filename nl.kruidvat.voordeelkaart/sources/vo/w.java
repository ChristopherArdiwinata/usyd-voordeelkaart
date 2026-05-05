package vo;

import io.k0;
import io.n0;

/* JADX INFO: compiled from: PropertyBasedObjectIdGenerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class w extends n0 {
    public w(Class<?> cls) {
        super(cls);
    }

    @Override // io.k0
    public k0<Object> b(Class<?> cls) {
        return cls == this.f39835a ? this : new w(cls);
    }

    @Override // io.k0
    public Object c(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // io.k0
    public k0.a f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new k0.a(getClass(), this.f39835a, obj);
    }

    @Override // io.k0
    public k0<Object> h(Object obj) {
        return this;
    }
}
