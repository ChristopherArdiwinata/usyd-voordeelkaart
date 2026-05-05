package io;

import io.k0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SimpleObjectIdResolver.java */
/* JADX INFO: loaded from: classes.dex */
public class r0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Map<k0.a, Object> f39847a;

    @Override // io.o0
    public boolean a(o0 o0Var) {
        return o0Var.getClass() == getClass();
    }

    @Override // io.o0
    public void b(k0.a aVar, Object obj) {
        Map<k0.a, Object> map = this.f39847a;
        if (map == null) {
            this.f39847a = new HashMap();
        } else {
            Object obj2 = map.get(aVar);
            if (obj2 != null) {
                if (obj2 == obj) {
                    return;
                }
                throw new IllegalStateException("Already had POJO for id (" + aVar.f39833c.getClass().getName() + ") [" + aVar + "]");
            }
        }
        this.f39847a.put(aVar, obj);
    }

    @Override // io.o0
    public o0 c(Object obj) {
        return new r0();
    }

    @Override // io.o0
    public Object d(k0.a aVar) {
        Map<k0.a, Object> map = this.f39847a;
        if (map == null) {
            return null;
        }
        return map.get(aVar);
    }
}
