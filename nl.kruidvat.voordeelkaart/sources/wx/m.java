package wx;

import android.graphics.Point;
import android.graphics.Rect;
import br.sl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements vx.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sl f84949a;

    public m(sl slVar) {
        this.f84949a = slVar;
    }

    @Override // vx.a
    public final String a() {
        return this.f84949a.i();
    }

    @Override // vx.a
    public final int b() {
        return this.f84949a.g();
    }

    @Override // vx.a
    public final Point[] c() {
        return this.f84949a.w();
    }

    @Override // vx.a
    public final Rect f() {
        Point[] pointArrW = this.f84949a.w();
        if (pointArrW == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : pointArrW) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // vx.a
    public final int getFormat() {
        return this.f84949a.f();
    }
}
