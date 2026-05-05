package g80;

import android.os.Bundle;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import g80.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AnalyticsParameter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\n\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\r\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0010\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0013\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014\u001a/\u0010\u0016\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "", "Lg80/a;", "Landroid/os/Bundle;", "f", "(Ljava/util/Map;)Landroid/os/Bundle;", "", "key", "value", "Ll30/j0;", "e", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "", "c", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;)V", "", "d", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;)V", "", "b", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Double;)V", "", "a", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final void a(Map<String, a> map, String key, Boolean bool) {
        s.i(map, "<this>");
        s.i(key, "key");
        if (bool != null) {
            map.put(key, new a.Boolean(bool.booleanValue()));
        }
    }

    public static final void b(Map<String, a> map, String key, Double d11) {
        s.i(map, "<this>");
        s.i(key, "key");
        if (d11 != null) {
            map.put(key, new a.Double(d11.doubleValue()));
        }
    }

    public static final void c(Map<String, a> map, String key, Integer num) {
        s.i(map, "<this>");
        s.i(key, "key");
        if (num != null) {
            map.put(key, new a.Int(num.intValue()));
        }
    }

    public static final void d(Map<String, a> map, String key, Long l11) {
        s.i(map, "<this>");
        s.i(key, "key");
        if (l11 != null) {
            map.put(key, new a.Long(l11.longValue()));
        }
    }

    public static final void e(Map<String, a> map, String key, String str) {
        s.i(map, "<this>");
        s.i(key, "key");
        if (str != null) {
            map.put(key, new a.String(str));
        }
    }

    public static final Bundle f(Map<String, ? extends a> map) {
        s.i(map, "<this>");
        Bundle bundle = new Bundle();
        for (Map.Entry<String, ? extends a> entry : map.entrySet()) {
            String key = entry.getKey();
            a value = entry.getValue();
            if (value instanceof a.Boolean) {
                bundle.putBoolean(key, ((a.Boolean) value).getValue());
            } else if (value instanceof a.Double) {
                bundle.putDouble(key, ((a.Double) value).getValue());
            } else if (value instanceof a.Long) {
                bundle.putLong(key, ((a.Long) value).getValue());
            } else if (value instanceof a.String) {
                bundle.putString(key, ((a.String) value).getValue());
            } else if (value instanceof a.Int) {
                bundle.putInt(key, ((a.Int) value).getValue());
            } else if (value instanceof a.List) {
                List<Map<String, a>> listA = ((a.List) value).a();
                ArrayList arrayList = new ArrayList(u.y(listA, 10));
                Iterator<T> it = listA.iterator();
                while (it.hasNext()) {
                    arrayList.add(f((Map) it.next()));
                }
                bundle.putParcelableArray(key, (Parcelable[]) arrayList.toArray(new Bundle[0]));
            } else if (value instanceof a.C0437a) {
                bundle.putBundle(key, f(((a.C0437a) value).a()));
            } else if (value instanceof a.j) {
                bundle.putStringArray(key, ((a.j) value).a());
            } else if (value instanceof a.e) {
                bundle.putDoubleArray(key, ((a.e) value).a());
            } else {
                if (!(value instanceof a.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                bundle.putBooleanArray(key, ((a.c) value).a());
            }
        }
        return bundle;
    }
}
