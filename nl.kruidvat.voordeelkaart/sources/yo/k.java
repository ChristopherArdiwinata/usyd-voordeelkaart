package yo;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;

/* JADX INFO: compiled from: AnnotatedMember.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final transient j0 f91015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final transient r f91016b;

    protected k(j0 j0Var, r rVar) {
        this.f91015a = j0Var;
        this.f91016b = rVar;
    }

    @Override // yo.b
    public final <A extends Annotation> A c(Class<A> cls) {
        r rVar = this.f91016b;
        if (rVar == null) {
            return null;
        }
        return (A) rVar.a(cls);
    }

    @Override // yo.b
    public final boolean g(Class<?> cls) {
        r rVar = this.f91016b;
        if (rVar == null) {
            return false;
        }
        return rVar.b(cls);
    }

    @Override // yo.b
    public boolean h(Class<? extends Annotation>[] clsArr) {
        r rVar = this.f91016b;
        if (rVar == null) {
            return false;
        }
        return rVar.c(clsArr);
    }

    public final void i(boolean z11) {
        Member memberM = m();
        if (memberM != null) {
            ip.h.g(memberM, z11);
        }
    }

    public r j() {
        return this.f91016b;
    }

    public abstract Class<?> k();

    public String l() {
        return k().getName() + "#" + d();
    }

    public abstract Member m();

    public abstract Object n(Object obj) throws UnsupportedOperationException, IllegalArgumentException;

    public abstract void o(Object obj, Object obj2) throws UnsupportedOperationException, IllegalArgumentException;

    public abstract b p(r rVar);
}
