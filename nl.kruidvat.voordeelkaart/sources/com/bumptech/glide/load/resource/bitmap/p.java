package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.y;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: Downsampler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final jn.f<jn.b> f14354f = jn.f.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", jn.b.DEFAULT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final jn.f<jn.h> f14355g = jn.f.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public static final jn.f<l> f14356h = l.f14352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final jn.f<Boolean> f14357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final jn.f<Boolean> f14358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Set<String> f14359k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b f14360l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set<ImageHeaderParser.ImageType> f14361m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Queue<BitmapFactory.Options> f14362n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mn.d f14363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DisplayMetrics f14364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mn.b f14365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ImageHeaderParser> f14366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x f14367e = x.b();

    /* JADX INFO: compiled from: Downsampler.java */
    public interface b {
        void a(mn.d dVar, Bitmap bitmap) throws IOException;

        void b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f14357i = jn.f.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f14358j = jn.f.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f14359k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f14360l = new a();
        f14361m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f14362n = fo.l.g(0);
    }

    public p(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, mn.d dVar, mn.b bVar) {
        this.f14366d = list;
        this.f14364b = (DisplayMetrics) fo.k.e(displayMetrics);
        this.f14363a = (mn.d) fo.k.e(dVar);
        this.f14365c = (mn.b) fo.k.e(bVar);
    }

    private static int a(double d11) {
        int iL = l(d11);
        int iX = x(((double) iL) * d11);
        return x((d11 / ((double) (iX / iL))) * ((double) iX));
    }

    private void b(y yVar, jn.b bVar, boolean z11, boolean z12, BitmapFactory.Options options, int i11, int i12) {
        boolean zHasAlpha;
        if (this.f14367e.g(i11, i12, options, z11, z12)) {
            return;
        }
        if (bVar == jn.b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = yVar.e().hasAlpha();
        } catch (IOException e11) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + bVar, e11);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, y yVar, b bVar, mn.d dVar, l lVar, int i11, int i12, int i13, int i14, int i15, BitmapFactory.Options options) throws IOException {
        int i16;
        int i17;
        int i18;
        int iFloor;
        int iFloor2;
        if (i12 <= 0 || i13 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i14 + "x" + i15 + "]");
                return;
            }
            return;
        }
        if (r(i11)) {
            i17 = i12;
            i16 = i13;
        } else {
            i16 = i12;
            i17 = i13;
        }
        float fB = lVar.b(i16, i17, i14, i15);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + lVar + ", source: [" + i12 + "x" + i13 + "], target: [" + i14 + "x" + i15 + "]");
        }
        l.g gVarA = lVar.a(i16, i17, i14, i15);
        if (gVarA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f11 = i16;
        float f12 = i17;
        int i19 = i16;
        int i21 = i17;
        int iX = i19 / x(fB * f11);
        int iX2 = i21 / x(fB * f12);
        l.g gVar = l.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarA == gVar ? Math.max(iX, iX2) : Math.min(iX, iX2)));
        if (gVarA == gVar && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            i18 = 0;
            iFloor = (int) Math.ceil(f11 / fMin);
            iFloor2 = (int) Math.ceil(f12 / fMin);
            int i22 = iMax / 8;
            if (i22 > 0) {
                iFloor /= i22;
                iFloor2 /= i22;
            }
        } else {
            i18 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f13 = iMax;
                iFloor = (int) Math.floor(f11 / f13);
                iFloor2 = (int) Math.floor(f12 / f13);
            } else if (imageType.isWebp()) {
                float f14 = iMax;
                iFloor = Math.round(f11 / f14);
                iFloor2 = Math.round(f12 / f14);
            } else if (i19 % iMax == 0 && i21 % iMax == 0) {
                iFloor = i19 / iMax;
                iFloor2 = i21 / iMax;
            } else {
                int[] iArrM = m(yVar, options, bVar, dVar);
                iFloor = iArrM[0];
                iFloor2 = iArrM[1];
            }
        }
        double dB = lVar.b(iFloor, iFloor2, i14, i15);
        options.inTargetDensity = a(dB);
        options.inDensity = l(dB);
        if (s(options)) {
            options.inScaled = true;
        } else {
            int i23 = i18;
            options.inTargetDensity = i23;
            options.inDensity = i23;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i12 + "x" + i13 + "], degreesToRotate: " + i11 + ", target: [" + i14 + "x" + i15 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + fB + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dB + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    private ln.c<Bitmap> e(y yVar, int i11, int i12, jn.g gVar, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.f14365c.c(WXMediaMessage.THUMB_LENGTH_LIMIT, byte[].class);
        BitmapFactory.Options optionsK = k();
        optionsK.inTempStorage = bArr;
        jn.b bVar2 = (jn.b) gVar.c(f14354f);
        jn.h hVar = (jn.h) gVar.c(f14355g);
        l lVar = (l) gVar.c(l.f14352h);
        boolean zBooleanValue = ((Boolean) gVar.c(f14357i)).booleanValue();
        jn.f<Boolean> fVar = f14358j;
        try {
            return f.f(h(yVar, optionsK, lVar, bVar2, hVar, gVar.c(fVar) != null && ((Boolean) gVar.c(fVar)).booleanValue(), i11, i12, zBooleanValue, bVar), this.f14363a);
        } finally {
            v(optionsK);
            this.f14365c.put(bArr);
        }
    }

    private Bitmap h(y yVar, BitmapFactory.Options options, l lVar, jn.b bVar, jn.h hVar, boolean z11, int i11, int i12, boolean z12, b bVar2) throws IOException {
        int i13;
        String str;
        ColorSpace colorSpace;
        int i14;
        long jB = fo.g.b();
        int[] iArrM = m(yVar, options, bVar2, this.f14363a);
        int i15 = iArrM[0];
        int i16 = iArrM[1];
        String str2 = options.outMimeType;
        boolean z13 = (i15 == -1 || i16 == -1) ? false : z11;
        int iD = yVar.d();
        int i17 = g0.i(iD);
        boolean zL = g0.l(iD);
        int i18 = i11;
        if (i18 != Integer.MIN_VALUE) {
            i13 = i12;
        } else if (r(i17)) {
            i13 = i12;
            i18 = i16;
        } else {
            i13 = i12;
            i18 = i15;
        }
        if (i13 == Integer.MIN_VALUE) {
            i13 = r(i17) ? i15 : i16;
        }
        ImageHeaderParser.ImageType imageTypeE = yVar.e();
        c(imageTypeE, yVar, bVar2, this.f14363a, lVar, i17, i15, i16, i18, i13, options);
        int i19 = i18;
        int i21 = i13;
        b(yVar, bVar, z13, zL, options, i19, i21);
        int i22 = Build.VERSION.SDK_INT;
        if (z(imageTypeE)) {
            if (i15 < 0 || i16 < 0 || !z12) {
                float f11 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i23 = options.inSampleSize;
                float f12 = i23;
                int iCeil = (int) Math.ceil(i15 / f12);
                int iCeil2 = (int) Math.ceil(i16 / f12);
                int iRound = Math.round(iCeil * f11);
                int iRound2 = Math.round(iCeil2 * f11);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Calculated target [");
                    sb2.append(iRound);
                    sb2.append("x");
                    sb2.append(iRound2);
                    i14 = iRound;
                    sb2.append("] for source [");
                    sb2.append(i15);
                    sb2.append("x");
                    sb2.append(i16);
                    sb2.append("], sampleSize: ");
                    sb2.append(i23);
                    sb2.append(", targetDensity: ");
                    sb2.append(options.inTargetDensity);
                    sb2.append(", density: ");
                    sb2.append(options.inDensity);
                    sb2.append(", density multiplier: ");
                    sb2.append(f11);
                    Log.v(str, sb2.toString());
                } else {
                    i14 = iRound;
                }
                i19 = i14;
                i21 = iRound2;
            } else {
                str = "Downsampler";
            }
            if (i19 > 0 && i21 > 0) {
                y(options, this.f14363a, i19, i21);
            }
        } else {
            str = "Downsampler";
        }
        if (hVar != null) {
            if (i22 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((hVar == jn.h.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i22 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapI = i(yVar, options, bVar2, this.f14363a);
        bVar2.a(this.f14363a, bitmapI);
        if (Log.isLoggable(str, 2)) {
            t(i15, i16, str2, options, bitmapI, i11, i12, jB);
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.f14364b.densityDpi);
        Bitmap bitmapM = g0.m(this.f14363a, bitmapI, iD);
        if (!bitmapI.equals(bitmapM)) {
            this.f14363a.c(bitmapI);
        }
        return bitmapM;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Bitmap i(com.bumptech.glide.load.resource.bitmap.y r5, android.graphics.BitmapFactory.Options r6, com.bumptech.glide.load.resource.bitmap.p.b r7, mn.d r8) throws java.io.IOException {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.b()
            r5.c()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = com.bumptech.glide.load.resource.bitmap.g0.h()
            r4.lock()
            android.graphics.Bitmap r5 = r5.a(r6)     // Catch: java.lang.IllegalArgumentException -> L25 java.lang.Throwable -> L47
        L1d:
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.g0.h()
            r6.unlock()
            return r5
        L25:
            r4 = move-exception
            java.io.IOException r1 = u(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L47
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L36
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L47
        L36:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L46
            r8.c(r0)     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            r0 = 0
            r6.inBitmap = r0     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            android.graphics.Bitmap r5 = i(r5, r6, r7, r8)     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            goto L1d
        L45:
            throw r1     // Catch: java.lang.Throwable -> L47
        L46:
            throw r1     // Catch: java.lang.Throwable -> L47
        L47:
            r5 = move-exception
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.g0.h()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.p.i(com.bumptech.glide.load.resource.bitmap.y, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.p$b, mn.d):android.graphics.Bitmap");
    }

    private static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = f14362n;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            w(optionsPoll);
        }
        return optionsPoll;
    }

    private static int l(double d11) {
        if (d11 > 1.0d) {
            d11 = 1.0d / d11;
        }
        return (int) Math.round(d11 * 2.147483647E9d);
    }

    private static int[] m(y yVar, BitmapFactory.Options options, b bVar, mn.d dVar) throws IOException {
        options.inJustDecodeBounds = true;
        i(yVar, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    private static boolean r(int i11) {
        return i11 == 90 || i11 == 270;
    }

    private static boolean s(BitmapFactory.Options options) {
        int i11;
        int i12 = options.inTargetDensity;
        return i12 > 0 && (i11 = options.inDensity) > 0 && i12 != i11;
    }

    private static void t(int i11, int i12, String str, BitmapFactory.Options options, Bitmap bitmap, int i13, int i14, long j11) {
        Log.v("Downsampler", "Decoded " + j(bitmap) + " from [" + i11 + "x" + i12 + "] " + str + " with inBitmap " + n(options) + " for [" + i13 + "x" + i14 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + fo.g.a(j11));
    }

    private static IOException u(IllegalArgumentException illegalArgumentException, int i11, int i12, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i11 + ", outHeight: " + i12 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    private static void v(BitmapFactory.Options options) {
        w(options);
        Queue<BitmapFactory.Options> queue = f14362n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int x(double d11) {
        return (int) (d11 + 0.5d);
    }

    private static void y(BitmapFactory.Options options, mn.d dVar, int i11, int i12) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = dVar.e(i11, i12, config);
    }

    private boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public ln.c<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i11, int i12, jn.g gVar) throws IOException {
        return e(new y.c(parcelFileDescriptor, this.f14366d, this.f14365c), i11, i12, gVar, f14360l);
    }

    public ln.c<Bitmap> f(InputStream inputStream, int i11, int i12, jn.g gVar, b bVar) throws IOException {
        return e(new y.b(inputStream, this.f14366d, this.f14365c), i11, i12, gVar, bVar);
    }

    public ln.c<Bitmap> g(ByteBuffer byteBuffer, int i11, int i12, jn.g gVar) throws IOException {
        return e(new y.a(byteBuffer, this.f14366d, this.f14365c), i11, i12, gVar, f14360l);
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.c();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    /* JADX INFO: compiled from: Downsampler.java */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void a(mn.d dVar, Bitmap bitmap) {
        }
    }
}
