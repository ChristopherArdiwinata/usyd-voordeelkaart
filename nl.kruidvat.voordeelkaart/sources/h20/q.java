package h20;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: RunLengthDecodeFilter.java */
/* JADX INFO: loaded from: classes5.dex */
final class q extends j {
    q() {
    }

    @Override // h20.j
    public i a(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11) throws IOException {
        byte[] bArr = new byte[128];
        while (true) {
            int i12 = inputStream.read();
            if (i12 == -1 || i12 == 128) {
                break;
            }
            if (i12 <= 127) {
                int i13 = i12 + 1;
                while (i13 > 0) {
                    int i14 = inputStream.read(bArr, 0, i13);
                    if (i14 == -1) {
                        break;
                    }
                    outputStream.write(bArr, 0, i14);
                    i13 -= i14;
                }
            } else {
                int i15 = inputStream.read();
                if (i15 == -1) {
                    break;
                }
                for (int i16 = 0; i16 < 257 - i12; i16++) {
                    outputStream.write(i15);
                }
            }
        }
        return new i(dVar);
    }
}
