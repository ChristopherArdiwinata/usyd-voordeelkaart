package gp;

import java.io.IOException;

/* JADX INFO: compiled from: ByteArraySerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class f extends j0<byte[]> {
    public f() {
        super(byte[].class);
    }

    @Override // ro.o
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public boolean d(ro.a0 a0Var, byte[] bArr) {
        return bArr.length == 0;
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void f(byte[] bArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        eVar.T0(a0Var.k().h(), bArr, 0, bArr.length);
    }

    @Override // ro.o
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void g(byte[] bArr, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        po.b bVarG = hVar.g(eVar, hVar.d(bArr, com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT));
        eVar.T0(a0Var.k().h(), bArr, 0, bArr.length);
        hVar.h(eVar, bVarG);
    }
}
