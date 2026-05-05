package x50;

import java.util.Collection;
import java.util.List;
import k60.d2;
import k60.p2;
import k60.t0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l60.g;
import l60.n;
import m40.j;
import p40.h;
import p40.l1;

/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d2 f86027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f86028b;

    public c(d2 projection) {
        s.i(projection, "projection");
        this.f86027a = projection;
        s().b();
        p2 p2Var = p2.INVARIANT;
    }

    public Void b() {
        return null;
    }

    public final n c() {
        return this.f86028b;
    }

    @Override // k60.x1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c g(g kotlinTypeRefiner) {
        s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        d2 d2VarG = s().g(kotlinTypeRefiner);
        s.h(d2VarG, "refine(...)");
        return new c(d2VarG);
    }

    public final void e(n nVar) {
        this.f86028b = nVar;
    }

    @Override // k60.x1
    public j f() {
        j jVarF = s().getType().M0().f();
        s.h(jVarF, "getBuiltIns(...)");
        return jVarF;
    }

    @Override // k60.x1
    public List<l1> getParameters() {
        return u.n();
    }

    @Override // k60.x1
    public /* bridge */ /* synthetic */ h h() {
        return (h) b();
    }

    @Override // k60.x1
    public boolean i() {
        return false;
    }

    @Override // k60.x1
    public Collection<t0> m() {
        t0 type = s().b() == p2.OUT_VARIANCE ? s().getType() : f().J();
        s.f(type);
        return u.e(type);
    }

    @Override // x50.b
    public d2 s() {
        return this.f86027a;
    }

    public String toString() {
        return "CapturedTypeConstructor(" + s() + ')';
    }
}
