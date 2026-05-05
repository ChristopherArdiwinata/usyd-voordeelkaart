package v4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import v4.m3;

/* JADX INFO: compiled from: Outline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aK\u0010\u0011\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001aK\u0010\u0015\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u0013\u0010\u001e\u001a\u00020\u0018*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\u001b*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lv4/q3;", "Lv4/m3;", "outline", "Ll30/j0;", "a", "(Lv4/q3;Lv4/m3;)V", "Lx4/f;", "Lv4/r1;", "color", "", "alpha", "Lx4/g;", "style", "Lv4/s1;", "colorFilter", "Lv4/c1;", "blendMode", "d", "(Lx4/f;Lv4/m3;JFLx4/g;Lv4/s1;I)V", "Lv4/j1;", "brush", "b", "(Lx4/f;Lv4/m3;Lv4/j1;FLx4/g;Lv4/s1;I)V", "Lu4/g;", "Lu4/e;", "h", "(Lu4/g;)J", "Lu4/k;", "f", "Lu4/i;", "i", "(Lu4/i;)J", "g", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n3 {
    public static final void a(q3 q3Var, m3 m3Var) {
        if (m3Var instanceof m3.b) {
            q3.x(q3Var, ((m3.b) m3Var).b(), null, 2, null);
        } else if (m3Var instanceof m3.c) {
            q3.q(q3Var, ((m3.c) m3Var).getRoundRect(), null, 2, null);
        } else {
            if (!(m3Var instanceof m3.a)) {
                throw new NoWhenBranchMatchedException();
            }
            q3.w(q3Var, ((m3.a) m3Var).getPath(), 0L, 2, null);
        }
    }

    public static final void b(x4.f fVar, m3 m3Var, j1 j1Var, float f11, x4.g gVar, s1 s1Var, int i11) {
        if (m3Var instanceof m3.b) {
            u4.g gVarB = ((m3.b) m3Var).b();
            fVar.L0(j1Var, h(gVarB), f(gVarB), f11, gVar, s1Var, i11);
            return;
        }
        if (!(m3Var instanceof m3.c)) {
            if (!(m3Var instanceof m3.a)) {
                throw new NoWhenBranchMatchedException();
            }
            fVar.I0(((m3.a) m3Var).getPath(), j1Var, f11, gVar, s1Var, i11);
            return;
        }
        m3.c cVar = (m3.c) m3Var;
        q3 roundRectPath = cVar.getRoundRectPath();
        if (roundRectPath != null) {
            fVar.I0(roundRectPath, j1Var, f11, gVar, s1Var, i11);
            return;
        }
        u4.i roundRect = cVar.getRoundRect();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.getBottomLeftCornerRadius() >> 32));
        fVar.O(j1Var, i(roundRect), g(roundRect), u4.a.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), f11, gVar, s1Var, i11);
    }

    public static /* synthetic */ void c(x4.f fVar, m3 m3Var, j1 j1Var, float f11, x4.g gVar, s1 s1Var, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            f11 = 1.0f;
        }
        float f12 = f11;
        if ((i12 & 8) != 0) {
            gVar = x4.j.f85798b;
        }
        x4.g gVar2 = gVar;
        if ((i12 & 16) != 0) {
            s1Var = null;
        }
        s1 s1Var2 = s1Var;
        if ((i12 & 32) != 0) {
            i11 = x4.f.INSTANCE.a();
        }
        b(fVar, m3Var, j1Var, f12, gVar2, s1Var2, i11);
    }

    public static final void d(x4.f fVar, m3 m3Var, long j11, float f11, x4.g gVar, s1 s1Var, int i11) {
        if (m3Var instanceof m3.b) {
            u4.g gVarB = ((m3.b) m3Var).b();
            fVar.o0(j11, h(gVarB), f(gVarB), f11, gVar, s1Var, i11);
            return;
        }
        if (!(m3Var instanceof m3.c)) {
            if (!(m3Var instanceof m3.a)) {
                throw new NoWhenBranchMatchedException();
            }
            fVar.l2(((m3.a) m3Var).getPath(), j11, f11, gVar, s1Var, i11);
            return;
        }
        m3.c cVar = (m3.c) m3Var;
        q3 roundRectPath = cVar.getRoundRectPath();
        if (roundRectPath != null) {
            fVar.l2(roundRectPath, j11, f11, gVar, s1Var, i11);
            return;
        }
        u4.i roundRect = cVar.getRoundRect();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.getBottomLeftCornerRadius() >> 32));
        fVar.e0(j11, i(roundRect), g(roundRect), u4.a.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), gVar, f11, s1Var, i11);
    }

    public static /* synthetic */ void e(x4.f fVar, m3 m3Var, long j11, float f11, x4.g gVar, s1 s1Var, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            f11 = 1.0f;
        }
        float f12 = f11;
        if ((i12 & 8) != 0) {
            gVar = x4.j.f85798b;
        }
        x4.g gVar2 = gVar;
        if ((i12 & 16) != 0) {
            s1Var = null;
        }
        d(fVar, m3Var, j11, f12, gVar2, s1Var, (i12 & 32) != 0 ? x4.f.INSTANCE.a() : i11);
    }

    private static final long f(u4.g gVar) {
        float right = gVar.getRight() - gVar.getLeft();
        return u4.k.d((((long) Float.floatToRawIntBits(gVar.getBottom() - gVar.getTop())) & 4294967295L) | (Float.floatToRawIntBits(right) << 32));
    }

    private static final long g(u4.i iVar) {
        float fJ = iVar.j();
        float fD = iVar.d();
        return u4.k.d((((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L));
    }

    private static final long h(u4.g gVar) {
        float left = gVar.getLeft();
        float top = gVar.getTop();
        return u4.e.e((((long) Float.floatToRawIntBits(left)) << 32) | (((long) Float.floatToRawIntBits(top)) & 4294967295L));
    }

    private static final long i(u4.i iVar) {
        float left = iVar.getLeft();
        float top = iVar.getTop();
        return u4.e.e((((long) Float.floatToRawIntBits(left)) << 32) | (((long) Float.floatToRawIntBits(top)) & 4294967295L));
    }
}
