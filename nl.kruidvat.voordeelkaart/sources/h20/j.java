package h20;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: Filter.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j {
    protected j() {
    }

    public abstract i a(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11) throws IOException;

    public i b(InputStream inputStream, OutputStream outputStream, g20.d dVar, int i11, h hVar) throws IOException {
        return a(inputStream, outputStream, dVar, i11);
    }

    protected g20.d c(g20.d dVar, int i11) {
        g20.b bVarV1 = dVar.V1(g20.i.f30886a5, g20.i.f30973i5);
        g20.b bVarV12 = dVar.V1(g20.i.f31134x4, g20.i.N3);
        if ((bVarV1 instanceof g20.i) && (bVarV12 instanceof g20.d)) {
            return (g20.d) bVarV12;
        }
        boolean z11 = bVarV1 instanceof g20.a;
        if (z11 && (bVarV12 instanceof g20.a)) {
            g20.a aVar = (g20.a) bVarV12;
            if (i11 < aVar.size()) {
                g20.b bVarR1 = aVar.R1(i11);
                if (bVarR1 instanceof g20.d) {
                    return (g20.d) bVarR1;
                }
            }
        } else if (bVarV12 != null && !z11 && !(bVarV12 instanceof g20.a)) {
            Log.e("PdfBox-Android", "Expected DecodeParams to be an Array or Dictionary but found " + bVarV12.getClass().getName());
        }
        return new g20.d();
    }
}
