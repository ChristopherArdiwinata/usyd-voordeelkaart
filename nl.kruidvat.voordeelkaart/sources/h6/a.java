package h6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import l30.j0;
import u4.j;
import v4.SolidColor;
import v4.a4;
import v4.j1;
import v4.m3;
import v4.q3;
import v4.r3;
import v4.s0;
import v4.t1;
import v4.u0;
import v4.x0;
import x4.Stroke;

/* JADX INFO: compiled from: BulletSpan.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a;\u0010\u000f\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0018\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroid/graphics/Paint;", "Lx4/g;", "value", "Ll30/j0;", "f", "(Landroid/graphics/Paint;Lx4/g;)V", "Lv4/m3;", "Landroid/graphics/Canvas;", "canvas", "paint", "", "xStart", "yCenter", "", "dir", "d", "(Lv4/m3;Landroid/graphics/Canvas;Landroid/graphics/Paint;FFI)V", "Lv4/j1;", "brush", "alpha", "Lu4/k;", "size", "Lkotlin/Function0;", "draw", "e", "(Landroid/graphics/Paint;Lv4/j1;FJLz30/a;)V", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(m3 m3Var, Canvas canvas, Paint paint, float f11, float f12, int i11) {
        if (m3Var instanceof m3.a) {
            canvas.save();
            m3.a aVar = (m3.a) m3Var;
            u4.g rect = aVar.getRect();
            canvas.translate(f11, f12 - ((rect.getBottom() - rect.getTop()) / 2.0f));
            q3 path = aVar.getPath();
            if (!(path instanceof s0)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            canvas.drawPath(((s0) path).getInternalPath(), paint);
            canvas.restore();
            return;
        }
        if (!(m3Var instanceof m3.c)) {
            if (!(m3Var instanceof m3.b)) {
                throw new NoWhenBranchMatchedException();
            }
            m3.b bVar = (m3.b) m3Var;
            u4.g gVarB = bVar.b();
            float bottom = f12 - ((gVarB.getBottom() - gVarB.getTop()) / 2.0f);
            u4.g gVarB2 = bVar.b();
            float right = f11 + (i11 * (gVarB2.getRight() - gVarB2.getLeft()));
            u4.g gVarB3 = bVar.b();
            canvas.drawRect(f11, bottom, right, f12 + ((gVarB3.getBottom() - gVarB3.getTop()) / 2.0f), paint);
            return;
        }
        m3.c cVar = (m3.c) m3Var;
        if (j.e(cVar.getRoundRect())) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.getRoundRect().getTopLeftCornerRadius() >> 32));
            canvas.drawRoundRect(f11, f12 - (cVar.getRoundRect().d() / 2.0f), (i11 * cVar.getRoundRect().j()) + f11, (cVar.getRoundRect().d() / 2.0f) + f12, fIntBitsToFloat, fIntBitsToFloat, paint);
            return;
        }
        q3 q3VarA = x0.a();
        q3.q(q3VarA, cVar.getRoundRect(), null, 2, null);
        canvas.save();
        canvas.translate(f11, f12 - (cVar.getRoundRect().d() / 2.0f));
        if (!(q3VarA instanceof s0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((s0) q3VarA).getInternalPath(), paint);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Paint paint, j1 j1Var, float f11, long j11, z30.a<j0> aVar) {
        Integer numValueOf = null;
        if (j1Var == null) {
            if (!Float.isNaN(f11)) {
                numValueOf = Integer.valueOf(paint.getAlpha());
                paint.setAlpha((int) Math.rint(f11 * 255.0f));
            }
            aVar.invoke();
            if (numValueOf != null) {
                paint.setAlpha(numValueOf.intValue());
                return;
            }
            return;
        }
        if (j1Var instanceof SolidColor) {
            int color = paint.getColor();
            if (!Float.isNaN(f11)) {
                numValueOf = Integer.valueOf(paint.getAlpha());
                paint.setAlpha((int) Math.rint(f11 * 255.0f));
            }
            paint.setColor(t1.j(((SolidColor) j1Var).getValue()));
            aVar.invoke();
            paint.setColor(color);
            if (numValueOf != null) {
                paint.setAlpha(numValueOf.intValue());
                return;
            }
            return;
        }
        if (!(j1Var instanceof a4)) {
            throw new NoWhenBranchMatchedException();
        }
        Shader shader = paint.getShader();
        if (!Float.isNaN(f11)) {
            numValueOf = Integer.valueOf(paint.getAlpha());
            paint.setAlpha((int) Math.rint(f11 * 255.0f));
        }
        paint.setShader(((a4) j1Var).b(j11));
        aVar.invoke();
        paint.setShader(shader);
        if (numValueOf != null) {
            paint.setAlpha(numValueOf.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Paint paint, x4.g gVar) {
        if (s.e(gVar, x4.j.f85798b)) {
            paint.setStyle(Paint.Style.FILL);
            return;
        }
        if (!(gVar instanceof Stroke)) {
            throw new NoWhenBranchMatchedException();
        }
        paint.setStyle(Paint.Style.STROKE);
        Stroke stroke = (Stroke) gVar;
        paint.setStrokeWidth(stroke.getWidth());
        paint.setStrokeMiter(stroke.getMiter());
        paint.setStrokeCap(e.a(stroke.getCap()));
        paint.setStrokeJoin(e.b(stroke.getJoin()));
        r3 pathEffect = stroke.getPathEffect();
        paint.setPathEffect(pathEffect != null ? u0.a(pathEffect) : null);
    }
}
