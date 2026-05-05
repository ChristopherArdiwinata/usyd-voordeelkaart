package p00;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import o00.ConfigResponse;
import x60.r;

/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\tB%\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\fJ+\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000e2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0012\u001a\u0004\u0018\u00010\u0004*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0014*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0018\u001a\u0004\u0018\u00010\u0001*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u00020\u001b2\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\"J#\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020#2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b&\u0010'J)\u0010(\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00142\u0006\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\"\u00101\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\u001d¨\u00062"}, d2 = {"Lp00/b;", "", "Lp00/c;", "cryptoUtils", "", "prefix", "<init>", "(Lp00/c;Ljava/lang/String;)V", "configString", "(Ljava/lang/String;Lp00/c;Ljava/lang/String;)V", "Lo00/c;", "configResponse", "(Lo00/c;Lp00/c;Ljava/lang/String;)V", "subTree", "", "c", "(Ljava/lang/String;)Ljava/util/Map;", "key", "h", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "T", "m", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Object;", "defaultValue", "p", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "configToMerge", "Ll30/j0;", "o", "(Lo00/c;)V", "map", "a", "(Ljava/util/Map;)V", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lp00/a;", "i", "(Lp00/a;Ljava/lang/String;)Ljava/lang/String;", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "l", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "Lp00/c;", "b", "Ljava/lang/String;", "Lo00/c;", "f", "()Lo00/c;", "q", "response", "lib"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c cryptoUtils;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String prefix;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public ConfigResponse response;

    public b(c cryptoUtils, String str) {
        s.i(cryptoUtils, "cryptoUtils");
        this.cryptoUtils = cryptoUtils;
        this.prefix = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(b bVar, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            map = r0.i();
        }
        bVar.a(map);
    }

    private final Map<String, Object> c(String subTree) {
        return subTree == null ? f().a() : e(this, subTree, null, 2, null);
    }

    public static /* synthetic */ Map e(b bVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return bVar.d(str, str2);
    }

    private final String h(Map<String, ? extends Object> map, String str) {
        String str2 = (String) m(map, str);
        return (str2 == null || !r.V(str2, "#", false, 2, null)) ? str2 : c.b(this.cryptoUtils, r.I0(r.H0(str2, "#"), "#"), null, null, 6, null);
    }

    public static /* synthetic */ String j(b bVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return bVar.g(str, str2);
    }

    public static /* synthetic */ String k(b bVar, a aVar, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        return bVar.i(aVar, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <T> T m(java.util.Map<java.lang.String, ? extends java.lang.Object> r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = r3.prefix
            r1 = 0
            if (r0 == 0) goto L30
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = r2.toString()
            boolean r0 = r4.containsKey(r0)
            if (r0 == 0) goto L30
            java.lang.String r0 = r3.prefix
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            java.lang.Object r4 = r4.get(r5)
            goto L34
        L30:
            java.lang.Object r4 = r3.p(r4, r5, r1)
        L34:
            if (r4 != 0) goto L37
            return r1
        L37:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p00.b.m(java.util.Map, java.lang.String):java.lang.Object");
    }

    public static /* synthetic */ Object n(b bVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return bVar.l(str, str2);
    }

    private final Object p(Map<String, ? extends Object> map, String str, Object obj) {
        if (map == null) {
            return null;
        }
        return !map.containsKey(str) ? obj : map.get(str);
    }

    public final void a(Map<String, ? extends Object> map) {
        s.i(map, "map");
        f().b(n00.a.d(f().a(), map));
    }

    public final Map<String, Object> d(String key, String subTree) {
        s.i(key, "key");
        Map<String, Object> mapC = c(subTree);
        if (mapC != null) {
            return (Map) m(mapC, key);
        }
        return null;
    }

    public final ConfigResponse f() {
        ConfigResponse configResponse = this.response;
        if (configResponse != null) {
            return configResponse;
        }
        s.y("response");
        return null;
    }

    public final String g(String key, String subTree) {
        s.i(key, "key");
        Map<String, Object> mapC = c(subTree);
        if (mapC != null) {
            return h(mapC, key);
        }
        return null;
    }

    public final String i(a key, String subTree) {
        s.i(key, "key");
        return g(key.getCode(), subTree);
    }

    public final <T> T l(String key, String subTree) {
        s.i(key, "key");
        Map<String, Object> mapC = c(subTree);
        T t11 = mapC != null ? (T) m(mapC, key) : null;
        if (!(t11 instanceof String)) {
            return t11;
        }
        String str = t11;
        return r.V(str, "#", false, 2, null) ? (T) c.b(this.cryptoUtils, r.I0(r.H0(str, "#"), "#"), null, null, 6, null) : t11;
    }

    public final void o(ConfigResponse configToMerge) {
        s.i(configToMerge, "configToMerge");
        f().b(n00.a.d(f().a(), configToMerge.a()));
    }

    public final void q(ConfigResponse configResponse) {
        s.i(configResponse, "<set-?>");
        this.response = configResponse;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(String configString, c cryptoUtils, String str) {
        this(cryptoUtils, str);
        s.i(configString, "configString");
        s.i(cryptoUtils, "cryptoUtils");
        q((ConfigResponse) new Gson().fromJson(configString, ConfigResponse.class));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(ConfigResponse configResponse, c cryptoUtils, String str) {
        this(cryptoUtils, str);
        s.i(configResponse, "configResponse");
        s.i(cryptoUtils, "cryptoUtils");
        q(configResponse);
    }
}
