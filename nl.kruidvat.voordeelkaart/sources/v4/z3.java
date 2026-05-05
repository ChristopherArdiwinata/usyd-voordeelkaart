package v4;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;

/* JADX INFO: compiled from: GraphicsLayerScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0003R\"\u0010\u000e\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R*\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R*\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R*\u0010%\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0012\u001a\u0004\b\t\u0010\u0014\"\u0004\b$\u0010\u0016R*\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010\u0016R*\u0010.\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b\u001f\u0010+\"\u0004\b,\u0010-R*\u00101\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020)8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R*\u00105\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0012\u001a\u0004\b3\u0010\u0014\"\u0004\b4\u0010\u0016R*\u00108\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0012\u001a\u0004\b2\u0010\u0014\"\u0004\b7\u0010\u0016R*\u0010;\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0012\u001a\u0004\b6\u0010\u0014\"\u0004\b:\u0010\u0016R*\u0010>\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0012\u001a\u0004\b<\u0010\u0014\"\u0004\b=\u0010\u0016R*\u0010B\u001a\u00020?2\u0006\u0010\u0010\u001a\u00020?8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010 \u001a\u0004\b@\u0010+\"\u0004\bA\u0010-R*\u0010J\u001a\u00020C2\u0006\u0010\u0010\u001a\u00020C8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010P\u001a\u00020K2\u0006\u0010\u0010\u001a\u00020K8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010L\u001a\u0004\b9\u0010M\"\u0004\bN\u0010OR*\u0010T\u001a\u00020Q2\u0006\u0010\u0010\u001a\u00020Q8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010\t\u001a\u0004\bR\u0010\u000b\"\u0004\bS\u0010\rR\"\u0010W\u001a\u00020U8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b0\u0010 \u001a\u0004\b\b\u0010+\"\u0004\bV\u0010-R\"\u0010^\u001a\u00020X8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010e\u001a\u00020_8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR.\u0010j\u001a\u0004\u0018\u00010f2\b\u0010\u0010\u001a\u0004\u0018\u00010f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010g\u001a\u0004\bD\u0010h\"\u0004\b#\u0010iR*\u0010m\u001a\u00020k2\u0006\u0010\u0010\u001a\u00020k8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bl\u0010\t\u001a\u0004\b*\u0010\u000b\"\u0004\b\u0018\u0010\rR$\u0010s\u001a\u0004\u0018\u00010n8\u0000@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010o\u001a\u0004\b\u0012\u0010p\"\u0004\bq\u0010rR\u0014\u0010u\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\u0014R\u0014\u0010w\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u0014R.\u0010y\u001a\u0004\u0018\u00010x2\b\u0010\u0010\u001a\u0004\u0018\u00010x8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\bl\u0010}¨\u0006~"}, d2 = {"Lv4/z3;", "Lv4/d3;", "<init>", "()V", "Ll30/j0;", "Q", "V", "", "a", "I", "C", "()I", "setMutatedFields$ui", "(I)V", "mutatedFields", "", "value", "b", "F", "y", "()F", "n", "(F)V", "scaleX", "c", "N", "E", "scaleY", "d", "g", "alpha", "e", "J", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "translationX", "f", "i", "translationY", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "z", "shadowElevation", "Lv4/r1;", "h", "()J", "m", "(J)V", "ambientShadowColor", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "r", "spotShadowColor", "j", "K", "w", "rotationX", "k", "x", "rotationY", "l", "A", "rotationZ", "p", "t", "cameraDistance", "Lv4/m4;", "N0", "Q0", "transformOrigin", "Lv4/e4;", "o", "Lv4/e4;", "M", "()Lv4/e4;", "r2", "(Lv4/e4;)V", "shape", "", "Z", "()Z", "q", "(Z)V", "clip", "Lv4/x2;", "s", "k0", "compositingStrategy", "Lu4/k;", "U", "size", "Ll6/e;", "Ll6/e;", "u", "()Ll6/e;", m20.a.f49005b, "(Ll6/e;)V", "graphicsDensity", "Ll6/u;", "Ll6/u;", "v", "()Ll6/u;", "T", "(Ll6/u;)V", "layoutDirection", "Lv4/s1;", "Lv4/s1;", "()Lv4/s1;", "(Lv4/s1;)V", "colorFilter", "Lv4/c1;", "B", "blendMode", "Lv4/m3;", "Lv4/m3;", "()Lv4/m3;", "setOutline$ui", "(Lv4/m3;)V", "outline", "getDensity", "density", "N1", "fontScale", "Lv4/y3;", "renderEffect", "Lv4/y3;", "G", "()Lv4/y3;", "(Lv4/y3;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z3 implements d3 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private s1 colorFilter;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private m3 outline;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mutatedFields;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float shadowElevation;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float rotationX;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private float rotationY;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float rotationZ;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean clip;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float scaleX = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float scaleY = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float alpha = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long ambientShadowColor = e3.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long spotShadowColor = e3.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private float cameraDistance = 8.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long transformOrigin = m4.INSTANCE.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private e4 shape = x3.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int compositingStrategy = x2.INSTANCE.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long size = u4.k.INSTANCE.a();

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private l6.e graphicsDensity = l6.g.b(1.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private l6.u layoutDirection = l6.u.Ltr;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int blendMode = c1.INSTANCE.B();

    @Override // v4.d3
    public void A(float f11) {
        if (this.rotationZ == f11) {
            return;
        }
        this.mutatedFields |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        this.rotationZ = f11;
    }

    @Override // v4.d3
    public void B(y3 y3Var) {
        if (kotlin.jvm.internal.s.e(null, y3Var)) {
            return;
        }
        this.mutatedFields |= WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final int getMutatedFields() {
        return this.mutatedFields;
    }

    @Override // v4.d3
    public void E(float f11) {
        if (this.scaleY == f11) {
            return;
        }
        this.mutatedFields |= 2;
        this.scaleY = f11;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final m3 getOutline() {
        return this.outline;
    }

    public y3 G() {
        return null;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public float getShadowElevation() {
        return this.shadowElevation;
    }

    @Override // v4.d3
    /* JADX INFO: renamed from: I, reason: from getter */
    public float getTranslationY() {
        return this.translationY;
    }

    @Override // v4.d3
    /* JADX INFO: renamed from: J, reason: from getter */
    public float getTranslationX() {
        return this.translationX;
    }

    @Override // v4.d3
    /* JADX INFO: renamed from: K, reason: from getter */
    public float getRotationX() {
        return this.rotationX;
    }

    @Override // v4.d3
    public void L(float f11) {
        if (this.translationX == f11) {
            return;
        }
        this.mutatedFields |= 8;
        this.translationX = f11;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public e4 getShape() {
        return this.shape;
    }

    @Override // v4.d3
    /* JADX INFO: renamed from: N, reason: from getter */
    public float getScaleY() {
        return this.scaleY;
    }

    @Override // v4.d3
    /* JADX INFO: renamed from: N0, reason: from getter */
    public long getTransformOrigin() {
        return this.transformOrigin;
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.graphicsDensity.getFontScale();
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    public final void Q() {
        n(1.0f);
        E(1.0f);
        g(1.0f);
        L(0.0f);
        i(0.0f);
        z(0.0f);
        m(e3.a());
        r(e3.a());
        w(0.0f);
        x(0.0f);
        A(0.0f);
        t(8.0f);
        Q0(m4.INSTANCE.a());
        r2(x3.a());
        q(false);
        B(null);
        f(null);
        c(c1.INSTANCE.B());
        k0(x2.INSTANCE.a());
        U(u4.k.INSTANCE.a());
        this.outline = null;
        this.mutatedFields = 0;
    }

    @Override // v4.d3
    public void Q0(long j11) {
        if (m4.e(this.transformOrigin, j11)) {
            return;
        }
        this.mutatedFields |= 4096;
        this.transformOrigin = j11;
    }

    public final void S(l6.e eVar) {
        this.graphicsDensity = eVar;
    }

    public final void T(l6.u uVar) {
        this.layoutDirection = uVar;
    }

    public void U(long j11) {
        this.size = j11;
    }

    public final void V() {
        this.outline = getShape().a(getSize(), this.layoutDirection, this.graphicsDensity);
    }

    @Override // v4.d3
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getSize() {
        return this.size;
    }

    @Override // v4.d3
    public void c(int i11) {
        if (c1.E(this.blendMode, i11)) {
            return;
        }
        this.mutatedFields |= 524288;
        this.blendMode = i11;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    @Override // v4.d3
    public void f(s1 s1Var) {
        if (kotlin.jvm.internal.s.e(this.colorFilter, s1Var)) {
            return;
        }
        this.mutatedFields |= 262144;
        this.colorFilter = s1Var;
    }

    @Override // v4.d3
    public void g(float f11) {
        if (this.alpha == f11) {
            return;
        }
        this.mutatedFields |= 4;
        this.alpha = f11;
    }

    @Override // l6.e
    public float getDensity() {
        return this.graphicsDensity.getDensity();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public int getBlendMode() {
        return this.blendMode;
    }

    @Override // v4.d3
    public void i(float f11) {
        if (this.translationY == f11) {
            return;
        }
        this.mutatedFields |= 16;
        this.translationY = f11;
    }

    @Override // v4.d3
    /* JADX INFO: renamed from: j, reason: from getter */
    public float getRotationY() {
        return this.rotationY;
    }

    @Override // v4.d3
    /* JADX INFO: renamed from: k, reason: from getter */
    public float getRotationZ() {
        return this.rotationZ;
    }

    @Override // v4.d3
    public void k0(int i11) {
        if (x2.e(this.compositingStrategy, i11)) {
            return;
        }
        this.mutatedFields |= 32768;
        this.compositingStrategy = i11;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public boolean getClip() {
        return this.clip;
    }

    @Override // v4.d3
    public void m(long j11) {
        if (r1.p(this.ambientShadowColor, j11)) {
            return;
        }
        this.mutatedFields |= 64;
        this.ambientShadowColor = j11;
    }

    @Override // v4.d3
    public void n(float f11) {
        if (this.scaleX == f11) {
            return;
        }
        this.mutatedFields |= 1;
        this.scaleX = f11;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public s1 getColorFilter() {
        return this.colorFilter;
    }

    @Override // v4.d3
    /* JADX INFO: renamed from: p, reason: from getter */
    public float getCameraDistance() {
        return this.cameraDistance;
    }

    @Override // v4.d3
    public void q(boolean z11) {
        if (this.clip != z11) {
            this.mutatedFields |= 16384;
            this.clip = z11;
        }
    }

    @Override // v4.d3
    public void r(long j11) {
        if (r1.p(this.spotShadowColor, j11)) {
            return;
        }
        this.mutatedFields |= 128;
        this.spotShadowColor = j11;
    }

    @Override // v4.d3
    public void r2(e4 e4Var) {
        if (kotlin.jvm.internal.s.e(this.shape, e4Var)) {
            return;
        }
        this.mutatedFields |= 8192;
        this.shape = e4Var;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    @Override // v4.d3
    public void t(float f11) {
        if (this.cameraDistance == f11) {
            return;
        }
        this.mutatedFields |= 2048;
        this.cameraDistance = f11;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final l6.e getGraphicsDensity() {
        return this.graphicsDensity;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final l6.u getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // v4.d3
    public void w(float f11) {
        if (this.rotationX == f11) {
            return;
        }
        this.mutatedFields |= 256;
        this.rotationX = f11;
    }

    @Override // v4.d3
    public void x(float f11) {
        if (this.rotationY == f11) {
            return;
        }
        this.mutatedFields |= 512;
        this.rotationY = f11;
    }

    @Override // v4.d3
    /* JADX INFO: renamed from: y, reason: from getter */
    public float getScaleX() {
        return this.scaleX;
    }

    @Override // v4.d3
    public void z(float f11) {
        if (this.shadowElevation == f11) {
            return;
        }
        this.mutatedFields |= 32;
        this.shadowElevation = f11;
    }
}
