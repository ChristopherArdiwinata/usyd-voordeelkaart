package i1;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: MutableTagBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class u1 extends p2 {
    private u1(Map<String, Object> map) {
        super(map);
    }

    public static u1 g() {
        return new u1(new ArrayMap());
    }

    public static u1 h(p2 p2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : p2Var.e()) {
            arrayMap.put(str, p2Var.d(str));
        }
        return new u1(arrayMap);
    }

    public void f(p2 p2Var) {
        Map<String, Object> map;
        Map<String, Object> map2 = this.f35960a;
        if (map2 == null || (map = p2Var.f35960a) == null) {
            return;
        }
        map2.putAll(map);
    }

    public void i(String str, Object obj) {
        this.f35960a.put(str, obj);
    }
}
