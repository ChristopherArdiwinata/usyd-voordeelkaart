package s50;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: ClassMapperLite.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f67314a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f67315b = u.C0(u.q('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, String> f67316c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listQ = u.q("Boolean", "Z", "Char", "C", "Byte", "B", "Short", m20.a.f49005b, "Int", "I", "Float", "F", "Long", "J", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21674h2, m20.a.f49006c);
        int iC = s30.c.c(0, listQ.size() - 1, 2);
        if (iC >= 0) {
            int i11 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f67315b;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listQ.get(i11));
                int i12 = i11 + 1;
                linkedHashMap.put(sb2.toString(), listQ.get(i12));
                linkedHashMap.put(str + '/' + ((String) listQ.get(i11)) + "Array", '[' + ((String) listQ.get(i12)));
                if (i11 == iC) {
                    break;
                } else {
                    i11 += 2;
                }
            }
        }
        linkedHashMap.put(f67315b + "/Unit", "V");
        a(linkedHashMap, "Any", "java/lang/Object");
        a(linkedHashMap, "Nothing", "java/lang/Void");
        a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : u.q("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : u.q("Iterator", "Collection", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d, "Set", "Map", "ListIterator")) {
            a(linkedHashMap, "collections/" + str3, "java/util/" + str3);
            a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i13 = 0; i13 < 23; i13++) {
            StringBuilder sb3 = new StringBuilder();
            String str4 = f67315b;
            sb3.append(str4);
            sb3.append("/jvm/functions/Function");
            sb3.append(i13);
            a(linkedHashMap, "Function" + i13, sb3.toString());
            a(linkedHashMap, "reflect/KFunction" + i13, str4 + "/reflect/KFunction");
        }
        for (String str5 : u.q("Char", "Byte", "Short", "Int", "Float", "Long", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21674h2, "String", "Enum")) {
            a(linkedHashMap, str5 + ".Companion", f67315b + "/jvm/internal/" + str5 + "CompanionObject");
        }
        f67316c = linkedHashMap;
    }

    private b() {
    }

    private static final void a(Map<String, String> map, String str, String str2) {
        map.put(f67315b + '/' + str, 'L' + str2 + ';');
    }

    public static final String b(String classId) {
        s.i(classId, "classId");
        String str = f67316c.get(classId);
        if (str != null) {
            return str;
        }
        return 'L' + r.O(classId, com.modiface.mfecommon.utils.h.f20778d, '$', false, 4, null) + ';';
    }
}
