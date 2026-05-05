package h20;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import com.gemalto.jp2.JP2Decoder;
import com.tom_roush.pdfbox.filter.MissingImageReaderException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: JPXFilter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends j {
    private Bitmap d(InputStream inputStream, h hVar, i iVar) throws IOException {
        try {
            Class.forName("com.gemalto.jp2.JP2Decoder");
            Bitmap bitmapDecode = new JP2Decoder(inputStream).decode();
            g20.d dVarB = iVar.b();
            if (!dVarB.W0(g20.i.f30963h6, false)) {
                dVarB.x2(g20.i.M3, null);
            }
            dVarB.v2(g20.i.f31078rb, bitmapDecode.getWidth());
            dVarB.v2(g20.i.P5, bitmapDecode.getHeight());
            if (!dVarB.A0(g20.i.f31081s3) && Build.VERSION.SDK_INT > 26) {
                iVar.c(new s20.g(bitmapDecode.getColorSpace()));
            }
            return bitmapDecode;
        } catch (ClassNotFoundException unused) {
            throw new MissingImageReaderException("Cannot read JPX image: JP2Android is not installed.");
        }
    }

    @Override // h20.j
    public i a(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11) throws IOException {
        return b(inputStream, outputStream, dVar, i11, h.f34093g);
    }

    @Override // h20.j
    public i b(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11, h hVar) throws IOException {
        i iVar = new i(new g20.d());
        iVar.b().r0(dVar);
        Bitmap bitmapD = d(inputStream, hVar, iVar);
        int width = bitmapD.getWidth() * bitmapD.getHeight();
        int[] iArr = new int[width];
        bitmapD.getPixels(iArr, 0, bitmapD.getWidth(), 0, 0, bitmapD.getWidth(), bitmapD.getHeight());
        byte[] bArr = new byte[3072];
        int i12 = 0;
        for (int i13 = 0; i13 < width; i13++) {
            if (i12 + 3 >= 3072) {
                outputStream.write(bArr, 0, i12);
                i12 = 0;
            }
            int i14 = iArr[i13];
            bArr[i12] = (byte) Color.red(i14);
            bArr[i12 + 1] = (byte) Color.green(i14);
            bArr[i12 + 2] = (byte) Color.blue(i14);
            i12 += 3;
        }
        outputStream.write(bArr, 0, i12);
        return iVar;
    }
}
