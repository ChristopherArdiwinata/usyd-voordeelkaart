package i1;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtendedCameraConfigProviderStore.java */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f35858a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Object, z> f35859b = new HashMap();

    public static z a(Object obj) {
        z zVar;
        synchronized (f35858a) {
            zVar = f35859b.get(obj);
        }
        return zVar == null ? z.f35997a : zVar;
    }
}
