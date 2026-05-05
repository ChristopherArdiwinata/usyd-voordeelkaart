package z4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.u;
import u4.e;
import u4.g;
import u4.h;
import u4.k;
import v4.l1;
import v4.o3;
import v4.r0;
import v4.s1;
import x4.f;
import z30.l;

/* JADX INFO: compiled from: Painter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\t*\u00020\u0014H$¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00172\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010!\u001a\u00020\t*\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0016\u0010&\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010+R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010-R\u0014\u00101\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lz4/c;", "", "<init>", "()V", "Lv4/o3;", "l", "()Lv4/o3;", "Lv4/s1;", "colorFilter", "Ll30/j0;", "g", "(Lv4/s1;)V", "", "alpha", "f", "(F)V", "Ll6/u;", "rtl", "i", "(Ll6/u;)V", "Lx4/f;", "m", "(Lx4/f;)V", "", "a", "(F)Z", "b", "(Lv4/s1;)Z", "layoutDirection", "e", "(Ll6/u;)Z", "Lu4/k;", "size", "j", "(Lx4/f;JFLv4/s1;)V", "Lv4/o3;", "layerPaint", "Z", "useLayer", "c", "Lv4/s1;", "d", "F", "Ll6/u;", "Lkotlin/Function1;", "Lz30/l;", "drawLambda", "k", "()J", "intrinsicSize", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f91912g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private o3 layerPaint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean useLayer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private s1 colorFilter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float alpha = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private u layoutDirection = u.Ltr;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l<f, j0> drawLambda = new a();

    /* JADX INFO: compiled from: Painter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements l<f, j0> {
        a() {
            super(1);
        }

        public final void a(f fVar) {
            c.this.m(fVar);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(f fVar) {
            a(fVar);
            return j0.f45804a;
        }
    }

    private final void f(float alpha) {
        if (this.alpha == alpha) {
            return;
        }
        if (!a(alpha)) {
            if (alpha == 1.0f) {
                o3 o3Var = this.layerPaint;
                if (o3Var != null) {
                    o3Var.g(alpha);
                }
                this.useLayer = false;
            } else {
                l().g(alpha);
                this.useLayer = true;
            }
        }
        this.alpha = alpha;
    }

    private final void g(s1 colorFilter) {
        if (s.e(this.colorFilter, colorFilter)) {
            return;
        }
        if (!b(colorFilter)) {
            if (colorFilter == null) {
                o3 o3Var = this.layerPaint;
                if (o3Var != null) {
                    o3Var.f(null);
                }
                this.useLayer = false;
            } else {
                l().f(colorFilter);
                this.useLayer = true;
            }
        }
        this.colorFilter = colorFilter;
    }

    private final void i(u rtl) {
        if (this.layoutDirection != rtl) {
            e(rtl);
            this.layoutDirection = rtl;
        }
    }

    private final o3 l() {
        o3 o3Var = this.layerPaint;
        if (o3Var != null) {
            return o3Var;
        }
        o3 o3VarA = r0.a();
        this.layerPaint = o3VarA;
        return o3VarA;
    }

    protected boolean a(float alpha) {
        return false;
    }

    protected boolean b(s1 colorFilter) {
        return false;
    }

    protected boolean e(u layoutDirection) {
        return false;
    }

    public final void j(f fVar, long j11, float f11, s1 s1Var) {
        f(f11);
        g(s1Var);
        i(fVar.getLayoutDirection());
        int i11 = (int) (j11 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.a() >> 32)) - Float.intBitsToFloat(i11);
        int i12 = (int) (j11 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.a() & 4294967295L)) - Float.intBitsToFloat(i12);
        fVar.getDrawContext().getTransform().j(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f11 > 0.0f) {
            try {
                if (Float.intBitsToFloat(i11) > 0.0f && Float.intBitsToFloat(i12) > 0.0f) {
                    if (this.useLayer) {
                        long jC = e.INSTANCE.c();
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i11);
                        g gVarC = h.c(jC, k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i12))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32)));
                        l1 l1VarE = fVar.getDrawContext().e();
                        try {
                            l1VarE.h(gVarC, l());
                            m(fVar);
                            l1VarE.n();
                        } catch (Throwable th2) {
                            l1VarE.n();
                            throw th2;
                        }
                    } else {
                        m(fVar);
                    }
                }
            } catch (Throwable th3) {
                fVar.getDrawContext().getTransform().j(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th3;
            }
        }
        fVar.getDrawContext().getTransform().j(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public abstract long k();

    protected abstract void m(f fVar);
}
