package d50;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SpecialGenericSignatures.kt */
/* JADX INFO: loaded from: classes5.dex */
public class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23199a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<a.C0322a> f23200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f23201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f23202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<a.C0322a, c> f23203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<String, c> f23204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<t50.f> f23205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set<String> f23206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a.C0322a f23207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<a.C0322a, t50.f> f23208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<String, t50.f> f23209k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Set<String> f23210l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set<t50.f> f23211m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map<t50.f, t50.f> f23212n;

    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class a {

        /* JADX INFO: renamed from: d50.u0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
        public static final class C0322a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f23213a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final t50.f f23214b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f23215c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f23216d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final String f23217e;

            public C0322a(String classInternalName, t50.f name, String parameters, String returnType) {
                kotlin.jvm.internal.s.i(classInternalName, "classInternalName");
                kotlin.jvm.internal.s.i(name, "name");
                kotlin.jvm.internal.s.i(parameters, "parameters");
                kotlin.jvm.internal.s.i(returnType, "returnType");
                this.f23213a = classInternalName;
                this.f23214b = name;
                this.f23215c = parameters;
                this.f23216d = returnType;
                this.f23217e = m50.f0.f49353a.m(classInternalName, name + '(' + parameters + ')' + returnType);
            }

            public static /* synthetic */ C0322a b(C0322a c0322a, String str, t50.f fVar, String str2, String str3, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = c0322a.f23213a;
                }
                if ((i11 & 2) != 0) {
                    fVar = c0322a.f23214b;
                }
                if ((i11 & 4) != 0) {
                    str2 = c0322a.f23215c;
                }
                if ((i11 & 8) != 0) {
                    str3 = c0322a.f23216d;
                }
                return c0322a.a(str, fVar, str2, str3);
            }

            public final C0322a a(String classInternalName, t50.f name, String parameters, String returnType) {
                kotlin.jvm.internal.s.i(classInternalName, "classInternalName");
                kotlin.jvm.internal.s.i(name, "name");
                kotlin.jvm.internal.s.i(parameters, "parameters");
                kotlin.jvm.internal.s.i(returnType, "returnType");
                return new C0322a(classInternalName, name, parameters, returnType);
            }

            public final t50.f c() {
                return this.f23214b;
            }

            public final String d() {
                return this.f23217e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0322a)) {
                    return false;
                }
                C0322a c0322a = (C0322a) obj;
                return kotlin.jvm.internal.s.e(this.f23213a, c0322a.f23213a) && kotlin.jvm.internal.s.e(this.f23214b, c0322a.f23214b) && kotlin.jvm.internal.s.e(this.f23215c, c0322a.f23215c) && kotlin.jvm.internal.s.e(this.f23216d, c0322a.f23216d);
            }

            public int hashCode() {
                return (((((this.f23213a.hashCode() * 31) + this.f23214b.hashCode()) * 31) + this.f23215c.hashCode()) * 31) + this.f23216d.hashCode();
            }

            public String toString() {
                return "NameAndSignature(classInternalName=" + this.f23213a + ", name=" + this.f23214b + ", parameters=" + this.f23215c + ", returnType=" + this.f23216d + ')';
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C0322a m(String str, String str2, String str3, String str4) {
            t50.f fVarI = t50.f.i(str2);
            kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
            return new C0322a(str, fVarI, str3, str4);
        }

        public final t50.f b(t50.f name) {
            kotlin.jvm.internal.s.i(name, "name");
            return f().get(name);
        }

        public final List<String> c() {
            return u0.f23201c;
        }

        public final Set<t50.f> d() {
            return u0.f23205g;
        }

        public final Set<String> e() {
            return u0.f23206h;
        }

        public final Map<t50.f, t50.f> f() {
            return u0.f23212n;
        }

        public final Set<t50.f> g() {
            return u0.f23211m;
        }

        public final C0322a h() {
            return u0.f23207i;
        }

        public final Map<String, c> i() {
            return u0.f23204f;
        }

        public final Map<String, t50.f> j() {
            return u0.f23209k;
        }

        public final boolean k(t50.f fVar) {
            kotlin.jvm.internal.s.i(fVar, "<this>");
            return g().contains(fVar);
        }

        public final b l(String builtinSignature) {
            kotlin.jvm.internal.s.i(builtinSignature, "builtinSignature");
            return c().contains(builtinSignature) ? b.ONE_COLLECTION_PARAMETER : ((c) kotlin.collections.r0.j(i(), builtinSignature)) == c.NULL ? b.OBJECT_PARAMETER_GENERIC : b.OBJECT_PARAMETER_NON_GENERIC;
        }

        private a() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final boolean isObjectReplacedWithTypeParameter;
        private final String valueParametersSignature;
        public static final b ONE_COLLECTION_PARAMETER = new b("ONE_COLLECTION_PARAMETER", 0, "Ljava/util/Collection<+Ljava/lang/Object;>;", false);
        public static final b OBJECT_PARAMETER_NON_GENERIC = new b("OBJECT_PARAMETER_NON_GENERIC", 1, null, true);
        public static final b OBJECT_PARAMETER_GENERIC = new b("OBJECT_PARAMETER_GENERIC", 2, "Ljava/lang/Object;", true);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11, String str2, boolean z11) {
            this.valueParametersSignature = str2;
            this.isObjectReplacedWithTypeParameter = z11;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{ONE_COLLECTION_PARAMETER, OBJECT_PARAMETER_NON_GENERIC, OBJECT_PARAMETER_GENERIC};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class c {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        private final Object defaultValue;
        public static final c NULL = new c("NULL", 0, null);
        public static final c INDEX = new c("INDEX", 1, -1);
        public static final c FALSE = new c("FALSE", 2, Boolean.FALSE);
        public static final c MAP_GET_OR_DEFAULT = new a("MAP_GET_OR_DEFAULT", 3);

        /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
        static final class a extends c {
            /* JADX WARN: Illegal instructions before constructor call */
            a(String str, int i11) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i11, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        static {
            c[] cVarArrA = a();
            $VALUES = cVarArrA;
            $ENTRIES = r30.b.a(cVarArrA);
        }

        public /* synthetic */ c(String str, int i11, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i11, obj);
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{NULL, INDEX, FALSE, MAP_GET_OR_DEFAULT};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        private c(String str, int i11, Object obj) {
            this.defaultValue = obj;
        }
    }

    static {
        Set<String> setI = a1.i("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(setI, 10));
        for (String str : setI) {
            a aVar = f23199a;
            String strD = b60.e.BOOLEAN.d();
            kotlin.jvm.internal.s.h(strD, "getDesc(...)");
            arrayList.add(aVar.m("java/util/Collection", str, "Ljava/util/Collection;", strD));
        }
        f23200b = arrayList;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C0322a) it.next()).d());
        }
        f23201c = arrayList2;
        List<a.C0322a> list = f23200b;
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((a.C0322a) it2.next()).c().b());
        }
        f23202d = arrayList3;
        m50.f0 f0Var = m50.f0.f49353a;
        a aVar2 = f23199a;
        String strI = f0Var.i("Collection");
        b60.e eVar = b60.e.BOOLEAN;
        String strD2 = eVar.d();
        kotlin.jvm.internal.s.h(strD2, "getDesc(...)");
        a.C0322a c0322aM = aVar2.m(strI, "contains", "Ljava/lang/Object;", strD2);
        c cVar = c.FALSE;
        l30.s sVarA = l30.z.a(c0322aM, cVar);
        String strI2 = f0Var.i("Collection");
        String strD3 = eVar.d();
        kotlin.jvm.internal.s.h(strD3, "getDesc(...)");
        l30.s sVarA2 = l30.z.a(aVar2.m(strI2, "remove", "Ljava/lang/Object;", strD3), cVar);
        String strI3 = f0Var.i("Map");
        String strD4 = eVar.d();
        kotlin.jvm.internal.s.h(strD4, "getDesc(...)");
        l30.s sVarA3 = l30.z.a(aVar2.m(strI3, "containsKey", "Ljava/lang/Object;", strD4), cVar);
        String strI4 = f0Var.i("Map");
        String strD5 = eVar.d();
        kotlin.jvm.internal.s.h(strD5, "getDesc(...)");
        l30.s sVarA4 = l30.z.a(aVar2.m(strI4, "containsValue", "Ljava/lang/Object;", strD5), cVar);
        String strI5 = f0Var.i("Map");
        String strD6 = eVar.d();
        kotlin.jvm.internal.s.h(strD6, "getDesc(...)");
        l30.s sVarA5 = l30.z.a(aVar2.m(strI5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strD6), cVar);
        l30.s sVarA6 = l30.z.a(aVar2.m(f0Var.i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.MAP_GET_OR_DEFAULT);
        a.C0322a c0322aM2 = aVar2.m(f0Var.i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar2 = c.NULL;
        l30.s sVarA7 = l30.z.a(c0322aM2, cVar2);
        l30.s sVarA8 = l30.z.a(aVar2.m(f0Var.i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar2);
        String strI6 = f0Var.i(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d);
        b60.e eVar2 = b60.e.INT;
        String strD7 = eVar2.d();
        kotlin.jvm.internal.s.h(strD7, "getDesc(...)");
        a.C0322a c0322aM3 = aVar2.m(strI6, "indexOf", "Ljava/lang/Object;", strD7);
        c cVar3 = c.INDEX;
        l30.s sVarA9 = l30.z.a(c0322aM3, cVar3);
        String strI7 = f0Var.i(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d);
        String strD8 = eVar2.d();
        kotlin.jvm.internal.s.h(strD8, "getDesc(...)");
        Map<a.C0322a, c> mapL = kotlin.collections.r0.l(sVarA, sVarA2, sVarA3, sVarA4, sVarA5, sVarA6, sVarA7, sVarA8, sVarA9, l30.z.a(aVar2.m(strI7, "lastIndexOf", "Ljava/lang/Object;", strD8), cVar3));
        f23203e = mapL;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.r0.e(mapL.size()));
        Iterator<T> it3 = mapL.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            linkedHashMap.put(((a.C0322a) entry.getKey()).d(), entry.getValue());
        }
        f23204f = linkedHashMap;
        Set setL = a1.l(f23203e.keySet(), f23200b);
        ArrayList arrayList4 = new ArrayList(kotlin.collections.u.y(setL, 10));
        Iterator it4 = setL.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((a.C0322a) it4.next()).c());
        }
        f23205g = kotlin.collections.u.p1(arrayList4);
        ArrayList arrayList5 = new ArrayList(kotlin.collections.u.y(setL, 10));
        Iterator it5 = setL.iterator();
        while (it5.hasNext()) {
            arrayList5.add(((a.C0322a) it5.next()).d());
        }
        f23206h = kotlin.collections.u.p1(arrayList5);
        a aVar3 = f23199a;
        b60.e eVar3 = b60.e.INT;
        String strD9 = eVar3.d();
        kotlin.jvm.internal.s.h(strD9, "getDesc(...)");
        a.C0322a c0322aM4 = aVar3.m("java/util/List", "removeAt", strD9, "Ljava/lang/Object;");
        f23207i = c0322aM4;
        m50.f0 f0Var2 = m50.f0.f49353a;
        String strH = f0Var2.h("Number");
        String strD10 = b60.e.BYTE.d();
        kotlin.jvm.internal.s.h(strD10, "getDesc(...)");
        l30.s sVarA10 = l30.z.a(aVar3.m(strH, "toByte", "", strD10), t50.f.i("byteValue"));
        String strH2 = f0Var2.h("Number");
        String strD11 = b60.e.SHORT.d();
        kotlin.jvm.internal.s.h(strD11, "getDesc(...)");
        l30.s sVarA11 = l30.z.a(aVar3.m(strH2, "toShort", "", strD11), t50.f.i("shortValue"));
        String strH3 = f0Var2.h("Number");
        String strD12 = eVar3.d();
        kotlin.jvm.internal.s.h(strD12, "getDesc(...)");
        l30.s sVarA12 = l30.z.a(aVar3.m(strH3, "toInt", "", strD12), t50.f.i("intValue"));
        String strH4 = f0Var2.h("Number");
        String strD13 = b60.e.LONG.d();
        kotlin.jvm.internal.s.h(strD13, "getDesc(...)");
        l30.s sVarA13 = l30.z.a(aVar3.m(strH4, "toLong", "", strD13), t50.f.i("longValue"));
        String strH5 = f0Var2.h("Number");
        String strD14 = b60.e.FLOAT.d();
        kotlin.jvm.internal.s.h(strD14, "getDesc(...)");
        l30.s sVarA14 = l30.z.a(aVar3.m(strH5, "toFloat", "", strD14), t50.f.i("floatValue"));
        String strH6 = f0Var2.h("Number");
        String strD15 = b60.e.DOUBLE.d();
        kotlin.jvm.internal.s.h(strD15, "getDesc(...)");
        l30.s sVarA15 = l30.z.a(aVar3.m(strH6, "toDouble", "", strD15), t50.f.i("doubleValue"));
        l30.s sVarA16 = l30.z.a(c0322aM4, t50.f.i("remove"));
        String strH7 = f0Var2.h("CharSequence");
        String strD16 = eVar3.d();
        kotlin.jvm.internal.s.h(strD16, "getDesc(...)");
        String strD17 = b60.e.CHAR.d();
        kotlin.jvm.internal.s.h(strD17, "getDesc(...)");
        Map<a.C0322a, t50.f> mapL2 = kotlin.collections.r0.l(sVarA10, sVarA11, sVarA12, sVarA13, sVarA14, sVarA15, sVarA16, l30.z.a(aVar3.m(strH7, "get", strD16, strD17), t50.f.i("charAt")), l30.z.a(aVar3.m(f0Var2.j("AtomicInteger"), "load", "", "I"), t50.f.i("get")), l30.z.a(aVar3.m(f0Var2.j("AtomicInteger"), "store", "I", "V"), t50.f.i("set")), l30.z.a(aVar3.m(f0Var2.j("AtomicInteger"), "exchange", "I", "I"), t50.f.i("getAndSet")), l30.z.a(aVar3.m(f0Var2.j("AtomicInteger"), "fetchAndAdd", "I", "I"), t50.f.i("getAndAdd")), l30.z.a(aVar3.m(f0Var2.j("AtomicInteger"), "addAndFetch", "I", "I"), t50.f.i("addAndGet")), l30.z.a(aVar3.m(f0Var2.j("AtomicLong"), "load", "", "J"), t50.f.i("get")), l30.z.a(aVar3.m(f0Var2.j("AtomicLong"), "store", "J", "V"), t50.f.i("set")), l30.z.a(aVar3.m(f0Var2.j("AtomicLong"), "exchange", "J", "J"), t50.f.i("getAndSet")), l30.z.a(aVar3.m(f0Var2.j("AtomicLong"), "fetchAndAdd", "J", "J"), t50.f.i("getAndAdd")), l30.z.a(aVar3.m(f0Var2.j("AtomicLong"), "addAndFetch", "J", "J"), t50.f.i("addAndGet")), l30.z.a(aVar3.m(f0Var2.j("AtomicBoolean"), "load", "", "Z"), t50.f.i("get")), l30.z.a(aVar3.m(f0Var2.j("AtomicBoolean"), "store", "Z", "V"), t50.f.i("set")), l30.z.a(aVar3.m(f0Var2.j("AtomicBoolean"), "exchange", "Z", "Z"), t50.f.i("getAndSet")), l30.z.a(aVar3.m(f0Var2.j("AtomicReference"), "load", "", "Ljava/lang/Object;"), t50.f.i("get")), l30.z.a(aVar3.m(f0Var2.j("AtomicReference"), "store", "Ljava/lang/Object;", "V"), t50.f.i("set")), l30.z.a(aVar3.m(f0Var2.j("AtomicReference"), "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), t50.f.i("getAndSet")), l30.z.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "loadAt", "I", "I"), t50.f.i("get")), l30.z.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "storeAt", "II", "V"), t50.f.i("set")), l30.z.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "exchangeAt", "II", "I"), t50.f.i("getAndSet")), l30.z.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "compareAndSetAt", "III", "Z"), t50.f.i("compareAndSet")), l30.z.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "fetchAndAddAt", "II", "I"), t50.f.i("getAndAdd")), l30.z.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "addAndFetchAt", "II", "I"), t50.f.i("addAndGet")), l30.z.a(aVar3.m(f0Var2.j("AtomicLongArray"), "loadAt", "I", "J"), t50.f.i("get")), l30.z.a(aVar3.m(f0Var2.j("AtomicLongArray"), "storeAt", "IJ", "V"), t50.f.i("set")), l30.z.a(aVar3.m(f0Var2.j("AtomicLongArray"), "exchangeAt", "IJ", "J"), t50.f.i("getAndSet")), l30.z.a(aVar3.m(f0Var2.j("AtomicLongArray"), "compareAndSetAt", "IJJ", "Z"), t50.f.i("compareAndSet")), l30.z.a(aVar3.m(f0Var2.j("AtomicLongArray"), "fetchAndAddAt", "IJ", "J"), t50.f.i("getAndAdd")), l30.z.a(aVar3.m(f0Var2.j("AtomicLongArray"), "addAndFetchAt", "IJ", "J"), t50.f.i("addAndGet")), l30.z.a(aVar3.m(f0Var2.j("AtomicReferenceArray"), "loadAt", "I", "Ljava/lang/Object;"), t50.f.i("get")), l30.z.a(aVar3.m(f0Var2.j("AtomicReferenceArray"), "storeAt", "ILjava/lang/Object;", "V"), t50.f.i("set")), l30.z.a(aVar3.m(f0Var2.j("AtomicReferenceArray"), "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), t50.f.i("getAndSet")), l30.z.a(aVar3.m(f0Var2.j("AtomicReferenceArray"), "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), t50.f.i("compareAndSet")));
        f23208j = mapL2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.r0.e(mapL2.size()));
        Iterator<T> it6 = mapL2.entrySet().iterator();
        while (it6.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it6.next();
            linkedHashMap2.put(((a.C0322a) entry2.getKey()).d(), entry2.getValue());
        }
        f23209k = linkedHashMap2;
        Map<a.C0322a, t50.f> map = f23208j;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<a.C0322a, t50.f> entry3 : map.entrySet()) {
            linkedHashSet.add(a.C0322a.b(entry3.getKey(), null, entry3.getValue(), null, null, 13, null).d());
        }
        f23210l = linkedHashSet;
        Set<a.C0322a> setKeySet = f23208j.keySet();
        HashSet hashSet = new HashSet();
        Iterator<T> it7 = setKeySet.iterator();
        while (it7.hasNext()) {
            hashSet.add(((a.C0322a) it7.next()).c());
        }
        f23211m = hashSet;
        Set<Map.Entry<a.C0322a, t50.f>> setEntrySet = f23208j.entrySet();
        ArrayList<l30.s> arrayList6 = new ArrayList(kotlin.collections.u.y(setEntrySet, 10));
        Iterator<T> it8 = setEntrySet.iterator();
        while (it8.hasNext()) {
            Map.Entry entry4 = (Map.Entry) it8.next();
            arrayList6.add(new l30.s(((a.C0322a) entry4.getKey()).c(), entry4.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(arrayList6, 10)), 16));
        for (l30.s sVar : arrayList6) {
            linkedHashMap3.put((t50.f) sVar.d(), (t50.f) sVar.c());
        }
        f23212n = linkedHashMap3;
    }
}
