package y4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n2.m3;
import v4.c1;
import v4.d0;
import v4.e0;
import v4.f0;
import v4.g0;
import v4.l1;
import v4.m1;
import v4.r1;
import v4.s1;
import v4.t1;
import v4.y3;
import y4.b;

/* JADX INFO: compiled from: GraphicsLayerV29.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\n*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010$\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010%J;\u0010/\u001a\u00020\n2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\n0,H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\u001e\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010:R\u0018\u0010H\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010J\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010IR\u0016\u0010M\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR*\u0010T\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010/\u001a\u0004\bQ\u0010R\"\u0004\bF\u0010SR*\u0010Z\u001a\u00020U2\u0006\u0010O\u001a\u00020U8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bA\u0010X\"\u0004\b=\u0010YR.\u0010`\u001a\u0004\u0018\u00010[2\b\u0010O\u001a\u0004\u0018\u00010[8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b9\u0010^\"\u0004\bE\u0010_R*\u0010f\u001a\u00020a2\u0006\u0010O\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010:\u001a\u0004\bc\u0010<\"\u0004\bd\u0010eR*\u0010h\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bg\u0010/\u001a\u0004\b\u001c\u0010R\"\u0004\bg\u0010SR*\u0010k\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010/\u001a\u0004\bi\u0010R\"\u0004\bj\u0010SR*\u0010n\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bl\u0010/\u001a\u0004\b:\u0010R\"\u0004\bm\u0010SR*\u0010p\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bo\u0010/\u001a\u0004\bW\u0010R\"\u0004\bK\u0010SR*\u0010t\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bq\u0010/\u001a\u0004\br\u0010R\"\u0004\bs\u0010SR*\u0010x\u001a\u00020u2\u0006\u0010O\u001a\u00020u8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bv\u0010:\u001a\u0004\bw\u0010<\"\u0004\bb\u0010eR*\u0010{\u001a\u00020u2\u0006\u0010O\u001a\u00020u8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010:\u001a\u0004\bz\u0010<\"\u0004\bq\u0010eR*\u0010~\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bw\u0010/\u001a\u0004\b|\u0010R\"\u0004\b}\u0010SR*\u0010\u007f\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bz\u0010/\u001a\u0004\bP\u0010R\"\u0004\b\u001b\u0010SR,\u0010\u0081\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\b}\u0010/\u001a\u0004\bV\u0010R\"\u0005\b\u0080\u0001\u0010SR+\u0010\u0082\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010/\u001a\u0004\bl\u0010R\"\u0004\by\u0010SR-\u0010\u0085\u0001\u001a\u00020\u00162\u0006\u0010O\u001a\u00020\u00168\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\b\u001c\u0010L\u001a\u0005\b\u0083\u0001\u0010\u0018\"\u0005\bo\u0010\u0084\u0001R\u0017\u0010\u0086\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010LR\u0018\u0010\u0087\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010LR,\u0010\u000f\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020\u000e8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0005\b\u0088\u0001\u0010W\u001a\u0004\b\\\u0010X\"\u0005\b\u0089\u0001\u0010YR&\u0010\u008a\u0001\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0004\b6\u0010L\u001a\u0005\b\u008a\u0001\u0010\u0018\"\u0006\b\u008b\u0001\u0010\u0084\u0001R6\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00012\t\u0010O\u001a\u0005\u0018\u00010\u008c\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0005\b?\u0010\u008f\u0001\"\u0006\b\u0088\u0001\u0010\u0090\u0001R\u0015\u0010\u0091\u0001\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u0018¨\u0006\u0092\u0001"}, d2 = {"Ly4/g;", "Ly4/d;", "", "ownerId", "Lv4/m1;", "canvasHolder", "Lx4/a;", "canvasDrawScope", "<init>", "(JLv4/m1;Lx4/a;)V", "Ll30/j0;", "R", "()V", "Landroid/graphics/RenderNode;", "Ly4/b;", "compositingStrategy", m20.a.f49005b, "(Landroid/graphics/RenderNode;I)V", "X", "Landroid/graphics/Paint;", "U", "()Landroid/graphics/Paint;", "", "V", "()Z", "W", "", "x", "y", "Ll6/s;", "size", "o", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Landroid/graphics/Outline;J)V", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "Ly4/c;", "layer", "Lkotlin/Function1;", "Lx4/f;", "block", "F", "(Ll6/e;Ll6/u;Ly4/c;Lz30/l;)V", "Lv4/l1;", "canvas", "M", "(Lv4/l1;)V", "Landroid/graphics/Matrix;", "C", "()Landroid/graphics/Matrix;", "h", "b", "J", "getOwnerId", "()J", "c", "Lv4/m1;", "d", "Lx4/a;", "e", "Landroid/graphics/RenderNode;", "renderNode", "Lu4/k;", "f", "g", "Landroid/graphics/Paint;", "layerPaint", "Landroid/graphics/Matrix;", "matrix", "i", "Z", "outlineIsProvided", "", "value", "j", "a", "()F", "(F)V", "alpha", "Lv4/c1;", "k", "I", "()I", "(I)V", "blendMode", "Lv4/s1;", "l", "Lv4/s1;", "()Lv4/s1;", "(Lv4/s1;)V", "colorFilter", "Lu4/e;", "m", "getPivotOffset-F1C5BW0", "O", "(J)V", "pivotOffset", "n", "scaleX", "N", "E", "scaleY", "p", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "translationX", "q", "translationY", "r", "Q", "z", "shadowElevation", "Lv4/r1;", "s", "u", "ambientShadowColor", "t", "v", "spotShadowColor", "K", "w", "rotationX", "rotationY", "A", "rotationZ", "cameraDistance", "T", "(Z)V", "clip", "clipToBounds", "clipToOutline", "B", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "isInvalidated", "G", "Lv4/y3;", "renderEffect", "Lv4/y3;", "()Lv4/y3;", "(Lv4/y3;)V", "hasDisplayList", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements d {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean clipToOutline;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int compositingStrategy;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean isInvalidated;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long ownerId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m1 canvasHolder;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final x4.a canvasDrawScope;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final RenderNode renderNode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Paint layerPaint;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Matrix matrix;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean outlineIsProvided;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int blendMode;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private s1 colorFilter;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private long pivotOffset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private float scaleX;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float scaleY;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float shadowElevation;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private long ambientShadowColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private long spotShadowColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private float rotationX;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private float rotationY;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private float rotationZ;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private float cameraDistance;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean clip;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean clipToBounds;

    public g(long j11, m1 m1Var, x4.a aVar) {
        this.ownerId = j11;
        this.canvasHolder = m1Var;
        this.canvasDrawScope = aVar;
        RenderNode renderNodeA = m3.a("graphicsLayer");
        this.renderNode = renderNodeA;
        this.size = u4.k.INSTANCE.b();
        renderNodeA.setClipToBounds(false);
        b.Companion companion = b.INSTANCE;
        S(renderNodeA, companion.a());
        this.alpha = 1.0f;
        this.blendMode = c1.INSTANCE.B();
        this.pivotOffset = u4.e.INSTANCE.b();
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        r1.Companion companion2 = r1.INSTANCE;
        this.ambientShadowColor = companion2.a();
        this.spotShadowColor = companion2.a();
        this.cameraDistance = 8.0f;
        this.compositingStrategy = companion.a();
        this.isInvalidated = true;
    }

    private final void R() {
        boolean z11 = false;
        boolean z12 = getClip() && !this.outlineIsProvided;
        if (getClip() && this.outlineIsProvided) {
            z11 = true;
        }
        if (z12 != this.clipToBounds) {
            this.clipToBounds = z12;
            this.renderNode.setClipToBounds(z12);
        }
        if (z11 != this.clipToOutline) {
            this.clipToOutline = z11;
            this.renderNode.setClipToOutline(z11);
        }
    }

    private final void S(RenderNode renderNode, int i11) {
        b.Companion companion = b.INSTANCE;
        if (b.e(i11, companion.c())) {
            renderNode.setUseCompositingLayer(true, this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        } else if (b.e(i11, companion.b())) {
            renderNode.setUseCompositingLayer(false, this.layerPaint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint U() {
        Paint paint = this.layerPaint;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.layerPaint = paint2;
        return paint2;
    }

    private final boolean V() {
        if (b.e(getCompositingStrategy(), b.INSTANCE.c()) || W()) {
            return true;
        }
        d();
        return false;
    }

    private final boolean W() {
        return (c1.E(getBlendMode(), c1.INSTANCE.B()) && getColorFilter() == null) ? false : true;
    }

    private final void X() {
        if (V()) {
            S(this.renderNode, b.INSTANCE.c());
        } else {
            S(this.renderNode, getCompositingStrategy());
        }
    }

    @Override // y4.d
    public void A(float f11) {
        this.rotationZ = f11;
        this.renderNode.setRotationZ(f11);
    }

    @Override // y4.d
    public void B(y3 y3Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            q.f89716a.a(this.renderNode, y3Var);
        }
    }

    @Override // y4.d
    public Matrix C() {
        Matrix matrix = this.matrix;
        if (matrix == null) {
            matrix = new Matrix();
            this.matrix = matrix;
        }
        this.renderNode.getMatrix(matrix);
        return matrix;
    }

    @Override // y4.d
    public void E(float f11) {
        this.scaleY = f11;
        this.renderNode.setScaleY(f11);
    }

    @Override // y4.d
    public void F(l6.e density, l6.u layoutDirection, c layer, z30.l<? super x4.f, j0> block) {
        RecordingCanvas recordingCanvasBeginRecording = this.renderNode.beginRecording();
        try {
            m1 m1Var = this.canvasHolder;
            Canvas internalCanvas = m1Var.getAndroidCanvas().getInternalCanvas();
            m1Var.getAndroidCanvas().b(recordingCanvasBeginRecording);
            e0 androidCanvas = m1Var.getAndroidCanvas();
            x4.d drawContext = this.canvasDrawScope.getDrawContext();
            drawContext.b(density);
            drawContext.c(layoutDirection);
            drawContext.f(layer);
            drawContext.g(this.size);
            drawContext.i(androidCanvas);
            block.invoke(this.canvasDrawScope);
            m1Var.getAndroidCanvas().b(internalCanvas);
            this.renderNode.endRecording();
            G(false);
        } catch (Throwable th2) {
            this.renderNode.endRecording();
            throw th2;
        }
    }

    @Override // y4.d
    public void G(boolean z11) {
        this.isInvalidated = z11;
    }

    @Override // y4.d
    public void H(Outline outline, long outlineSize) {
        this.renderNode.setOutline(outline);
        this.outlineIsProvided = outline != null;
        R();
    }

    @Override // y4.d
    /* JADX INFO: renamed from: I, reason: from getter */
    public float getTranslationY() {
        return this.translationY;
    }

    @Override // y4.d
    /* JADX INFO: renamed from: J, reason: from getter */
    public float getTranslationX() {
        return this.translationX;
    }

    @Override // y4.d
    /* JADX INFO: renamed from: K, reason: from getter */
    public float getRotationX() {
        return this.rotationX;
    }

    @Override // y4.d
    public void L(float f11) {
        this.translationX = f11;
        this.renderNode.setTranslationX(f11);
    }

    @Override // y4.d
    public void M(l1 canvas) {
        f0.d(canvas).drawRenderNode(this.renderNode);
    }

    @Override // y4.d
    /* JADX INFO: renamed from: N, reason: from getter */
    public float getScaleY() {
        return this.scaleY;
    }

    @Override // y4.d
    public void O(long j11) {
        this.pivotOffset = j11;
        if ((9223372034707292159L & j11) == 9205357640488583168L) {
            this.renderNode.resetPivot();
        } else {
            this.renderNode.setPivotX(Float.intBitsToFloat((int) (j11 >> 32)));
            this.renderNode.setPivotY(Float.intBitsToFloat((int) (j11 & 4294967295L)));
        }
    }

    @Override // y4.d
    public void P(int i11) {
        this.compositingStrategy = i11;
        X();
    }

    @Override // y4.d
    /* JADX INFO: renamed from: Q, reason: from getter */
    public float getShadowElevation() {
        return this.shadowElevation;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public boolean getClip() {
        return this.clip;
    }

    @Override // y4.d
    /* JADX INFO: renamed from: a, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    @Override // y4.d
    /* JADX INFO: renamed from: b, reason: from getter */
    public s1 getColorFilter() {
        return this.colorFilter;
    }

    @Override // y4.d
    public void c(int i11) {
        this.blendMode = i11;
        U().setBlendMode(d0.a(i11));
        X();
    }

    @Override // y4.d
    public y3 d() {
        return null;
    }

    @Override // y4.d
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getBlendMode() {
        return this.blendMode;
    }

    @Override // y4.d
    public void f(s1 s1Var) {
        this.colorFilter = s1Var;
        U().setColorFilter(s1Var != null ? g0.b(s1Var) : null);
        X();
    }

    @Override // y4.d
    public void g(float f11) {
        this.alpha = f11;
        this.renderNode.setAlpha(f11);
    }

    @Override // y4.d
    public void h() {
        this.renderNode.discardDisplayList();
    }

    @Override // y4.d
    public void i(float f11) {
        this.translationY = f11;
        this.renderNode.setTranslationY(f11);
    }

    @Override // y4.d
    /* JADX INFO: renamed from: j, reason: from getter */
    public float getRotationY() {
        return this.rotationY;
    }

    @Override // y4.d
    /* JADX INFO: renamed from: k, reason: from getter */
    public float getRotationZ() {
        return this.rotationZ;
    }

    @Override // y4.d
    /* JADX INFO: renamed from: l, reason: from getter */
    public int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    @Override // y4.d
    public void m(long j11) {
        this.ambientShadowColor = j11;
        this.renderNode.setAmbientShadowColor(t1.j(j11));
    }

    @Override // y4.d
    public void n(float f11) {
        this.scaleX = f11;
        this.renderNode.setScaleX(f11);
    }

    @Override // y4.d
    public void o(int x11, int y11, long size) {
        this.renderNode.setPosition(x11, y11, ((int) (size >> 32)) + x11, ((int) (4294967295L & size)) + y11);
        this.size = l6.t.e(size);
    }

    @Override // y4.d
    /* JADX INFO: renamed from: p, reason: from getter */
    public float getCameraDistance() {
        return this.cameraDistance;
    }

    @Override // y4.d
    public void q(boolean z11) {
        this.clip = z11;
        R();
    }

    @Override // y4.d
    public void r(long j11) {
        this.spotShadowColor = j11;
        this.renderNode.setSpotShadowColor(t1.j(j11));
    }

    @Override // y4.d
    public boolean s() {
        return this.renderNode.hasDisplayList();
    }

    @Override // y4.d
    public void t(float f11) {
        this.cameraDistance = f11;
        this.renderNode.setCameraDistance(f11);
    }

    @Override // y4.d
    /* JADX INFO: renamed from: u, reason: from getter */
    public long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    @Override // y4.d
    /* JADX INFO: renamed from: v, reason: from getter */
    public long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    @Override // y4.d
    public void w(float f11) {
        this.rotationX = f11;
        this.renderNode.setRotationX(f11);
    }

    @Override // y4.d
    public void x(float f11) {
        this.rotationY = f11;
        this.renderNode.setRotationY(f11);
    }

    @Override // y4.d
    /* JADX INFO: renamed from: y, reason: from getter */
    public float getScaleX() {
        return this.scaleX;
    }

    @Override // y4.d
    public void z(float f11) {
        this.shadowElevation = f11;
        this.renderNode.setElevation(f11);
    }

    public /* synthetic */ g(long j11, m1 m1Var, x4.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, (i11 & 2) != 0 ? new m1() : m1Var, (i11 & 4) != 0 ? new x4.a() : aVar);
    }
}
