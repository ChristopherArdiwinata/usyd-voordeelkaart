package t50;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: ClassId.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f71088d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f71089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f71090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f71091c;

    /* JADX INFO: compiled from: ClassId.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ b b(a aVar, String str, boolean z11, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            return aVar.a(str, z11);
        }

        public final b a(String string, boolean z11) {
            String strP;
            String str;
            s.i(string, "string");
            int iN0 = r.n0(string, '`', 0, false, 6, null);
            if (iN0 == -1) {
                iN0 = string.length();
            }
            int iU0 = r.u0(string, "/", iN0, false, 4, null);
            if (iU0 == -1) {
                strP = r.P(string, "`", "", false, 4, null);
                str = "";
            } else {
                String strSubstring = string.substring(0, iU0);
                s.h(strSubstring, "substring(...)");
                String strO = r.O(strSubstring, '/', com.modiface.mfecommon.utils.h.f20778d, false, 4, null);
                String strSubstring2 = string.substring(iU0 + 1);
                s.h(strSubstring2, "substring(...)");
                strP = r.P(strSubstring2, "`", "", false, 4, null);
                str = strO;
            }
            return new b(new c(str), new c(strP), z11);
        }

        public final b c(c topLevelFqName) {
            s.i(topLevelFqName, "topLevelFqName");
            return new b(topLevelFqName.d(), topLevelFqName.f());
        }

        private a() {
        }
    }

    public b(c packageFqName, c relativeClassName, boolean z11) {
        s.i(packageFqName, "packageFqName");
        s.i(relativeClassName, "relativeClassName");
        this.f71089a = packageFqName;
        this.f71090b = relativeClassName;
        this.f71091c = z11;
        relativeClassName.c();
    }

    private static final String c(c cVar) {
        String strA = cVar.a();
        if (!r.a0(strA, '/', false, 2, null)) {
            return strA;
        }
        return '`' + strA + '`';
    }

    public static final b k(c cVar) {
        return f71088d.c(cVar);
    }

    public final c a() {
        if (this.f71089a.c()) {
            return this.f71090b;
        }
        return new c(this.f71089a.a() + com.modiface.mfecommon.utils.h.f20778d + this.f71090b.a());
    }

    public final String b() {
        if (this.f71089a.c()) {
            return c(this.f71090b);
        }
        return r.O(this.f71089a.a(), com.modiface.mfecommon.utils.h.f20778d, '/', false, 4, null) + "/" + c(this.f71090b);
    }

    public final b d(f name) {
        s.i(name, "name");
        return new b(this.f71089a, this.f71090b.b(name), this.f71091c);
    }

    public final b e() {
        c cVarD = this.f71090b.d();
        if (cVarD.c()) {
            return null;
        }
        return new b(this.f71089a, cVarD, this.f71091c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return s.e(this.f71089a, bVar.f71089a) && s.e(this.f71090b, bVar.f71090b) && this.f71091c == bVar.f71091c;
    }

    public final c f() {
        return this.f71089a;
    }

    public final c g() {
        return this.f71090b;
    }

    public final f h() {
        return this.f71090b.f();
    }

    public int hashCode() {
        return (((this.f71089a.hashCode() * 31) + this.f71090b.hashCode()) * 31) + Boolean.hashCode(this.f71091c);
    }

    public final boolean i() {
        return this.f71091c;
    }

    public final boolean j() {
        return !this.f71090b.d().c();
    }

    public String toString() {
        if (!this.f71089a.c()) {
            return b();
        }
        return '/' + b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(c packageFqName, f topLevelName) {
        this(packageFqName, c.f71092c.a(topLevelName), false);
        s.i(packageFqName, "packageFqName");
        s.i(topLevelName, "topLevelName");
    }
}
