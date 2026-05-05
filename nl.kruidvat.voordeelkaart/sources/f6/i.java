package f6;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import com.adyen.threeds2.R;
import i6.k;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import v4.Shadow;
import v4.a4;
import v4.c1;
import v4.j1;
import v4.o3;
import v4.p3;
import v4.r0;
import v4.r1;
import v4.t1;
import x4.Stroke;

/* JADX INFO: compiled from: AndroidTextPaint.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R(\u0010\u0010\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b0\u0010\n\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0012R\u0018\u00103\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R*\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001c\u00104\u0012\u0004\b9\u0010\n\u001a\u0004\b5\u00106\"\u0004\b7\u00108R2\u0010C\u001a\u0012\u0012\f\u0012\n\u0018\u00010;j\u0004\u0018\u0001`<\u0018\u00010:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR*\u0010J\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010D\u0012\u0004\bI\u0010\n\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010KR\u0014\u0010M\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010LR$\u0010Q\u001a\u00020'2\u0006\u0010N\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010O\"\u0004\b1\u0010P¨\u0006R"}, d2 = {"Lf6/i;", "Landroid/text/TextPaint;", "", "flags", "", "density", "<init>", "(IF)V", "Ll30/j0;", "b", "()V", "Li6/k;", "textDecoration", "k", "(Li6/k;)V", "Lv4/c4;", "shadow", "j", "(Lv4/c4;)V", "Lv4/r1;", "color", "h", "(J)V", "Lv4/j1;", "brush", "Lu4/k;", "size", "alpha", "f", "(Lv4/j1;JF)V", "Lx4/g;", "drawStyle", "i", "(Lx4/g;)V", "Lv4/o3;", "a", "Lv4/o3;", "backingComposePaint", "Li6/k;", "Lv4/c1;", "c", "I", "backingBlendMode", "d", "Lv4/c4;", "getShadow$ui_text", "()Lv4/c4;", "setShadow$ui_text", "getShadow$ui_text$annotations", "e", "Lv4/r1;", "lastColor", "Lv4/j1;", "getBrush$ui_text", "()Lv4/j1;", "setBrush$ui_text", "(Lv4/j1;)V", "getBrush$ui_text$annotations", "Lz3/t5;", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "g", "Lz3/t5;", "getShaderState$ui_text", "()Lz3/t5;", "setShaderState$ui_text", "(Lz3/t5;)V", "shaderState", "Lu4/k;", "getBrushSize-VsRJwc0$ui_text", "()Lu4/k;", "setBrushSize-iaC8Vc4$ui_text", "(Lu4/k;)V", "getBrushSize-VsRJwc0$ui_text$annotations", "brushSize", "Lx4/g;", "()Lv4/o3;", "composePaint", "value", "()I", "(I)V", "blendMode", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private o3 backingComposePaint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private i6.k textDecoration;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int backingBlendMode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Shadow shadow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private r1 lastColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private j1 brush;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3928t5<? extends Shader> shaderState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private u4.k brushSize;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private x4.g drawStyle;

    public i(int i11, float f11) {
        super(i11);
        ((TextPaint) this).density = f11;
        this.textDecoration = i6.k.INSTANCE.c();
        this.backingBlendMode = x4.f.INSTANCE.a();
        this.shadow = Shadow.INSTANCE.a();
    }

    private final void b() {
        this.shaderState = null;
        this.brush = null;
        this.brushSize = null;
        setShader(null);
    }

    private final o3 d() {
        o3 o3Var = this.backingComposePaint;
        if (o3Var != null) {
            return o3Var;
        }
        o3 o3VarB = r0.b(this);
        this.backingComposePaint = o3VarB;
        return o3VarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shader g(j1 j1Var, long j11) {
        return ((a4) j1Var).b(j11);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getBackingBlendMode() {
        return this.backingBlendMode;
    }

    public final void e(int i11) {
        if (c1.E(i11, this.backingBlendMode)) {
            return;
        }
        d().c(i11);
        this.backingBlendMode = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(final v4.j1 r5, final long r6, float r8) {
        /*
            r4 = this;
            if (r5 != 0) goto L6
            r4.b()
            return
        L6:
            boolean r0 = r5 instanceof v4.SolidColor
            if (r0 == 0) goto L18
            v4.g4 r5 = (v4.SolidColor) r5
            long r5 = r5.getValue()
            long r5 = i6.m.c(r5, r8)
            r4.h(r5)
            return
        L18:
            boolean r0 = r5 instanceof v4.a4
            if (r0 == 0) goto L6e
            v4.j1 r0 = r4.brush
            boolean r0 = kotlin.jvm.internal.s.e(r0, r5)
            r1 = 0
            if (r0 == 0) goto L35
            u4.k r0 = r4.brushSize
            if (r0 != 0) goto L2b
            r0 = r1
            goto L33
        L2b:
            long r2 = r0.getPackedValue()
            boolean r0 = u4.k.f(r2, r6)
        L33:
            if (r0 != 0) goto L54
        L35:
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 == 0) goto L3f
            r1 = 1
        L3f:
            if (r1 == 0) goto L54
            r4.brush = r5
            u4.k r0 = u4.k.c(r6)
            r4.brushSize = r0
            f6.h r0 = new f6.h
            r0.<init>()
            z3.t5 r5 = kotlin.C3837g5.e(r0)
            r4.shaderState = r5
        L54:
            v4.o3 r5 = r4.d()
            z3.t5<? extends android.graphics.Shader> r6 = r4.shaderState
            r7 = 0
            if (r6 == 0) goto L64
            java.lang.Object r6 = r6.getValue()
            android.graphics.Shader r6 = (android.graphics.Shader) r6
            goto L65
        L64:
            r6 = r7
        L65:
            r5.r(r6)
            r4.lastColor = r7
            f6.j.a(r4, r8)
            return
        L6e:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: f6.i.f(v4.j1, long, float):void");
    }

    public final void h(long color) {
        r1 r1Var = this.lastColor;
        if (r1Var == null ? false : r1.p(r1Var.getValue(), color)) {
            return;
        }
        if (color != 16) {
            this.lastColor = r1.j(color);
            setColor(t1.j(color));
            b();
        }
    }

    public final void i(x4.g drawStyle) {
        if (drawStyle == null || kotlin.jvm.internal.s.e(this.drawStyle, drawStyle)) {
            return;
        }
        this.drawStyle = drawStyle;
        if (kotlin.jvm.internal.s.e(drawStyle, x4.j.f85798b)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new NoWhenBranchMatchedException();
        }
        d().v(p3.INSTANCE.b());
        Stroke stroke = (Stroke) drawStyle;
        d().w(stroke.getWidth());
        d().t(stroke.getMiter());
        d().k(stroke.getJoin());
        d().h(stroke.getCap());
        d().n(stroke.getPathEffect());
    }

    public final void j(Shadow shadow) {
        if (shadow == null || kotlin.jvm.internal.s.e(this.shadow, shadow)) {
            return;
        }
        this.shadow = shadow;
        if (kotlin.jvm.internal.s.e(shadow, Shadow.INSTANCE.a())) {
            clearShadowLayer();
        } else {
            setShadowLayer(g6.e.b(this.shadow.getBlurRadius()), Float.intBitsToFloat((int) (this.shadow.getOffset() >> 32)), Float.intBitsToFloat((int) (this.shadow.getOffset() & 4294967295L)), t1.j(this.shadow.getColor()));
        }
    }

    public final void k(i6.k textDecoration) {
        if (textDecoration == null || kotlin.jvm.internal.s.e(this.textDecoration, textDecoration)) {
            return;
        }
        this.textDecoration = textDecoration;
        k.Companion companion = i6.k.INSTANCE;
        setUnderlineText(textDecoration.d(companion.d()));
        setStrikeThruText(this.textDecoration.d(companion.b()));
    }
}
