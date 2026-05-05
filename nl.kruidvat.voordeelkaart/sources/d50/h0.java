package d50;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Jsr305Settings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f23113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0 f23114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<t50.c, p0> f23115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l30.m f23116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f23117e;

    /* JADX WARN: Multi-variable type inference failed */
    public h0(p0 globalLevel, p0 p0Var, Map<t50.c, ? extends p0> userDefinedLevelForSpecificAnnotation) {
        kotlin.jvm.internal.s.i(globalLevel, "globalLevel");
        kotlin.jvm.internal.s.i(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f23113a = globalLevel;
        this.f23114b = p0Var;
        this.f23115c = userDefinedLevelForSpecificAnnotation;
        this.f23116d = l30.n.b(new g0(this));
        p0 p0Var2 = p0.IGNORE;
        this.f23117e = globalLevel == p0Var2 && p0Var == p0Var2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] b(h0 h0Var) {
        List listC = kotlin.collections.u.c();
        listC.add(h0Var.f23113a.b());
        p0 p0Var = h0Var.f23114b;
        if (p0Var != null) {
            listC.add("under-migration:" + p0Var.b());
        }
        for (Map.Entry<t50.c, p0> entry : h0Var.f23115c.entrySet()) {
            listC.add('@' + entry.getKey() + ':' + entry.getValue().b());
        }
        return (String[]) kotlin.collections.u.a(listC).toArray(new String[0]);
    }

    public final p0 c() {
        return this.f23113a;
    }

    public final p0 d() {
        return this.f23114b;
    }

    public final Map<t50.c, p0> e() {
        return this.f23115c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f23113a == h0Var.f23113a && this.f23114b == h0Var.f23114b && kotlin.jvm.internal.s.e(this.f23115c, h0Var.f23115c);
    }

    public final boolean f() {
        return this.f23117e;
    }

    public int hashCode() {
        int iHashCode = this.f23113a.hashCode() * 31;
        p0 p0Var = this.f23114b;
        return ((iHashCode + (p0Var == null ? 0 : p0Var.hashCode())) * 31) + this.f23115c.hashCode();
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f23113a + ", migrationLevel=" + this.f23114b + ", userDefinedLevelForSpecificAnnotation=" + this.f23115c + ')';
    }

    public /* synthetic */ h0(p0 p0Var, p0 p0Var2, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(p0Var, (i11 & 2) != 0 ? null : p0Var2, (i11 & 4) != 0 ? kotlin.collections.r0.i() : map);
    }
}
