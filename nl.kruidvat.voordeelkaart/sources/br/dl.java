package br;

import android.graphics.Point;
import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class dl {
    public static dl f(@NonNull Iterable iterable, int i11, int i12, float f11) {
        Iterator it = iterable.iterator();
        int iMax = 0;
        int iMin = i11;
        int iMin2 = i12;
        int iMax2 = 0;
        while (it.hasNext()) {
            Point point = (Point) it.next();
            iMin = Math.min(iMin, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax = Math.max(iMax, point.x);
            iMax2 = Math.max(iMax2, point.y);
        }
        float f12 = i11;
        float f13 = i12;
        return new bl((iMin + 0.0f) / f12, (iMin2 + 0.0f) / f13, (iMax + 0.0f) / f12, (iMax2 + 0.0f) / f13, 0.0f);
    }

    abstract float a();

    abstract float b();

    abstract float c();

    abstract float d();

    abstract float e();
}
