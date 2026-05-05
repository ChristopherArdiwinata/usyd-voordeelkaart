package dp;

import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: NullNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class o extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f24426a = new o();

    protected o() {
    }

    public static o l() {
        return f24426a;
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        a0Var.F(eVar);
    }

    public boolean equals(Object obj) {
        return obj == this || (obj instanceof o);
    }

    @Override // ro.m
    public m g() {
        return m.NULL;
    }

    public int hashCode() {
        return m.NULL.ordinal();
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return com.fasterxml.jackson.core.i.VALUE_NULL;
    }
}
