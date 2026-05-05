package dp;

import java.io.IOException;
import ro.a0;

/* JADX INFO: compiled from: IntNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class j extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j[] f24412b = new j[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f24413a;

    static {
        for (int i11 = 0; i11 < 12; i11++) {
            f24412b[i11] = new j(i11 - 1);
        }
    }

    public j(int i11) {
        this.f24413a = i11;
    }

    public static j l(int i11) {
        return (i11 > 10 || i11 < -1) ? new j(i11) : f24412b[i11 - (-1)];
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        eVar.Y1(this.f24413a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof j) && ((j) obj).f24413a == this.f24413a;
    }

    public int hashCode() {
        return this.f24413a;
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return com.fasterxml.jackson.core.i.VALUE_NUMBER_INT;
    }
}
