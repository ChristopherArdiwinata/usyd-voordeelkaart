package y4;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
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

/* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u0097\u00012\u00020\u0001:\u0001;B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0012J'\u0010!\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010'J;\u00101\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000e0.H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u000e2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010M\u001a\n J*\u0004\u0018\u00010I0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010RR\u0016\u0010W\u001a\u0004\u0018\u00010T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010BR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010>R\u0016\u0010b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010aR\"\u0010d\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bc\u0010a\u001a\u0004\bd\u0010\u0018\"\u0004\be\u0010fR\u0016\u0010h\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010aR\u0016\u0010j\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010aR\u001a\u0010m\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010>\u001a\u0004\bl\u0010@R*\u0010r\u001a\u00020n2\u0006\u0010o\u001a\u00020n8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bp\u0010^\u001a\u0004\bF\u0010q\"\u0004\b=\u0010\u0010R.\u0010x\u001a\u0004\u0018\u00010s2\b\u0010o\u001a\u0004\u0018\u00010s8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\b;\u0010v\"\u0004\bK\u0010wR*\u0010\r\u001a\u00020\f2\u0006\u0010o\u001a\u00020\f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010^\u001a\u0004\b]\u0010q\"\u0004\bz\u0010\u0010R+\u0010\u0080\u0001\u001a\u00020{2\u0006\u0010o\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b|\u00101\u001a\u0004\b}\u0010~\"\u0004\bO\u0010\u007fR\u0017\u0010\u0081\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010aR0\u0010\u0086\u0001\u001a\u00030\u0082\u00012\u0007\u0010o\u001a\u00030\u0082\u00018\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0004\b\u001e\u0010>\u001a\u0005\b\u0083\u0001\u0010@\"\u0006\b\u0084\u0001\u0010\u0085\u0001R,\u0010\u0088\u0001\u001a\u00020{2\u0006\u0010o\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0005\b\u0087\u0001\u00101\u001a\u0004\b\u001e\u0010~\"\u0004\b`\u0010\u007fR.\u0010\u008c\u0001\u001a\u00020{2\u0006\u0010o\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u00101\u001a\u0005\b\u008a\u0001\u0010~\"\u0005\b\u008b\u0001\u0010\u007fR-\u0010\u008f\u0001\u001a\u00020{2\u0006\u0010o\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0005\b\u008d\u0001\u00101\u001a\u0004\b>\u0010~\"\u0005\b\u008e\u0001\u0010\u007fR+\u0010\u0090\u0001\u001a\u00020{2\u0006\u0010o\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b8\u00101\u001a\u0004\b^\u0010~\"\u0004\bU\u0010\u007fR.\u0010\u0093\u0001\u001a\u00020{2\u0006\u0010o\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u00101\u001a\u0005\b\u0092\u0001\u0010~\"\u0005\b\u0087\u0001\u0010\u007fR/\u0010\u0095\u0001\u001a\u00030\u0094\u00012\u0007\u0010o\u001a\u00030\u0094\u00018\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0005\b\u008b\u0001\u0010>\u001a\u0004\bt\u0010@\"\u0005\b_\u0010\u0085\u0001R.\u0010\u0096\u0001\u001a\u00030\u0094\u00012\u0007\u0010o\u001a\u00030\u0094\u00018\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\b1\u0010>\u001a\u0004\by\u0010@\"\u0005\bi\u0010\u0085\u0001R,\u0010\u0098\u0001\u001a\u00020{2\u0006\u0010o\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\be\u00101\u001a\u0005\b\u0097\u0001\u0010~\"\u0004\b|\u0010\u007fR+\u0010\u0099\u0001\u001a\u00020{2\u0006\u0010o\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u00101\u001a\u0004\bX\u0010~\"\u0004\b\u001d\u0010\u007fR,\u0010\u009a\u0001\u001a\u00020{2\u0006\u0010o\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\b^\u00101\u001a\u0004\b[\u0010~\"\u0005\b\u0089\u0001\u0010\u007fR\u001c\u0010\u009b\u0001\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\r\n\u0004\b>\u0010a\u001a\u0005\b\u0091\u0001\u0010\u0018R%\u0010\u009c\u0001\u001a\u00020{2\u0006\u0010o\u001a\u00020{8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bc\u0010~\"\u0004\bp\u0010\u007fR&\u0010\u009e\u0001\u001a\u00020\u00162\u0006\u0010o\u001a\u00020\u00168V@VX\u0096\u000e¢\u0006\r\u001a\u0005\b\u009d\u0001\u0010\u0018\"\u0004\bg\u0010fR6\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00012\t\u0010o\u001a\u0005\u0018\u00010\u009f\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0006\b \u0001\u0010¡\u0001\u001a\u0005\bA\u0010¢\u0001\"\u0006\b\u008d\u0001\u0010£\u0001¨\u0006¤\u0001"}, d2 = {"Ly4/h;", "Ly4/d;", "Landroidx/compose/ui/graphics/layer/view/a;", "layerContainer", "", "ownerId", "Lv4/m1;", "canvasHolder", "Lx4/a;", "canvasDrawScope", "<init>", "(Landroidx/compose/ui/graphics/layer/view/a;JLv4/m1;Lx4/a;)V", "Ly4/b;", "compositingStrategy", "Ll30/j0;", "R", "(I)V", "Y", "()V", "Landroid/graphics/Paint;", "T", "()Landroid/graphics/Paint;", "", "V", "()Z", "W", "U", "X", "", "x", "y", "Ll6/s;", "size", "o", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Landroid/graphics/Outline;J)V", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "Ly4/c;", "layer", "Lkotlin/Function1;", "Lx4/f;", "block", "F", "(Ll6/e;Ll6/u;Ly4/c;Lz30/l;)V", "Lv4/l1;", "canvas", "M", "(Lv4/l1;)V", "Landroid/graphics/Matrix;", "C", "()Landroid/graphics/Matrix;", "h", "b", "Landroidx/compose/ui/graphics/layer/view/a;", "c", "J", "getOwnerId", "()J", "d", "Lv4/m1;", "getCanvasHolder", "()Lv4/m1;", "Ly4/s;", "e", "Ly4/s;", "viewLayer", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "f", "Landroid/content/res/Resources;", "resources", "Landroid/graphics/Rect;", "g", "Landroid/graphics/Rect;", "clipRect", "Landroid/graphics/Paint;", "layerPaint", "Landroid/graphics/Picture;", "i", "Landroid/graphics/Picture;", "picture", "j", "Lx4/a;", "pictureDrawScope", "k", "pictureCanvasHolder", "l", "I", "m", "n", "Z", "clipBoundsInvalidated", "p", "isInvalidated", "G", "(Z)V", "q", "outlineIsProvided", "r", "clipToBounds", "s", "getLayerId", "layerId", "Lv4/c1;", "value", "t", "()I", "blendMode", "Lv4/s1;", "u", "Lv4/s1;", "()Lv4/s1;", "(Lv4/s1;)V", "colorFilter", "v", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "", "w", "a", "()F", "(F)V", "alpha", "shouldManuallySetCenterPivot", "Lu4/e;", "getPivotOffset-F1C5BW0", "O", "(J)V", "pivotOffset", "z", "scaleX", "A", "N", "E", "scaleY", "B", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "translationX", "translationY", m20.a.f49006c, "Q", "shadowElevation", "Lv4/r1;", "ambientShadowColor", "spotShadowColor", "K", "rotationX", "rotationY", "rotationZ", "supportsSoftwareRendering", "cameraDistance", m20.a.f49005b, "clip", "Lv4/y3;", "renderEffect", "Lv4/y3;", "()Lv4/y3;", "(Lv4/y3;)V", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h implements d {
    public static final int L = 8;
    private static final boolean M = !r.f89717a.a();
    private static final Canvas N = new a();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private float scaleY;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private float shadowElevation;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private long ambientShadowColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private long spotShadowColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private float rotationX;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private float rotationY;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private float rotationZ;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final boolean supportsSoftwareRendering;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final androidx.compose.ui.graphics.layer.view.a layerContainer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long ownerId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m1 canvasHolder;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final s viewLayer;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Resources resources;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Rect clipRect;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Paint layerPaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Picture picture;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final x4.a pictureDrawScope;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final m1 pictureCanvasHolder;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int x;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int y;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean clipBoundsInvalidated;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isInvalidated;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean outlineIsProvided;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean clipToBounds;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final long layerId;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int blendMode;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private s1 colorFilter;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int compositingStrategy;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean shouldManuallySetCenterPivot;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private long pivotOffset;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private float scaleX;

    /* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"y4/h$a", "Landroid/graphics/Canvas;", "", "isHardwareAccelerated", "()Z", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends Canvas {
        a() {
        }

        @Override // android.graphics.Canvas
        public boolean isHardwareAccelerated() {
            return true;
        }
    }

    public h(androidx.compose.ui.graphics.layer.view.a aVar, long j11, m1 m1Var, x4.a aVar2) {
        this.layerContainer = aVar;
        this.ownerId = j11;
        this.canvasHolder = m1Var;
        s sVar = new s(aVar, m1Var, aVar2);
        this.viewLayer = sVar;
        this.resources = aVar.getResources();
        this.clipRect = new Rect();
        boolean z11 = M;
        this.picture = z11 ? new Picture() : null;
        this.pictureDrawScope = z11 ? new x4.a() : null;
        this.pictureCanvasHolder = z11 ? new m1() : null;
        aVar.addView(sVar);
        sVar.setClipBounds(null);
        this.size = l6.s.INSTANCE.a();
        this.isInvalidated = true;
        this.layerId = View.generateViewId();
        this.blendMode = c1.INSTANCE.B();
        this.compositingStrategy = b.INSTANCE.a();
        this.alpha = 1.0f;
        this.pivotOffset = u4.e.INSTANCE.c();
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        r1.Companion companion = r1.INSTANCE;
        this.ambientShadowColor = companion.a();
        this.spotShadowColor = companion.a();
        this.supportsSoftwareRendering = z11;
    }

    private final void R(int compositingStrategy) {
        s sVar = this.viewLayer;
        b.Companion companion = b.INSTANCE;
        boolean z11 = true;
        if (b.e(compositingStrategy, companion.c())) {
            this.viewLayer.setLayerType(2, this.layerPaint);
        } else if (b.e(compositingStrategy, companion.b())) {
            this.viewLayer.setLayerType(0, this.layerPaint);
            z11 = false;
        } else {
            this.viewLayer.setLayerType(0, this.layerPaint);
        }
        sVar.setCanUseCompositingLayer$ui_graphics(z11);
    }

    private final Paint T() {
        Paint paint = this.layerPaint;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.layerPaint = paint2;
        return paint2;
    }

    private final void U() {
        try {
            m1 m1Var = this.canvasHolder;
            Canvas canvas = N;
            Canvas internalCanvas = m1Var.getAndroidCanvas().getInternalCanvas();
            m1Var.getAndroidCanvas().b(canvas);
            e0 androidCanvas = m1Var.getAndroidCanvas();
            androidx.compose.ui.graphics.layer.view.a aVar = this.layerContainer;
            s sVar = this.viewLayer;
            aVar.a(androidCanvas, sVar, sVar.getDrawingTime());
            m1Var.getAndroidCanvas().b(internalCanvas);
        } catch (ClassCastException unused) {
        }
    }

    private final boolean V() {
        return b.e(getCompositingStrategy(), b.INSTANCE.c()) || W();
    }

    private final boolean W() {
        return (c1.E(getBlendMode(), c1.INSTANCE.B()) && getColorFilter() == null) ? false : true;
    }

    private final void X() {
        Rect rect;
        if (this.clipBoundsInvalidated) {
            s sVar = this.viewLayer;
            if (!S() || this.outlineIsProvided) {
                rect = null;
            } else {
                rect = this.clipRect;
                rect.left = 0;
                rect.top = 0;
                rect.right = this.viewLayer.getWidth();
                rect.bottom = this.viewLayer.getHeight();
            }
            sVar.setClipBounds(rect);
        }
    }

    private final void Y() {
        if (V()) {
            R(b.INSTANCE.c());
        } else {
            R(getCompositingStrategy());
        }
    }

    @Override // y4.d
    public void A(float f11) {
        this.rotationZ = f11;
        this.viewLayer.setRotation(f11);
    }

    @Override // y4.d
    public void B(y3 y3Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            u.f89733a.a(this.viewLayer, y3Var);
        }
    }

    @Override // y4.d
    public Matrix C() {
        return this.viewLayer.getMatrix();
    }

    @Override // y4.d
    /* JADX INFO: renamed from: D, reason: from getter */
    public boolean getSupportsSoftwareRendering() {
        return this.supportsSoftwareRendering;
    }

    @Override // y4.d
    public void E(float f11) {
        this.scaleY = f11;
        this.viewLayer.setScaleY(f11);
    }

    @Override // y4.d
    public void F(l6.e density, l6.u layoutDirection, c layer, z30.l<? super x4.f, j0> block) {
        m1 m1Var;
        Canvas canvas;
        if (this.viewLayer.getParent() == null) {
            this.layerContainer.addView(this.viewLayer);
        }
        this.viewLayer.setDrawParams(density, layoutDirection, layer, block);
        if (this.viewLayer.isAttachedToWindow()) {
            this.viewLayer.setVisibility(4);
            this.viewLayer.setVisibility(0);
            U();
            Picture picture = this.picture;
            if (picture != null) {
                long j11 = this.size;
                Canvas canvasBeginRecording = picture.beginRecording((int) (j11 >> 32), (int) (j11 & 4294967295L));
                try {
                    m1 m1Var2 = this.pictureCanvasHolder;
                    if (m1Var2 != null) {
                        Canvas internalCanvas = m1Var2.getAndroidCanvas().getInternalCanvas();
                        m1Var2.getAndroidCanvas().b(canvasBeginRecording);
                        e0 androidCanvas = m1Var2.getAndroidCanvas();
                        x4.a aVar = this.pictureDrawScope;
                        if (aVar != null) {
                            long jE = l6.t.e(this.size);
                            l6.e density2 = aVar.getDrawContext().getDensity();
                            l6.u layoutDirection2 = aVar.getDrawContext().getLayoutDirection();
                            l1 l1VarE = aVar.getDrawContext().e();
                            m1Var = m1Var2;
                            canvas = internalCanvas;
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
                        } else {
                            m1Var = m1Var2;
                            canvas = internalCanvas;
                        }
                        m1Var.getAndroidCanvas().b(canvas);
                        j0 j0Var = j0.f45804a;
                    }
                    picture.endRecording();
                } catch (Throwable th3) {
                    picture.endRecording();
                    throw th3;
                }
            }
        }
    }

    @Override // y4.d
    public void G(boolean z11) {
        this.isInvalidated = z11;
    }

    @Override // y4.d
    public void H(Outline outline, long outlineSize) {
        boolean zC = this.viewLayer.c(outline);
        if (S() && outline != null) {
            this.viewLayer.setClipToOutline(true);
            if (this.clipToBounds) {
                this.clipToBounds = false;
                this.clipBoundsInvalidated = true;
            }
        }
        this.outlineIsProvided = outline != null;
        if (zC) {
            return;
        }
        this.viewLayer.invalidate();
        U();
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
        this.viewLayer.setTranslationX(f11);
    }

    @Override // y4.d
    public void M(l1 canvas) {
        X();
        Canvas canvasD = f0.d(canvas);
        if (canvasD.isHardwareAccelerated()) {
            androidx.compose.ui.graphics.layer.view.a aVar = this.layerContainer;
            s sVar = this.viewLayer;
            aVar.a(canvas, sVar, sVar.getDrawingTime());
        } else {
            Picture picture = this.picture;
            if (picture != null) {
                canvasD.drawPicture(picture);
            }
        }
    }

    @Override // y4.d
    /* JADX INFO: renamed from: N, reason: from getter */
    public float getScaleY() {
        return this.scaleY;
    }

    @Override // y4.d
    public void O(long j11) {
        this.pivotOffset = j11;
        if ((9223372034707292159L & j11) != 9205357640488583168L) {
            this.shouldManuallySetCenterPivot = false;
            this.viewLayer.setPivotX(Float.intBitsToFloat((int) (j11 >> 32)));
            this.viewLayer.setPivotY(Float.intBitsToFloat((int) (j11 & 4294967295L)));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                t.f89732a.a(this.viewLayer);
                return;
            }
            this.shouldManuallySetCenterPivot = true;
            this.viewLayer.setPivotX(((int) (this.size >> 32)) / 2.0f);
            this.viewLayer.setPivotY(((int) (4294967295L & this.size)) / 2.0f);
        }
    }

    @Override // y4.d
    public void P(int i11) {
        this.compositingStrategy = i11;
        Y();
    }

    @Override // y4.d
    /* JADX INFO: renamed from: Q, reason: from getter */
    public float getShadowElevation() {
        return this.shadowElevation;
    }

    public boolean S() {
        return this.clipToBounds || this.viewLayer.getClipToOutline();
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
        T().setXfermode(new PorterDuffXfermode(d0.b(i11)));
        Y();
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
        T().setColorFilter(s1Var != null ? g0.b(s1Var) : null);
        Y();
    }

    @Override // y4.d
    public void g(float f11) {
        this.alpha = f11;
        this.viewLayer.setAlpha(f11);
    }

    @Override // y4.d
    public void h() {
        this.layerContainer.removeViewInLayout(this.viewLayer);
    }

    @Override // y4.d
    public void i(float f11) {
        this.translationY = f11;
        this.viewLayer.setTranslationY(f11);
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
            t.f89732a.b(this.viewLayer, t1.j(j11));
        }
    }

    @Override // y4.d
    public void n(float f11) {
        this.scaleX = f11;
        this.viewLayer.setScaleX(f11);
    }

    @Override // y4.d
    public void o(int x11, int y11, long size) {
        if (l6.s.e(this.size, size)) {
            int i11 = this.x;
            if (i11 != x11) {
                this.viewLayer.offsetLeftAndRight(x11 - i11);
            }
            int i12 = this.y;
            if (i12 != y11) {
                this.viewLayer.offsetTopAndBottom(y11 - i12);
            }
        } else {
            if (S()) {
                this.clipBoundsInvalidated = true;
            }
            int i13 = (int) (size >> 32);
            int i14 = (int) (4294967295L & size);
            this.viewLayer.layout(x11, y11, x11 + i13, y11 + i14);
            this.size = size;
            if (this.shouldManuallySetCenterPivot) {
                this.viewLayer.setPivotX(i13 / 2.0f);
                this.viewLayer.setPivotY(i14 / 2.0f);
            }
        }
        this.x = x11;
        this.y = y11;
    }

    @Override // y4.d
    /* JADX INFO: renamed from: p */
    public float getCameraDistance() {
        return this.viewLayer.getCameraDistance() / this.resources.getDisplayMetrics().densityDpi;
    }

    @Override // y4.d
    public void q(boolean z11) {
        boolean z12 = false;
        this.clipToBounds = z11 && !this.outlineIsProvided;
        this.clipBoundsInvalidated = true;
        s sVar = this.viewLayer;
        if (z11 && this.outlineIsProvided) {
            z12 = true;
        }
        sVar.setClipToOutline(z12);
    }

    @Override // y4.d
    public void r(long j11) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.spotShadowColor = j11;
            t.f89732a.c(this.viewLayer, t1.j(j11));
        }
    }

    @Override // y4.d
    public void t(float f11) {
        this.viewLayer.setCameraDistance(f11 * this.resources.getDisplayMetrics().densityDpi);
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
        this.viewLayer.setRotationX(f11);
    }

    @Override // y4.d
    public void x(float f11) {
        this.rotationY = f11;
        this.viewLayer.setRotationY(f11);
    }

    @Override // y4.d
    /* JADX INFO: renamed from: y, reason: from getter */
    public float getScaleX() {
        return this.scaleX;
    }

    @Override // y4.d
    public void z(float f11) {
        this.shadowElevation = f11;
        this.viewLayer.setElevation(f11);
    }

    public /* synthetic */ h(androidx.compose.ui.graphics.layer.view.a aVar, long j11, m1 m1Var, x4.a aVar2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, j11, (i11 & 4) != 0 ? new m1() : m1Var, (i11 & 8) != 0 ? new x4.a() : aVar2);
    }
}
