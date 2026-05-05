package o20;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: CmapManager.java */
/* JADX INFO: loaded from: classes5.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, u10.b> f55556a = new ConcurrentHashMap();

    public static u10.b a(String str) throws IOException {
        Map<String, u10.b> map = f55556a;
        u10.b bVar = map.get(str);
        if (bVar != null) {
            return bVar;
        }
        u10.b bVarR = new u10.c().r(str);
        map.put(bVarR.f(), bVarR);
        return bVarR;
    }

    public static u10.b b(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            return new u10.c(true).j(inputStream);
        }
        return null;
    }
}
