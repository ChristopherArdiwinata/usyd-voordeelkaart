package h20;

import android.util.Log;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: FlateFilter.java */
/* JADX INFO: loaded from: classes5.dex */
final class l extends j {
    l() {
    }

    private void d(InputStream inputStream, OutputStream outputStream) throws DataFormatException, IOException {
        byte[] bArr = new byte[2048];
        inputStream.read();
        inputStream.read();
        int i11 = inputStream.read(bArr);
        if (i11 > 0) {
            Inflater inflater = new Inflater(true);
            inflater.setInput(bArr, 0, i11);
            byte[] bArr2 = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
            boolean z11 = false;
            while (true) {
                try {
                    try {
                        int iInflate = inflater.inflate(bArr2);
                        if (iInflate == 0) {
                            if (inflater.finished() || inflater.needsDictionary() || inputStream.available() == 0) {
                                break;
                            } else {
                                inflater.setInput(bArr, 0, inputStream.read(bArr));
                            }
                        } else {
                            outputStream.write(bArr2, 0, iInflate);
                            z11 = true;
                        }
                    } catch (DataFormatException e11) {
                        if (!z11) {
                            throw e11;
                        }
                        Log.w("PdfBox-Android", "FlateFilter: premature end of stream due to a DataFormatException");
                    }
                } finally {
                    inflater.end();
                }
            }
        }
        outputStream.flush();
    }

    @Override // h20.j
    public i a(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11) throws IOException {
        try {
            d(inputStream, p.e(outputStream, c(dVar, i11)));
            return new i(dVar);
        } catch (DataFormatException e11) {
            Log.e("PdfBox-Android", "FlateFilter: stop reading corrupt stream due to a DataFormatException");
            throw new IOException(e11);
        }
    }
}
