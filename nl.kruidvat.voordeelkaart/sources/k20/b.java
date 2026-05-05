package k20;

import g20.i;
import g20.k;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import o20.q;
import x10.g0;

/* JADX INFO: compiled from: PDDocument.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements Closeable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f43004j = {0, 1000000000, 1000000000, 1000000000};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.e f43005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f43006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n20.d f43007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i20.f f43008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n20.a f43009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<q> f43010f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<g0> f43011g = new HashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h f43012h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f43013i = false;

    static {
        s20.e.f67038b.c(new float[]{1.0f, 1.0f, 1.0f, 1.0f});
        try {
            k.A0(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
            k.A0("1");
        } catch (IOException unused) {
        }
    }

    public b(g20.e eVar, i20.f fVar, n20.a aVar) {
        this.f43005a = eVar;
        this.f43008d = fVar;
        this.f43009e = aVar;
    }

    public static b s(InputStream inputStream) throws IOException {
        return u(inputStream, "", null, null, i20.b.f());
    }

    public static b u(InputStream inputStream, String str, InputStream inputStream2, String str2, i20.b bVar) throws IOException {
        i20.h hVar = new i20.h(bVar);
        try {
            j20.f fVar = new j20.f(hVar.g(inputStream), str, inputStream2, str2, hVar);
            fVar.V0();
            return fVar.S0();
        } catch (IOException e11) {
            i20.a.b(hVar);
            throw e11;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f43005a.isClosed()) {
            return;
        }
        IOException iOExceptionA = i20.a.a(this.f43005a, "COSDocument", null);
        i20.f fVar = this.f43008d;
        if (fVar != null) {
            iOExceptionA = i20.a.a(fVar, "RandomAccessRead pdfSource", iOExceptionA);
        }
        Iterator<g0> it = this.f43011g.iterator();
        while (it.hasNext()) {
            iOExceptionA = i20.a.a(it.next(), "TrueTypeFont", iOExceptionA);
        }
        if (iOExceptionA != null) {
            throw iOExceptionA;
        }
    }

    public g20.e e() {
        return this.f43005a;
    }

    public c f() {
        if (this.f43006b == null) {
            g20.b bVarU1 = this.f43005a.c1().U1(i.f31032n9);
            if (bVarU1 instanceof g20.d) {
                this.f43006b = new c(this, (g20.d) bVarU1);
            } else {
                this.f43006b = new c(this);
            }
        }
        return this.f43006b;
    }

    public e g() {
        return f().b();
    }

    public h k() {
        return this.f43012h;
    }

    public void z(n20.d dVar) throws IOException {
        this.f43007c = dVar;
    }
}
