package y40;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0 f89784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c0 f89785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f89786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f89787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a0 f89788e;

    public final d0 a() {
        d0 d0Var = this.f89784a;
        if (d0Var != null) {
            return d0Var;
        }
        kotlin.jvm.internal.s.y("kind");
        return null;
    }

    public final c0 b() {
        c0 c0Var = this.f89785b;
        if (c0Var != null) {
            return c0Var;
        }
        kotlin.jvm.internal.s.y("level");
        return null;
    }

    public final a0 c() {
        a0 a0Var = this.f89788e;
        if (a0Var != null) {
            return a0Var;
        }
        kotlin.jvm.internal.s.y("version");
        return null;
    }

    public final void d(Integer num) {
        this.f89786c = num;
    }

    public final void e(d0 d0Var) {
        kotlin.jvm.internal.s.i(d0Var, "<set-?>");
        this.f89784a = d0Var;
    }

    public final void f(c0 c0Var) {
        kotlin.jvm.internal.s.i(c0Var, "<set-?>");
        this.f89785b = c0Var;
    }

    public final void g(String str) {
        this.f89787d = str;
    }

    public final void h(a0 a0Var) {
        kotlin.jvm.internal.s.i(a0Var, "<set-?>");
        this.f89788e = a0Var;
    }

    public String toString() {
        return "KmVersionRequirement(kind=" + a() + ", level=" + b() + ", version=" + c() + ", errorCode=" + this.f89786c + ", message=" + this.f89787d + ')';
    }
}
