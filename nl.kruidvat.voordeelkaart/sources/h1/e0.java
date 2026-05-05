package h1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: JpegBytes2CroppedBitmap.java */
/* JADX INFO: loaded from: classes.dex */
final class e0 implements r1.a0<r1.b0<byte[]>, r1.b0<Bitmap>> {
    e0() {
    }

    private Bitmap b(byte[] bArr, Rect rect) throws ImageCaptureException {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e11) {
            throw new ImageCaptureException(1, "Failed to decode JPEG.", e11);
        }
    }

    @Override // r1.a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r1.b0<Bitmap> apply(r1.b0<byte[]> b0Var) throws ImageCaptureException {
        Rect rectB = b0Var.b();
        Bitmap bitmapB = b(b0Var.c(), rectB);
        j1.f fVarD = b0Var.d();
        Objects.requireNonNull(fVarD);
        return r1.b0.j(bitmapB, fVarD, new Rect(0, 0, bitmapB.getWidth(), bitmapB.getHeight()), b0Var.f(), j1.w.t(b0Var.g(), rectB), b0Var.a());
    }
}
