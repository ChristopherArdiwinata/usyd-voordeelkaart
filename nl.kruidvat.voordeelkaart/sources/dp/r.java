package dp;

import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: POJONode.java */
/* JADX INFO: loaded from: classes4.dex */
public class r extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f24428a;

    public r(Object obj) {
        this.f24428a = obj;
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        Object obj = this.f24428a;
        if (obj == null) {
            a0Var.F(eVar);
        } else if (obj instanceof ro.n) {
            ((ro.n) obj).a(eVar, a0Var);
        } else {
            a0Var.G(obj, eVar);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof r)) {
            return l((r) obj);
        }
        return false;
    }

    @Override // ro.m
    public m g() {
        return m.POJO;
    }

    public int hashCode() {
        return this.f24428a.hashCode();
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT;
    }

    protected boolean l(r rVar) {
        Object obj = this.f24428a;
        return obj == null ? rVar.f24428a == null : obj.equals(rVar.f24428a);
    }
}
