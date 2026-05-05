package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: JdkDeserializers.java */
/* JADX INFO: loaded from: classes4.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f84490a = new HashSet<>();

    static {
        Class[] clsArr = {UUID.class, AtomicBoolean.class, AtomicInteger.class, AtomicLong.class, StackTraceElement.class, ByteBuffer.class, Void.class};
        for (int i11 = 0; i11 < 7; i11++) {
            f84490a.add(clsArr[i11].getName());
        }
        for (Class<?> cls : p.a1()) {
            f84490a.add(cls.getName());
        }
    }

    public static ro.l<?> a(ro.g gVar, Class<?> cls, String str) throws JsonMappingException {
        if (!f84490a.contains(str)) {
            return null;
        }
        p<?> pVarZ0 = p.Z0(cls);
        if (pVarZ0 != null) {
            return pVarZ0;
        }
        if (cls == UUID.class) {
            return new n0();
        }
        if (cls == StackTraceElement.class) {
            return a0.T0(gVar);
        }
        if (cls == AtomicBoolean.class) {
            return new b();
        }
        if (cls == AtomicInteger.class) {
            return new c();
        }
        if (cls == AtomicLong.class) {
            return new d();
        }
        if (cls == ByteBuffer.class) {
            return new h();
        }
        if (cls == Void.class) {
            return v.f84515e;
        }
        return null;
    }
}
