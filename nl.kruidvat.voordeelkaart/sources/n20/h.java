package n20;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SecurityHandlerFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f50878c = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Class<? extends com.tom_roush.pdfbox.pdmodel.encryption.e>> f50879a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<? extends e>, Class<? extends com.tom_roush.pdfbox.pdmodel.encryption.e>> f50880b = new HashMap();

    private h() {
        c("Standard", com.tom_roush.pdfbox.pdmodel.encryption.f.class, j.class);
        c("Adobe.PubSec", com.tom_roush.pdfbox.pdmodel.encryption.b.class, g.class);
    }

    private com.tom_roush.pdfbox.pdmodel.encryption.e a(Class<? extends com.tom_roush.pdfbox.pdmodel.encryption.e> cls, Class<?>[] clsArr, Object[] objArr) {
        try {
            return cls.getDeclaredConstructor(clsArr).newInstance(objArr);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException(e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException(e12);
        } catch (NoSuchMethodException e13) {
            throw new RuntimeException(e13);
        } catch (InvocationTargetException e14) {
            throw new RuntimeException(e14);
        }
    }

    public com.tom_roush.pdfbox.pdmodel.encryption.e b(String str) {
        Class<? extends com.tom_roush.pdfbox.pdmodel.encryption.e> cls = this.f50879a.get(str);
        if (cls == null) {
            return null;
        }
        return a(cls, new Class[0], new Object[0]);
    }

    public void c(String str, Class<? extends com.tom_roush.pdfbox.pdmodel.encryption.e> cls, Class<? extends e> cls2) {
        if (this.f50879a.containsKey(str)) {
            throw new IllegalStateException("The security handler name is already registered");
        }
        this.f50879a.put(str, cls);
        this.f50880b.put(cls2, cls);
    }
}
