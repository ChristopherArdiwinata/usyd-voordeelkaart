package fp;

import com.fasterxml.jackson.databind.JsonMappingException;
import gp.m0;
import java.io.IOException;
import ro.a0;
import ro.z;

/* JADX INFO: compiled from: UnknownSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class q extends m0 {
    public q() {
        super((Class<?>) Object.class);
    }

    @Override // gp.m0, gp.j0, ro.o
    public void f(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        if (a0Var.n0(z.FAIL_ON_EMPTY_BEANS)) {
            v(a0Var, obj);
        }
        super.f(obj, eVar, a0Var);
    }

    @Override // gp.m0, ro.o
    public void g(Object obj, com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        if (a0Var.n0(z.FAIL_ON_EMPTY_BEANS)) {
            v(a0Var, obj);
        }
        super.g(obj, eVar, a0Var, hVar);
    }

    protected void v(a0 a0Var, Object obj) throws JsonMappingException {
        Class<?> cls = obj.getClass();
        if (ip.u.c(cls)) {
            a0Var.p(c(), String.format("No serializer found for class %s and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS). This appears to be a native image, in which case you may need to configure reflection for the class that is to be serialized", cls.getName()));
        } else {
            a0Var.p(c(), String.format("No serializer found for class %s and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)", cls.getName()));
        }
    }

    public q(Class<?> cls) {
        super(cls);
    }
}
