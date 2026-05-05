package ct;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MoreObjects.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: compiled from: MoreObjects.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f22728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0302b f22729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0302b f22730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f22731d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f22732e;

        /* JADX INFO: compiled from: MoreObjects.java */
        private static final class a extends C0302b {
            private a() {
            }
        }

        /* JADX INFO: renamed from: ct.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreObjects.java */
        static class C0302b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f22733a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f22734b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            C0302b f22735c;

            C0302b() {
            }
        }

        private C0302b f() {
            C0302b c0302b = new C0302b();
            this.f22730c.f22735c = c0302b;
            this.f22730c = c0302b;
            return c0302b;
        }

        private b g(Object obj) {
            f().f22734b = obj;
            return this;
        }

        private b h(String str, Object obj) {
            C0302b c0302bF = f();
            c0302bF.f22734b = obj;
            c0302bF.f22733a = (String) o.n(str);
            return this;
        }

        private a i() {
            a aVar = new a();
            this.f22730c.f22735c = aVar;
            this.f22730c = aVar;
            return aVar;
        }

        private b j(String str, Object obj) {
            a aVarI = i();
            aVarI.f22734b = obj;
            aVarI.f22733a = (String) o.n(str);
            return this;
        }

        private static boolean l(Object obj) {
            return obj instanceof CharSequence ? ((CharSequence) obj).length() == 0 : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof l ? !((l) obj).c() : obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        public b a(String str, double d11) {
            return j(str, String.valueOf(d11));
        }

        public b b(String str, int i11) {
            return j(str, String.valueOf(i11));
        }

        public b c(String str, long j11) {
            return j(str, String.valueOf(j11));
        }

        public b d(String str, Object obj) {
            return h(str, obj);
        }

        public b e(String str, boolean z11) {
            return j(str, String.valueOf(z11));
        }

        public b k(Object obj) {
            return g(obj);
        }

        public b m() {
            this.f22731d = true;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r7 = this;
                boolean r0 = r7.f22731d
                boolean r1 = r7.f22732e
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r3 = 32
                r2.<init>(r3)
                java.lang.String r3 = r7.f22728a
                r2.append(r3)
                r3 = 123(0x7b, float:1.72E-43)
                r2.append(r3)
                ct.i$b$b r3 = r7.f22729b
                ct.i$b$b r3 = r3.f22735c
                java.lang.String r4 = ""
            L1b:
                if (r3 == 0) goto L65
                java.lang.Object r5 = r3.f22734b
                boolean r6 = r3 instanceof ct.i.b.a
                if (r6 != 0) goto L30
                if (r5 != 0) goto L28
                if (r0 != 0) goto L62
                goto L30
            L28:
                if (r1 == 0) goto L30
                boolean r6 = l(r5)
                if (r6 != 0) goto L62
            L30:
                r2.append(r4)
                java.lang.String r4 = r3.f22733a
                if (r4 == 0) goto L3f
                r2.append(r4)
                r4 = 61
                r2.append(r4)
            L3f:
                if (r5 == 0) goto L5d
                java.lang.Class r4 = r5.getClass()
                boolean r4 = r4.isArray()
                if (r4 == 0) goto L5d
                java.lang.Object[] r4 = new java.lang.Object[]{r5}
                java.lang.String r4 = java.util.Arrays.deepToString(r4)
                int r5 = r4.length()
                r6 = 1
                int r5 = r5 - r6
                r2.append(r4, r6, r5)
                goto L60
            L5d:
                r2.append(r5)
            L60:
                java.lang.String r4 = ", "
            L62:
                ct.i$b$b r3 = r3.f22735c
                goto L1b
            L65:
                r0 = 125(0x7d, float:1.75E-43)
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ct.i.b.toString():java.lang.String");
        }

        private b(String str) {
            C0302b c0302b = new C0302b();
            this.f22729b = c0302b;
            this.f22730c = c0302b;
            this.f22731d = false;
            this.f22732e = false;
            this.f22728a = (String) o.n(str);
        }
    }

    public static <T> T a(T t11, T t12) {
        if (t11 != null) {
            return t11;
        }
        if (t12 != null) {
            return t12;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Class<?> cls) {
        return new b(cls.getSimpleName());
    }

    public static b c(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
