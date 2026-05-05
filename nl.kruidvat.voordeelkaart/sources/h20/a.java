package h20;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: ASCII85Filter.java */
/* JADX INFO: loaded from: classes5.dex */
final class a extends j {
    a() {
    }

    @Override // h20.j
    public i a(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(inputStream);
            try {
                i20.a.c(bVar2, outputStream);
                outputStream.flush();
                i20.a.b(bVar2);
                return new i(dVar);
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                i20.a.b(bVar);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
