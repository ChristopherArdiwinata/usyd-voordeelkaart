package xs;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f88316a;

    static {
        new HashSet(Arrays.asList("native", "unity"));
        f88316a = new HashMap();
        new ys.i("PlayCoreVersion");
    }

    public static synchronized Map a() {
        Map map;
        map = f88316a;
        map.put("java", 20002);
        return map;
    }
}
