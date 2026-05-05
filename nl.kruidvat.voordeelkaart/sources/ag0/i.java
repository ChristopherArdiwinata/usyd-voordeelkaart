package ag0;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.asn1.t f2284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected InputStream f2285b;

    private static class a extends FilterInputStream {
        a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) throws IOException {
            if (i12 == 0) {
                return 0;
            }
            int iD = vi0.a.d(((FilterInputStream) this).in, bArr, i11, i12);
            if (iD > 0) {
                return iD;
            }
            return -1;
        }
    }

    public i(org.bouncycastle.asn1.t tVar, InputStream inputStream) {
        this(tVar, inputStream, 32768);
    }

    public InputStream a() {
        return this.f2285b;
    }

    public i(org.bouncycastle.asn1.t tVar, InputStream inputStream, int i11) {
        this.f2284a = tVar;
        this.f2285b = new a(new BufferedInputStream(inputStream, i11));
    }
}
