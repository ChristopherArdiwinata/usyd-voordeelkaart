package n2;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0014\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J'\u0010\u0019\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J'\u0010\u001b\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J3\u0010!\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010%\u001a\u00020$*\u00020#H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Ln2/c1;", "Ln5/m;", "Ln5/t;", "Ln5/j;", "pointerInputNode", "Ln2/e;", "overscrollEffect", "Ln2/u0;", "edgeEffectWrapper", "Lt2/h3;", "glowDrawPadding", "<init>", "(Ln5/j;Ln2/e;Ln2/u0;Lt2/h3;)V", "Lx4/f;", "Landroid/widget/EdgeEffect;", "left", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "canvas", "", "g3", "(Lx4/f;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "top", "i3", "right", "h3", "bottom", "f3", "", "rotationDegrees", "Lu4/e;", "offset", "edgeEffect", "j3", "(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "Lx4/c;", "Ll30/j0;", "l", "(Lx4/c;)V", "r", "Ln2/e;", "x", "Ln2/u0;", "y", "Lt2/h3;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class c1 extends n5.m implements n5.t {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final e overscrollEffect;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final u0 edgeEffectWrapper;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final t2.h3 glowDrawPadding;

    public c1(n5.j jVar, e eVar, u0 u0Var, t2.h3 h3Var) {
        this.overscrollEffect = eVar;
        this.edgeEffectWrapper = u0Var;
        this.glowDrawPadding = h3Var;
        Z2(jVar);
    }

    private final boolean f3(x4.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        float fO1 = fVar.O1(this.glowDrawPadding.getBottom());
        float f11 = -Float.intBitsToFloat((int) (fVar.a() >> 32));
        float f12 = (-Float.intBitsToFloat((int) (fVar.a() & 4294967295L))) + fO1;
        return j3(180.0f, u4.e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L)), edgeEffect, canvas);
    }

    private final boolean g3(x4.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        float f11 = -Float.intBitsToFloat((int) (fVar.a() & 4294967295L));
        float fO1 = fVar.O1(this.glowDrawPadding.b(fVar.getLayoutDirection()));
        return j3(270.0f, u4.e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fO1)))), edgeEffect, canvas);
    }

    private final boolean h3(x4.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        return j3(90.0f, u4.e.e((((long) Float.floatToRawIntBits((-b40.a.e(Float.intBitsToFloat((int) (fVar.a() >> 32)))) + fVar.O1(this.glowDrawPadding.c(fVar.getLayoutDirection())))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)), edgeEffect, canvas);
    }

    private final boolean i3(x4.f fVar, EdgeEffect edgeEffect, Canvas canvas) {
        float fO1 = fVar.O1(this.glowDrawPadding.getTop());
        return j3(0.0f, u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fO1)) & 4294967295L)), edgeEffect, canvas);
    }

    private final boolean j3(float rotationDegrees, long offset, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(rotationDegrees);
        canvas.translate(Float.intBitsToFloat((int) (offset >> 32)), Float.intBitsToFloat((int) (offset & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        this.overscrollEffect.q(cVar.a());
        if (u4.k.k(cVar.a())) {
            cVar.q2();
            return;
        }
        cVar.q2();
        this.overscrollEffect.j().getValue();
        Canvas canvasD = v4.f0.d(cVar.getDrawContext().e());
        u0 u0Var = this.edgeEffectWrapper;
        boolean zG3 = u0Var.s() ? g3(cVar, u0Var.i(), canvasD) : false;
        if (u0Var.z()) {
            zG3 = i3(cVar, u0Var.m(), canvasD) || zG3;
        }
        if (u0Var.v()) {
            zG3 = h3(cVar, u0Var.k(), canvasD) || zG3;
        }
        if (u0Var.p()) {
            zG3 = f3(cVar, u0Var.g(), canvasD) || zG3;
        }
        if (zG3) {
            this.overscrollEffect.k();
        }
    }
}
