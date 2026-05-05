package b20;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MemoryCacheImageInputStream.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InputStream f9602i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f9603j = new c();

    public b(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException("stream == null!");
        }
        this.f9602i = inputStream;
    }

    @Override // b20.a
    public void close() throws IOException {
        super.close();
        this.f9603j.b();
    }

    @Override // b20.a
    public int read() throws IOException {
        this.f9595d = 0;
        if (this.f9593b >= this.f9603j.f()) {
            int iF = (int) ((this.f9593b - this.f9603j.f()) + 1);
            if (this.f9603j.a(this.f9602i, iF) < iF) {
                return -1;
            }
        }
        int iC = this.f9603j.c(this.f9593b);
        if (iC >= 0) {
            this.f9593b++;
        }
        return iC;
    }

    @Override // b20.a
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        this.f9595d = 0;
        if (this.f9593b >= this.f9603j.f()) {
            this.f9603j.a(this.f9602i, (int) ((this.f9593b - this.f9603j.f()) + ((long) i12)));
        }
        int iD = this.f9603j.d(bArr, i11, i12, this.f9593b);
        if (iD > 0) {
            this.f9593b += (long) iD;
        }
        return iD;
    }
}
