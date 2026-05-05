package v4;

import android.graphics.Paint;
import android.graphics.Shader;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidPaint.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0013\u0010\b\u001a\u00060\u0002j\u0002`\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u0014\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R.\u0010!\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010&\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010#\"\u0004\b$\u0010%R$\u0010(\u001a\u00020'2\u0006\u0010(\u001a\u00020'8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010)\"\u0004\b*\u0010+R$\u0010.\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010,\"\u0004\b\u0012\u0010-R$\u00102\u001a\u00020/2\u0006\u0010\u001a\u001a\u00020/8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b0\u0010,\"\u0004\b1\u0010-R$\u00105\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b3\u0010#\"\u0004\b4\u0010%R$\u00109\u001a\u0002062\u0006\u0010\u001a\u001a\u0002068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u0010,\"\u0004\b8\u0010-R$\u0010=\u001a\u00020:2\u0006\u0010\u001a\u001a\u00020:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b;\u0010,\"\u0004\b<\u0010-R$\u0010@\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b>\u0010#\"\u0004\b?\u0010%R$\u0010D\u001a\u00020A2\u0006\u0010\u001a\u001a\u00020A8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bB\u0010,\"\u0004\bC\u0010-R4\u0010I\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00112\u000e\u0010\u001a\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010M\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u00158V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010J\"\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lv4/q0;", "Lv4/o3;", "Landroid/graphics/Paint;", "internalPaint", "<init>", "(Landroid/graphics/Paint;)V", "()V", "Landroidx/compose/ui/graphics/NativePaint;", "q", "()Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "Lv4/c1;", "b", "I", "_blendMode", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "c", "Landroid/graphics/Shader;", "internalShader", "Lv4/s1;", "d", "Lv4/s1;", "internalColorFilter", "Lv4/r3;", "value", "e", "Lv4/r3;", "m", "()Lv4/r3;", "n", "(Lv4/r3;)V", "pathEffect", "", "()F", "g", "(F)V", "alpha", "Lv4/r1;", "color", "()J", "l", "(J)V", "()I", "(I)V", "blendMode", "Lv4/p3;", "getStyle-TiuSbCo", "v", "style", "x", "w", "strokeWidth", "Lv4/h4;", "j", "h", "strokeCap", "Lv4/i4;", "o", "k", "strokeJoin", "p", "t", "strokeMiterLimit", "Lv4/y2;", "u", "i", "filterQuality", "s", "()Landroid/graphics/Shader;", "r", "(Landroid/graphics/Shader;)V", "shader", "()Lv4/s1;", "f", "(Lv4/s1;)V", "colorFilter", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 implements o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Paint internalPaint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int _blendMode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Shader internalShader;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private s1 internalColorFilter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private r3 pathEffect;

    public q0(Paint paint) {
        this.internalPaint = paint;
        this._blendMode = c1.INSTANCE.B();
    }

    @Override // v4.o3
    public float a() {
        return r0.c(this.internalPaint);
    }

    @Override // v4.o3
    /* JADX INFO: renamed from: b, reason: from getter */
    public s1 getInternalColorFilter() {
        return this.internalColorFilter;
    }

    @Override // v4.o3
    public void c(int i11) {
        if (c1.E(this._blendMode, i11)) {
            return;
        }
        this._blendMode = i11;
        r0.l(this.internalPaint, i11);
    }

    @Override // v4.o3
    public long d() {
        return r0.d(this.internalPaint);
    }

    @Override // v4.o3
    /* JADX INFO: renamed from: e, reason: from getter */
    public int get_blendMode() {
        return this._blendMode;
    }

    @Override // v4.o3
    public void f(s1 s1Var) {
        this.internalColorFilter = s1Var;
        r0.n(this.internalPaint, s1Var);
    }

    @Override // v4.o3
    public void g(float f11) {
        r0.k(this.internalPaint, f11);
    }

    @Override // v4.o3
    public void h(int i11) {
        r0.r(this.internalPaint, i11);
    }

    @Override // v4.o3
    public void i(int i11) {
        r0.o(this.internalPaint, i11);
    }

    @Override // v4.o3
    public int j() {
        return r0.f(this.internalPaint);
    }

    @Override // v4.o3
    public void k(int i11) {
        r0.s(this.internalPaint, i11);
    }

    @Override // v4.o3
    public void l(long j11) {
        r0.m(this.internalPaint, j11);
    }

    @Override // v4.o3
    /* JADX INFO: renamed from: m, reason: from getter */
    public r3 getPathEffect() {
        return this.pathEffect;
    }

    @Override // v4.o3
    public void n(r3 r3Var) {
        r0.p(this.internalPaint, r3Var);
        this.pathEffect = r3Var;
    }

    @Override // v4.o3
    public int o() {
        return r0.g(this.internalPaint);
    }

    @Override // v4.o3
    public float p() {
        return r0.h(this.internalPaint);
    }

    @Override // v4.o3
    /* JADX INFO: renamed from: q, reason: from getter */
    public Paint getInternalPaint() {
        return this.internalPaint;
    }

    @Override // v4.o3
    public void r(Shader shader) {
        this.internalShader = shader;
        r0.q(this.internalPaint, shader);
    }

    @Override // v4.o3
    /* JADX INFO: renamed from: s, reason: from getter */
    public Shader getInternalShader() {
        return this.internalShader;
    }

    @Override // v4.o3
    public void t(float f11) {
        r0.t(this.internalPaint, f11);
    }

    @Override // v4.o3
    public int u() {
        return r0.e(this.internalPaint);
    }

    @Override // v4.o3
    public void v(int i11) {
        r0.v(this.internalPaint, i11);
    }

    @Override // v4.o3
    public void w(float f11) {
        r0.u(this.internalPaint, f11);
    }

    @Override // v4.o3
    public float x() {
        return r0.i(this.internalPaint);
    }

    public q0() {
        this(r0.j());
    }
}
