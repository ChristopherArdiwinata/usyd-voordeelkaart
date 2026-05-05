package dp;

import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: BooleanNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class e extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f24400b = new e(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f24401c = new e(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24402a;

    protected e(boolean z11) {
        this.f24402a = z11;
    }

    public static e l() {
        return f24401c;
    }

    public static e m() {
        return f24400b;
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.b1(this.f24402a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof e) && this.f24402a == ((e) obj).f24402a;
    }

    @Override // ro.m
    public m g() {
        return m.BOOLEAN;
    }

    public int hashCode() {
        return this.f24402a ? 3 : 1;
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return this.f24402a ? com.fasterxml.jackson.core.i.VALUE_TRUE : com.fasterxml.jackson.core.i.VALUE_FALSE;
    }
}
