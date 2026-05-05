package i1;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: TagBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class p2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p2 f35959b = new p2(new ArrayMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Map<String, Object> f35960a;

    protected p2(Map<String, Object> map) {
        this.f35960a = map;
    }

    public static p2 a(Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new p2(arrayMap);
    }

    public static p2 b() {
        return f35959b;
    }

    public static p2 c(p2 p2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : p2Var.e()) {
            arrayMap.put(str, p2Var.d(str));
        }
        return new p2(arrayMap);
    }

    public Object d(String str) {
        return this.f35960a.get(str);
    }

    public Set<String> e() {
        return this.f35960a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
