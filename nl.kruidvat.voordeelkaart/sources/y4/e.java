package y4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import v4.m3;

/* JADX INFO: compiled from: GraphicsLayer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lx4/f;", "Ly4/c;", "graphicsLayer", "Ll30/j0;", "a", "(Lx4/f;Ly4/c;)V", "Lv4/m3;", "outline", "b", "(Ly4/c;Lv4/m3;)V", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final void a(x4.f fVar, c cVar) {
        cVar.h(fVar.getDrawContext().e(), fVar.getDrawContext().getGraphicsLayer());
    }

    public static final void b(c cVar, m3 m3Var) {
        if (m3Var instanceof m3.b) {
            m3.b bVar = (m3.b) m3Var;
            long jE = u4.e.e((((long) Float.floatToRawIntBits(bVar.b().getLeft())) << 32) | (((long) Float.floatToRawIntBits(bVar.b().getTop())) & 4294967295L));
            u4.g gVarB = bVar.b();
            float right = gVarB.getRight() - gVarB.getLeft();
            u4.g gVarB2 = bVar.b();
            cVar.U(jE, u4.k.d((((long) Float.floatToRawIntBits(gVarB2.getBottom() - gVarB2.getTop())) & 4294967295L) | (Float.floatToRawIntBits(right) << 32)));
            return;
        }
        if (m3Var instanceof m3.a) {
            cVar.R(((m3.a) m3Var).getPath());
            return;
        }
        if (!(m3Var instanceof m3.c)) {
            throw new NoWhenBranchMatchedException();
        }
        m3.c cVar2 = (m3.c) m3Var;
        if (cVar2.getRoundRectPath() != null) {
            cVar.R(cVar2.getRoundRectPath());
            return;
        }
        u4.i roundRect = cVar2.getRoundRect();
        long jE2 = u4.e.e((((long) Float.floatToRawIntBits(roundRect.getLeft())) << 32) | (((long) Float.floatToRawIntBits(roundRect.getTop())) & 4294967295L));
        float fJ = roundRect.j();
        cVar.Z(jE2, u4.k.d((((long) Float.floatToRawIntBits(roundRect.d())) & 4294967295L) | (Float.floatToRawIntBits(fJ) << 32)), Float.intBitsToFloat((int) (roundRect.getBottomLeftCornerRadius() >> 32)));
    }
}
