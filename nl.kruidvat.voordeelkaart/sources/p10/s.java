package p10;

import com.squareup.moshi.JsonDataException;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p10.f;
import p10.i;

/* JADX INFO: compiled from: StandardJsonAdapters.java */
/* JADX INFO: loaded from: classes5.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f.a f59350a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final p10.f<Boolean> f59351b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final p10.f<Byte> f59352c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final p10.f<Character> f59353d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final p10.f<Double> f59354e = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final p10.f<Float> f59355f = new h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final p10.f<Integer> f59356g = new i();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final p10.f<Long> f59357h = new j();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final p10.f<Short> f59358i = new k();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final p10.f<String> f59359j = new a();

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    class a extends p10.f<String> {
        a() {
        }

        @Override // p10.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public String b(p10.i iVar) throws IOException {
            return iVar.a0();
        }

        @Override // p10.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(n nVar, String str) throws IOException {
            nVar.i0(str);
        }

        public String toString() {
            return "JsonAdapter(String)";
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f59360a;

        static {
            int[] iArr = new int[i.b.values().length];
            f59360a = iArr;
            try {
                iArr[i.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59360a[i.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59360a[i.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59360a[i.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59360a[i.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59360a[i.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    class c implements f.a {
        c() {
        }

        @Override // p10.f.a
        public p10.f<?> a(Type type, Set<? extends Annotation> set, q qVar) throws NoSuchMethodException {
            if (!set.isEmpty()) {
                return null;
            }
            if (type == Boolean.TYPE) {
                return s.f59351b;
            }
            if (type == Byte.TYPE) {
                return s.f59352c;
            }
            if (type == Character.TYPE) {
                return s.f59353d;
            }
            if (type == Double.TYPE) {
                return s.f59354e;
            }
            if (type == Float.TYPE) {
                return s.f59355f;
            }
            if (type == Integer.TYPE) {
                return s.f59356g;
            }
            if (type == Long.TYPE) {
                return s.f59357h;
            }
            if (type == Short.TYPE) {
                return s.f59358i;
            }
            if (type == Boolean.class) {
                return s.f59351b.e();
            }
            if (type == Byte.class) {
                return s.f59352c.e();
            }
            if (type == Character.class) {
                return s.f59353d.e();
            }
            if (type == Double.class) {
                return s.f59354e.e();
            }
            if (type == Float.class) {
                return s.f59355f.e();
            }
            if (type == Integer.class) {
                return s.f59356g.e();
            }
            if (type == Long.class) {
                return s.f59357h.e();
            }
            if (type == Short.class) {
                return s.f59358i.e();
            }
            if (type == String.class) {
                return s.f59359j.e();
            }
            if (type == Object.class) {
                return new m(qVar).e();
            }
            Class<?> clsG = t.g(type);
            p10.f<?> fVarD = q10.c.d(qVar, type, clsG);
            if (fVarD != null) {
                return fVarD;
            }
            if (clsG.isEnum()) {
                return new l(clsG).e();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    class d extends p10.f<Boolean> {
        d() {
        }

        @Override // p10.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Boolean b(p10.i iVar) throws IOException {
            return Boolean.valueOf(iVar.z());
        }

        @Override // p10.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(n nVar, Boolean bool) throws IOException {
            nVar.n0(bool.booleanValue());
        }

        public String toString() {
            return "JsonAdapter(Boolean)";
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    class e extends p10.f<Byte> {
        e() {
        }

        @Override // p10.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Byte b(p10.i iVar) throws IOException {
            return Byte.valueOf((byte) s.a(iVar, "a byte", -128, 255));
        }

        @Override // p10.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(n nVar, Byte b11) throws IOException {
            nVar.d0(b11.intValue() & 255);
        }

        public String toString() {
            return "JsonAdapter(Byte)";
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    class f extends p10.f<Character> {
        f() {
        }

        @Override // p10.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Character b(p10.i iVar) throws IOException {
            String strA0 = iVar.a0();
            if (strA0.length() <= 1) {
                return Character.valueOf(strA0.charAt(0));
            }
            throw new JsonDataException(String.format("Expected %s but was %s at path %s", "a char", '\"' + strA0 + '\"', iVar.getPath()));
        }

        @Override // p10.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(n nVar, Character ch2) throws IOException {
            nVar.i0(ch2.toString());
        }

        public String toString() {
            return "JsonAdapter(Character)";
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    class g extends p10.f<Double> {
        g() {
        }

        @Override // p10.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Double b(p10.i iVar) throws IOException {
            return Double.valueOf(iVar.A());
        }

        @Override // p10.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(n nVar, Double d11) throws IOException {
            nVar.b0(d11.doubleValue());
        }

        public String toString() {
            return "JsonAdapter(Double)";
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    class h extends p10.f<Float> {
        h() {
        }

        @Override // p10.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Float b(p10.i iVar) throws IOException {
            float fA = (float) iVar.A();
            if (iVar.u() || !Float.isInfinite(fA)) {
                return Float.valueOf(fA);
            }
            throw new JsonDataException("JSON forbids NaN and infinities: " + fA + " at path " + iVar.getPath());
        }

        @Override // p10.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(n nVar, Float f11) throws IOException {
            f11.getClass();
            nVar.h0(f11);
        }

        public String toString() {
            return "JsonAdapter(Float)";
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    class i extends p10.f<Integer> {
        i() {
        }

        @Override // p10.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer b(p10.i iVar) throws IOException {
            return Integer.valueOf(iVar.E());
        }

        @Override // p10.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(n nVar, Integer num) throws IOException {
            nVar.d0(num.intValue());
        }

        public String toString() {
            return "JsonAdapter(Integer)";
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    class j extends p10.f<Long> {
        j() {
        }

        @Override // p10.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Long b(p10.i iVar) throws IOException {
            return Long.valueOf(iVar.I());
        }

        @Override // p10.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(n nVar, Long l11) throws IOException {
            nVar.d0(l11.longValue());
        }

        public String toString() {
            return "JsonAdapter(Long)";
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    class k extends p10.f<Short> {
        k() {
        }

        @Override // p10.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Short b(p10.i iVar) throws IOException {
            return Short.valueOf((short) s.a(iVar, "a short", -32768, 32767));
        }

        @Override // p10.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(n nVar, Short sh2) throws IOException {
            nVar.d0(sh2.intValue());
        }

        public String toString() {
            return "JsonAdapter(Short)";
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    static final class l<T extends Enum<T>> extends p10.f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f59361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f59362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final T[] f59363c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i.a f59364d;

        l(Class<T> cls) {
            this.f59361a = cls;
            try {
                T[] enumConstants = cls.getEnumConstants();
                this.f59363c = enumConstants;
                this.f59362b = new String[enumConstants.length];
                int i11 = 0;
                while (true) {
                    T[] tArr = this.f59363c;
                    if (i11 >= tArr.length) {
                        this.f59364d = i.a.a(this.f59362b);
                        return;
                    } else {
                        String strName = tArr[i11].name();
                        this.f59362b[i11] = q10.c.l(strName, cls.getField(strName));
                        i11++;
                    }
                }
            } catch (NoSuchFieldException e11) {
                throw new AssertionError("Missing field in " + cls.getName(), e11);
            }
        }

        @Override // p10.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public T b(p10.i iVar) throws IOException {
            int iO0 = iVar.o0(this.f59364d);
            if (iO0 != -1) {
                return this.f59363c[iO0];
            }
            String path = iVar.getPath();
            throw new JsonDataException("Expected one of " + Arrays.asList(this.f59362b) + " but was " + iVar.a0() + " at path " + path);
        }

        @Override // p10.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(n nVar, T t11) throws IOException {
            nVar.i0(this.f59362b[t11.ordinal()]);
        }

        public String toString() {
            return "JsonAdapter(" + this.f59361a.getName() + ")";
        }
    }

    /* JADX INFO: compiled from: StandardJsonAdapters.java */
    static final class m extends p10.f<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f59365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p10.f<List> f59366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p10.f<Map> f59367c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p10.f<String> f59368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p10.f<Double> f59369e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p10.f<Boolean> f59370f;

        m(q qVar) {
            this.f59365a = qVar;
            this.f59366b = qVar.c(List.class);
            this.f59367c = qVar.c(Map.class);
            this.f59368d = qVar.c(String.class);
            this.f59369e = qVar.c(Double.class);
            this.f59370f = qVar.c(Boolean.class);
        }

        private Class<?> i(Class<?> cls) {
            return Map.class.isAssignableFrom(cls) ? Map.class : Collection.class.isAssignableFrom(cls) ? Collection.class : cls;
        }

        @Override // p10.f
        public Object b(p10.i iVar) throws IOException {
            switch (b.f59360a[iVar.d0().ordinal()]) {
                case 1:
                    return this.f59366b.b(iVar);
                case 2:
                    return this.f59367c.b(iVar);
                case 3:
                    return this.f59368d.b(iVar);
                case 4:
                    return this.f59369e.b(iVar);
                case 5:
                    return this.f59370f.b(iVar);
                case 6:
                    return iVar.S();
                default:
                    throw new IllegalStateException("Expected a value but was " + iVar.d0() + " at path " + iVar.getPath());
            }
        }

        @Override // p10.f
        public void h(n nVar, Object obj) throws IOException {
            Class<?> cls = obj.getClass();
            if (cls != Object.class) {
                this.f59365a.e(i(cls), q10.c.f62318a).h(nVar, obj);
            } else {
                nVar.f();
                nVar.s();
            }
        }

        public String toString() {
            return "JsonAdapter(Object)";
        }
    }

    static int a(p10.i iVar, String str, int i11, int i12) throws IOException {
        int iE = iVar.E();
        if (iE < i11 || iE > i12) {
            throw new JsonDataException(String.format("Expected %s but was %s at path %s", str, Integer.valueOf(iE), iVar.getPath()));
        }
        return iE;
    }
}
