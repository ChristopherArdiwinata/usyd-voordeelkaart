package l50;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, i> f46270a;

    public r1(Map<Integer, i> map) {
        kotlin.jvm.internal.s.i(map, "map");
        this.f46270a = map;
    }

    public final r1 a() {
        Map<Integer, i> map = this.f46270a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.r0.e(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), i.c((i) entry.getValue(), null, null, false, true, 7, null));
        }
        return new r1(linkedHashMap);
    }

    public final Map<Integer, i> b() {
        return this.f46270a;
    }
}
