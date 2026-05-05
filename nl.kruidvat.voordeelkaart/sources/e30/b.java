package e30;

import e30.j;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ExceptionHandlingFrameWriter.java */
/* JADX INFO: loaded from: classes5.dex */
final class b implements f30.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f24732d = Logger.getLogger(i.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f24733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f30.c f24734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f24735c = new j(Level.FINE, (Class<?>) i.class);

    /* JADX INFO: compiled from: ExceptionHandlingFrameWriter.java */
    interface a {
        void h(Throwable th2);
    }

    b(a aVar, f30.c cVar) {
        this.f24733a = (a) ct.o.o(aVar, "transportExceptionHandler");
        this.f24734b = (f30.c) ct.o.o(cVar, "frameWriter");
    }

    static Level e(Throwable th2) {
        return th2.getClass().equals(IOException.class) ? Level.FINE : Level.INFO;
    }

    @Override // f30.c
    public void F0(f30.i iVar) {
        this.f24735c.i(j.a.OUTBOUND, iVar);
        try {
            this.f24734b.F0(iVar);
        } catch (IOException e11) {
            this.f24733a.h(e11);
        }
    }

    @Override // f30.c
    public void I1(boolean z11, boolean z12, int i11, int i12, List<f30.d> list) {
        try {
            this.f24734b.I1(z11, z12, i11, i12, list);
        } catch (IOException e11) {
            this.f24733a.h(e11);
        }
    }

    @Override // f30.c
    public int J0() {
        return this.f24734b.J0();
    }

    @Override // f30.c
    public void P() {
        try {
            this.f24734b.P();
        } catch (IOException e11) {
            this.f24733a.h(e11);
        }
    }

    @Override // f30.c
    public void Z(boolean z11, int i11, jf0.e eVar, int i12) {
        this.f24735c.b(j.a.OUTBOUND, i11, eVar.getBufferField(), i12, z11);
        try {
            this.f24734b.Z(z11, i11, eVar, i12);
        } catch (IOException e11) {
            this.f24733a.h(e11);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f24734b.close();
        } catch (IOException e11) {
            f24732d.log(e(e11), "Failed closing connection", (Throwable) e11);
        }
    }

    @Override // f30.c
    public void e1(int i11, f30.a aVar, byte[] bArr) {
        this.f24735c.c(j.a.OUTBOUND, i11, aVar, jf0.h.x(bArr));
        try {
            this.f24734b.e1(i11, aVar, bArr);
            this.f24734b.flush();
        } catch (IOException e11) {
            this.f24733a.h(e11);
        }
    }

    @Override // f30.c
    public void flush() {
        try {
            this.f24734b.flush();
        } catch (IOException e11) {
            this.f24733a.h(e11);
        }
    }

    @Override // f30.c
    public void g1(f30.i iVar) {
        this.f24735c.j(j.a.OUTBOUND);
        try {
            this.f24734b.g1(iVar);
        } catch (IOException e11) {
            this.f24733a.h(e11);
        }
    }

    @Override // f30.c
    public void l(int i11, long j11) {
        this.f24735c.k(j.a.OUTBOUND, i11, j11);
        try {
            this.f24734b.l(i11, j11);
        } catch (IOException e11) {
            this.f24733a.h(e11);
        }
    }

    @Override // f30.c
    public void m(boolean z11, int i11, int i12) {
        if (z11) {
            this.f24735c.f(j.a.OUTBOUND, (4294967295L & ((long) i12)) | (((long) i11) << 32));
        } else {
            this.f24735c.e(j.a.OUTBOUND, (4294967295L & ((long) i12)) | (((long) i11) << 32));
        }
        try {
            this.f24734b.m(z11, i11, i12);
        } catch (IOException e11) {
            this.f24733a.h(e11);
        }
    }

    @Override // f30.c
    public void r(int i11, f30.a aVar) {
        this.f24735c.h(j.a.OUTBOUND, i11, aVar);
        try {
            this.f24734b.r(i11, aVar);
        } catch (IOException e11) {
            this.f24733a.h(e11);
        }
    }
}
