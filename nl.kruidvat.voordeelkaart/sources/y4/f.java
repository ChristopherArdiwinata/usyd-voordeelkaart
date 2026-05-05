package y4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import com.adyen.threeds2.R;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l6.s;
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

/* JADX INFO: compiled from: GraphicsLayerV23.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 32\u00020\u0001:\u0001bB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010#\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020!H\u0016¢\u0006\u0004\b(\u0010)J;\u00103\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001100H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0011H\u0016¢\u0006\u0004\b<\u0010\u0018J\u000f\u0010=\u001a\u00020\u0011H\u0000¢\u0006\u0004\b=\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010?R\u0018\u0010K\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010LR\u0016\u0010P\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010'\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010?R*\u0010\u0010\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010\u0013R*\u0010Y\u001a\u00020X2\u0006\u0010R\u001a\u00020X8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bU\u0010T\u001a\u0004\bF\u0010V\"\u0004\bB\u0010\u0013R.\u0010_\u001a\u0004\u0018\u00010Z2\b\u0010R\u001a\u0004\u0018\u00010Z8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b>\u0010]\"\u0004\bH\u0010^R*\u0010e\u001a\u00020`2\u0006\u0010R\u001a\u00020`8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\ba\u00103\u001a\u0004\bb\u0010c\"\u0004\bI\u0010dR\u0016\u0010f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010OR*\u0010l\u001a\u00020g2\u0006\u0010R\u001a\u00020g8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010?\u001a\u0004\bi\u0010A\"\u0004\bj\u0010kR*\u0010n\u001a\u00020`2\u0006\u0010R\u001a\u00020`8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bm\u00103\u001a\u0004\b \u0010c\"\u0004\ba\u0010dR*\u0010r\u001a\u00020`2\u0006\u0010R\u001a\u00020`8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bo\u00103\u001a\u0004\bp\u0010c\"\u0004\bq\u0010dR*\u0010u\u001a\u00020`2\u0006\u0010R\u001a\u00020`8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bs\u00103\u001a\u0004\b?\u0010c\"\u0004\bt\u0010dR*\u0010w\u001a\u00020`2\u0006\u0010R\u001a\u00020`8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bv\u00103\u001a\u0004\bT\u0010c\"\u0004\bN\u0010dR*\u0010{\u001a\u00020`2\u0006\u0010R\u001a\u00020`8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bx\u00103\u001a\u0004\by\u0010c\"\u0004\bz\u0010dR*\u0010~\u001a\u00020|2\u0006\u0010R\u001a\u00020|8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b}\u0010?\u001a\u0004\bx\u0010A\"\u0004\b[\u0010kR+\u0010\u0080\u0001\u001a\u00020|2\u0006\u0010R\u001a\u00020|8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u007f\u0010?\u001a\u0004\b}\u0010A\"\u0004\bo\u0010kR,\u0010\u0082\u0001\u001a\u00020`2\u0006\u0010R\u001a\u00020`8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\b\u001f\u00103\u001a\u0005\b\u0081\u0001\u0010c\"\u0004\b\u007f\u0010dR+\u0010\u0083\u0001\u001a\u00020`2\u0006\u0010R\u001a\u00020`8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b \u00103\u001a\u0004\bQ\u0010c\"\u0004\b\u001f\u0010dR,\u0010\u0085\u0001\u001a\u00020`2\u0006\u0010R\u001a\u00020`8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\bz\u00103\u001a\u0004\bS\u0010c\"\u0005\b\u0084\u0001\u0010dR,\u0010\u0086\u0001\u001a\u00020`2\u0006\u0010R\u001a\u00020`8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0005\b\u0084\u0001\u00103\u001a\u0004\bh\u0010c\"\u0004\bv\u0010dR.\u0010\u008a\u0001\u001a\u00020\u00142\u0006\u0010R\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010O\u001a\u0005\b\u0088\u0001\u0010\u0016\"\u0005\bm\u0010\u0089\u0001R\u0017\u0010\u008b\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010OR\u0018\u0010\u008d\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010OR&\u0010\u008e\u0001\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0004\bq\u0010O\u001a\u0005\b\u008e\u0001\u0010\u0016\"\u0006\b\u008f\u0001\u0010\u0089\u0001R+\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0005\bD\u0010\u0093\u0001\"\u0006\b\u0087\u0001\u0010\u0094\u0001R\u0015\u0010\u0095\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010\u0016¨\u0006\u0096\u0001"}, d2 = {"Ly4/f;", "Ly4/d;", "Landroid/view/View;", "ownerView", "", "ownerId", "Lv4/m1;", "canvasHolder", "Lx4/a;", "canvasDrawScope", "<init>", "(Landroid/view/View;JLv4/m1;Lx4/a;)V", "Landroid/graphics/Paint;", "V", "()Landroid/graphics/Paint;", "Ly4/b;", "compositingStrategy", "Ll30/j0;", m20.a.f49005b, "(I)V", "", "W", "()Z", "X", "()V", "R", "Landroid/view/RenderNode;", "renderNode", "Y", "(Landroid/view/RenderNode;)V", "", "x", "y", "Ll6/s;", "size", "o", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Landroid/graphics/Outline;J)V", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "Ly4/c;", "layer", "Lkotlin/Function1;", "Lx4/f;", "block", "F", "(Ll6/e;Ll6/u;Ly4/c;Lz30/l;)V", "Lv4/l1;", "canvas", "M", "(Lv4/l1;)V", "Landroid/graphics/Matrix;", "C", "()Landroid/graphics/Matrix;", "h", "T", "b", "J", "getOwnerId", "()J", "c", "Lv4/m1;", "d", "Lx4/a;", "e", "Landroid/view/RenderNode;", "f", "g", "Landroid/graphics/Paint;", "layerPaint", "Landroid/graphics/Matrix;", "matrix", "i", "Z", "outlineIsProvided", "j", "value", "k", "I", "l", "()I", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "Lv4/c1;", "blendMode", "Lv4/s1;", "m", "Lv4/s1;", "()Lv4/s1;", "(Lv4/s1;)V", "colorFilter", "", "n", "a", "()F", "(F)V", "alpha", "shouldManuallySetCenterPivot", "Lu4/e;", "p", "getPivotOffset-F1C5BW0", "O", "(J)V", "pivotOffset", "q", "scaleX", "r", "N", "E", "scaleY", "s", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "translationX", "t", "translationY", "u", "Q", "z", "shadowElevation", "Lv4/r1;", "v", "ambientShadowColor", "w", "spotShadowColor", "K", "rotationX", "rotationY", "A", "rotationZ", "cameraDistance", "B", "U", "(Z)V", "clip", "clipToBounds", m20.a.f49006c, "clipToOutline", "isInvalidated", "G", "Lv4/y3;", "renderEffect", "Lv4/y3;", "()Lv4/y3;", "(Lv4/y3;)V", "hasDisplayList", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f implements d {
    private static boolean H;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private float cameraDistance;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean clip;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean clipToBounds;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private boolean clipToOutline;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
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
    private long outlineSize;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int compositingStrategy;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int blendMode;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private s1 colorFilter;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean shouldManuallySetCenterPivot;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long pivotOffset;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float scaleX;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float scaleY;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private float shadowElevation;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private long ambientShadowColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private long spotShadowColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private float rotationX;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private float rotationY;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private float rotationZ;
    public static final int G = 8;
    private static final AtomicBoolean I = new AtomicBoolean(true);

    public f(View view, long j11, m1 m1Var, x4.a aVar) {
        this.ownerId = j11;
        this.canvasHolder = m1Var;
        this.canvasDrawScope = aVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", view);
        this.renderNode = renderNodeCreate;
        s.Companion companion = l6.s.INSTANCE;
        this.size = companion.a();
        this.outlineSize = companion.a();
        if (I.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            Y(renderNodeCreate);
            T();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        if (H) {
            throw new NoClassDefFoundError();
        }
        renderNodeCreate.setClipToBounds(false);
        b.Companion companion2 = b.INSTANCE;
        S(companion2.a());
        this.compositingStrategy = companion2.a();
        this.blendMode = c1.INSTANCE.B();
        this.alpha = 1.0f;
        this.pivotOffset = u4.e.INSTANCE.b();
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        r1.Companion companion3 = r1.INSTANCE;
        this.ambientShadowColor = companion3.a();
        this.spotShadowColor = companion3.a();
        this.cameraDistance = 8.0f;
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

    private final void S(int compositingStrategy) {
        RenderNode renderNode = this.renderNode;
        b.Companion companion = b.INSTANCE;
        if (b.e(compositingStrategy, companion.c())) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        } else if (b.e(compositingStrategy, companion.b())) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.layerPaint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint V() {
        Paint paint = this.layerPaint;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.layerPaint = paint2;
        return paint2;
    }

    private final boolean W() {
        return (!b.e(getCompositingStrategy(), b.INSTANCE.c()) && c1.E(getBlendMode(), c1.INSTANCE.B()) && getColorFilter() == null) ? false : true;
    }

    private final void X() {
        if (W()) {
            S(b.INSTANCE.c());
        } else {
            S(getCompositingStrategy());
        }
    }

    private final void Y(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            p pVar = p.f89715a;
            pVar.c(renderNode, pVar.a(renderNode));
            pVar.d(renderNode, pVar.b(renderNode));
        }
    }

    @Override // y4.d
    public void A(float f11) {
        this.rotationZ = f11;
        this.renderNode.setRotation(f11);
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
        Canvas canvasStart = this.renderNode.start(Math.max((int) (this.size >> 32), (int) (this.outlineSize >> 32)), Math.max((int) (this.size & 4294967295L), (int) (this.outlineSize & 4294967295L)));
        try {
            m1 m1Var = this.canvasHolder;
            Canvas internalCanvas = m1Var.getAndroidCanvas().getInternalCanvas();
            m1Var.getAndroidCanvas().b(canvasStart);
            e0 androidCanvas = m1Var.getAndroidCanvas();
            x4.a aVar = this.canvasDrawScope;
            long jE = l6.t.e(this.size);
            l6.e density2 = aVar.getDrawContext().getDensity();
            l6.u layoutDirection2 = aVar.getDrawContext().getLayoutDirection();
            l1 l1VarE = aVar.getDrawContext().e();
            long jA = aVar.getDrawContext().a();
            c graphicsLayer = aVar.getDrawContext().getGraphicsLayer();
            x4.d drawContext = aVar.getDrawContext();
            drawContext.b(density);
            drawContext.c(layoutDirection);
            drawContext.i(androidCanvas);
            drawContext.g(jE);
            drawContext.f(layer);
            androidCanvas.q();
            try {
                block.invoke(aVar);
                androidCanvas.n();
                x4.d drawContext2 = aVar.getDrawContext();
                drawContext2.b(density2);
                drawContext2.c(layoutDirection2);
                drawContext2.i(l1VarE);
                drawContext2.g(jA);
                drawContext2.f(graphicsLayer);
                m1Var.getAndroidCanvas().b(internalCanvas);
                this.renderNode.end(canvasStart);
                G(false);
            } catch (Throwable th2) {
                androidCanvas.n();
                x4.d drawContext3 = aVar.getDrawContext();
                drawContext3.b(density2);
                drawContext3.c(layoutDirection2);
                drawContext3.i(l1VarE);
                drawContext3.g(jA);
                drawContext3.f(graphicsLayer);
                throw th2;
            }
        } catch (Throwable th3) {
            this.renderNode.end(canvasStart);
            throw th3;
        }
    }

    @Override // y4.d
    public void G(boolean z11) {
        this.isInvalidated = z11;
    }

    @Override // y4.d
    public void H(Outline outline, long outlineSize) {
        this.outlineSize = outlineSize;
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
        DisplayListCanvas displayListCanvasD = f0.d(canvas);
        kotlin.jvm.internal.s.g(displayListCanvasD, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasD.drawRenderNode(this.renderNode);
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
            this.shouldManuallySetCenterPivot = true;
            this.renderNode.setPivotX(((int) (this.size >> 32)) / 2.0f);
            this.renderNode.setPivotY(((int) (4294967295L & this.size)) / 2.0f);
        } else {
            this.shouldManuallySetCenterPivot = false;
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

    public final void T() {
        o.f89714a.a(this.renderNode);
    }

    /* JADX INFO: renamed from: U, reason: from getter */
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
        if (c1.E(this.blendMode, i11)) {
            return;
        }
        this.blendMode = i11;
        V().setXfermode(new PorterDuffXfermode(d0.b(i11)));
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
        if (s1Var == null) {
            X();
            return;
        }
        S(b.INSTANCE.c());
        RenderNode renderNode = this.renderNode;
        Paint paintV = V();
        paintV.setColorFilter(g0.b(s1Var));
        renderNode.setLayerPaint(paintV);
    }

    @Override // y4.d
    public void g(float f11) {
        this.alpha = f11;
        this.renderNode.setAlpha(f11);
    }

    @Override // y4.d
    public void h() {
        T();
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
        if (Build.VERSION.SDK_INT >= 28) {
            this.ambientShadowColor = j11;
            p.f89715a.c(this.renderNode, t1.j(j11));
        }
    }

    @Override // y4.d
    public void n(float f11) {
        this.scaleX = f11;
        this.renderNode.setScaleX(f11);
    }

    @Override // y4.d
    public void o(int x11, int y11, long size) {
        int i11 = (int) (size >> 32);
        int i12 = (int) (4294967295L & size);
        this.renderNode.setLeftTopRightBottom(x11, y11, x11 + i11, y11 + i12);
        if (l6.s.e(this.size, size)) {
            return;
        }
        if (this.shouldManuallySetCenterPivot) {
            this.renderNode.setPivotX(i11 / 2.0f);
            this.renderNode.setPivotY(i12 / 2.0f);
        }
        this.size = size;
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
        if (Build.VERSION.SDK_INT >= 28) {
            this.spotShadowColor = j11;
            p.f89715a.d(this.renderNode, t1.j(j11));
        }
    }

    @Override // y4.d
    public boolean s() {
        return this.renderNode.isValid();
    }

    @Override // y4.d
    public void t(float f11) {
        this.cameraDistance = f11;
        this.renderNode.setCameraDistance(-f11);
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

    @Override // y4.d
    public void B(y3 y3Var) {
    }

    public /* synthetic */ f(View view, long j11, m1 m1Var, x4.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, j11, (i11 & 4) != 0 ? new m1() : m1Var, (i11 & 8) != 0 ? new x4.a() : aVar);
    }
}
