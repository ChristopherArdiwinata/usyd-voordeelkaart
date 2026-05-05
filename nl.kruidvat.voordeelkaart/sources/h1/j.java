package h1;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.camera.core.ImageCaptureException;
import java.io.ByteArrayOutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: Bitmap2JpegBytes.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements r1.a0<b, r1.b0<byte[]>> {

    /* JADX INFO: compiled from: Bitmap2JpegBytes.java */
    private static class a {
        static boolean a(Bitmap bitmap) {
            return bitmap.hasGainmap();
        }
    }

    /* JADX INFO: compiled from: Bitmap2JpegBytes.java */
    public static abstract class b {
        public static b c(r1.b0<Bitmap> b0Var, int i11) {
            return new h1.a(b0Var, i11);
        }

        abstract int a();

        abstract r1.b0<Bitmap> b();
    }

    private static int b(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 34 || !a.a(bitmap)) ? 256 : 4101;
    }

    @Override // r1.a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r1.b0<byte[]> apply(b bVar) throws ImageCaptureException {
        r1.b0<Bitmap> b0VarB = bVar.b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b0VarB.c().compress(Bitmap.CompressFormat.JPEG, bVar.a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        j1.f fVarD = b0VarB.d();
        Objects.requireNonNull(fVarD);
        return r1.b0.m(byteArray, fVarD, b(b0VarB.c()), b0VarB.h(), b0VarB.b(), b0VarB.f(), b0VarB.g(), b0VarB.a());
    }
}
