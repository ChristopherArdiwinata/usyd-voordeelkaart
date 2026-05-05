package androidx.camera.core.internal.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Rational;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.o;
import j1.h;
import j1.i;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import n7.g;

/* JADX INFO: loaded from: classes.dex */
public final class ImageUtil {

    public static final class CodecFailedException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f4075a;

        public enum a {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        CodecFailedException(String str, a aVar) {
            super(str);
            this.f4075a = aVar;
        }
    }

    public static Bitmap a(o oVar) {
        int format = oVar.getFormat();
        if (format == 1) {
            return d(oVar);
        }
        if (format == 35) {
            return ImageProcessingUtil.f(oVar);
        }
        if (format == 256 || format == 4101) {
            return b(oVar);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + oVar.getFormat() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
    }

    private static Bitmap b(o oVar) {
        byte[] bArrJ = j(oVar);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrJ, 0, bArrJ.length, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    public static Bitmap c(o.a[] aVarArr, int i11, int i12) {
        g.b(aVarArr.length == 1, "Expect a single plane");
        g.b(aVarArr[0].l() == 4, "Expect pixelStride=4");
        g.b(aVarArr[0].k() == i11 * 4, "Expect rowStride=width*4");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        aVarArr[0].j().rewind();
        ImageProcessingUtil.j(bitmapCreateBitmap, aVarArr[0].j(), aVarArr[0].k());
        return bitmapCreateBitmap;
    }

    private static Bitmap d(o oVar) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(oVar.c(), oVar.b(), Bitmap.Config.ARGB_8888);
        oVar.O0()[0].j().rewind();
        ImageProcessingUtil.j(bitmapCreateBitmap, oVar.O0()[0].j(), oVar.O0()[0].k());
        return bitmapCreateBitmap;
    }

    public static ByteBuffer e(Bitmap bitmap) {
        g.b(bitmap.getConfig() == Bitmap.Config.ARGB_8888, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.i(bitmap, byteBufferAllocateDirect, bitmap.getRowBytes());
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }

    public static Rational f(int i11, Rational rational) {
        return (i11 == 90 || i11 == 270) ? g(rational) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    private static Rational g(Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    public static boolean h(int i11) {
        return i11 == 256 || i11 == 4101;
    }

    public static boolean i(int i11) {
        return i11 == 32;
    }

    public static byte[] j(o oVar) {
        if (!h(oVar.getFormat())) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + oVar.getFormat());
        }
        ByteBuffer byteBufferJ = oVar.O0()[0].j();
        byte[] bArr = new byte[byteBufferJ.capacity()];
        byteBufferJ.rewind();
        byteBufferJ.get(bArr);
        return bArr;
    }

    public static Bitmap k(Bitmap bitmap, int i11) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i11);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static byte[] l(o oVar, Rect rect, int i11, int i12) throws CodecFailedException {
        if (oVar.getFormat() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + oVar.getFormat());
        }
        YuvImage yuvImage = new YuvImage(m(oVar), 17, oVar.c(), oVar.b(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        i iVar = new i(byteArrayOutputStream, h.c(oVar, i12));
        if (rect == null) {
            rect = new Rect(0, 0, oVar.c(), oVar.b());
        }
        if (yuvImage.compressToJpeg(rect, i11, iVar)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new CodecFailedException("YuvImage failed to encode jpeg.", CodecFailedException.a.ENCODE_FAILED);
    }

    public static byte[] m(o oVar) {
        o.a aVar = oVar.O0()[0];
        o.a aVar2 = oVar.O0()[1];
        o.a aVar3 = oVar.O0()[2];
        ByteBuffer byteBufferJ = aVar.j();
        ByteBuffer byteBufferJ2 = aVar2.j();
        ByteBuffer byteBufferJ3 = aVar3.j();
        byteBufferJ.rewind();
        byteBufferJ2.rewind();
        byteBufferJ3.rewind();
        int iRemaining = byteBufferJ.remaining();
        byte[] bArr = new byte[((oVar.c() * oVar.b()) / 2) + iRemaining];
        int iC = 0;
        for (int i11 = 0; i11 < oVar.b(); i11++) {
            byteBufferJ.get(bArr, iC, oVar.c());
            iC += oVar.c();
            byteBufferJ.position(Math.min(iRemaining, (byteBufferJ.position() - oVar.c()) + aVar.k()));
        }
        int iB = oVar.b() / 2;
        int iC2 = oVar.c() / 2;
        int iK = aVar3.k();
        int iK2 = aVar2.k();
        int iL = aVar3.l();
        int iL2 = aVar2.l();
        byte[] bArr2 = new byte[iK];
        byte[] bArr3 = new byte[iK2];
        for (int i12 = 0; i12 < iB; i12++) {
            byteBufferJ3.get(bArr2, 0, Math.min(iK, byteBufferJ3.remaining()));
            byteBufferJ2.get(bArr3, 0, Math.min(iK2, byteBufferJ2.remaining()));
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < iC2; i15++) {
                int i16 = iC + 1;
                bArr[iC] = bArr2[i13];
                iC += 2;
                bArr[i16] = bArr3[i14];
                i13 += iL;
                i14 += iL2;
            }
        }
        return bArr;
    }
}
