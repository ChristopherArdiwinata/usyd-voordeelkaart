package fp;

import io.k0;
import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: WritableObjectId.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0<?> f30620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f30621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f30622c = false;

    public u(k0<?> k0Var) {
        this.f30620a = k0Var;
    }

    public Object a(Object obj) {
        if (this.f30621b == null) {
            this.f30621b = this.f30620a.c(obj);
        }
        return this.f30621b;
    }

    public void b(com.fasterxml.jackson.core.e eVar, a0 a0Var, i iVar) throws IOException {
        this.f30622c = true;
        if (eVar.z()) {
            Object obj = this.f30621b;
            eVar.e2(obj == null ? null : String.valueOf(obj));
            return;
        }
        com.fasterxml.jackson.core.l lVar = iVar.f30582b;
        if (lVar != null) {
            eVar.T1(lVar);
            iVar.f30584d.f(this.f30621b, eVar, a0Var);
        }
    }

    public boolean c(com.fasterxml.jackson.core.e eVar, a0 a0Var, i iVar) throws IOException {
        if (this.f30621b == null) {
            return false;
        }
        if (!this.f30622c && !iVar.f30585e) {
            return false;
        }
        if (eVar.z()) {
            eVar.f2(String.valueOf(this.f30621b));
            return true;
        }
        iVar.f30584d.f(this.f30621b, eVar, a0Var);
        return true;
    }
}
