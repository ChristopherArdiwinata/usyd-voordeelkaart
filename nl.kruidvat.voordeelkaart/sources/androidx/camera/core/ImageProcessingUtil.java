package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.e;
import androidx.camera.core.o;
import b1.y0;
import i1.g1;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ImageProcessingUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f3822a;

    private static class a extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final o.a[] f3823d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f3824e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f3825f;

        /* JADX INFO: renamed from: androidx.camera.core.ImageProcessingUtil$a$a, reason: collision with other inner class name */
        class C0033a implements o.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f3826a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ByteBuffer f3827b;

            C0033a(int i11, ByteBuffer byteBuffer) {
                this.f3826a = i11;
                this.f3827b = byteBuffer;
            }

            @Override // androidx.camera.core.o.a
            public ByteBuffer j() {
                return this.f3827b;
            }

            @Override // androidx.camera.core.o.a
            public int k() {
                return this.f3826a;
            }

            @Override // androidx.camera.core.o.a
            public int l() {
                return 1;
            }
        }

        a(o oVar, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i11, int i12, int i13) {
            super(oVar);
            this.f3823d = g(byteBuffer, byteBuffer2, byteBuffer3, i11);
            this.f3824e = i11;
            this.f3825f = i12;
        }

        private o.a[] g(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i11) {
            return new o.a[]{new C0033a(i11, byteBuffer), new b(byteBuffer2, i11), new b(byteBuffer3, i11)};
        }

        @Override // androidx.camera.core.e, androidx.camera.core.o
        public o.a[] O0() {
            return this.f3823d;
        }

        @Override // androidx.camera.core.e, androidx.camera.core.o
        public int b() {
            return this.f3825f;
        }

        @Override // androidx.camera.core.e, androidx.camera.core.o
        public int c() {
            return this.f3824e;
        }
    }

    private static class b implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f3829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3830b;

        b(ByteBuffer byteBuffer, int i11) {
            this.f3829a = byteBuffer;
            this.f3830b = i11;
        }

        @Override // androidx.camera.core.o.a
        public ByteBuffer j() {
            return this.f3829a;
        }

        @Override // androidx.camera.core.o.a
        public int k() {
            return this.f3830b;
        }

        @Override // androidx.camera.core.o.a
        public int l() {
            return 2;
        }
    }

    enum c {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    private ImageProcessingUtil() {
    }

    public static /* synthetic */ void a(o oVar, o oVar2, o oVar3) {
        if (oVar == null || oVar2 == null) {
            return;
        }
        oVar2.close();
    }

    public static /* synthetic */ void b(o oVar, o oVar2, o oVar3) {
        if (oVar == null || oVar2 == null) {
            return;
        }
        oVar2.close();
    }

    public static boolean c(o oVar) {
        if (!m(oVar)) {
            y0.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        }
        if (d(oVar) != c.ERROR_CONVERSION) {
            return true;
        }
        y0.c("ImageProcessingUtil", "One pixel shift for YUV failure");
        return false;
    }

    private static c d(o oVar) {
        int iC = oVar.c();
        int iB = oVar.b();
        int iK = oVar.O0()[0].k();
        int iK2 = oVar.O0()[1].k();
        int iK3 = oVar.O0()[2].k();
        int iL = oVar.O0()[0].l();
        int iL2 = oVar.O0()[1].l();
        return nativeShiftPixel(oVar.O0()[0].j(), iK, oVar.O0()[1].j(), iK2, oVar.O0()[2].j(), iK3, iL, iL2, iC, iB, iL, iL2, iL2) != 0 ? c.ERROR_CONVERSION : c.SUCCESS;
    }

    public static o e(g1 g1Var, byte[] bArr) {
        n7.g.a(g1Var.e() == 256);
        n7.g.g(bArr);
        Surface surface = g1Var.getSurface();
        n7.g.g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            y0.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        o oVarA = g1Var.a();
        if (oVarA == null) {
            y0.c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return oVarA;
    }

    public static Bitmap f(o oVar) {
        if (oVar.getFormat() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int iC = oVar.c();
        int iB = oVar.b();
        int iK = oVar.O0()[0].k();
        int iK2 = oVar.O0()[1].k();
        int iK3 = oVar.O0()[2].k();
        int iL = oVar.O0()[0].l();
        int iL2 = oVar.O0()[1].l();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(oVar.c(), oVar.b(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(oVar.O0()[0].j(), iK, oVar.O0()[1].j(), iK2, oVar.O0()[2].j(), iK3, iL, iL2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), iC, iB) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static o g(final o oVar, g1 g1Var, ByteBuffer byteBuffer, int i11, boolean z11) {
        if (!m(oVar)) {
            y0.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!l(i11)) {
            y0.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (h(oVar, g1Var.getSurface(), byteBuffer, i11, z11) == c.ERROR_CONVERSION) {
            y0.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            y0.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(f3822a)));
            f3822a++;
        }
        final o oVarA = g1Var.a();
        if (oVarA == null) {
            y0.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        t tVar = new t(oVarA);
        tVar.e(new e.a() { // from class: b1.s0
            @Override // androidx.camera.core.e.a
            public final void d(androidx.camera.core.o oVar2) {
                ImageProcessingUtil.b(oVarA, oVar, oVar2);
            }
        });
        return tVar;
    }

    private static c h(o oVar, Surface surface, ByteBuffer byteBuffer, int i11, boolean z11) {
        int iC = oVar.c();
        int iB = oVar.b();
        int iK = oVar.O0()[0].k();
        int iK2 = oVar.O0()[1].k();
        int iK3 = oVar.O0()[2].k();
        int iL = oVar.O0()[0].l();
        int iL2 = oVar.O0()[1].l();
        return nativeConvertAndroid420ToABGR(oVar.O0()[0].j(), iK, oVar.O0()[1].j(), iK2, oVar.O0()[2].j(), iK3, iL, iL2, surface, byteBuffer, iC, iB, z11 ? iL : 0, z11 ? iL2 : 0, z11 ? iL2 : 0, i11) != 0 ? c.ERROR_CONVERSION : c.SUCCESS;
    }

    public static void i(Bitmap bitmap, ByteBuffer byteBuffer, int i11) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i11, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void j(Bitmap bitmap, ByteBuffer byteBuffer, int i11) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i11, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean k(o oVar) {
        return oVar.O0().length == 3 && oVar.O0()[1].l() == 2 && nativeGetYUVImageVUOff(oVar.O0()[2].j(), oVar.O0()[1].j()) == -1;
    }

    private static boolean l(int i11) {
        return i11 == 0 || i11 == 90 || i11 == 180 || i11 == 270;
    }

    private static boolean m(o oVar) {
        return oVar.getFormat() == 35 && oVar.O0().length == 3;
    }

    public static o n(o oVar, g1 g1Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i11) {
        final o oVar2;
        c cVarP;
        if (!m(oVar)) {
            y0.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!l(i11)) {
            y0.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        c cVar = c.ERROR_CONVERSION;
        if (i11 > 0) {
            oVar2 = oVar;
            cVarP = p(oVar2, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i11);
        } else {
            oVar2 = oVar;
            cVarP = cVar;
        }
        if (cVarP == cVar) {
            y0.c("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final o oVarA = g1Var.a();
        if (oVarA == null) {
            y0.c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        t tVar = new t(oVarA);
        tVar.e(new e.a() { // from class: b1.t0
            @Override // androidx.camera.core.e.a
            public final void d(androidx.camera.core.o oVar3) {
                ImageProcessingUtil.a(oVarA, oVar2, oVar3);
            }
        });
        return tVar;
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, int i12, ByteBuffer byteBuffer3, int i13, int i14, int i15, Surface surface, ByteBuffer byteBuffer4, int i16, int i17, int i18, int i19, int i21, int i22);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, int i12, ByteBuffer byteBuffer3, int i13, int i14, int i15, Bitmap bitmap, int i16, int i17, int i18);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i11, int i12, int i13, int i14, boolean z11);

    public static native int nativeGetYUVImageVUOff(ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    public static native ByteBuffer nativeNewDirectByteBuffer(ByteBuffer byteBuffer, int i11, int i12);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, int i12, ByteBuffer byteBuffer3, int i13, int i14, ByteBuffer byteBuffer4, int i15, int i16, ByteBuffer byteBuffer5, int i17, int i18, ByteBuffer byteBuffer6, int i19, int i21, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i22, int i23, int i24);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, int i12, ByteBuffer byteBuffer3, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);

    public static o o(o oVar, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, int i11) {
        if (!m(oVar)) {
            y0.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!l(i11)) {
            y0.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i11 == 0 && k(oVar)) {
            return null;
        }
        int i12 = i11 % 180;
        int iC = i12 == 0 ? oVar.c() : oVar.b();
        int iB = i12 == 0 ? oVar.b() : oVar.c();
        ByteBuffer byteBufferNativeNewDirectByteBuffer = nativeNewDirectByteBuffer(byteBuffer5, 1, byteBuffer5.capacity());
        int i13 = iB;
        if (nativeRotateYUV(oVar.O0()[0].j(), oVar.O0()[0].k(), oVar.O0()[1].j(), oVar.O0()[1].k(), oVar.O0()[2].j(), oVar.O0()[2].k(), oVar.O0()[2].l(), byteBuffer4, iC, 1, byteBufferNativeNewDirectByteBuffer, iC, 2, byteBuffer5, iC, 2, byteBuffer, byteBuffer2, byteBuffer3, oVar.c(), oVar.b(), i11) == 0) {
            return new t(new a(oVar, byteBuffer4, byteBufferNativeNewDirectByteBuffer, byteBuffer5, iC, i13, i11));
        }
        y0.c("ImageProcessingUtil", "rotate YUV failure");
        return null;
    }

    private static c p(o oVar, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i11) {
        int iC = oVar.c();
        int iB = oVar.b();
        int iK = oVar.O0()[0].k();
        int iK2 = oVar.O0()[1].k();
        int iK3 = oVar.O0()[2].k();
        int iL = oVar.O0()[1].l();
        Image imageB = n1.a.b(imageWriter);
        if (imageB == null) {
            return c.ERROR_CONVERSION;
        }
        if (nativeRotateYUV(oVar.O0()[0].j(), iK, oVar.O0()[1].j(), iK2, oVar.O0()[2].j(), iK3, iL, imageB.getPlanes()[0].getBuffer(), imageB.getPlanes()[0].getRowStride(), imageB.getPlanes()[0].getPixelStride(), imageB.getPlanes()[1].getBuffer(), imageB.getPlanes()[1].getRowStride(), imageB.getPlanes()[1].getPixelStride(), imageB.getPlanes()[2].getBuffer(), imageB.getPlanes()[2].getRowStride(), imageB.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, iC, iB, i11) != 0) {
            return c.ERROR_CONVERSION;
        }
        n1.a.d(imageWriter, imageB);
        return c.SUCCESS;
    }

    public static boolean q(Surface surface, byte[] bArr) {
        n7.g.g(bArr);
        n7.g.g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        y0.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }
}
