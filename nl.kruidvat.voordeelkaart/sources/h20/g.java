package h20;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: DCTFilter.java */
/* JADX INFO: loaded from: classes5.dex */
final class g extends j {
    g() {
    }

    @Override // h20.j
    public i a(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11) throws IOException {
        return b(inputStream, outputStream, dVar, i11, h.f34093g);
    }

    @Override // h20.j
    public i b(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11, h hVar) throws IOException {
        i20.a.c(inputStream, outputStream);
        return new i(dVar);
    }
}
