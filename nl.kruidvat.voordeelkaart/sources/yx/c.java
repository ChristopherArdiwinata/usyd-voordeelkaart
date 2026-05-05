package yx;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.os.Build;
import androidx.annotation.NonNull;
import com.adyen.threeds2.R;
import com.google.mlkit.common.MlKitException;
import java.nio.ByteBuffer;
import kq.q;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f91233a = new c();

    private c() {
    }

    @NonNull
    public static ByteBuffer a(@NonNull ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return byteBuffer;
        }
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        return ByteBuffer.wrap(bArr);
    }

    @NonNull
    public static c d() {
        return f91233a;
    }

    @NonNull
    public static ByteBuffer f(@NonNull ByteBuffer byteBuffer, boolean z11) {
        int i11;
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        int i12 = iLimit / 6;
        ByteBuffer byteBufferAllocate = z11 ? ByteBuffer.allocate(iLimit) : ByteBuffer.allocateDirect(iLimit);
        int i13 = 0;
        while (true) {
            i11 = i12 * 4;
            if (i13 >= i11) {
                break;
            }
            byteBufferAllocate.put(i13, byteBuffer.get(i13));
            i13++;
        }
        for (int i14 = 0; i14 < i12 + i12; i14++) {
            byteBufferAllocate.put(i11 + i14, byteBuffer.get(((i14 % 2) * i12) + i11 + (i14 / 2)));
        }
        return byteBufferAllocate;
    }

    @NonNull
    public static Bitmap g(@NonNull Bitmap bitmap, int i11, int i12, int i13) {
        if (i11 == 0) {
            return Bitmap.createBitmap(bitmap, 0, 0, i12, i13);
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i11);
        return Bitmap.createBitmap(bitmap, 0, 0, i12, i13, matrix, true);
    }

    private static final void h(Image.Plane plane, int i11, int i12, byte[] bArr, int i13, int i14) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int iLimit = ((buffer.limit() + plane.getRowStride()) - 1) / plane.getRowStride();
        if (iLimit == 0) {
            return;
        }
        int i15 = i11 / (i12 / iLimit);
        int rowStride = 0;
        for (int i16 = 0; i16 < iLimit; i16++) {
            int pixelStride = rowStride;
            for (int i17 = 0; i17 < i15; i17++) {
                bArr[i13] = buffer.get(pixelStride);
                i13 += i14;
                pixelStride += plane.getPixelStride();
            }
            rowStride += plane.getRowStride();
        }
    }

    @NonNull
    public Bitmap b(@NonNull Image image, int i11) {
        q.b(image.getFormat() == 256, "Only JPEG is supported now");
        Image.Plane[] planes = image.getPlanes();
        if (planes == null || planes.length != 1) {
            throw new IllegalArgumentException("Unexpected image format, JPEG should have exactly 1 image plane");
        }
        ByteBuffer buffer = planes[0].getBuffer();
        buffer.rewind();
        int iRemaining = buffer.remaining();
        byte[] bArr = new byte[iRemaining];
        buffer.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining);
        return g(bitmapDecodeByteArray, i11, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
    }

    @NonNull
    public ByteBuffer c(@NonNull xx.a aVar, boolean z11) throws MlKitException {
        int iE = aVar.e();
        if (iE != -1) {
            if (iE == 17) {
                return z11 ? a((ByteBuffer) q.l(aVar.c())) : (ByteBuffer) q.l(aVar.c());
            }
            if (iE == 35) {
                return e((Image.Plane[]) q.l(aVar.h()), aVar.j(), aVar.f());
            }
            if (iE == 842094169) {
                return f((ByteBuffer) q.l(aVar.c()), z11);
            }
            throw new MlKitException("Unsupported image format", 13);
        }
        Bitmap bitmapCopy = (Bitmap) q.l(aVar.b());
        if (Build.VERSION.SDK_INT >= 26 && bitmapCopy.getConfig() == Bitmap.Config.HARDWARE) {
            bitmapCopy = bitmapCopy.copy(Bitmap.Config.ARGB_8888, bitmapCopy.isMutable());
        }
        Bitmap bitmap = bitmapCopy;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width * height;
        int[] iArr = new int[i11];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int iCeil = (int) Math.ceil(((double) height) / 2.0d);
        int iCeil2 = ((iCeil + iCeil) * ((int) Math.ceil(((double) width) / 2.0d))) + i11;
        ByteBuffer byteBufferAllocate = z11 ? ByteBuffer.allocate(iCeil2) : ByteBuffer.allocateDirect(iCeil2);
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < height; i14++) {
            int i15 = 0;
            while (i15 < width) {
                int i16 = iArr[i13];
                int i17 = i16 >> 16;
                int i18 = i16 >> 8;
                int i19 = i16 & 255;
                int i21 = i12 + 1;
                int i22 = i17 & 255;
                int i23 = i18 & 255;
                byteBufferAllocate.put(i12, (byte) Math.min(255, (((((i22 * 66) + (i23 * 129)) + (i19 * 25)) + 128) >> 8) + 16));
                if (i14 % 2 == 0 && i13 % 2 == 0) {
                    int i24 = ((((i22 * R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) - (i23 * 94)) - (i19 * 18)) + 128) >> 8;
                    int i25 = (((((i22 * (-38)) - (i23 * 74)) + (i19 * R.styleable.AppCompatTheme_toolbarNavigationButtonStyle)) + 128) >> 8) + 128;
                    int i26 = i11 + 1;
                    byteBufferAllocate.put(i11, (byte) Math.min(255, i24 + 128));
                    i11 += 2;
                    byteBufferAllocate.put(i26, (byte) Math.min(255, i25));
                }
                i13++;
                i15++;
                i12 = i21;
            }
        }
        return byteBufferAllocate;
    }

    @NonNull
    public ByteBuffer e(@NonNull Image.Plane[] planeArr, int i11, int i12) {
        int i13 = i11 * i12;
        int i14 = i13 / 4;
        byte[] bArr = new byte[i14 + i14 + i13];
        ByteBuffer buffer = planeArr[1].getBuffer();
        ByteBuffer buffer2 = planeArr[2].getBuffer();
        int iPosition = buffer2.position();
        int iLimit = buffer.limit();
        buffer2.position(iPosition + 1);
        buffer.limit(iLimit - 1);
        int i15 = (i13 + i13) / 4;
        boolean z11 = buffer2.remaining() == i15 + (-2) && buffer2.compareTo(buffer) == 0;
        buffer2.position(iPosition);
        buffer.limit(iLimit);
        if (z11) {
            planeArr[0].getBuffer().get(bArr, 0, i13);
            ByteBuffer buffer3 = planeArr[1].getBuffer();
            planeArr[2].getBuffer().get(bArr, i13, 1);
            buffer3.get(bArr, i13 + 1, i15 - 1);
        } else {
            h(planeArr[0], i11, i12, bArr, 0, 1);
            h(planeArr[1], i11, i12, bArr, i13 + 1, 2);
            h(planeArr[2], i11, i12, bArr, i13, 2);
        }
        return ByteBuffer.wrap(bArr);
    }
}
