package n40;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import n40.f;
import x60.r;

/* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f51089c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final g f51090d = new g(u.q(f.a.f51085f, f.d.f51088f, f.b.f51086f, f.c.f51087f));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f> f51091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<t50.c, List<f>> f51092b;

    /* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return g.f51090d;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f51093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f51094b;

        public b(f kind, int i11) {
            s.i(kind, "kind");
            this.f51093a = kind;
            this.f51094b = i11;
        }

        public final f a() {
            return this.f51093a;
        }

        public final int b() {
            return this.f51094b;
        }

        public final f c() {
            return this.f51093a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return s.e(this.f51093a, bVar.f51093a) && this.f51094b == bVar.f51094b;
        }

        public int hashCode() {
            return (this.f51093a.hashCode() * 31) + Integer.hashCode(this.f51094b);
        }

        public String toString() {
            return "KindWithArity(kind=" + this.f51093a + ", arity=" + this.f51094b + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(List<? extends f> kinds) {
        s.i(kinds, "kinds");
        this.f51091a = kinds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            t50.c cVarB = ((f) obj).b();
            Object arrayList = linkedHashMap.get(cVarB);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cVarB, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f51092b = linkedHashMap;
    }

    private final Integer d(String str) {
        if (str.length() == 0) {
            return null;
        }
        int length = str.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int iCharAt = str.charAt(i12) - '0';
            if (iCharAt < 0 || iCharAt >= 10) {
                return null;
            }
            i11 = (i11 * 10) + iCharAt;
        }
        return Integer.valueOf(i11);
    }

    public final f b(t50.c packageFqName, String className) {
        s.i(packageFqName, "packageFqName");
        s.i(className, "className");
        b bVarC = c(packageFqName, className);
        if (bVarC != null) {
            return bVarC.c();
        }
        return null;
    }

    public final b c(t50.c packageFqName, String className) {
        s.i(packageFqName, "packageFqName");
        s.i(className, "className");
        List<f> list = this.f51092b.get(packageFqName);
        if (list == null) {
            return null;
        }
        for (f fVar : list) {
            if (r.V(className, fVar.a(), false, 2, null)) {
                String strSubstring = className.substring(fVar.a().length());
                s.h(strSubstring, "substring(...)");
                Integer numD = d(strSubstring);
                if (numD != null) {
                    return new b(fVar, numD.intValue());
                }
            }
        }
        return null;
    }
}
