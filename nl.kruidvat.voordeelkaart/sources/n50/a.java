package n50;

import f40.k;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.n;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import q50.c;

/* JADX INFO: compiled from: KotlinClassHeader.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC0778a f51467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f51468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f51469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f51470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f51471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f51472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f51473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f51474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f51475i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: n50.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KotlinClassHeader.kt */
    public static final class EnumC0778a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ EnumC0778a[] $VALUES;
        public static final C0779a Companion;
        private static final Map<Integer, EnumC0778a> entryById;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f51476id;
        public static final EnumC0778a UNKNOWN = new EnumC0778a("UNKNOWN", 0, 0);
        public static final EnumC0778a CLASS = new EnumC0778a("CLASS", 1, 1);
        public static final EnumC0778a FILE_FACADE = new EnumC0778a("FILE_FACADE", 2, 2);
        public static final EnumC0778a SYNTHETIC_CLASS = new EnumC0778a("SYNTHETIC_CLASS", 3, 3);
        public static final EnumC0778a MULTIFILE_CLASS = new EnumC0778a("MULTIFILE_CLASS", 4, 4);
        public static final EnumC0778a MULTIFILE_CLASS_PART = new EnumC0778a("MULTIFILE_CLASS_PART", 5, 5);

        /* JADX INFO: renamed from: n50.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KotlinClassHeader.kt */
        public static final class C0779a {
            public /* synthetic */ C0779a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final EnumC0778a a(int i11) {
                EnumC0778a enumC0778a = (EnumC0778a) EnumC0778a.entryById.get(Integer.valueOf(i11));
                return enumC0778a == null ? EnumC0778a.UNKNOWN : enumC0778a;
            }

            private C0779a() {
            }
        }

        static {
            EnumC0778a[] enumC0778aArrA = a();
            $VALUES = enumC0778aArrA;
            $ENTRIES = r30.b.a(enumC0778aArrA);
            Companion = new C0779a(null);
            EnumC0778a[] enumC0778aArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(k.f(r0.e(enumC0778aArrValues.length), 16));
            for (EnumC0778a enumC0778a : enumC0778aArrValues) {
                linkedHashMap.put(Integer.valueOf(enumC0778a.f51476id), enumC0778a);
            }
            entryById = linkedHashMap;
        }

        private EnumC0778a(String str, int i11, int i12) {
            this.f51476id = i12;
        }

        private static final /* synthetic */ EnumC0778a[] a() {
            return new EnumC0778a[]{UNKNOWN, CLASS, FILE_FACADE, SYNTHETIC_CLASS, MULTIFILE_CLASS, MULTIFILE_CLASS_PART};
        }

        public static final EnumC0778a c(int i11) {
            return Companion.a(i11);
        }

        public static EnumC0778a valueOf(String str) {
            return (EnumC0778a) Enum.valueOf(EnumC0778a.class, str);
        }

        public static EnumC0778a[] values() {
            return (EnumC0778a[]) $VALUES.clone();
        }
    }

    public a(EnumC0778a kind, c metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i11, String str2, byte[] bArr) {
        s.i(kind, "kind");
        s.i(metadataVersion, "metadataVersion");
        this.f51467a = kind;
        this.f51468b = metadataVersion;
        this.f51469c = strArr;
        this.f51470d = strArr2;
        this.f51471e = strArr3;
        this.f51472f = str;
        this.f51473g = i11;
        this.f51474h = str2;
        this.f51475i = bArr;
    }

    private final boolean h(int i11, int i12) {
        return (i11 & i12) != 0;
    }

    public final String[] a() {
        return this.f51469c;
    }

    public final String[] b() {
        return this.f51470d;
    }

    public final EnumC0778a c() {
        return this.f51467a;
    }

    public final c d() {
        return this.f51468b;
    }

    public final String e() {
        String str = this.f51472f;
        if (this.f51467a == EnumC0778a.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    public final List<String> f() {
        String[] strArr = this.f51469c;
        if (this.f51467a != EnumC0778a.MULTIFILE_CLASS) {
            strArr = null;
        }
        List<String> listF = strArr != null ? n.f(strArr) : null;
        return listF == null ? u.n() : listF;
    }

    public final String[] g() {
        return this.f51471e;
    }

    public final boolean i() {
        return h(this.f51473g, 2);
    }

    public final boolean j() {
        return h(this.f51473g, 16) && !h(this.f51473g, 32);
    }

    public String toString() {
        return this.f51467a + " version=" + this.f51468b;
    }
}
