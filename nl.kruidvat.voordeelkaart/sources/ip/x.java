package ip;

import java.io.IOException;

/* JADX INFO: compiled from: RawValue.java */
/* JADX INFO: loaded from: classes4.dex */
public class x implements ro.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f39970a;

    public x(String str) {
        this.f39970a = str;
    }

    @Override // ro.n
    public void a(com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        Object obj = this.f39970a;
        if (obj instanceof ro.n) {
            ((ro.n) obj).a(eVar, a0Var);
        } else {
            c(eVar);
        }
    }

    @Override // ro.n
    public void b(com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        Object obj = this.f39970a;
        if (obj instanceof ro.n) {
            ((ro.n) obj).b(eVar, a0Var, hVar);
        } else if (obj instanceof com.fasterxml.jackson.core.l) {
            a(eVar, a0Var);
        }
    }

    protected void c(com.fasterxml.jackson.core.e eVar) throws IOException {
        Object obj = this.f39970a;
        if (obj instanceof com.fasterxml.jackson.core.l) {
            eVar.l2((com.fasterxml.jackson.core.l) obj);
        } else {
            eVar.m2(String.valueOf(obj));
        }
    }

    public void d(com.fasterxml.jackson.core.e eVar) throws IOException {
        Object obj = this.f39970a;
        if (obj instanceof ro.n) {
            eVar.writeObject(obj);
        } else {
            c(eVar);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        Object obj2 = this.f39970a;
        Object obj3 = ((x) obj).f39970a;
        if (obj2 == obj3) {
            return true;
        }
        return obj2 != null && obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.f39970a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return String.format("[RawValue of type %s]", h.h(this.f39970a));
    }
}
