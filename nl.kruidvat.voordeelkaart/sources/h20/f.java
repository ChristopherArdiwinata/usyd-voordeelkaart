package h20;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: CryptFilter.java */
/* JADX INFO: loaded from: classes5.dex */
final class f extends j {
    f() {
    }

    @Override // h20.j
    public i a(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11) throws IOException {
        g20.i iVar = (g20.i) dVar.U1(g20.i.f31125w7);
        if (iVar == null || iVar.equals(g20.i.f30887a6)) {
            new m().a(inputStream, outputStream, dVar, i11);
            return new i(dVar);
        }
        throw new IOException("Unsupported crypt filter " + iVar.A0());
    }
}
