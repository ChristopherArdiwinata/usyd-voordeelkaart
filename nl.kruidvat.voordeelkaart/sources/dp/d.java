package dp;

import java.io.IOException;
import java.util.Arrays;
import ro.a0;

/* JADX INFO: compiled from: BinaryNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final d f24398b = new d(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte[] f24399a;

    public d(byte[] bArr) {
        this.f24399a = bArr;
    }

    public static d l(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return bArr.length == 0 ? f24398b : new d(bArr);
    }

    @Override // dp.b, ro.n
    public final void a(com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException {
        com.fasterxml.jackson.core.a aVarH = a0Var.k().h();
        byte[] bArr = this.f24399a;
        eVar.T0(aVarH, bArr, 0, bArr.length);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof d)) {
            return Arrays.equals(((d) obj).f24399a, this.f24399a);
        }
        return false;
    }

    @Override // ro.m
    public m g() {
        return m.BINARY;
    }

    public int hashCode() {
        byte[] bArr = this.f24399a;
        if (bArr == null) {
            return -1;
        }
        return bArr.length;
    }

    @Override // dp.t
    public com.fasterxml.jackson.core.i j() {
        return com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT;
    }
}
