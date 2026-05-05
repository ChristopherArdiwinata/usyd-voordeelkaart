package h20;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: ASCIIHexFilter.java */
/* JADX INFO: loaded from: classes5.dex */
final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f34066a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    c() {
    }

    private boolean d(int i11) {
        return i11 == 62;
    }

    private boolean e(int i11) {
        return i11 == 0 || i11 == 9 || i11 == 10 || i11 == 12 || i11 == 13 || i11 == 32;
    }

    @Override // h20.j
    public i a(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11) throws IOException {
        int i12;
        while (true) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                break;
            }
            while (e(i13)) {
                i13 = inputStream.read();
            }
            if (i13 == -1 || d(i13)) {
                break;
            }
            int[] iArr = f34066a;
            if (iArr[i13] == -1) {
                Log.e("PdfBox-Android", "Invalid hex, int: " + i13 + " char: " + ((char) i13));
            }
            i12 = iArr[i13] * 16;
            int i14 = inputStream.read();
            if (i14 == -1 || d(i14)) {
                break;
            }
            if (iArr[i14] == -1) {
                Log.e("PdfBox-Android", "Invalid hex, int: " + i14 + " char: " + ((char) i14));
            }
            outputStream.write(i12 + iArr[i14]);
        }
        outputStream.write(i12);
        outputStream.flush();
        return new i(dVar);
    }
}
