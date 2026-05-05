package h20;

import android.util.Log;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: LZWFilter.java */
/* JADX INFO: loaded from: classes5.dex */
public class o extends j {
    private int d(int i11, int i12) {
        if (i11 >= 2048 - i12) {
            return 12;
        }
        if (i11 >= 1024 - i12) {
            return 11;
        }
        return i11 >= 512 - i12 ? 10 : 9;
    }

    private void e(List<byte[]> list, long j11, b20.b bVar) throws IOException {
        if (j11 < 0) {
            throw new IOException("negative array index: " + j11 + " near offset " + bVar.d());
        }
        if (j11 < list.size()) {
            return;
        }
        throw new IOException("array index overflow: " + j11 + " >= " + list.size() + " near offset " + bVar.d());
    }

    private List<byte[]> f() {
        ArrayList arrayList = new ArrayList(4096);
        for (int i11 = 0; i11 < 256; i11++) {
            arrayList.add(new byte[]{(byte) (i11 & 255)});
        }
        arrayList.add(null);
        arrayList.add(null);
        return arrayList;
    }

    private void g(InputStream inputStream, OutputStream outputStream, int i11) throws IOException {
        List<byte[]> arrayList = new ArrayList<>();
        b20.b bVar = new b20.b(inputStream);
        loop0: while (true) {
            int iD = 9;
            long j11 = -1;
            while (true) {
                try {
                    long jF = bVar.f(iD);
                    if (jF == 257) {
                        break loop0;
                    }
                    if (jF == 256) {
                        break;
                    }
                    if (jF < arrayList.size()) {
                        byte[] bArr = arrayList.get((int) jF);
                        byte b11 = bArr[0];
                        outputStream.write(bArr);
                        if (j11 != -1) {
                            e(arrayList, j11, bVar);
                            byte[] bArr2 = arrayList.get((int) j11);
                            byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length + 1);
                            bArrCopyOf[bArr2.length] = b11;
                            arrayList.add(bArrCopyOf);
                        }
                    } else {
                        e(arrayList, j11, bVar);
                        byte[] bArr3 = arrayList.get((int) j11);
                        byte[] bArrCopyOf2 = Arrays.copyOf(bArr3, bArr3.length + 1);
                        bArrCopyOf2[bArr3.length] = bArr3[0];
                        outputStream.write(bArrCopyOf2);
                        arrayList.add(bArrCopyOf2);
                    }
                    iD = d(arrayList.size(), i11);
                    j11 = jF;
                } catch (EOFException unused) {
                    Log.w("PdfBox-Android", "Premature EOF in LZW stream, EOD code missing");
                }
            }
            arrayList = f();
        }
        outputStream.flush();
    }

    @Override // h20.j
    public i a(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11) throws IOException {
        g20.d dVarC = c(dVar, i11);
        int iC2 = dVarC.c2(g20.i.G4, 1);
        g(inputStream, p.e(outputStream, dVarC), (iC2 == 0 || iC2 == 1) ? iC2 : 1);
        return new i(dVar);
    }
}
