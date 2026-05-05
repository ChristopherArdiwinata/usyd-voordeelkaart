package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n5.h;
import n5.i;
import n5.j;
import n5.k1;
import n5.l1;
import n5.m;
import r2.k;
import u3.RippleAlpha;
import v4.r1;
import v4.u1;

/* JADX INFO: renamed from: p3.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lp3/s0;", "Ln5/m;", "Ln5/h;", "Ln5/k1;", "Lr2/k;", "interactionSource", "", "bounded", "Ll6/i;", "radius", "Lv4/u1;", "color", "<init>", "(Lr2/k;ZFLv4/u1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll30/j0;", "l3", "()V", "i3", "k3", "I2", "M0", "r", "Lr2/k;", "x", "Z", "y", "F", "A", "Lv4/u1;", "Ln5/j;", "B", "Ln5/j;", "rippleNode", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2754s0 extends m implements h, k1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final u1 color;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private j rippleNode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final k interactionSource;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: p3.s0$a */
    /* JADX INFO: compiled from: Ripple.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements u1 {
        a() {
        }

        @Override // v4.u1
        public final long a() {
            long jA = C2754s0.this.color.a();
            if (jA != 16) {
                return jA;
            }
            RippleConfiguration rippleConfiguration = (RippleConfiguration) i.a(C2754s0.this, C2646c3.f());
            return (rippleConfiguration == null || rippleConfiguration.getColor() == 16) ? C2632a3.f60143a.b(((r1) i.a(C2754s0.this, C2699k0.a())).getValue(), ((Colors) i.a(C2754s0.this, C2771v.e())).m()) : rippleConfiguration.getColor();
        }
    }

    public /* synthetic */ C2754s0(k kVar, boolean z11, float f11, u1 u1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, z11, f11, u1Var);
    }

    private final void i3() {
        this.rippleNode = Z2(u3.j.c(this.interactionSource, this.bounded, this.radius, new a(), new z30.a() { // from class: p3.r0
            @Override // z30.a
            public final Object invoke() {
                return C2754s0.j3(this.f60694a);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RippleAlpha j3(C2754s0 c2754s0) {
        RippleAlpha rippleAlpha;
        RippleConfiguration rippleConfiguration = (RippleConfiguration) i.a(c2754s0, C2646c3.f());
        return (rippleConfiguration == null || (rippleAlpha = rippleConfiguration.getRippleAlpha()) == null) ? C2632a3.f60143a.a(((r1) i.a(c2754s0, C2699k0.a())).getValue(), ((Colors) i.a(c2754s0, C2771v.e())).m()) : rippleAlpha;
    }

    private final void k3() {
        j jVar = this.rippleNode;
        if (jVar != null) {
            c3(jVar);
        }
        this.rippleNode = null;
    }

    private final void l3() {
        l1.a(this, new z30.a() { // from class: p3.q0
            @Override // z30.a
            public final Object invoke() {
                return C2754s0.m3(this.f60673a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m3(C2754s0 c2754s0) {
        if (((RippleConfiguration) i.a(c2754s0, C2646c3.f())) == null) {
            c2754s0.k3();
        } else if (c2754s0.rippleNode == null) {
            c2754s0.i3();
        }
        return j0.f45804a;
    }

    @Override // o4.m.c
    public void I2() {
        l3();
    }

    @Override // n5.k1
    public void M0() {
        l3();
    }

    private C2754s0(k kVar, boolean z11, float f11, u1 u1Var) {
        this.interactionSource = kVar;
        this.bounded = z11;
        this.radius = f11;
        this.color = u1Var;
    }
}
