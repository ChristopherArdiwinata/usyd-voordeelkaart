package nv;

/* JADX INFO: compiled from: UserData.java */
/* JADX INFO: loaded from: classes4.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f55332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pv.q f55333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f55334c;

    /* synthetic */ m0(l0 l0Var, pv.q qVar, boolean z11, k0 k0Var) {
        this(l0Var, qVar, z11);
    }

    private void j(String str) {
        if (str.isEmpty()) {
            throw e("Document fields must not be empty");
        }
        if (i() && str.startsWith("__") && str.endsWith("__")) {
            throw e("Document fields cannot begin and end with \"__\"");
        }
    }

    public void a(pv.q qVar) {
        this.f55332a.b(qVar);
    }

    public void b(pv.q qVar, qv.p pVar) {
        this.f55332a.c(qVar, pVar);
    }

    public m0 c(int i11) {
        return new m0(this.f55332a, null, true);
    }

    public m0 d(String str) {
        pv.q qVar = this.f55333b;
        m0 m0Var = new m0(this.f55332a, qVar == null ? null : qVar.a(str), false);
        m0Var.j(str);
        return m0Var;
    }

    public RuntimeException e(String str) {
        String str2;
        pv.q qVar = this.f55333b;
        if (qVar == null || qVar.isEmpty()) {
            str2 = "";
        } else {
            str2 = " (found in field " + this.f55333b.toString() + ")";
        }
        return new IllegalArgumentException("Invalid data. " + str + str2);
    }

    public o0 f() {
        return this.f55332a.f55325a;
    }

    public pv.q g() {
        return this.f55333b;
    }

    public boolean h() {
        return this.f55334c;
    }

    public boolean i() {
        int i11 = k0.f55319a[this.f55332a.f55325a.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return true;
        }
        if (i11 == 4 || i11 == 5) {
            return false;
        }
        throw vv.b.a("Unexpected case for UserDataSource: %s", this.f55332a.f55325a.name());
    }

    private m0(l0 l0Var, pv.q qVar, boolean z11) {
        this.f55332a = l0Var;
        this.f55333b = qVar;
        this.f55334c = z11;
    }
}
