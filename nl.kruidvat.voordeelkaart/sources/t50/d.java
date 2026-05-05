package t50;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: FqNameUnsafe.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f71096e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f71097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f71098g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f71099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient c f71100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient d f71101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient f f71102d;

    /* JADX INFO: compiled from: FqNameUnsafe.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(f shortName) {
            s.i(shortName, "shortName");
            String strB = shortName.b();
            s.h(strB, "asString(...)");
            return new d(strB, c.f71093d.i(), shortName, null);
        }

        private a() {
        }
    }

    static {
        f fVarL = f.l("<root>");
        s.h(fVarL, "special(...)");
        f71097f = fVarL;
        Pattern patternCompile = Pattern.compile("\\.");
        s.h(patternCompile, "compile(...)");
        f71098g = patternCompile;
    }

    public /* synthetic */ d(String str, d dVar, f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, dVar, fVar);
    }

    private final void c() {
        int iD = d(this.f71099a);
        if (iD < 0) {
            this.f71102d = f.h(this.f71099a);
            this.f71101c = c.f71093d.i();
            return;
        }
        String strSubstring = this.f71099a.substring(iD + 1);
        s.h(strSubstring, "substring(...)");
        this.f71102d = f.h(strSubstring);
        String strSubstring2 = this.f71099a.substring(0, iD);
        s.h(strSubstring2, "substring(...)");
        this.f71101c = new d(strSubstring2);
    }

    private final int d(String str) {
        int length = str.length() - 1;
        boolean z11 = false;
        while (length >= 0) {
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z11) {
                return length;
            }
            if (cCharAt == '`') {
                z11 = !z11;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        return -1;
    }

    private static final List<f> i(d dVar) {
        if (dVar.e()) {
            return new ArrayList();
        }
        List<f> listI = i(dVar.g());
        listI.add(dVar.j());
        return listI;
    }

    public final String a() {
        return this.f71099a;
    }

    public final d b(f name) {
        String strB;
        s.i(name, "name");
        if (e()) {
            strB = name.b();
        } else {
            strB = this.f71099a + com.modiface.mfecommon.utils.h.f20778d + name.b();
        }
        s.f(strB);
        return new d(strB, this, name);
    }

    public final boolean e() {
        return this.f71099a.length() == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && s.e(this.f71099a, ((d) obj).f71099a);
    }

    public final boolean f() {
        return this.f71100b != null || r.n0(a(), '<', 0, false, 6, null) < 0;
    }

    public final d g() {
        d dVar = this.f71101c;
        if (dVar != null) {
            return dVar;
        }
        if (e()) {
            throw new IllegalStateException("root");
        }
        c();
        d dVar2 = this.f71101c;
        s.f(dVar2);
        return dVar2;
    }

    public final List<f> h() {
        return i(this);
    }

    public int hashCode() {
        return this.f71099a.hashCode();
    }

    public final f j() {
        f fVar = this.f71102d;
        if (fVar != null) {
            return fVar;
        }
        if (e()) {
            throw new IllegalStateException("root");
        }
        c();
        f fVar2 = this.f71102d;
        s.f(fVar2);
        return fVar2;
    }

    public final f k() {
        return e() ? f71097f : j();
    }

    public final boolean l(f segment) {
        s.i(segment, "segment");
        if (e()) {
            return false;
        }
        int iN0 = r.n0(this.f71099a, com.modiface.mfecommon.utils.h.f20778d, 0, false, 6, null);
        if (iN0 == -1) {
            iN0 = this.f71099a.length();
        }
        int i11 = iN0;
        String strB = segment.b();
        s.h(strB, "asString(...)");
        return i11 == strB.length() && r.K(this.f71099a, 0, strB, 0, i11, false, 16, null);
    }

    public final c m() {
        c cVar = this.f71100b;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.f71100b = cVar2;
        return cVar2;
    }

    public String toString() {
        if (!e()) {
            return this.f71099a;
        }
        String strB = f71097f.b();
        s.h(strB, "asString(...)");
        return strB;
    }

    public d(String fqName, c safe) {
        s.i(fqName, "fqName");
        s.i(safe, "safe");
        this.f71099a = fqName;
        this.f71100b = safe;
    }

    public d(String fqName) {
        s.i(fqName, "fqName");
        this.f71099a = fqName;
    }

    private d(String str, d dVar, f fVar) {
        this.f71099a = str;
        this.f71101c = dVar;
        this.f71102d = fVar;
    }
}
