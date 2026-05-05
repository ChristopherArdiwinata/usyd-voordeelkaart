package g20;

import android.util.Log;
import com.adyen.checkout.components.core.Address;
import java.io.Closeable;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: COSStream.java */
/* JADX INFO: loaded from: classes5.dex */
public class n extends d implements Closeable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i20.c f31176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i20.h f31177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f31178e;

    /* JADX INFO: compiled from: COSStream.java */
    class a extends FilterOutputStream {
        a(OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            n nVar = n.this;
            nVar.v2(i.L6, (int) nVar.f31176c.length());
            n.this.f31178e = false;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i11, int i12) throws IOException {
            ((FilterOutputStream) this).out.write(bArr, i11, i12);
        }
    }

    public n() {
        this(i20.h.s());
    }

    private void I2() throws IOException {
        i20.c cVar = this.f31176c;
        if (cVar != null && cVar.isClosed()) {
            throw new IOException("COSStream has been closed and cannot be read. Perhaps its enclosing PDDocument has been closed?");
        }
    }

    private void N2(boolean z11) throws IOException {
        if (this.f31176c == null) {
            if (z11 && c20.a.b()) {
                Log.d("PdfBox-Android", "Create InputStream called without data being written before to stream.");
            }
            this.f31176c = this.f31177d.f();
        }
    }

    private List<h20.j> O2() throws IOException {
        b bVarP2 = P2();
        if (bVarP2 instanceof i) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(h20.k.f34103b.a((i) bVarP2));
            return arrayList;
        }
        if (!(bVarP2 instanceof g20.a)) {
            return new ArrayList();
        }
        g20.a aVar = (g20.a) bVarP2;
        ArrayList arrayList2 = new ArrayList(aVar.size());
        for (int i11 = 0; i11 < aVar.size(); i11++) {
            b bVarX0 = aVar.X0(i11);
            if (!(bVarX0 instanceof i)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Forbidden type in filter array: ");
                sb2.append(bVarX0 == null ? Address.ADDRESS_NULL_PLACEHOLDER : bVarX0.getClass().getName());
                throw new IOException(sb2.toString());
            }
            arrayList2.add(h20.k.f34103b.a((i) bVarX0));
        }
        return arrayList2;
    }

    public g J2() throws IOException {
        return K2(h20.h.f34093g);
    }

    public g K2(h20.h hVar) throws IOException {
        I2();
        if (this.f31178e) {
            throw new IllegalStateException("Cannot read while there is an open stream writer");
        }
        N2(true);
        return g.e(O2(), this, new i20.d(this.f31176c), this.f31177d, hVar);
    }

    public InputStream L2() throws IOException {
        I2();
        if (this.f31178e) {
            throw new IllegalStateException("Cannot read while there is an open stream writer");
        }
        N2(true);
        return new i20.d(this.f31176c);
    }

    public OutputStream M2() throws IOException {
        I2();
        if (this.f31178e) {
            throw new IllegalStateException("Cannot have more than one open stream writer.");
        }
        i20.a.b(this.f31176c);
        this.f31176c = this.f31177d.f();
        i20.e eVar = new i20.e(this.f31176c);
        this.f31178e = true;
        return new a(eVar);
    }

    public b P2() {
        return U1(i.f30973i5);
    }

    public long Q2() {
        if (this.f31178e) {
            throw new IllegalStateException("There is an open OutputStream associated with this COSStream. It must be closed before querying the length of this COSStream.");
        }
        return c2(i.L6, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        i20.c cVar = this.f31176c;
        if (cVar != null) {
            cVar.close();
        }
    }

    public n(i20.h hVar) {
        v2(i.L6, 0);
        this.f31177d = hVar == null ? i20.h.s() : hVar;
    }
}
