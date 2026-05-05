package y4;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l30.j0;
import u4.e;
import v4.c1;
import v4.f0;
import v4.l1;
import v4.m3;
import v4.o3;
import v4.q1;
import v4.q3;
import v4.r0;
import v4.r1;
import v4.s0;
import v4.s1;
import v4.x0;
import v4.y3;

/* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0099\u00012\u00020\u0001:\u0001AB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\n*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\u000eJ\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\u000eJ9\u0010/\u001a\u00020\n2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0-¢\u0006\u0004\b/\u00100J!\u00104\u001a\u00020\n2\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\nH\u0000¢\u0006\u0004\b6\u0010\u000eJ\u000f\u00107\u001a\u00020\nH\u0000¢\u0006\u0004\b7\u0010\u000eJ\u0015\u00108\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b8\u00109J+\u0010>\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020:2\b\b\u0002\u0010\t\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020:2\b\b\u0002\u0010\t\u001a\u00020;¢\u0006\u0004\b@\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\"\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010IR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010LR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010>R\u0016\u0010P\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010(R\u0016\u0010Q\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0016\u0010S\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010/R\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010\\\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010YR\u0016\u0010^\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010>R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010i\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u00106R\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR$\u0010r\u001a\u00020N2\u0006\u0010n\u001a\u00020N8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bo\u0010>\u001a\u0004\bp\u0010qR*\u0010\u0007\u001a\u00020\u00062\u0006\u0010n\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010(\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR*\u0010\t\u001a\u00020\b2\u0006\u0010n\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010(\u001a\u0004\by\u0010u\"\u0004\bz\u0010wR*\u0010}\u001a\u00020:2\u0006\u0010n\u001a\u00020:8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010(\u001a\u0004\bd\u0010u\"\u0004\b|\u0010wR2\u0010\u0081\u0001\u001a\u00020N2\u0006\u0010n\u001a\u00020N8\u0006@FX\u0086\u000e¢\u0006\u0019\n\u0004\by\u0010>\u0012\u0005\b\u0080\u0001\u0010\u000e\u001a\u0004\bX\u0010q\"\u0004\b~\u0010\u007fR\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bt\u0010\u0082\u0001R*\u0010\u0088\u0001\u001a\u00030\u0084\u00012\u0007\u0010n\u001a\u00030\u0084\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b]\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R(\u0010\u008c\u0001\u001a\u00020<2\u0006\u0010n\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bR\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R*\u0010\u008f\u0001\u001a\u00030\u008d\u00012\u0007\u0010n\u001a\u00030\u008d\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bU\u0010\u0085\u0001\"\u0006\b\u008e\u0001\u0010\u0087\u0001R.\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0090\u00012\t\u0010n\u001a\u0005\u0018\u00010\u0090\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b[\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R(\u0010\u0096\u0001\u001a\u00020<2\u0006\u0010n\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bs\u0010\u0089\u0001\"\u0006\b\u0095\u0001\u0010\u008b\u0001R(\u0010\u0098\u0001\u001a\u00020<2\u0006\u0010n\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bx\u0010\u0089\u0001\"\u0006\b\u0097\u0001\u0010\u008b\u0001R)\u0010\u009b\u0001\u001a\u00020<2\u0006\u0010n\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0099\u0001\u0010\u0089\u0001\"\u0006\b\u009a\u0001\u0010\u008b\u0001R)\u0010\u009e\u0001\u001a\u00020<2\u0006\u0010n\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009c\u0001\u0010\u0089\u0001\"\u0006\b\u009d\u0001\u0010\u008b\u0001R(\u0010 \u0001\u001a\u00020<2\u0006\u0010n\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b{\u0010\u0089\u0001\"\u0006\b\u009f\u0001\u0010\u008b\u0001R(\u0010¢\u0001\u001a\u00020<2\u0006\u0010n\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bh\u0010\u0089\u0001\"\u0006\b¡\u0001\u0010\u008b\u0001R(\u0010¤\u0001\u001a\u00020<2\u0006\u0010n\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bk\u0010\u0089\u0001\"\u0006\b£\u0001\u0010\u008b\u0001R(\u0010¦\u0001\u001a\u00020<2\u0006\u0010n\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bo\u0010\u0089\u0001\"\u0006\b¥\u0001\u0010\u008b\u0001R)\u0010©\u0001\u001a\u00020<2\u0006\u0010n\u001a\u00020<8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b§\u0001\u0010\u0089\u0001\"\u0006\b¨\u0001\u0010\u008b\u0001R/\u0010¯\u0001\u001a\u0005\u0018\u00010ª\u00012\t\u0010n\u001a\u0005\u0018\u00010ª\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R\u0013\u0010±\u0001\u001a\u00020T8F¢\u0006\u0007\u001a\u0005\b`\u0010°\u0001R)\u0010µ\u0001\u001a\u00030²\u00012\u0007\u0010n\u001a\u00030²\u00018F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b³\u0001\u0010u\"\u0005\b´\u0001\u0010wR)\u0010¸\u0001\u001a\u00030²\u00012\u0007\u0010n\u001a\u00030²\u00018F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¶\u0001\u0010u\"\u0005\b·\u0001\u0010w¨\u0006¹\u0001"}, d2 = {"Ly4/c;", "", "Ly4/d;", "impl", "<init>", "(Ly4/d;)V", "Ll6/o;", "topLeft", "Ll6/s;", "size", "Ll30/j0;", "T", "(JJ)V", "G", "()V", "Lx4/f;", "i", "(Lx4/f;)V", "graphicsLayer", "d", "(Ly4/c;)V", "Landroid/graphics/Canvas;", "androidCanvas", "i0", "(Landroid/graphics/Canvas;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, m20.a.f49006c, "E", "Landroid/graphics/RectF;", "C", "()Landroid/graphics/RectF;", "e", "Lv4/q3;", "path", "Landroid/graphics/Outline;", "j0", "(Lv4/q3;)Landroid/graphics/Outline;", "B", "()Landroid/graphics/Outline;", "f", "J", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "Lkotlin/Function1;", "block", "F", "(Ll6/e;Ll6/u;JLz30/l;)V", "Lv4/l1;", "canvas", "parentLayer", "h", "(Lv4/l1;Ly4/c;)V", "I", "g", "R", "(Lv4/q3;)V", "Lu4/e;", "Lu4/k;", "", "cornerRadius", "Z", "(JJF)V", "U", "a", "Ly4/d;", "getImpl$ui_graphics", "()Ly4/d;", "b", "Ll6/e;", "c", "Ll6/u;", "Lz30/l;", "drawBlock", "clipDrawBlock", "Landroid/graphics/Outline;", "androidOutline", "", "outlineDirty", "roundRectOutlineTopLeft", "roundRectOutlineSize", "j", "roundRectCornerRadius", "Lv4/m3;", "k", "Lv4/m3;", "internalOutline", "l", "Lv4/q3;", "outlinePath", "m", "roundRectClipPath", "n", "usePathForClip", "Lx4/a;", "o", "Lx4/a;", "softwareDrawScope", "Lv4/o3;", "p", "Lv4/o3;", "softwareLayerPaint", "", "q", "parentLayerUsages", "Ly4/a;", "r", "Ly4/a;", "childDependenciesTracker", "value", "s", "A", "()Z", "isReleased", "t", "x", "()J", "f0", "(J)V", "u", "w", "d0", "v", m20.a.f49005b, "pivotOffset", "O", "(Z)V", "getClip$annotations", "clip", "Landroid/graphics/RectF;", "pathBounds", "Ly4/b;", "()I", "Q", "(I)V", "compositingStrategy", "()F", "K", "(F)V", "alpha", "Lv4/c1;", "M", "blendMode", "Lv4/s1;", "()Lv4/s1;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lv4/s1;)V", "colorFilter", "a0", "scaleX", "b0", "scaleY", "y", "g0", "translationX", "z", "h0", "translationY", "c0", "shadowElevation", "W", "rotationX", "X", "rotationY", "Y", "rotationZ", "getCameraDistance", "N", "cameraDistance", "Lv4/y3;", "getRenderEffect", "()Lv4/y3;", "V", "(Lv4/y3;)V", "renderEffect", "()Lv4/m3;", "outline", "Lv4/r1;", "getAmbientShadowColor-0d7_KjU", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "ambientShadowColor", "getSpotShadowColor-0d7_KjU", "e0", "spotShadowColor", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    private static final boolean A;
    private static final i B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f89603z = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d impl;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Outline androidOutline;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long roundRectOutlineTopLeft;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long roundRectOutlineSize;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float roundRectCornerRadius;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private m3 internalOutline;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private q3 outlinePath;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private q3 roundRectClipPath;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean usePathForClip;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private x4.a softwareDrawScope;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private o3 softwareLayerPaint;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int parentLayerUsages;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final a childDependenciesTracker;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean isReleased;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private long topLeft;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private long pivotOffset;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean clip;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private RectF pathBounds;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private l6.e density = x4.e.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private l6.u layoutDirection = l6.u.Ltr;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super x4.f, j0> drawBlock = C1310c.f89629b;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.l<x4.f, j0> clipDrawBlock = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean outlineDirty = true;

    /* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<x4.f, j0> {
        b() {
            super(1);
        }

        public final void a(x4.f fVar) {
            q3 q3Var = c.this.outlinePath;
            if (!c.this.usePathForClip || !c.this.getClip() || q3Var == null) {
                c.this.i(fVar);
                return;
            }
            c cVar = c.this;
            int iB = q1.INSTANCE.b();
            x4.d drawContext = fVar.getDrawContext();
            long jA = drawContext.a();
            drawContext.e().q();
            try {
                drawContext.getTransform().e(q3Var, iB);
                cVar.i(fVar);
            } finally {
                drawContext.e().n();
                drawContext.g(jA);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(x4.f fVar) {
            a(fVar);
            return j0.f45804a;
        }
    }

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
        boolean zE = kotlin.jvm.internal.s.e(lowerCase, "robolectric");
        A = zE;
        B = zE ? j.f89709a : Build.VERSION.SDK_INT >= 28 ? l.f89711a : r.f89717a.a() ? k.f89710a : j.f89709a;
    }

    public c(d dVar) {
        this.impl = dVar;
        e.Companion companion = u4.e.INSTANCE;
        this.roundRectOutlineTopLeft = companion.c();
        this.roundRectOutlineSize = u4.k.INSTANCE.a();
        this.childDependenciesTracker = new a();
        dVar.q(false);
        this.topLeft = l6.o.INSTANCE.b();
        this.size = l6.s.INSTANCE.a();
        this.pivotOffset = companion.b();
    }

    private final Outline B() {
        Outline outline = this.androidOutline;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.androidOutline = outline2;
        return outline2;
    }

    private final RectF C() {
        RectF rectF = this.pathBounds;
        if (rectF != null) {
            return rectF;
        }
        RectF rectF2 = new RectF();
        this.pathBounds = rectF2;
        return rectF2;
    }

    private final void D() {
        this.parentLayerUsages++;
    }

    private final void E() {
        this.parentLayerUsages--;
        f();
    }

    private final void G() {
        this.impl.F(this.density, this.layoutDirection, this, this.clipDrawBlock);
    }

    private final void H() {
        if (this.impl.s()) {
            return;
        }
        try {
            G();
        } catch (Throwable unused) {
        }
    }

    private final void J() {
        this.internalOutline = null;
        this.outlinePath = null;
        this.roundRectOutlineSize = u4.k.INSTANCE.a();
        this.roundRectOutlineTopLeft = u4.e.INSTANCE.c();
        this.roundRectCornerRadius = 0.0f;
        this.outlineDirty = true;
        this.usePathForClip = false;
    }

    private final void T(long topLeft, long size) {
        this.impl.o(l6.o.i(topLeft), l6.o.j(topLeft), size);
    }

    private final void d(c graphicsLayer) {
        if (this.childDependenciesTracker.i(graphicsLayer)) {
            graphicsLayer.D();
        }
    }

    private final void d0(long j11) {
        if (l6.s.e(this.size, j11)) {
            return;
        }
        this.size = j11;
        T(this.topLeft, j11);
        if (this.roundRectOutlineSize == 9205357640488583168L) {
            this.outlineDirty = true;
            e();
        }
    }

    private final void e() {
        if (this.outlineDirty) {
            Outline outline = null;
            if (this.clip || v() > 0.0f) {
                q3 q3Var = this.outlinePath;
                if (q3Var != null) {
                    RectF rectFC = C();
                    if (!(q3Var instanceof s0)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    ((s0) q3Var).getInternalPath().computeBounds(rectFC, false);
                    Outline outlineJ0 = j0(q3Var);
                    if (outlineJ0 != null) {
                        outlineJ0.setAlpha(j());
                        outline = outlineJ0;
                    }
                    this.impl.H(outline, l6.s.c((4294967295L & ((long) Math.round(rectFC.height()))) | (((long) Math.round(rectFC.width())) << 32)));
                    if (this.usePathForClip && this.clip) {
                        this.impl.q(false);
                        this.impl.h();
                    } else {
                        this.impl.q(this.clip);
                    }
                } else {
                    this.impl.q(this.clip);
                    u4.k.INSTANCE.b();
                    Outline outlineB = B();
                    long jE = l6.t.e(this.size);
                    long j11 = this.roundRectOutlineTopLeft;
                    long j12 = this.roundRectOutlineSize;
                    long j13 = j12 == 9205357640488583168L ? jE : j12;
                    int i11 = (int) (j11 >> 32);
                    int i12 = (int) (j11 & 4294967295L);
                    outlineB.setRoundRect(Math.round(Float.intBitsToFloat(i11)), Math.round(Float.intBitsToFloat(i12)), Math.round(Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j13 >> 32))), Math.round(Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (j13 & 4294967295L))), this.roundRectCornerRadius);
                    outlineB.setAlpha(j());
                    this.impl.H(outlineB, l6.t.c(j13));
                }
            } else {
                this.impl.q(false);
                this.impl.H(null, l6.s.INSTANCE.a());
            }
        }
        this.outlineDirty = false;
    }

    private final void f() {
        if (this.isReleased && this.parentLayerUsages == 0) {
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(x4.f r15) {
        /*
            r14 = this;
            y4.a r0 = r14.childDependenciesTracker
            y4.c r1 = y4.a.b(r0)
            y4.a.g(r0, r1)
            f2.u0 r1 = y4.a.a(r0)
            if (r1 == 0) goto L28
            boolean r2 = r1.e()
            if (r2 == 0) goto L28
            f2.u0 r2 = y4.a.c(r0)
            if (r2 != 0) goto L22
            f2.u0 r2 = f2.i1.b()
            y4.a.f(r0, r2)
        L22:
            r2.i(r1)
            r1.m()
        L28:
            r1 = 1
            y4.a.h(r0, r1)
            z30.l<? super x4.f, l30.j0> r1 = r14.drawBlock
            r1.invoke(r15)
            r15 = 0
            y4.a.h(r0, r15)
            y4.c r1 = y4.a.d(r0)
            if (r1 == 0) goto L3e
            r1.E()
        L3e:
            f2.u0 r0 = y4.a.c(r0)
            if (r0 == 0) goto L91
            boolean r1 = r0.e()
            if (r1 == 0) goto L91
            java.lang.Object[] r1 = r0.elements
            long[] r2 = r0.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L8e
            r4 = r15
        L54:
            r5 = r2[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L89
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r15
        L6e:
            if (r9 >= r7) goto L87
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L83
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            y4.c r10 = (y4.c) r10
            r10.E()
        L83:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L6e
        L87:
            if (r7 != r8) goto L8e
        L89:
            if (r4 == r3) goto L8e
            int r4 = r4 + 1
            goto L54
        L8e:
            r0.m()
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.c.i(x4.f):void");
    }

    private final void i0(Canvas androidCanvas) {
        Canvas canvas;
        float fI = l6.o.i(this.topLeft);
        float fJ = l6.o.j(this.topLeft);
        float fI2 = l6.o.i(this.topLeft) + ((int) (this.size >> 32));
        float fJ2 = l6.o.j(this.topLeft) + ((int) (this.size & 4294967295L));
        float fJ3 = j();
        s1 s1VarM = m();
        int iK = k();
        if (fJ3 < 1.0f || !c1.E(iK, c1.INSTANCE.B()) || s1VarM != null || y4.b.e(n(), y4.b.INSTANCE.c())) {
            o3 o3VarA = this.softwareLayerPaint;
            if (o3VarA == null) {
                o3VarA = r0.a();
                this.softwareLayerPaint = o3VarA;
            }
            o3VarA.g(fJ3);
            o3VarA.c(iK);
            o3VarA.f(s1VarM);
            canvas = androidCanvas;
            canvas.saveLayer(fI, fJ, fI2, fJ2, o3VarA.getInternalPaint());
        } else {
            androidCanvas.save();
            canvas = androidCanvas;
        }
        canvas.translate(fI, fJ);
        canvas.concat(this.impl.C());
    }

    private final Outline j0(q3 path) {
        Outline outline;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 > 28 || path.e()) {
            Outline outlineB = B();
            if (i11 >= 30) {
                n.f89713a.a(outlineB, path);
            } else {
                if (!(path instanceof s0)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outlineB.setConvexPath(((s0) path).getInternalPath());
            }
            this.usePathForClip = !outlineB.canClip();
            outline = outlineB;
        } else {
            Outline outline2 = this.androidOutline;
            if (outline2 != null) {
                outline2.setEmpty();
            }
            this.usePathForClip = true;
            this.impl.G(true);
            outline = null;
        }
        this.outlinePath = path;
        return outline;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getIsReleased() {
        return this.isReleased;
    }

    public final void F(l6.e density, l6.u layoutDirection, long size, z30.l<? super x4.f, j0> block) {
        d0(size);
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.drawBlock = block;
        this.impl.G(true);
        G();
    }

    public final void I() {
        if (this.isReleased) {
            return;
        }
        this.isReleased = true;
        f();
    }

    public final void K(float f11) {
        if (this.impl.getAlpha() == f11) {
            return;
        }
        this.impl.g(f11);
    }

    public final void L(long j11) {
        if (r1.p(j11, this.impl.getAmbientShadowColor())) {
            return;
        }
        this.impl.m(j11);
    }

    public final void M(int i11) {
        if (c1.E(this.impl.getBlendMode(), i11)) {
            return;
        }
        this.impl.c(i11);
    }

    public final void N(float f11) {
        if (this.impl.getCameraDistance() == f11) {
            return;
        }
        this.impl.t(f11);
    }

    public final void O(boolean z11) {
        if (this.clip != z11) {
            this.clip = z11;
            this.outlineDirty = true;
            e();
        }
    }

    public final void P(s1 s1Var) {
        if (kotlin.jvm.internal.s.e(this.impl.getColorFilter(), s1Var)) {
            return;
        }
        this.impl.f(s1Var);
    }

    public final void Q(int i11) {
        if (y4.b.e(this.impl.getCompositingStrategy(), i11)) {
            return;
        }
        this.impl.P(i11);
    }

    public final void R(q3 path) {
        J();
        this.outlinePath = path;
        e();
    }

    public final void S(long j11) {
        if (u4.e.j(this.pivotOffset, j11)) {
            return;
        }
        this.pivotOffset = j11;
        this.impl.O(j11);
    }

    public final void U(long topLeft, long size) {
        Z(topLeft, size, 0.0f);
    }

    public final void V(y3 y3Var) {
        this.impl.d();
        if (kotlin.jvm.internal.s.e(null, y3Var)) {
            return;
        }
        this.impl.B(y3Var);
    }

    public final void W(float f11) {
        if (this.impl.getRotationX() == f11) {
            return;
        }
        this.impl.w(f11);
    }

    public final void X(float f11) {
        if (this.impl.getRotationY() == f11) {
            return;
        }
        this.impl.x(f11);
    }

    public final void Y(float f11) {
        if (this.impl.getRotationZ() == f11) {
            return;
        }
        this.impl.A(f11);
    }

    public final void Z(long topLeft, long size, float cornerRadius) {
        if (u4.e.j(this.roundRectOutlineTopLeft, topLeft) && u4.k.f(this.roundRectOutlineSize, size) && this.roundRectCornerRadius == cornerRadius && this.outlinePath == null) {
            return;
        }
        J();
        this.roundRectOutlineTopLeft = topLeft;
        this.roundRectOutlineSize = size;
        this.roundRectCornerRadius = cornerRadius;
        e();
    }

    public final void a0(float f11) {
        if (this.impl.getScaleX() == f11) {
            return;
        }
        this.impl.n(f11);
    }

    public final void b0(float f11) {
        if (this.impl.getScaleY() == f11) {
            return;
        }
        this.impl.E(f11);
    }

    public final void c0(float f11) {
        if (this.impl.getShadowElevation() == f11) {
            return;
        }
        this.impl.z(f11);
        this.outlineDirty = true;
        e();
    }

    public final void e0(long j11) {
        if (r1.p(j11, this.impl.getSpotShadowColor())) {
            return;
        }
        this.impl.r(j11);
    }

    public final void f0(long j11) {
        if (l6.o.h(this.topLeft, j11)) {
            return;
        }
        this.topLeft = j11;
        T(j11, this.size);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            r15 = this;
            y4.a r0 = r15.childDependenciesTracker
            y4.c r1 = y4.a.b(r0)
            if (r1 == 0) goto Lf
            r1.E()
            r1 = 0
            y4.a.e(r0, r1)
        Lf:
            f2.u0 r0 = y4.a.a(r0)
            if (r0 == 0) goto L5d
            java.lang.Object[] r1 = r0.elements
            long[] r2 = r0.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L5a
            r4 = 0
            r5 = r4
        L20:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L55
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L3a:
            if (r10 >= r8) goto L53
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L4f
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            y4.c r11 = (y4.c) r11
            r11.E()
        L4f:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L3a
        L53:
            if (r8 != r9) goto L5a
        L55:
            if (r5 == r3) goto L5a
            int r5 = r5 + 1
            goto L20
        L5a:
            r0.m()
        L5d:
            y4.d r0 = r15.impl
            r0.h()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.c.g():void");
    }

    public final void g0(float f11) {
        if (this.impl.getTranslationX() == f11) {
            return;
        }
        this.impl.L(f11);
    }

    public final void h(l1 canvas, c parentLayer) {
        boolean z11;
        boolean z12;
        if (this.isReleased) {
            return;
        }
        e();
        H();
        boolean z13 = v() > 0.0f;
        if (z13) {
            canvas.o();
        }
        Canvas canvasD = f0.d(canvas);
        boolean zIsHardwareAccelerated = canvasD.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            i0(canvasD);
        }
        boolean z14 = !zIsHardwareAccelerated && this.clip;
        if (z14) {
            canvas.q();
            m3 m3VarO = o();
            if (m3VarO instanceof m3.b) {
                l1.x(canvas, ((m3.b) m3VarO).getRect(), 0, 2, null);
            } else if (m3VarO instanceof m3.c) {
                q3 q3VarA = this.roundRectClipPath;
                if (q3VarA != null) {
                    q3VarA.n();
                } else {
                    q3VarA = x0.a();
                    this.roundRectClipPath = q3VarA;
                }
                q3.q(q3VarA, ((m3.c) m3VarO).getRoundRect(), null, 2, null);
                l1.l(canvas, q3VarA, 0, 2, null);
            } else {
                if (!(m3VarO instanceof m3.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                l1.l(canvas, ((m3.a) m3VarO).getPath(), 0, 2, null);
            }
        }
        if (parentLayer != null) {
            parentLayer.d(this);
        }
        if (f0.d(canvas).isHardwareAccelerated() || this.impl.getSupportsSoftwareRendering()) {
            z11 = z13;
            z12 = z14;
            this.impl.M(canvas);
        } else {
            x4.a aVar = this.softwareDrawScope;
            if (aVar == null) {
                aVar = new x4.a();
                this.softwareDrawScope = aVar;
            }
            x4.f fVar = aVar;
            l6.e eVar = this.density;
            l6.u uVar = this.layoutDirection;
            long jE = l6.t.e(this.size);
            l6.e density = fVar.getDrawContext().getDensity();
            l6.u layoutDirection = fVar.getDrawContext().getLayoutDirection();
            l1 l1VarE = fVar.getDrawContext().e();
            long jA = fVar.getDrawContext().a();
            z11 = z13;
            c graphicsLayer = fVar.getDrawContext().getGraphicsLayer();
            z12 = z14;
            x4.d drawContext = fVar.getDrawContext();
            drawContext.b(eVar);
            drawContext.c(uVar);
            drawContext.i(canvas);
            drawContext.g(jE);
            drawContext.f(this);
            canvas.q();
            try {
                i(fVar);
            } finally {
                canvas.n();
                x4.d drawContext2 = fVar.getDrawContext();
                drawContext2.b(density);
                drawContext2.c(layoutDirection);
                drawContext2.i(l1VarE);
                drawContext2.g(jA);
                drawContext2.f(graphicsLayer);
            }
        }
        if (z12) {
            canvas.n();
        }
        if (z11) {
            canvas.s();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasD.restore();
    }

    public final void h0(float f11) {
        if (this.impl.getTranslationY() == f11) {
            return;
        }
        this.impl.i(f11);
    }

    public final float j() {
        return this.impl.getAlpha();
    }

    public final int k() {
        return this.impl.getBlendMode();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    public final s1 m() {
        return this.impl.getColorFilter();
    }

    public final int n() {
        return this.impl.getCompositingStrategy();
    }

    public final m3 o() {
        m3 bVar;
        m3 m3Var = this.internalOutline;
        q3 q3Var = this.outlinePath;
        if (m3Var != null) {
            return m3Var;
        }
        if (q3Var != null) {
            m3.a aVar = new m3.a(q3Var);
            this.internalOutline = aVar;
            return aVar;
        }
        long jE = l6.t.e(this.size);
        long j11 = this.roundRectOutlineTopLeft;
        long j12 = this.roundRectOutlineSize;
        if (j12 != 9205357640488583168L) {
            jE = j12;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jE >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = fIntBitsToFloat2 + Float.intBitsToFloat((int) (jE & 4294967295L));
        float f11 = this.roundRectCornerRadius;
        if (f11 > 0.0f) {
            bVar = new m3.c(u4.j.c(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, u4.a.b((((long) Float.floatToRawIntBits(f11)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f11))))));
        } else {
            bVar = new m3.b(new u4.g(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.internalOutline = bVar;
        return bVar;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getPivotOffset() {
        return this.pivotOffset;
    }

    public final float q() {
        return this.impl.getRotationX();
    }

    public final float r() {
        return this.impl.getRotationY();
    }

    public final float s() {
        return this.impl.getRotationZ();
    }

    public final float t() {
        return this.impl.getScaleX();
    }

    public final float u() {
        return this.impl.getScaleY();
    }

    public final float v() {
        return this.impl.getShadowElevation();
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final long getTopLeft() {
        return this.topLeft;
    }

    public final float y() {
        return this.impl.getTranslationX();
    }

    public final float z() {
        return this.impl.getTranslationY();
    }

    /* JADX INFO: renamed from: y4.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {2, 0, 0})
    static final class C1310c extends kotlin.jvm.internal.u implements z30.l<x4.f, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C1310c f89629b = new C1310c();

        C1310c() {
            super(1);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(x4.f fVar) {
            a(fVar);
            return j0.f45804a;
        }

        public final void a(x4.f fVar) {
        }
    }
}
