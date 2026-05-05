package androidx.compose.ui.platform;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import v4.m3;

/* JADX INFO: compiled from: ShapeContainingUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a?\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\b*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a;\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lv4/m3;", "outline", "", "x", "y", "Lv4/q3;", "tmpTouchPointPath", "tmpOpPath", "", "b", "(Lv4/m3;FFLv4/q3;Lv4/q3;)Z", "Lu4/g;", "rect", "e", "(Lu4/g;FF)Z", "Lv4/m3$c;", "touchPointPath", "opPath", "f", "(Lv4/m3$c;FFLv4/q3;Lv4/q3;)Z", "Lu4/i;", "a", "(Lu4/i;)Z", "Lu4/a;", "cornerRadius", "centerX", "centerY", "g", "(FFJFF)Z", "path", "d", "(Lv4/q3;FFLv4/q3;Lv4/q3;)Z", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w2 {
    private static final boolean a(u4.i iVar) {
        return Float.intBitsToFloat((int) (iVar.getTopLeftCornerRadius() >> 32)) + Float.intBitsToFloat((int) (iVar.getTopRightCornerRadius() >> 32)) <= iVar.j() && Float.intBitsToFloat((int) (iVar.getBottomLeftCornerRadius() >> 32)) + Float.intBitsToFloat((int) (iVar.getBottomRightCornerRadius() >> 32)) <= iVar.j() && Float.intBitsToFloat((int) (iVar.getTopLeftCornerRadius() & 4294967295L)) + Float.intBitsToFloat((int) (iVar.getBottomLeftCornerRadius() & 4294967295L)) <= iVar.d() && Float.intBitsToFloat((int) (iVar.getTopRightCornerRadius() & 4294967295L)) + Float.intBitsToFloat((int) (iVar.getBottomRightCornerRadius() & 4294967295L)) <= iVar.d();
    }

    public static final boolean b(v4.m3 m3Var, float f11, float f12, v4.q3 q3Var, v4.q3 q3Var2) {
        if (m3Var instanceof m3.b) {
            return e(((m3.b) m3Var).b(), f11, f12);
        }
        if (m3Var instanceof m3.c) {
            return f((m3.c) m3Var, f11, f12, q3Var, q3Var2);
        }
        if (m3Var instanceof m3.a) {
            return d(((m3.a) m3Var).getPath(), f11, f12, q3Var, q3Var2);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ boolean c(v4.m3 m3Var, float f11, float f12, v4.q3 q3Var, v4.q3 q3Var2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            q3Var = null;
        }
        if ((i11 & 16) != 0) {
            q3Var2 = null;
        }
        return b(m3Var, f11, f12, q3Var, q3Var2);
    }

    private static final boolean d(v4.q3 q3Var, float f11, float f12, v4.q3 q3Var2, v4.q3 q3Var3) {
        u4.g gVar = new u4.g(f11 - 0.005f, f12 - 0.005f, f11 + 0.005f, f12 + 0.005f);
        if (q3Var2 == null) {
            q3Var2 = v4.x0.a();
        }
        v4.q3.x(q3Var2, gVar, null, 2, null);
        if (q3Var3 == null) {
            q3Var3 = v4.x0.a();
        }
        q3Var3.s(q3Var, q3Var2, v4.u3.INSTANCE.b());
        boolean zIsEmpty = q3Var3.isEmpty();
        q3Var3.reset();
        q3Var2.reset();
        return !zIsEmpty;
    }

    private static final boolean e(u4.g gVar, float f11, float f12) {
        return gVar.getLeft() <= f11 && f11 < gVar.getRight() && gVar.getTop() <= f12 && f12 < gVar.getBottom();
    }

    private static final boolean f(m3.c cVar, float f11, float f12, v4.q3 q3Var, v4.q3 q3Var2) {
        u4.i roundRect = cVar.getRoundRect();
        if (f11 < roundRect.getLeft() || f11 >= roundRect.getRight() || f12 < roundRect.getTop() || f12 >= roundRect.getBottom()) {
            return false;
        }
        if (!a(roundRect)) {
            v4.q3 q3VarA = q3Var2 == null ? v4.x0.a() : q3Var2;
            v4.q3.q(q3VarA, roundRect, null, 2, null);
            return d(q3VarA, f11, f12, q3Var, q3Var2);
        }
        float left = roundRect.getLeft() + Float.intBitsToFloat((int) (roundRect.getTopLeftCornerRadius() >> 32));
        float top = roundRect.getTop() + Float.intBitsToFloat((int) (roundRect.getTopLeftCornerRadius() & 4294967295L));
        float right = roundRect.getRight() - Float.intBitsToFloat((int) (roundRect.getTopRightCornerRadius() >> 32));
        float top2 = roundRect.getTop() + Float.intBitsToFloat((int) (roundRect.getTopRightCornerRadius() & 4294967295L));
        float right2 = roundRect.getRight() - Float.intBitsToFloat((int) (roundRect.getBottomRightCornerRadius() >> 32));
        float bottom = roundRect.getBottom() - Float.intBitsToFloat((int) (roundRect.getBottomRightCornerRadius() & 4294967295L));
        float bottom2 = roundRect.getBottom() - Float.intBitsToFloat((int) (4294967295L & roundRect.getBottomLeftCornerRadius()));
        float left2 = roundRect.getLeft() + Float.intBitsToFloat((int) (roundRect.getBottomLeftCornerRadius() >> 32));
        if (f11 < left && f12 < top) {
            return g(f11, f12, roundRect.getTopLeftCornerRadius(), left, top);
        }
        if (f11 < left2 && f12 > bottom2) {
            return g(f11, f12, roundRect.getBottomLeftCornerRadius(), left2, bottom2);
        }
        if (f11 > right && f12 < top2) {
            return g(f11, f12, roundRect.getTopRightCornerRadius(), right, top2);
        }
        if (f11 <= right2 || f12 <= bottom) {
            return true;
        }
        return g(f11, f12, roundRect.getBottomRightCornerRadius(), right2, bottom);
    }

    private static final boolean g(float f11, float f12, long j11, float f13, float f14) {
        float f15 = f11 - f13;
        float f16 = f12 - f14;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L));
        return ((f15 * f15) / (fIntBitsToFloat * fIntBitsToFloat)) + ((f16 * f16) / (fIntBitsToFloat2 * fIntBitsToFloat2)) <= 1.0f;
    }
}
