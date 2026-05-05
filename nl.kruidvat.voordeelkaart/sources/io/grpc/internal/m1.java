package io.grpc.internal;

import c30.j;
import io.grpc.StatusRuntimeException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: MessageFramer.java */
/* JADX INFO: loaded from: classes5.dex */
public class m1 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f39324a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private v2 f39326c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w2 f39331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o2 f39332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f39333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f39334k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f39336m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39325b = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c30.l f39327d = j.b.f12189a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f39328e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f39329f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ByteBuffer f39330g = ByteBuffer.allocate(5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f39335l = -1;

    /* JADX INFO: compiled from: MessageFramer.java */
    public interface d {
        void p(v2 v2Var, boolean z11, boolean z12, int i11);
    }

    public m1(d dVar, w2 w2Var, o2 o2Var) {
        this.f39324a = (d) ct.o.o(dVar, "sink");
        this.f39331h = (w2) ct.o.o(w2Var, "bufferAllocator");
        this.f39332i = (o2) ct.o.o(o2Var, "statsTraceCtx");
    }

    private void e(boolean z11, boolean z12) {
        v2 v2Var = this.f39326c;
        this.f39326c = null;
        this.f39324a.p(v2Var, z11, z12, this.f39334k);
        this.f39334k = 0;
    }

    private int f(InputStream inputStream) throws IOException {
        if ((inputStream instanceof c30.f0) || (inputStream instanceof ByteArrayInputStream)) {
            return inputStream.available();
        }
        return -1;
    }

    private void h() {
        v2 v2Var = this.f39326c;
        if (v2Var != null) {
            v2Var.a();
            this.f39326c = null;
        }
    }

    private void j() {
        if (isClosed()) {
            throw new IllegalStateException("Framer already closed");
        }
    }

    private void k(b bVar, boolean z11) {
        int iN = bVar.n();
        int i11 = this.f39325b;
        if (i11 >= 0 && iN > i11) {
            throw io.grpc.x.f39805n.q(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iN), Integer.valueOf(this.f39325b))).d();
        }
        this.f39330g.clear();
        this.f39330g.put(z11 ? (byte) 1 : (byte) 0).putInt(iN);
        v2 v2VarA = this.f39331h.a(5);
        v2VarA.write(this.f39330g.array(), 0, this.f39330g.position());
        if (iN == 0) {
            this.f39326c = v2VarA;
            return;
        }
        this.f39324a.p(v2VarA, false, false, this.f39334k - 1);
        this.f39334k = 1;
        List list = bVar.f39337a;
        for (int i12 = 0; i12 < list.size() - 1; i12++) {
            this.f39324a.p((v2) list.get(i12), false, false, 0);
        }
        this.f39326c = (v2) list.get(list.size() - 1);
        this.f39336m = iN;
    }

    private int l(InputStream inputStream, int i11) throws IOException {
        b bVar = new b();
        OutputStream outputStreamB = this.f39327d.b(bVar);
        try {
            int iO = o(inputStream, outputStreamB);
            outputStreamB.close();
            int i12 = this.f39325b;
            if (i12 >= 0 && iO > i12) {
                throw io.grpc.x.f39805n.q(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iO), Integer.valueOf(this.f39325b))).d();
            }
            k(bVar, true);
            return iO;
        } catch (Throwable th2) {
            outputStreamB.close();
            throw th2;
        }
    }

    private int m(InputStream inputStream, int i11) throws IOException {
        int i12 = this.f39325b;
        if (i12 >= 0 && i11 > i12) {
            throw io.grpc.x.f39805n.q(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(i11), Integer.valueOf(this.f39325b))).d();
        }
        this.f39330g.clear();
        this.f39330g.put((byte) 0).putInt(i11);
        if (this.f39326c == null) {
            this.f39326c = this.f39331h.a(this.f39330g.position() + i11);
        }
        n(this.f39330g.array(), 0, this.f39330g.position());
        return o(inputStream, this.f39329f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(byte[] bArr, int i11, int i12) {
        while (i12 > 0) {
            v2 v2Var = this.f39326c;
            if (v2Var != null && v2Var.b() == 0) {
                e(false, false);
            }
            if (this.f39326c == null) {
                this.f39326c = this.f39331h.a(i12);
            }
            int iMin = Math.min(i12, this.f39326c.b());
            this.f39326c.write(bArr, i11, iMin);
            i11 += iMin;
            i12 -= iMin;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int o(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream instanceof c30.t) {
            return ((c30.t) inputStream).e(outputStream);
        }
        long jB = et.a.b(inputStream, outputStream);
        ct.o.i(jB <= 2147483647L, "Message size overflow: %s", jB);
        return (int) jB;
    }

    private int p(InputStream inputStream, int i11) throws IOException {
        if (i11 != -1) {
            this.f39336m = i11;
            return m(inputStream, i11);
        }
        b bVar = new b();
        int iO = o(inputStream, bVar);
        k(bVar, false);
        return iO;
    }

    @Override // io.grpc.internal.p0
    public void c(InputStream inputStream) {
        j();
        this.f39334k++;
        int i11 = this.f39335l + 1;
        this.f39335l = i11;
        this.f39336m = 0L;
        this.f39332i.i(i11);
        boolean z11 = this.f39328e && this.f39327d != j.b.f12189a;
        try {
            int iF = f(inputStream);
            int iP = (iF == 0 || !z11) ? p(inputStream, iF) : l(inputStream, iF);
            if (iF != -1 && iP != iF) {
                throw io.grpc.x.f39810s.q(String.format("Message length inaccurate %s != %s", Integer.valueOf(iP), Integer.valueOf(iF))).d();
            }
            long j11 = iP;
            this.f39332i.k(j11);
            this.f39332i.l(this.f39336m);
            this.f39332i.j(this.f39335l, this.f39336m, j11);
        } catch (StatusRuntimeException e11) {
            throw e11;
        } catch (IOException e12) {
            throw io.grpc.x.f39810s.q("Failed to frame message").p(e12).d();
        } catch (RuntimeException e13) {
            throw io.grpc.x.f39810s.q("Failed to frame message").p(e13).d();
        }
    }

    @Override // io.grpc.internal.p0
    public void close() {
        if (isClosed()) {
            return;
        }
        this.f39333j = true;
        v2 v2Var = this.f39326c;
        if (v2Var != null && v2Var.n() == 0) {
            h();
        }
        e(true, true);
    }

    @Override // io.grpc.internal.p0
    public void flush() {
        v2 v2Var = this.f39326c;
        if (v2Var == null || v2Var.n() <= 0) {
            return;
        }
        e(false, true);
    }

    @Override // io.grpc.internal.p0
    public void g(int i11) {
        ct.o.u(this.f39325b == -1, "max size already set");
        this.f39325b = i11;
    }

    @Override // io.grpc.internal.p0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public m1 b(c30.l lVar) {
        this.f39327d = (c30.l) ct.o.o(lVar, "Can't pass an empty compressor");
        return this;
    }

    @Override // io.grpc.internal.p0
    public boolean isClosed() {
        return this.f39333j;
    }

    /* JADX INFO: compiled from: MessageFramer.java */
    private class c extends OutputStream {
        private c() {
        }

        @Override // java.io.OutputStream
        public void write(int i11) {
            write(new byte[]{(byte) i11}, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i11, int i12) {
            m1.this.n(bArr, i11, i12);
        }
    }

    /* JADX INFO: compiled from: MessageFramer.java */
    private final class b extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<v2> f39337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private v2 f39338b;

        private b() {
            this.f39337a = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int n() {
            Iterator<v2> it = this.f39337a.iterator();
            int iN = 0;
            while (it.hasNext()) {
                iN += it.next().n();
            }
            return iN;
        }

        @Override // java.io.OutputStream
        public void write(int i11) throws IOException {
            v2 v2Var = this.f39338b;
            if (v2Var == null || v2Var.b() <= 0) {
                write(new byte[]{(byte) i11}, 0, 1);
            } else {
                this.f39338b.c((byte) i11);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i11, int i12) {
            if (this.f39338b == null) {
                v2 v2VarA = m1.this.f39331h.a(i12);
                this.f39338b = v2VarA;
                this.f39337a.add(v2VarA);
            }
            while (i12 > 0) {
                int iMin = Math.min(i12, this.f39338b.b());
                if (iMin == 0) {
                    v2 v2VarA2 = m1.this.f39331h.a(Math.max(i12, this.f39338b.n() * 2));
                    this.f39338b = v2VarA2;
                    this.f39337a.add(v2VarA2);
                } else {
                    this.f39338b.write(bArr, i11, iMin);
                    i11 += iMin;
                    i12 -= iMin;
                }
            }
        }
    }
}
