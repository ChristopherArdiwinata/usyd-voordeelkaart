package n50;

import d50.j0;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import m50.x;
import n50.a;
import p40.g1;
import y50.f;

/* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements x.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f51477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<t50.b, a.EnumC0778a> f51478k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f51479a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f51480b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51481c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f51482d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[] f51483e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f51484f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f51485g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a.EnumC0778a f51486h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f51487i = null;

    /* JADX INFO: renamed from: n50.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    private static abstract class AbstractC0780b implements x.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f51488a = new ArrayList();

        private static /* synthetic */ void f(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i11 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i11 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i11 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i11 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // m50.x.b
        public void a() {
            g((String[]) this.f51488a.toArray(new String[0]));
        }

        @Override // m50.x.b
        public void b(f fVar) {
            if (fVar == null) {
                f(2);
            }
        }

        @Override // m50.x.b
        public void c(t50.b bVar, t50.f fVar) {
            if (bVar == null) {
                f(0);
            }
            if (fVar == null) {
                f(1);
            }
        }

        @Override // m50.x.b
        public void d(Object obj) {
            if (obj instanceof String) {
                this.f51488a.add((String) obj);
            }
        }

        @Override // m50.x.b
        public x.a e(t50.b bVar) {
            if (bVar != null) {
                return null;
            }
            f(3);
            return null;
        }

        protected abstract void g(String[] strArr);
    }

    static {
        try {
            f51477j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f51477j = false;
        }
        HashMap map = new HashMap();
        f51478k = map;
        map.put(t50.b.k(new t50.c("kotlin.jvm.internal.KotlinClass")), a.EnumC0778a.CLASS);
        map.put(t50.b.k(new t50.c("kotlin.jvm.internal.KotlinFileFacade")), a.EnumC0778a.FILE_FACADE);
        map.put(t50.b.k(new t50.c("kotlin.jvm.internal.KotlinMultifileClass")), a.EnumC0778a.MULTIFILE_CLASS);
        map.put(t50.b.k(new t50.c("kotlin.jvm.internal.KotlinMultifileClassPart")), a.EnumC0778a.MULTIFILE_CLASS_PART);
        map.put(t50.b.k(new t50.c("kotlin.jvm.internal.KotlinSyntheticClass")), a.EnumC0778a.SYNTHETIC_CLASS);
    }

    private static /* synthetic */ void d(int i11) {
        Object[] objArr = new Object[3];
        if (i11 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    private boolean o() {
        a.EnumC0778a enumC0778a = this.f51486h;
        return enumC0778a == a.EnumC0778a.CLASS || enumC0778a == a.EnumC0778a.FILE_FACADE || enumC0778a == a.EnumC0778a.MULTIFILE_CLASS_PART;
    }

    @Override // m50.x.c
    public x.a c(t50.b bVar, g1 g1Var) {
        a.EnumC0778a enumC0778a;
        if (bVar == null) {
            d(0);
        }
        if (g1Var == null) {
            d(1);
        }
        t50.c cVarA = bVar.a();
        if (cVarA.equals(j0.f23130a)) {
            return new c();
        }
        if (cVarA.equals(j0.f23149t)) {
            return new d();
        }
        if (f51477j || this.f51486h != null || (enumC0778a = f51478k.get(bVar)) == null) {
            return null;
        }
        this.f51486h = enumC0778a;
        return new e();
    }

    public n50.a m(q50.c cVar) {
        if (this.f51486h == null || this.f51479a == null) {
            return null;
        }
        q50.c cVar2 = new q50.c(this.f51479a, (this.f51481c & 8) != 0);
        if (!cVar2.h(cVar)) {
            this.f51485g = this.f51483e;
            this.f51483e = null;
        } else if (o() && this.f51483e == null) {
            return null;
        }
        String[] strArr = this.f51487i;
        return new n50.a(this.f51486h, cVar2, this.f51483e, this.f51485g, this.f51484f, this.f51480b, this.f51481c, this.f51482d, strArr != null ? s50.a.e(strArr) : null);
    }

    public n50.a n() {
        return m(q50.c.f62502i);
    }

    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    private class c implements x.a {

        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        class a extends AbstractC0780b {
            a() {
            }

            private static /* synthetic */ void f(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            @Override // n50.b.AbstractC0780b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f51483e = strArr;
            }
        }

        /* JADX INFO: renamed from: n50.b$c$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        class C0781b extends AbstractC0780b {
            C0781b() {
            }

            private static /* synthetic */ void f(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            @Override // n50.b.AbstractC0780b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f51484f = strArr;
            }
        }

        private c() {
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "enumClassId";
            } else if (i11 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i11 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i11 == 1 || i11 == 2) {
                objArr[2] = "visitEnum";
            } else if (i11 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        private x.b i() {
            return new C0781b();
        }

        @Override // m50.x.a
        public void b(t50.f fVar, Object obj) {
            if (fVar == null) {
                return;
            }
            String strB = fVar.b();
            if ("k".equals(strB)) {
                if (obj instanceof Integer) {
                    b.this.f51486h = a.EnumC0778a.c(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strB)) {
                if (obj instanceof int[]) {
                    b.this.f51479a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strB)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    b.this.f51480b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strB)) {
                if (obj instanceof Integer) {
                    b.this.f51481c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strB) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                b.this.f51482d = str2;
            }
        }

        @Override // m50.x.a
        public x.a c(t50.f fVar, t50.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // m50.x.a
        public void d(t50.f fVar, t50.b bVar, t50.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // m50.x.a
        public void e(t50.f fVar, f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        @Override // m50.x.a
        public x.b f(t50.f fVar) {
            String strB = fVar != null ? fVar.b() : null;
            if ("d1".equals(strB)) {
                return h();
            }
            if ("d2".equals(strB)) {
                return i();
            }
            return null;
        }

        @Override // m50.x.a
        public void a() {
        }
    }

    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    private class d implements x.a {

        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        class a extends AbstractC0780b {
            a() {
            }

            private static /* synthetic */ void f(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            @Override // n50.b.AbstractC0780b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f51487i = strArr;
            }
        }

        private d() {
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "enumClassId";
            } else if (i11 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i11 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i11 == 1 || i11 == 2) {
                objArr[2] = "visitEnum";
            } else if (i11 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        @Override // m50.x.a
        public x.a c(t50.f fVar, t50.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // m50.x.a
        public void d(t50.f fVar, t50.b bVar, t50.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // m50.x.a
        public void e(t50.f fVar, f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        @Override // m50.x.a
        public x.b f(t50.f fVar) {
            if ("b".equals(fVar != null ? fVar.b() : null)) {
                return h();
            }
            return null;
        }

        @Override // m50.x.a
        public void a() {
        }

        @Override // m50.x.a
        public void b(t50.f fVar, Object obj) {
        }
    }

    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    private class e implements x.a {

        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        class a extends AbstractC0780b {
            a() {
            }

            private static /* synthetic */ void f(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            @Override // n50.b.AbstractC0780b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f51483e = strArr;
            }
        }

        /* JADX INFO: renamed from: n50.b$e$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
        class C0782b extends AbstractC0780b {
            C0782b() {
            }

            private static /* synthetic */ void f(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            @Override // n50.b.AbstractC0780b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                b.this.f51484f = strArr;
            }
        }

        private e() {
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "enumClassId";
            } else if (i11 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i11 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i11 == 1 || i11 == 2) {
                objArr[2] = "visitEnum";
            } else if (i11 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private x.b h() {
            return new a();
        }

        private x.b i() {
            return new C0782b();
        }

        @Override // m50.x.a
        public void b(t50.f fVar, Object obj) {
            if (fVar == null) {
                return;
            }
            String strB = fVar.b();
            if ("version".equals(strB)) {
                if (obj instanceof int[]) {
                    b.this.f51479a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strB)) {
                b.this.f51480b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // m50.x.a
        public x.a c(t50.f fVar, t50.b bVar) {
            if (bVar != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // m50.x.a
        public void d(t50.f fVar, t50.b bVar, t50.f fVar2) {
            if (bVar == null) {
                g(1);
            }
            if (fVar2 == null) {
                g(2);
            }
        }

        @Override // m50.x.a
        public void e(t50.f fVar, f fVar2) {
            if (fVar2 == null) {
                g(0);
            }
        }

        @Override // m50.x.a
        public x.b f(t50.f fVar) {
            String strB = fVar != null ? fVar.b() : null;
            if ("data".equals(strB) || "filePartClassNames".equals(strB)) {
                return h();
            }
            if ("strings".equals(strB)) {
                return i();
            }
            return null;
        }

        @Override // m50.x.a
        public void a() {
        }
    }

    @Override // m50.x.c
    public void a() {
    }
}
