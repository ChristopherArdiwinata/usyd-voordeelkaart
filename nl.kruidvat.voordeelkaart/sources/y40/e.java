package y40;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.h0;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y40.d f89792a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y40.d annotation) {
            super(null);
            kotlin.jvm.internal.s.i(annotation, "annotation");
            this.f89792a = annotation;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.s.e(this.f89792a, ((a) obj).f89792a);
        }

        public int hashCode() {
            return this.f89792a.hashCode();
        }

        public String toString() {
            return "AnnotationValue(" + this.f89792a + ')';
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f89794b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f89795c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String className, int i11) {
            super(null);
            kotlin.jvm.internal.s.i(className, "className");
            this.f89793a = className;
            this.f89794b = i11;
            if (i11 <= 0) {
                throw new IllegalArgumentException("ArrayKClassValue must have at least one dimension. For regular X::class argument, use KClassValue.");
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ArrayKClassValue(");
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append("kotlin/Array<");
            }
            sb2.append(this.f89793a);
            int i13 = this.f89794b;
            for (int i14 = 0; i14 < i13; i14++) {
                sb2.append(">");
            }
            sb2.append(")");
            this.f89795c = sb2.toString();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.s.e(this.f89793a, bVar.f89793a) && this.f89794b == bVar.f89794b;
        }

        public int hashCode() {
            return (this.f89793a.hashCode() * 31) + Integer.hashCode(this.f89794b);
        }

        public String toString() {
            return this.f89795c;
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<e> f89796a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends e> elements) {
            super(null);
            kotlin.jvm.internal.s.i(elements, "elements");
            this.f89796a = elements;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.s.e(this.f89796a, ((c) obj).f89796a);
        }

        public int hashCode() {
            return this.f89796a.hashCode();
        }

        public String toString() {
            return "ArrayValue(" + this.f89796a + ')';
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class d extends l<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f89797a;

        public d(boolean z11) {
            super(null);
            this.f89797a = z11;
        }

        @Override // y40.e.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a() {
            return Boolean.valueOf(this.f89797a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f89797a == ((d) obj).f89797a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f89797a);
        }
    }

    /* JADX INFO: renamed from: y40.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Annotations.kt */
    public static final class C1313e extends l<Byte> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte f89798a;

        public C1313e(byte b11) {
            super(null);
            this.f89798a = b11;
        }

        @Override // y40.e.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Byte a() {
            return Byte.valueOf(this.f89798a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1313e) && this.f89798a == ((C1313e) obj).f89798a;
        }

        public int hashCode() {
            return Byte.hashCode(this.f89798a);
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class f extends l<Character> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f89799a;

        public f(char c11) {
            super(null);
            this.f89799a = c11;
        }

        @Override // y40.e.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Character a() {
            return Character.valueOf(this.f89799a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && this.f89799a == ((f) obj).f89799a;
        }

        public int hashCode() {
            return Character.hashCode(this.f89799a);
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class g extends l<Double> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f89800a;

        public g(double d11) {
            super(null);
            this.f89800a = d11;
        }

        @Override // y40.e.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double a() {
            return Double.valueOf(this.f89800a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && Double.compare(this.f89800a, ((g) obj).f89800a) == 0;
        }

        public int hashCode() {
            return Double.hashCode(this.f89800a);
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class h extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f89802b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String enumClassName, String enumEntryName) {
            super(null);
            kotlin.jvm.internal.s.i(enumClassName, "enumClassName");
            kotlin.jvm.internal.s.i(enumEntryName, "enumEntryName");
            this.f89801a = enumClassName;
            this.f89802b = enumEntryName;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return kotlin.jvm.internal.s.e(this.f89801a, hVar.f89801a) && kotlin.jvm.internal.s.e(this.f89802b, hVar.f89802b);
        }

        public int hashCode() {
            return (this.f89801a.hashCode() * 31) + this.f89802b.hashCode();
        }

        public String toString() {
            return "EnumValue(" + this.f89801a + com.modiface.mfecommon.utils.h.f20778d + this.f89802b + ')';
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class i extends l<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f89803a;

        public i(float f11) {
            super(null);
            this.f89803a = f11;
        }

        @Override // y40.e.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Float a() {
            return Float.valueOf(this.f89803a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && Float.compare(this.f89803a, ((i) obj).f89803a) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.f89803a);
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class j extends l<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f89804a;

        public j(int i11) {
            super(null);
            this.f89804a = i11;
        }

        @Override // y40.e.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer a() {
            return Integer.valueOf(this.f89804a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && this.f89804a == ((j) obj).f89804a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f89804a);
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class k extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89805a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String className) {
            super(null);
            kotlin.jvm.internal.s.i(className, "className");
            this.f89805a = className;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && kotlin.jvm.internal.s.e(this.f89805a, ((k) obj).f89805a);
        }

        public int hashCode() {
            return this.f89805a.hashCode();
        }

        public String toString() {
            return "KClassValue(" + this.f89805a + ')';
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static abstract class l<T> extends e {
        public /* synthetic */ l(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract T a();

        public final String toString() {
            String string;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getClass().getSimpleName());
            sb2.append('(');
            if (this instanceof o) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append('\"');
                sb3.append((Object) ((o) this).a());
                sb3.append('\"');
                string = sb3.toString();
            } else {
                string = a().toString();
            }
            sb2.append(string);
            sb2.append(')');
            return sb2.toString();
        }

        private l() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class m extends l<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f89806a;

        public m(long j11) {
            super(null);
            this.f89806a = j11;
        }

        @Override // y40.e.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a() {
            return Long.valueOf(this.f89806a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && this.f89806a == ((m) obj).f89806a;
        }

        public int hashCode() {
            return Long.hashCode(this.f89806a);
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class n extends l<Short> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final short f89807a;

        public n(short s11) {
            super(null);
            this.f89807a = s11;
        }

        @Override // y40.e.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Short a() {
            return Short.valueOf(this.f89807a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof n) && this.f89807a == ((n) obj).f89807a;
        }

        public int hashCode() {
            return Short.hashCode(this.f89807a);
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class o extends l<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89808a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String value) {
            super(null);
            kotlin.jvm.internal.s.i(value, "value");
            this.f89808a = value;
        }

        @Override // y40.e.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String a() {
            return this.f89808a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof o) && kotlin.jvm.internal.s.e(this.f89808a, ((o) obj).f89808a);
        }

        public int hashCode() {
            return this.f89808a.hashCode();
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class p extends l<l30.a0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte f89809a;

        public /* synthetic */ p(byte b11, DefaultConstructorMarker defaultConstructorMarker) {
            this(b11);
        }

        @Override // y40.e.l
        public /* bridge */ /* synthetic */ l30.a0 a() {
            return l30.a0.a(b());
        }

        public byte b() {
            return this.f89809a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof p) && this.f89809a == ((p) obj).f89809a;
        }

        public int hashCode() {
            return l30.a0.d(this.f89809a);
        }

        private p(byte b11) {
            super(null);
            this.f89809a = b11;
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class q extends l<l30.c0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f89810a;

        public /* synthetic */ q(int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i11);
        }

        @Override // y40.e.l
        public /* bridge */ /* synthetic */ l30.c0 a() {
            return l30.c0.a(b());
        }

        public int b() {
            return this.f89810a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof q) && this.f89810a == ((q) obj).f89810a;
        }

        public int hashCode() {
            return l30.c0.d(this.f89810a);
        }

        private q(int i11) {
            super(null);
            this.f89810a = i11;
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class r extends l<l30.e0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f89811a;

        public /* synthetic */ r(long j11, DefaultConstructorMarker defaultConstructorMarker) {
            this(j11);
        }

        @Override // y40.e.l
        public /* bridge */ /* synthetic */ l30.e0 a() {
            return l30.e0.a(b());
        }

        public long b() {
            return this.f89811a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && this.f89811a == ((r) obj).f89811a;
        }

        public int hashCode() {
            return l30.e0.h(this.f89811a);
        }

        private r(long j11) {
            super(null);
            this.f89811a = j11;
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class s extends l<h0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final short f89812a;

        public /* synthetic */ s(short s11, DefaultConstructorMarker defaultConstructorMarker) {
            this(s11);
        }

        @Override // y40.e.l
        public /* bridge */ /* synthetic */ h0 a() {
            return h0.a(b());
        }

        public short b() {
            return this.f89812a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && this.f89812a == ((s) obj).f89812a;
        }

        public int hashCode() {
            return h0.d(this.f89812a);
        }

        private s(short s11) {
            super(null);
            this.f89812a = s11;
        }
    }

    public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private e() {
    }
}
