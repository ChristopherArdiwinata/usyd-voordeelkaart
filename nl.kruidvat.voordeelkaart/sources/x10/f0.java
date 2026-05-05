package x10;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: TrueTypeCollection.java */
/* JADX INFO: loaded from: classes5.dex */
public class f0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f85116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f85117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f85118c;

    /* JADX INFO: compiled from: TrueTypeCollection.java */
    public interface a {
        void a(g0 g0Var) throws IOException;
    }

    public f0(File file) throws IOException {
        this(new z(file, "r"));
    }

    private g0 e(int i11) throws IOException {
        this.f85116a.seek(this.f85118c[i11]);
        d0 uVar = this.f85116a.S().equals("OTTO") ? new u(false, true) : new d0(false, true);
        this.f85116a.seek(this.f85118c[i11]);
        return uVar.e(new b0(this.f85116a));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f85116a.close();
    }

    public g0 f(String str) throws IOException {
        for (int i11 = 0; i11 < this.f85117b; i11++) {
            g0 g0VarE = e(i11);
            if (g0VarE.getName().equals(str)) {
                return g0VarE;
            }
        }
        return null;
    }

    public void g(a aVar) throws IOException {
        for (int i11 = 0; i11 < this.f85117b; i11++) {
            aVar.a(e(i11));
        }
    }

    f0(c0 c0Var) throws IOException {
        this.f85116a = c0Var;
        if (!c0Var.S().equals("ttcf")) {
            throw new IOException("Missing TTC header");
        }
        float fK = c0Var.k();
        int iB0 = (int) c0Var.b0();
        this.f85117b = iB0;
        if (iB0 <= 0 || iB0 > 1024) {
            throw new IOException("Invalid number of fonts " + iB0);
        }
        this.f85118c = new long[iB0];
        for (int i11 = 0; i11 < this.f85117b; i11++) {
            this.f85118c[i11] = c0Var.b0();
        }
        if (fK >= 2.0f) {
            c0Var.d0();
            c0Var.d0();
            c0Var.d0();
        }
    }
}
