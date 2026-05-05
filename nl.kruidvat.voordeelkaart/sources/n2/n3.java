package n2;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ#\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J#\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J#\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J+\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\u00020\"*\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Ln2/n3;", "Ln5/m;", "Ln5/t;", "Ln5/j;", "pointerInputNode", "Ln2/e;", "overscrollEffect", "Ln2/u0;", "edgeEffectWrapper", "<init>", "(Ln5/j;Ln2/e;Ln2/u0;)V", "", "m3", "()Z", "l3", "Landroid/widget/EdgeEffect;", "left", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "canvas", "g3", "(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "top", "i3", "right", "h3", "bottom", "f3", "", "rotationDegrees", "edgeEffect", "j3", "(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "Lx4/c;", "Ll30/j0;", "l", "(Lx4/c;)V", "r", "Ln2/e;", "x", "Ln2/u0;", "Landroid/graphics/RenderNode;", "y", "Landroid/graphics/RenderNode;", "_renderNode", "k3", "()Landroid/graphics/RenderNode;", "renderNode", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class n3 extends n5.m implements n5.t {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final e overscrollEffect;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final u0 edgeEffectWrapper;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private RenderNode _renderNode;

    public n3(n5.j jVar, e eVar, u0 u0Var) {
        this.overscrollEffect = eVar;
        this.edgeEffectWrapper = u0Var;
        Z2(jVar);
    }

    private final boolean f3(EdgeEffect bottom, Canvas canvas) {
        return j3(180.0f, bottom, canvas);
    }

    private final boolean g3(EdgeEffect left, Canvas canvas) {
        return j3(270.0f, left, canvas);
    }

    private final boolean h3(EdgeEffect right, Canvas canvas) {
        return j3(90.0f, right, canvas);
    }

    private final boolean i3(EdgeEffect top, Canvas canvas) {
        return j3(0.0f, top, canvas);
    }

    private final boolean j3(float rotationDegrees, EdgeEffect edgeEffect, Canvas canvas) {
        if (rotationDegrees == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(rotationDegrees);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final RenderNode k3() {
        RenderNode renderNode = this._renderNode;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeA = m3.a("AndroidEdgeEffectOverscrollEffect");
        this._renderNode = renderNodeA;
        return renderNodeA;
    }

    private final boolean l3() {
        u0 u0Var = this.edgeEffectWrapper;
        return u0Var.s() || u0Var.t() || u0Var.v() || u0Var.w();
    }

    private final boolean m3() {
        u0 u0Var = this.edgeEffectWrapper;
        return u0Var.z() || u0Var.A() || u0Var.p() || u0Var.q();
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        long j11;
        boolean zG3;
        float f11;
        float f12;
        this.overscrollEffect.q(cVar.a());
        Canvas canvasD = v4.f0.d(cVar.getDrawContext().e());
        this.overscrollEffect.j().getValue();
        if (u4.k.k(cVar.a())) {
            cVar.q2();
            return;
        }
        if (!canvasD.isHardwareAccelerated()) {
            this.edgeEffectWrapper.f();
            cVar.q2();
            return;
        }
        float fO1 = cVar.O1(j0.b());
        u0 u0Var = this.edgeEffectWrapper;
        boolean zM3 = m3();
        boolean zL3 = l3();
        if (zM3 && zL3) {
            k3().setPosition(0, 0, canvasD.getWidth(), canvasD.getHeight());
        } else if (zM3) {
            k3().setPosition(0, 0, canvasD.getWidth() + (b40.a.e(fO1) * 2), canvasD.getHeight());
        } else {
            if (!zL3) {
                cVar.q2();
                return;
            }
            k3().setPosition(0, 0, canvasD.getWidth(), canvasD.getHeight() + (b40.a.e(fO1) * 2));
        }
        RecordingCanvas recordingCanvasBeginRecording = k3().beginRecording();
        if (u0Var.t()) {
            EdgeEffect edgeEffectJ = u0Var.j();
            h3(edgeEffectJ, recordingCanvasBeginRecording);
            edgeEffectJ.finish();
        }
        if (u0Var.s()) {
            EdgeEffect edgeEffectI = u0Var.i();
            zG3 = g3(edgeEffectI, recordingCanvasBeginRecording);
            if (u0Var.u()) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.overscrollEffect.i() & 4294967295L));
                s0 s0Var = s0.f50787a;
                j11 = 4294967295L;
                s0Var.e(u0Var.j(), s0Var.c(edgeEffectI), 1 - fIntBitsToFloat);
            } else {
                j11 = 4294967295L;
            }
        } else {
            j11 = 4294967295L;
            zG3 = false;
        }
        if (u0Var.A()) {
            EdgeEffect edgeEffectN = u0Var.n();
            f3(edgeEffectN, recordingCanvasBeginRecording);
            edgeEffectN.finish();
        }
        if (u0Var.z()) {
            EdgeEffect edgeEffectM = u0Var.m();
            zG3 = i3(edgeEffectM, recordingCanvasBeginRecording) || zG3;
            if (u0Var.B()) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.overscrollEffect.i() >> 32));
                s0 s0Var2 = s0.f50787a;
                s0Var2.e(u0Var.n(), s0Var2.c(edgeEffectM), fIntBitsToFloat2);
            }
        }
        if (u0Var.w()) {
            EdgeEffect edgeEffectL = u0Var.l();
            g3(edgeEffectL, recordingCanvasBeginRecording);
            edgeEffectL.finish();
        }
        if (u0Var.v()) {
            EdgeEffect edgeEffectK = u0Var.k();
            zG3 = h3(edgeEffectK, recordingCanvasBeginRecording) || zG3;
            if (u0Var.x()) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.overscrollEffect.i() & j11));
                s0 s0Var3 = s0.f50787a;
                s0Var3.e(u0Var.l(), s0Var3.c(edgeEffectK), fIntBitsToFloat3);
            }
        }
        if (u0Var.q()) {
            EdgeEffect edgeEffectH = u0Var.h();
            i3(edgeEffectH, recordingCanvasBeginRecording);
            edgeEffectH.finish();
        }
        if (u0Var.p()) {
            EdgeEffect edgeEffectG = u0Var.g();
            boolean z11 = f3(edgeEffectG, recordingCanvasBeginRecording) || zG3;
            if (u0Var.r()) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (this.overscrollEffect.i() >> 32));
                s0 s0Var4 = s0.f50787a;
                s0Var4.e(u0Var.h(), s0Var4.c(edgeEffectG), 1 - fIntBitsToFloat4);
            }
            zG3 = z11;
        }
        if (zG3) {
            this.overscrollEffect.k();
        }
        float f13 = zL3 ? 0.0f : fO1;
        if (zM3) {
            fO1 = 0.0f;
        }
        l6.u layoutDirection = cVar.getLayoutDirection();
        v4.l1 l1VarB = v4.f0.b(recordingCanvasBeginRecording);
        long jA = cVar.a();
        l6.e density = cVar.getDrawContext().getDensity();
        l6.u layoutDirection2 = cVar.getDrawContext().getLayoutDirection();
        v4.l1 l1VarE = cVar.getDrawContext().e();
        long jA2 = cVar.getDrawContext().a();
        y4.c graphicsLayer = cVar.getDrawContext().getGraphicsLayer();
        x4.d drawContext = cVar.getDrawContext();
        drawContext.b(cVar);
        drawContext.c(layoutDirection);
        drawContext.i(l1VarB);
        drawContext.g(jA);
        drawContext.f(null);
        l1VarB.q();
        try {
            cVar.getDrawContext().getTransform().d(f13, fO1);
            try {
                cVar.q2();
                l1VarB.n();
                x4.d drawContext2 = cVar.getDrawContext();
                drawContext2.b(density);
                drawContext2.c(layoutDirection2);
                drawContext2.i(l1VarE);
                drawContext2.g(jA2);
                drawContext2.f(graphicsLayer);
                k3().endRecording();
                int iSave = canvasD.save();
                canvasD.translate(f11, f12);
                canvasD.drawRenderNode(k3());
                canvasD.restoreToCount(iSave);
            } finally {
                cVar.getDrawContext().getTransform().d(-f13, -fO1);
            }
        } catch (Throwable th2) {
            l1VarB.n();
            x4.d drawContext3 = cVar.getDrawContext();
            drawContext3.b(density);
            drawContext3.c(layoutDirection2);
            drawContext3.i(l1VarE);
            drawContext3.g(jA2);
            drawContext3.f(graphicsLayer);
            throw th2;
        }
    }
}
