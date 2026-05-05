package ux;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import kq.q;
import yx.b;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vx.a f76596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f76597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Point[] f76598c;

    public a(@NonNull vx.a aVar, Matrix matrix) {
        this.f76596a = (vx.a) q.l(aVar);
        Rect rectF = aVar.f();
        if (rectF != null && matrix != null) {
            b.c(rectF, matrix);
        }
        this.f76597b = rectF;
        Point[] pointArrC = aVar.c();
        if (pointArrC != null && matrix != null) {
            b.b(pointArrC, matrix);
        }
        this.f76598c = pointArrC;
    }

    public Point[] a() {
        return this.f76598c;
    }

    public int b() {
        int format = this.f76596a.getFormat();
        if (format > 4096 || format == 0) {
            return -1;
        }
        return format;
    }

    public String c() {
        return this.f76596a.a();
    }

    public int d() {
        return this.f76596a.b();
    }
}
