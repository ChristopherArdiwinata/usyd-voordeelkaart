package c30;

import c30.j;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: CompressorRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m f12199b = new m(new j.a(), j.b.f12189a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap<String, l> f12200a = new ConcurrentHashMap();

    m(l... lVarArr) {
        for (l lVar : lVarArr) {
            this.f12200a.put(lVar.getMessageEncoding(), lVar);
        }
    }

    public static m a() {
        return f12199b;
    }

    public l b(String str) {
        return this.f12200a.get(str);
    }
}
