package s50;

import f40.k;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.IndexedValue;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import r50.a;

/* JADX INFO: compiled from: JvmNameResolverBase.kt */
/* JADX INFO: loaded from: classes5.dex */
public class f implements q50.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f67326d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f67327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f67328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, Integer> f67329g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f67330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Integer> f67331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<a.e.c> f67332c;

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f67333a;

        static {
            int[] iArr = new int[a.e.c.EnumC1012c.values().length];
            try {
                iArr[a.e.c.EnumC1012c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.e.c.EnumC1012c.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.e.c.EnumC1012c.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f67333a = iArr;
        }
    }

    static {
        String strC0 = u.C0(u.q('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f67327e = strC0;
        List<String> listQ = u.q(strC0 + "/Any", strC0 + "/Nothing", strC0 + "/Unit", strC0 + "/Throwable", strC0 + "/Number", strC0 + "/Byte", strC0 + "/Double", strC0 + "/Float", strC0 + "/Int", strC0 + "/Long", strC0 + "/Short", strC0 + "/Boolean", strC0 + "/Char", strC0 + "/CharSequence", strC0 + "/String", strC0 + "/Comparable", strC0 + "/Enum", strC0 + "/Array", strC0 + "/ByteArray", strC0 + "/DoubleArray", strC0 + "/FloatArray", strC0 + "/IntArray", strC0 + "/LongArray", strC0 + "/ShortArray", strC0 + "/BooleanArray", strC0 + "/CharArray", strC0 + "/Cloneable", strC0 + "/Annotation", strC0 + "/collections/Iterable", strC0 + "/collections/MutableIterable", strC0 + "/collections/Collection", strC0 + "/collections/MutableCollection", strC0 + "/collections/List", strC0 + "/collections/MutableList", strC0 + "/collections/Set", strC0 + "/collections/MutableSet", strC0 + "/collections/Map", strC0 + "/collections/MutableMap", strC0 + "/collections/Map.Entry", strC0 + "/collections/MutableMap.MutableEntry", strC0 + "/collections/Iterator", strC0 + "/collections/MutableIterator", strC0 + "/collections/ListIterator", strC0 + "/collections/MutableListIterator");
        f67328f = listQ;
        Iterable<IndexedValue> iterableS1 = u.s1(listQ);
        LinkedHashMap linkedHashMap = new LinkedHashMap(k.f(r0.e(u.y(iterableS1, 10)), 16));
        for (IndexedValue indexedValue : iterableS1) {
            linkedHashMap.put((String) indexedValue.d(), Integer.valueOf(indexedValue.c()));
        }
        f67329g = linkedHashMap;
    }

    public f(String[] strings, Set<Integer> localNameIndices, List<a.e.c> records) {
        s.i(strings, "strings");
        s.i(localNameIndices, "localNameIndices");
        s.i(records, "records");
        this.f67330a = strings;
        this.f67331b = localNameIndices;
        this.f67332c = records;
    }

    @Override // q50.d
    public boolean a(int i11) {
        return this.f67331b.contains(Integer.valueOf(i11));
    }

    @Override // q50.d
    public String b(int i11) {
        return getString(i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    @Override // q50.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getString(int r15) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s50.f.getString(int):java.lang.String");
    }
}
