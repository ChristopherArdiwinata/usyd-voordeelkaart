package wx;

import android.graphics.Point;
import android.graphics.Rect;
import br.zh;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements vx.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zh f84958a;

    public o(zh zhVar) {
        this.f84958a = zhVar;
    }

    @Override // vx.a
    public final String a() {
        return this.f84958a.f11388b;
    }

    @Override // vx.a
    public final int b() {
        return this.f84958a.f11390d;
    }

    @Override // vx.a
    public final Point[] c() {
        return this.f84958a.f11391e;
    }

    @Override // vx.a
    public final Rect f() {
        zh zhVar = this.f84958a;
        if (zhVar.f11391e == null) {
            return null;
        }
        int i11 = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = zhVar.f11391e;
            if (i11 >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i11];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i11++;
        }
    }

    @Override // vx.a
    public final int getFormat() {
        return this.f84958a.f11387a;
    }
}
