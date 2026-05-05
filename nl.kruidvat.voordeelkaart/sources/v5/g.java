package v5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l6.o;
import l6.p;
import n5.f1;
import n5.h1;
import n5.j;
import n5.j0;
import n5.k;

/* JADX INFO: compiled from: ThrottledCallbacks.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ln5/j;", "node", "", "topLeft", "bottomRight", "Ll6/o;", "windowOffset", "screenOffset", "windowSize", "Lv4/k3;", "viewToWindowMatrix", "Lv5/e;", "a", "(Ln5/j;JJJJJ[F)Lv5/e;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final e a(j jVar, long j11, long j12, long j13, long j14, long j15, float[] fArr) {
        f1 f1VarL = k.l(jVar, h1.a(2));
        j0 j0VarQ = k.q(jVar);
        if (!j0VarQ.F()) {
            return null;
        }
        if (j0VarQ.y0() == f1VarL) {
            return new e(j11, j12, j13, j14, j15, fArr, jVar, null);
        }
        long jD = o.d(j11);
        long jE = u4.e.e((((long) Float.floatToRawIntBits(o.i(jD))) << 32) | (((long) Float.floatToRawIntBits(o.j(jD))) & 4294967295L));
        long jB = f1VarL.D().b();
        long jD2 = p.d(j0VarQ.y0().D().Z(f1VarL, jE));
        return new e(jD2, o.d((((long) (o.i(jD2) + ((int) (jB >> 32)))) << 32) | (((long) (o.j(jD2) + ((int) (jB & 4294967295L)))) & 4294967295L)), j13, j14, j15, fArr, jVar, null);
    }
}
