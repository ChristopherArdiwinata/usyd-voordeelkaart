package qo;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: BufferRecyclers.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q f63511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final ThreadLocal<SoftReference<a>> f63512b;

    static {
        boolean zEquals;
        try {
            zEquals = "true".equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers"));
        } catch (SecurityException unused) {
            zEquals = false;
        }
        f63511a = zEquals ? q.a() : null;
        f63512b = new ThreadLocal<>();
    }

    public static a a() {
        ThreadLocal<SoftReference<a>> threadLocal = f63512b;
        SoftReference<a> softReference = threadLocal.get();
        a aVar = softReference == null ? null : softReference.get();
        if (aVar == null) {
            aVar = new a();
            q qVar = f63511a;
            threadLocal.set(qVar != null ? qVar.c(aVar) : new SoftReference<>(aVar));
        }
        return aVar;
    }
}
