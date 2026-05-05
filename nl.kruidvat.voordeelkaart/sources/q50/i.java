package q50;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import o50.w;

/* JADX INFO: compiled from: VersionRequirement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f62510f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f62511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w.d f62512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l30.f f62513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f62514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f62515e;

    /* JADX INFO: compiled from: VersionRequirement.kt */
    public static final class a {

        /* JADX INFO: renamed from: q50.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VersionRequirement.kt */
        public static final /* synthetic */ class C0971a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f62516a;

            static {
                int[] iArr = new int[w.c.values().length];
                try {
                    iArr[w.c.WARNING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[w.c.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[w.c.HIDDEN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f62516a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i a(int i11, d nameResolver, j table) {
            l30.f fVar;
            s.i(nameResolver, "nameResolver");
            s.i(table, "table");
            w wVarB = table.b(i11);
            if (wVarB == null) {
                return null;
            }
            b bVarA = b.f62517d.a(wVarB.F() ? Integer.valueOf(wVarB.y()) : null, wVarB.G() ? Integer.valueOf(wVarB.z()) : null);
            w.c cVarV = wVarB.v();
            s.f(cVarV);
            int i12 = C0971a.f62516a[cVarV.ordinal()];
            if (i12 == 1) {
                fVar = l30.f.WARNING;
            } else if (i12 == 2) {
                fVar = l30.f.ERROR;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                fVar = l30.f.HIDDEN;
            }
            l30.f fVar2 = fVar;
            Integer numValueOf = wVarB.C() ? Integer.valueOf(wVarB.u()) : null;
            String string = wVarB.E() ? nameResolver.getString(wVarB.x()) : null;
            w.d dVarB = wVarB.B();
            s.h(dVarB, "getVersionKind(...)");
            return new i(bVarA, dVarB, fVar2, numValueOf, string);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: VersionRequirement.kt */
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f62517d = new a(null);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f62518e = new b(256, 256, 256);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f62519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f62520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f62521c;

        /* JADX INFO: compiled from: VersionRequirement.kt */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(Integer num, Integer num2) {
                return num2 != null ? new b(num2.intValue() & 255, (num2.intValue() >> 8) & 255, (num2.intValue() >> 16) & 255) : num != null ? new b(num.intValue() & 7, (num.intValue() >> 3) & 15, (num.intValue() >> 7) & 127) : b.f62518e;
            }

            private a() {
            }
        }

        public b(int i11, int i12, int i13) {
            this.f62519a = i11;
            this.f62520b = i12;
            this.f62521c = i13;
        }

        public final String a() {
            StringBuilder sb2;
            int i11;
            if (this.f62521c == 0) {
                sb2 = new StringBuilder();
                sb2.append(this.f62519a);
                sb2.append(com.modiface.mfecommon.utils.h.f20778d);
                i11 = this.f62520b;
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.f62519a);
                sb2.append(com.modiface.mfecommon.utils.h.f20778d);
                sb2.append(this.f62520b);
                sb2.append(com.modiface.mfecommon.utils.h.f20778d);
                i11 = this.f62521c;
            }
            sb2.append(i11);
            return sb2.toString();
        }

        public final int b() {
            return this.f62519a;
        }

        public final int c() {
            return this.f62520b;
        }

        public final int d() {
            return this.f62521c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f62519a == bVar.f62519a && this.f62520b == bVar.f62520b && this.f62521c == bVar.f62521c;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f62519a) * 31) + Integer.hashCode(this.f62520b)) * 31) + Integer.hashCode(this.f62521c);
        }

        public String toString() {
            return a();
        }
    }

    public i(b version, w.d kind, l30.f level, Integer num, String str) {
        s.i(version, "version");
        s.i(kind, "kind");
        s.i(level, "level");
        this.f62511a = version;
        this.f62512b = kind;
        this.f62513c = level;
        this.f62514d = num;
        this.f62515e = str;
    }

    public final Integer a() {
        return this.f62514d;
    }

    public final w.d b() {
        return this.f62512b;
    }

    public final l30.f c() {
        return this.f62513c;
    }

    public final String d() {
        return this.f62515e;
    }

    public final b e() {
        return this.f62511a;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("since ");
        sb2.append(this.f62511a);
        sb2.append(' ');
        sb2.append(this.f62513c);
        String str2 = "";
        if (this.f62514d != null) {
            str = " error " + this.f62514d.intValue();
        } else {
            str = "";
        }
        sb2.append(str);
        if (this.f62515e != null) {
            str2 = ": " + this.f62515e;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
