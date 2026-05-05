package y4;

import android.graphics.Matrix;
import android.graphics.Outline;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import v4.l1;
import v4.r1;
import v4.s1;
import v4.y3;

/* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b`\u0018\u0000 02\u00020\u0001:\u00010J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070\u0019H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"R\u001c\u0010(\u001a\u00020#8&@&X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010.\u001a\u00020)8&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u00104\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00108\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R\u001e\u0010>\u001a\u0004\u0018\u0001098&@&X¦\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010@\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u00101\"\u0004\b?\u00103R\u001c\u0010C\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u00101\"\u0004\bB\u00103R\u001c\u0010F\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u00101\"\u0004\bE\u00103R\u001c\u0010I\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u00101\"\u0004\bH\u00103R\u001c\u0010L\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u00101\"\u0004\bK\u00103R\u001c\u0010P\u001a\u00020M8&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u0010+\"\u0004\bO\u0010-R\u001c\u0010S\u001a\u00020M8&@&X¦\u000e¢\u0006\f\u001a\u0004\bQ\u0010+\"\u0004\bR\u0010-R\u001c\u0010V\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bT\u00101\"\u0004\bU\u00103R\u001c\u0010X\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bW\u00101\"\u0004\b\u0003\u00103R\u001c\u0010[\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bY\u00101\"\u0004\bZ\u00103R\u001c\u0010^\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\\\u00101\"\u0004\b]\u00103R\u001c\u0010d\u001a\u00020_8&@&X¦\u000e¢\u0006\f\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001e\u0010j\u001a\u0004\u0018\u00010e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001c\u0010k\u001a\u00020_8&@&X¦\u000e¢\u0006\f\u001a\u0004\bk\u0010a\"\u0004\bl\u0010cR\u0014\u0010n\u001a\u00020_8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010aR\u0014\u0010p\u001a\u00020_8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006qÀ\u0006\u0001"}, d2 = {"Ly4/d;", "", "", "x", "y", "Ll6/s;", "size", "Ll30/j0;", "o", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Landroid/graphics/Outline;J)V", "Lv4/l1;", "canvas", "M", "(Lv4/l1;)V", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "Ly4/c;", "layer", "Lkotlin/Function1;", "Lx4/f;", "block", "F", "(Ll6/e;Ll6/u;Ly4/c;Lz30/l;)V", "h", "()V", "Landroid/graphics/Matrix;", "C", "()Landroid/graphics/Matrix;", "Ly4/b;", "l", "()I", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(I)V", "compositingStrategy", "Lu4/e;", "getPivotOffset-F1C5BW0", "()J", "O", "(J)V", "pivotOffset", "", "a", "()F", "g", "(F)V", "alpha", "Lv4/c1;", "e", "c", "blendMode", "Lv4/s1;", "b", "()Lv4/s1;", "f", "(Lv4/s1;)V", "colorFilter", "n", "scaleX", "N", "E", "scaleY", "J", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "translationX", "I", "i", "translationY", "Q", "z", "shadowElevation", "Lv4/r1;", "u", "m", "ambientShadowColor", "v", "r", "spotShadowColor", "K", "w", "rotationX", "j", "rotationY", "k", "A", "rotationZ", "p", "t", "cameraDistance", "", "getClip", "()Z", "q", "(Z)V", "clip", "Lv4/y3;", "d", "()Lv4/y3;", "B", "(Lv4/y3;)V", "renderEffect", "isInvalidated", "G", m20.a.f49006c, "supportsSoftwareRendering", "s", "hasDisplayList", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f89631a;

    /* JADX INFO: renamed from: y4.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ly4/d$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lx4/f;", "Ll30/j0;", "b", "Lz30/l;", "a", "()Lz30/l;", "DefaultDrawBlock", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f89631a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final z30.l<x4.f, j0> DefaultDrawBlock = C1311a.f89633b;

        /* JADX INFO: renamed from: y4.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {2, 0, 0})
        static final class C1311a extends kotlin.jvm.internal.u implements z30.l<x4.f, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C1311a f89633b = new C1311a();

            C1311a() {
                super(1);
            }

            public final void a(x4.f fVar) {
                x4.f.i0(fVar, r1.INSTANCE.g(), 0L, 0L, 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowNoTitle, null);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(x4.f fVar) {
                a(fVar);
                return j0.f45804a;
            }
        }

        private Companion() {
        }

        public final z30.l<x4.f, j0> a() {
            return DefaultDrawBlock;
        }
    }

    void A(float f11);

    void B(y3 y3Var);

    Matrix C();

    /* JADX INFO: renamed from: D */
    default boolean getSupportsSoftwareRendering() {
        return false;
    }

    void E(float f11);

    void F(l6.e density, l6.u layoutDirection, c layer, z30.l<? super x4.f, j0> block);

    void G(boolean z11);

    void H(Outline outline, long outlineSize);

    /* JADX INFO: renamed from: I */
    float getTranslationY();

    /* JADX INFO: renamed from: J */
    float getTranslationX();

    /* JADX INFO: renamed from: K */
    float getRotationX();

    void L(float f11);

    void M(l1 canvas);

    /* JADX INFO: renamed from: N */
    float getScaleY();

    void O(long j11);

    void P(int i11);

    /* JADX INFO: renamed from: Q */
    float getShadowElevation();

    /* JADX INFO: renamed from: a */
    float getAlpha();

    /* JADX INFO: renamed from: b */
    s1 getColorFilter();

    void c(int i11);

    y3 d();

    /* JADX INFO: renamed from: e */
    int getBlendMode();

    void f(s1 s1Var);

    void g(float f11);

    void h();

    void i(float f11);

    /* JADX INFO: renamed from: j */
    float getRotationY();

    /* JADX INFO: renamed from: k */
    float getRotationZ();

    /* JADX INFO: renamed from: l */
    int getCompositingStrategy();

    void m(long j11);

    void n(float f11);

    void o(int x11, int y11, long size);

    /* JADX INFO: renamed from: p */
    float getCameraDistance();

    void q(boolean z11);

    void r(long j11);

    default boolean s() {
        return true;
    }

    void t(float f11);

    /* JADX INFO: renamed from: u */
    long getAmbientShadowColor();

    /* JADX INFO: renamed from: v */
    long getSpotShadowColor();

    void w(float f11);

    void x(float f11);

    /* JADX INFO: renamed from: y */
    float getScaleX();

    void z(float f11);
}
