package e30;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: ForwardingFrameWriter.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class c implements f30.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f30.c f24736a;

    public c(f30.c cVar) {
        this.f24736a = (f30.c) ct.o.o(cVar, "delegate");
    }

    @Override // f30.c
    public void F0(f30.i iVar) throws IOException {
        this.f24736a.F0(iVar);
    }

    @Override // f30.c
    public void I1(boolean z11, boolean z12, int i11, int i12, List<f30.d> list) throws IOException {
        this.f24736a.I1(z11, z12, i11, i12, list);
    }

    @Override // f30.c
    public int J0() {
        return this.f24736a.J0();
    }

    @Override // f30.c
    public void P() throws IOException {
        this.f24736a.P();
    }

    @Override // f30.c
    public void Z(boolean z11, int i11, jf0.e eVar, int i12) throws IOException {
        this.f24736a.Z(z11, i11, eVar, i12);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24736a.close();
    }

    @Override // f30.c
    public void e1(int i11, f30.a aVar, byte[] bArr) throws IOException {
        this.f24736a.e1(i11, aVar, bArr);
    }

    @Override // f30.c
    public void flush() throws IOException {
        this.f24736a.flush();
    }

    @Override // f30.c
    public void g1(f30.i iVar) throws IOException {
        this.f24736a.g1(iVar);
    }

    @Override // f30.c
    public void l(int i11, long j11) throws IOException {
        this.f24736a.l(i11, j11);
    }

    @Override // f30.c
    public void m(boolean z11, int i11, int i12) throws IOException {
        this.f24736a.m(z11, i11, i12);
    }

    @Override // f30.c
    public void r(int i11, f30.a aVar) throws IOException {
        this.f24736a.r(i11, aVar);
    }
}
