package dp;

import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: TextNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class s extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final s f24429b = new s("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f24430a;

    public s(String str) {
        this.f24430a = str;
    }

    public static s l(String str) {
        if (str == null) {
            return null;
        }
        return str.isEmpty() ? f24429b : new s(str);
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        String str = this.f24430a;
        if (str == null) {
            eVar.V1();
        } else {
            eVar.v2(str);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof s)) {
            return ((s) obj).f24430a.equals(this.f24430a);
        }
        return false;
    }

    @Override // ro.m
    public m g() {
        return m.STRING;
    }

    public int hashCode() {
        return this.f24430a.hashCode();
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return com.fasterxml.jackson.core.i.VALUE_STRING;
    }
}
