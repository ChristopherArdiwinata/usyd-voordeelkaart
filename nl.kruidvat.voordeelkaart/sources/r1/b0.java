package r1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.internal.utils.ImageUtil;

/* JADX INFO: compiled from: Packet.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0<T> {
    public static b0<Bitmap> j(Bitmap bitmap, j1.f fVar, Rect rect, int i11, Matrix matrix, i1.v vVar) {
        return new b(bitmap, fVar, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i11, matrix, vVar);
    }

    public static b0<androidx.camera.core.o> k(androidx.camera.core.o oVar, j1.f fVar, Rect rect, int i11, Matrix matrix, i1.v vVar) {
        return l(oVar, fVar, new Size(oVar.c(), oVar.b()), rect, i11, matrix, vVar);
    }

    public static b0<androidx.camera.core.o> l(androidx.camera.core.o oVar, j1.f fVar, Size size, Rect rect, int i11, Matrix matrix, i1.v vVar) {
        if (ImageUtil.h(oVar.getFormat())) {
            n7.g.h(fVar, "JPEG image must have Exif.");
        }
        return new b(oVar, fVar, oVar.getFormat(), size, rect, i11, matrix, vVar);
    }

    public static b0<byte[]> m(byte[] bArr, j1.f fVar, int i11, Size size, Rect rect, int i12, Matrix matrix, i1.v vVar) {
        return new b(bArr, fVar, i11, size, rect, i12, matrix, vVar);
    }

    public abstract i1.v a();

    public abstract Rect b();

    public abstract T c();

    public abstract j1.f d();

    public abstract int e();

    public abstract int f();

    public abstract Matrix g();

    public abstract Size h();

    public boolean i() {
        return j1.w.h(b(), h());
    }
}
