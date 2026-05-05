package p1;

import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.o;
import i1.d2;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: JpegMetadataCorrector.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IncorrectJpegMetadataQuirk f59238a;

    public d(d2 d2Var) {
        this.f59238a = (IncorrectJpegMetadataQuirk) d2Var.b(IncorrectJpegMetadataQuirk.class);
    }

    public byte[] a(o oVar) {
        IncorrectJpegMetadataQuirk incorrectJpegMetadataQuirk = this.f59238a;
        if (incorrectJpegMetadataQuirk != null) {
            return incorrectJpegMetadataQuirk.g(oVar);
        }
        ByteBuffer byteBufferJ = oVar.O0()[0].j();
        byte[] bArr = new byte[byteBufferJ.capacity()];
        byteBufferJ.rewind();
        byteBufferJ.get(bArr);
        return bArr;
    }
}
