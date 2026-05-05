package qg0;

import java.util.HashMap;
import java.util.Map;
import lh0.e;

/* JADX INFO: loaded from: classes6.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map f63200a;

    static {
        HashMap map = new HashMap();
        f63200a = map;
        map.put(ug0.b.f76158b.b(), e.f48427d);
        f63200a.put(ug0.b.f76159c.b(), e.f48428e);
        f63200a.put(ug0.b.f76160d.b(), e.f48429f);
    }

    static e a(String str) {
        return (e) f63200a.get(str);
    }
}
