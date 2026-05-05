package io;

import j$.util.DesugarTimeZone;
import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: JsonFormat.java */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface k {

    /* JADX INFO: compiled from: JsonFormat.java */
    public enum a {
        ACCEPT_SINGLE_VALUE_AS_ARRAY,
        ACCEPT_CASE_INSENSITIVE_PROPERTIES,
        READ_UNKNOWN_ENUM_VALUES_AS_NULL,
        READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE,
        READ_DATE_TIMESTAMPS_AS_NANOSECONDS,
        ACCEPT_CASE_INSENSITIVE_VALUES,
        WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS,
        WRITE_DATES_WITH_ZONE_ID,
        WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED,
        WRITE_SORTED_MAP_ENTRIES,
        ADJUST_DATES_TO_CONTEXT_TIME_ZONE
    }

    /* JADX INFO: compiled from: JsonFormat.java */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f39820c = new b(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f39821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f39822b;

        private b(int i11, int i12) {
            this.f39821a = i11;
            this.f39822b = i12;
        }

        public static b a(k kVar) {
            return b(kVar.with(), kVar.without());
        }

        public static b b(a[] aVarArr, a[] aVarArr2) {
            int iOrdinal = 0;
            for (a aVar : aVarArr) {
                iOrdinal |= 1 << aVar.ordinal();
            }
            int iOrdinal2 = 0;
            for (a aVar2 : aVarArr2) {
                iOrdinal2 |= 1 << aVar2.ordinal();
            }
            return new b(iOrdinal, iOrdinal2);
        }

        public static b c() {
            return f39820c;
        }

        public Boolean d(a aVar) {
            int iOrdinal = 1 << aVar.ordinal();
            if ((this.f39822b & iOrdinal) != 0) {
                return Boolean.FALSE;
            }
            if ((iOrdinal & this.f39821a) != 0) {
                return Boolean.TRUE;
            }
            return null;
        }

        public b e(b bVar) {
            if (bVar != null) {
                int i11 = bVar.f39822b;
                int i12 = bVar.f39821a;
                if (i11 != 0 || i12 != 0) {
                    int i13 = this.f39821a;
                    if (i13 == 0 && this.f39822b == 0) {
                        return bVar;
                    }
                    int i14 = ((~i11) & i13) | i12;
                    int i15 = this.f39822b;
                    int i16 = i11 | ((~i12) & i15);
                    if (i14 != i13 || i16 != i15) {
                        return new b(i14, i16);
                    }
                }
            }
            return this;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f39821a == this.f39821a && bVar.f39822b == this.f39822b;
        }

        public int hashCode() {
            return this.f39822b + this.f39821a;
        }

        public String toString() {
            return this == f39820c ? "EMPTY" : String.format("(enabled=0x%x,disabled=0x%x)", Integer.valueOf(this.f39821a), Integer.valueOf(this.f39822b));
        }
    }

    /* JADX INFO: compiled from: JsonFormat.java */
    public enum c {
        ANY,
        NATURAL,
        SCALAR,
        ARRAY,
        OBJECT,
        NUMBER,
        NUMBER_FLOAT,
        NUMBER_INT,
        STRING,
        BOOLEAN,
        BINARY;

        public boolean a() {
            return this == NUMBER || this == NUMBER_INT || this == NUMBER_FLOAT;
        }
    }

    /* JADX INFO: compiled from: JsonFormat.java */
    public static class d implements Serializable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final d f39823h = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f39825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Locale f39826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f39827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Boolean f39828e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final b f39829f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private transient TimeZone f39830g;

        public d() {
            this("", c.ANY, "", "", b.c(), null);
        }

        private static <T> boolean a(T t11, T t12) {
            if (t11 == null) {
                return t12 == null;
            }
            if (t12 == null) {
                return false;
            }
            return t11.equals(t12);
        }

        public static final d b() {
            return f39823h;
        }

        public static d c(boolean z11) {
            return new d("", null, null, null, null, b.c(), Boolean.valueOf(z11));
        }

        public static final d d(k kVar) {
            return kVar == null ? f39823h : new d(kVar);
        }

        public static d p(d dVar, d dVar2) {
            return dVar == null ? dVar2 : dVar.r(dVar2);
        }

        public Boolean e(a aVar) {
            return this.f39829f.d(aVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f39825b == dVar.f39825b && this.f39829f.equals(dVar.f39829f) && a(this.f39828e, dVar.f39828e) && a(this.f39827d, dVar.f39827d) && a(this.f39824a, dVar.f39824a) && a(this.f39830g, dVar.f39830g) && a(this.f39826c, dVar.f39826c);
        }

        public Boolean f() {
            return this.f39828e;
        }

        public Locale g() {
            return this.f39826c;
        }

        public String h() {
            return this.f39824a;
        }

        public int hashCode() {
            String str = this.f39827d;
            int iHashCode = str == null ? 1 : str.hashCode();
            String str2 = this.f39824a;
            if (str2 != null) {
                iHashCode ^= str2.hashCode();
            }
            int iHashCode2 = iHashCode + this.f39825b.hashCode();
            Boolean bool = this.f39828e;
            if (bool != null) {
                iHashCode2 ^= bool.hashCode();
            }
            Locale locale = this.f39826c;
            if (locale != null) {
                iHashCode2 += locale.hashCode();
            }
            return iHashCode2 ^ this.f39829f.hashCode();
        }

        public c i() {
            return this.f39825b;
        }

        public TimeZone j() {
            TimeZone timeZone = this.f39830g;
            if (timeZone != null) {
                return timeZone;
            }
            String str = this.f39827d;
            if (str == null) {
                return null;
            }
            TimeZone timeZone2 = DesugarTimeZone.getTimeZone(str);
            this.f39830g = timeZone2;
            return timeZone2;
        }

        public boolean k() {
            return this.f39828e != null;
        }

        public boolean l() {
            return this.f39826c != null;
        }

        public boolean m() {
            String str = this.f39824a;
            return str != null && str.length() > 0;
        }

        public boolean n() {
            return this.f39825b != c.ANY;
        }

        public boolean o() {
            if (this.f39830g != null) {
                return true;
            }
            String str = this.f39827d;
            return (str == null || str.isEmpty()) ? false : true;
        }

        public d q(Boolean bool) {
            return bool == this.f39828e ? this : new d(this.f39824a, this.f39825b, this.f39826c, this.f39827d, this.f39830g, this.f39829f, bool);
        }

        public final d r(d dVar) {
            d dVar2;
            TimeZone timeZone;
            if (dVar == null || dVar == (dVar2 = f39823h) || dVar == this) {
                return this;
            }
            if (this == dVar2) {
                return dVar;
            }
            String str = dVar.f39824a;
            if (str == null || str.isEmpty()) {
                str = this.f39824a;
            }
            String str2 = str;
            c cVar = dVar.f39825b;
            if (cVar == c.ANY) {
                cVar = this.f39825b;
            }
            c cVar2 = cVar;
            Locale locale = dVar.f39826c;
            if (locale == null) {
                locale = this.f39826c;
            }
            Locale locale2 = locale;
            b bVar = this.f39829f;
            b bVarE = bVar == null ? dVar.f39829f : bVar.e(dVar.f39829f);
            Boolean bool = dVar.f39828e;
            if (bool == null) {
                bool = this.f39828e;
            }
            Boolean bool2 = bool;
            String str3 = dVar.f39827d;
            if (str3 == null || str3.isEmpty()) {
                str3 = this.f39827d;
                timeZone = this.f39830g;
            } else {
                timeZone = dVar.f39830g;
            }
            return new d(str2, cVar2, locale2, str3, timeZone, bVarE, bool2);
        }

        public String toString() {
            return String.format("JsonFormat.Value(pattern=%s,shape=%s,lenient=%s,locale=%s,timezone=%s,features=%s)", this.f39824a, this.f39825b, this.f39828e, this.f39826c, this.f39827d, this.f39829f);
        }

        public d(k kVar) {
            this(kVar.pattern(), kVar.shape(), kVar.locale(), kVar.timezone(), b.a(kVar), kVar.lenient().a());
        }

        public d(String str, c cVar, String str2, String str3, b bVar, Boolean bool) {
            this(str, cVar, (str2 == null || str2.length() == 0 || "##default".equals(str2)) ? null : new Locale(str2), (str3 == null || str3.length() == 0 || "##default".equals(str3)) ? null : str3, null, bVar, bool);
        }

        public d(String str, c cVar, Locale locale, String str2, TimeZone timeZone, b bVar, Boolean bool) {
            this.f39824a = str == null ? "" : str;
            this.f39825b = cVar == null ? c.ANY : cVar;
            this.f39826c = locale;
            this.f39830g = timeZone;
            this.f39827d = str2;
            this.f39829f = bVar == null ? b.c() : bVar;
            this.f39828e = bool;
        }
    }

    p0 lenient() default p0.DEFAULT;

    String locale() default "##default";

    String pattern() default "";

    c shape() default c.ANY;

    String timezone() default "##default";

    a[] with() default {};

    a[] without() default {};
}
