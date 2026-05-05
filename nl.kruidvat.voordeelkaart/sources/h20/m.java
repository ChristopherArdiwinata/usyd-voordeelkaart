package h20;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: IdentityFilter.java */
/* JADX INFO: loaded from: classes5.dex */
final class m extends j {
    m() {
    }

    @Override // h20.j
    public i a(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11) throws IOException {
        i20.a.c(inputStream, outputStream);
        outputStream.flush();
        return new i(dVar);
    }
}
