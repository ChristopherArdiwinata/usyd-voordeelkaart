package com.modiface.mfecommon.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20775a = "MFEGeneralUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Runnable f20776b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f20777c = 4096;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char f20778d = '.';

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char f20779e = '/';

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char f20780f = '\\';

    public static boolean a() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    public static void a(Runnable runnable) {
        if (a()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static boolean a(Bitmap bitmap) {
        return bitmap == null || bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || bitmap.getConfig() != Bitmap.Config.ARGB_8888;
    }

    public static Bitmap a(int i11, int i12, Bitmap.Config config) {
        if (config == null) {
            Log.w(f20775a, "Bitmap config is null. Setting it to default ARGB_8888");
            config = Bitmap.Config.ARGB_8888;
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("width must be > 0: given " + i11);
        }
        if (i12 > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, config);
            if (bitmapCreateBitmap != null) {
                return bitmapCreateBitmap;
            }
            throw new OutOfMemoryError("Echoing silent out of memory error");
        }
        throw new IllegalArgumentException("height must be > 0: given " + i12);
    }

    public static int a(Context context, int i11) {
        return Math.round(i11 * (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public static RectF a(float f11, float f12, float f13, float f14) {
        if (Math.round(f11) <= 0 || Math.round(f12) <= 0 || Math.round(f13) <= 0 || Math.round(f14) <= 0) {
            return new RectF();
        }
        float f15 = f13 / f14;
        if (f11 / f12 >= f15) {
            float f16 = f15 * f12;
            float f17 = (f11 - f16) / 2.0f;
            return new RectF(f17, 0.0f, f16 + f17, f12);
        }
        float f18 = f11 / f15;
        float f19 = (f12 - f18) / 2.0f;
        return new RectF(0.0f, f19, f11, f18 + f19);
    }

    public static Rect a(int i11, int i12, int i13, int i14) {
        if (i11 <= 0 || i12 <= 0 || i13 <= 0 || i14 <= 0) {
            return new Rect();
        }
        float f11 = i11 / i12;
        float f12 = i13;
        float f13 = i14;
        if (f11 >= f12 / f13) {
            int iRound = Math.round(f12 / f11);
            int i15 = (i14 - iRound) / 2;
            return new Rect(0, i15, i13, iRound + i15);
        }
        int iRound2 = Math.round(f13 * f11);
        int i16 = (i13 - iRound2) / 2;
        return new Rect(i16, 0, iRound2 + i16, i14);
    }

    public static float[] a(RectF rectF, int i11, int i12) {
        if (i11 > 0 && i12 > 0) {
            float f11 = i11;
            float f12 = rectF.left / f11;
            float f13 = i12;
            float f14 = rectF.top / f13;
            float f15 = rectF.right / f11;
            float f16 = rectF.bottom / f13;
            return new float[]{f12, f16, f15, f16, f12, f14, f15, f14};
        }
        throw new IllegalArgumentException("Cannot convert rect to texture coordinate when the width or height is less than or equal to zero");
    }

    public static float[] a(Rect rect, int i11, int i12) {
        if (i11 > 0 && i12 > 0) {
            float f11 = i11;
            float f12 = ((rect.left / f11) * 2.0f) - 1.0f;
            float f13 = i12;
            float f14 = ((rect.top / f13) * 2.0f) - 1.0f;
            float f15 = ((rect.right / f11) * 2.0f) - 1.0f;
            float f16 = ((rect.bottom / f13) * 2.0f) - 1.0f;
            return new float[]{f12, f14, f15, f14, f12, f16, f15, f16};
        }
        throw new IllegalArgumentException("Cannot convert rect to vertices when the width or height is less than or equal to zero");
    }

    public static String a(Exception exc) {
        String str = "";
        if (exc == null) {
            return "";
        }
        try {
            String string = exc.toString();
            if (string != null) {
                str = "" + string + "\n";
            }
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            exc.printStackTrace(printWriter);
            printWriter.flush();
            str = str + stringWriter.toString();
            printWriter.close();
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    public static boolean a(File file) {
        File[] fileArrListFiles;
        if (file == null) {
            return false;
        }
        try {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    a(file2);
                }
            }
            return file.delete();
        } catch (Exception unused) {
            return false;
        }
    }

    public static long a(@NonNull InputStream inputStream, @NonNull OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                return j11;
            }
            outputStream.write(bArr, 0, i11);
            j11 += (long) i11;
        }
    }

    public static void a(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        } catch (IOException unused) {
        }
    }

    public static void a(OutputStream outputStream) {
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
        } catch (IOException unused) {
        }
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return (iLastIndexOf >= 0 && str.lastIndexOf(47) <= iLastIndexOf && str.lastIndexOf(92) <= iLastIndexOf) ? str.substring(iLastIndexOf + 1) : "";
    }

    public static <T> T a(Future<T> future) {
        try {
            return future.get();
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }
}
