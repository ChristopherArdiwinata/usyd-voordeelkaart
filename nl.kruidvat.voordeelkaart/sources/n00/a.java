package n00;

import com.adyen.threeds2.R;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: MapExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\u001aW\u0010\t\u001a\u00020\b2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00002&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004j\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002`\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001aM\u0010\u000b\u001a\u00020\b2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00002&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004j\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002`\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a_\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004j\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002`\u00052.\u0010\u000e\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00000\r\"\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "", "", "source", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "target", "prefix", "Ll30/j0;", "b", "(Ljava/util/Map;Ljava/util/HashMap;Ljava/lang/String;)V", "a", "(Ljava/util/Map;Ljava/util/HashMap;)V", "", "maps", "d", "([Ljava/util/Map;)Ljava/util/HashMap;", "lib"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    private static final void a(Map<String, ? extends Object> map, HashMap<String, Object> map2) {
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            List listP0 = r.P0(entry.getKey(), new String[]{"."}, false, 0, 6, null);
            HashMap map3 = map2;
            for (String str : u.k0(listP0, 1)) {
                if (map3.containsKey(str)) {
                    Object obj = map3.get(str);
                    if (obj instanceof Map) {
                        map3 = (HashMap) obj;
                    }
                }
                HashMap map4 = new HashMap();
                map3.put(str, map4);
                map3 = map4;
            }
            map3.put(u.E0(listP0), entry.getValue());
        }
    }

    private static final void b(Map<String, ? extends Object> map, HashMap<String, Object> map2, String str) {
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = str.length() > 0 ? str + "." + ((Object) entry.getKey()) : entry.getKey();
            if (entry.getValue() instanceof Map) {
                Object value = entry.getValue();
                s.g(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                b((Map) value, map2, key);
            } else {
                map2.put(key, entry.getValue());
            }
        }
    }

    static /* synthetic */ void c(Map map, HashMap map2, String str, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = "";
        }
        b(map, map2, str);
    }

    public static final HashMap<String, Object> d(Map<String, ? extends Object>... maps) {
        s.i(maps, "maps");
        HashMap map = new HashMap();
        for (Map<String, ? extends Object> map2 : maps) {
            HashMap map3 = new HashMap();
            c(map2, map3, null, 4, null);
            map.putAll(map3);
        }
        HashMap<String, Object> map4 = new HashMap<>();
        a(map, map4);
        return map4;
    }
}
