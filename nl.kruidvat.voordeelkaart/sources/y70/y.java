package y70;

import com.adyen.threeds2.R;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.internal.JsonDecodingException;
import u70.l;
import u70.m;
import w70.w0;
import y70.s;

/* JADX INFO: compiled from: JsonNamesMap.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0015\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0017*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u0016\u001a-\u0010\u001c\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\",\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"&\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040&0 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b'\u0010$¨\u0006)"}, d2 = {"Lu70/f;", "Lx70/b;", "json", "", "", "", "b", "(Lu70/f;Lx70/b;)Ljava/util/Map;", "descriptor", "e", "(Lx70/b;Lu70/f;)Ljava/util/Map;", "index", "h", "(Lu70/f;Lx70/b;I)Ljava/lang/String;", "", "i", "(Lu70/f;Lx70/b;)Ljava/util/Set;", "Lx70/x;", "o", "(Lu70/f;Lx70/b;)Lx70/x;", "name", "m", "(Lu70/f;Lx70/b;Ljava/lang/String;)I", "", "d", "(Lx70/b;Lu70/f;)Z", "j", "suffix", "k", "(Lu70/f;Lx70/b;Ljava/lang/String;Ljava/lang/String;)I", "n", "(Lu70/f;Lx70/b;)Z", "Ly70/s$a;", "a", "Ly70/s$a;", "g", "()Ly70/s$a;", "JsonDeserializationNamesKey", "", "getJsonSerializationNamesKey", "JsonSerializationNamesKey", "kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s.a<Map<String, Integer>> f90197a = new s.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s.a<String[]> f90198b = new s.a<>();

    private static final Map<String, Integer> b(u70.f fVar, x70.b bVar) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zD = d(bVar, fVar);
        o(fVar, bVar);
        int elementsCount = fVar.getElementsCount();
        for (int i11 = 0; i11 < elementsCount; i11++) {
            List<Annotation> listF = fVar.f(i11);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (obj instanceof x70.w) {
                    arrayList.add(obj);
                }
            }
            x70.w wVar = (x70.w) kotlin.collections.u.V0(arrayList);
            if (wVar != null && (strArrNames = wVar.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zD) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.s.h(lowerCase2, "toLowerCase(...)");
                    }
                    c(linkedHashMap, fVar, lowerCase2, i11);
                }
            }
            if (zD) {
                lowerCase = fVar.e(i11).toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                c(linkedHashMap, fVar, lowerCase, i11);
            }
        }
        return linkedHashMap.isEmpty() ? kotlin.collections.r0.i() : linkedHashMap;
    }

    private static final void c(Map<String, Integer> map, u70.f fVar, String str, int i11) {
        String str2 = kotlin.jvm.internal.s.e(fVar.getKind(), l.b.f75371a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i11));
            return;
        }
        throw new JsonDecodingException("The suggested name '" + str + "' for " + str2 + ' ' + fVar.e(i11) + " is already one of the names for " + str2 + ' ' + fVar.e(((Number) kotlin.collections.r0.j(map, str)).intValue()) + " in " + fVar);
    }

    private static final boolean d(x70.b bVar, u70.f fVar) {
        return bVar.getConfiguration().getDecodeEnumsCaseInsensitive() && kotlin.jvm.internal.s.e(fVar.getKind(), l.b.f75371a);
    }

    public static final Map<String, Integer> e(final x70.b bVar, final u70.f descriptor) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return (Map) x70.g0.a(bVar).b(descriptor, f90197a, new z30.a() { // from class: y70.x
            @Override // z30.a
            public final Object invoke() {
                return y.f(descriptor, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f(u70.f fVar, x70.b bVar) {
        return b(fVar, bVar);
    }

    public static final s.a<Map<String, Integer>> g() {
        return f90197a;
    }

    public static final String h(u70.f fVar, x70.b json, int i11) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        kotlin.jvm.internal.s.i(json, "json");
        o(fVar, json);
        return fVar.e(i11);
    }

    public static final Set<String> i(u70.f fVar, x70.b json) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        kotlin.jvm.internal.s.i(json, "json");
        o(fVar, json);
        return w0.a(fVar);
    }

    public static final int j(u70.f fVar, x70.b json, String name) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        kotlin.jvm.internal.s.i(json, "json");
        kotlin.jvm.internal.s.i(name, "name");
        if (d(json, fVar)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
            return m(fVar, json, lowerCase);
        }
        o(fVar, json);
        int iC = fVar.c(name);
        return (iC == -3 && json.getConfiguration().getUseAlternativeNames()) ? m(fVar, json, name) : iC;
    }

    public static final int k(u70.f fVar, x70.b json, String name, String suffix) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        kotlin.jvm.internal.s.i(json, "json");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(suffix, "suffix");
        int iJ = j(fVar, json, name);
        if (iJ != -3) {
            return iJ;
        }
        throw new SerializationException(fVar.getSerialName() + " does not contain element with name '" + name + '\'' + suffix);
    }

    public static /* synthetic */ int l(u70.f fVar, x70.b bVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        return k(fVar, bVar, str, str2);
    }

    private static final int m(u70.f fVar, x70.b bVar, String str) {
        Integer num = e(bVar, fVar).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final boolean n(u70.f fVar, x70.b json) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        kotlin.jvm.internal.s.i(json, "json");
        if (json.getConfiguration().getIgnoreUnknownKeys()) {
            return true;
        }
        List<Annotation> annotations = fVar.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator<T> it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof x70.t) {
                return true;
            }
        }
        return false;
    }

    public static final x70.x o(u70.f fVar, x70.b json) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        kotlin.jvm.internal.s.i(json, "json");
        if (kotlin.jvm.internal.s.e(fVar.getKind(), m.a.f75372a)) {
            json.getConfiguration().l();
        }
        return null;
    }
}
