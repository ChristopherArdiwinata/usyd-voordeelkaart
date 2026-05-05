package w3;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003BI\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012*\u0010\u000b\u001a&\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00028\u00000\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0018\u001a\u00020\u0017*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fRF\u0010\u000b\u001a&\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00028\u00000\t0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lw3/d1;", "T", "Lo4/m$c;", "Ln5/e0;", "Lw3/y;", "state", "Lkotlin/Function2;", "Ll6/s;", "Ll6/c;", "Ll30/s;", "Lw3/w0;", "anchors", "Lp2/y1;", "orientation", "<init>", "(Lw3/y;Lz30/p;Lp2/y1;)V", "Ll30/j0;", "J2", "()V", "Ll5/x0;", "Ll5/u0;", "measurable", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "Lw3/y;", "getState", "()Lw3/y;", "f3", "(Lw3/y;)V", "q", "Lz30/p;", "getAnchors", "()Lz30/p;", "d3", "(Lz30/p;)V", "r", "Lp2/y1;", "getOrientation", "()Lp2/y1;", "e3", "(Lp2/y1;)V", "", "x", "Z", "didLookahead", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d1<T> extends m.c implements n5.e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private y<T> state;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private z30.p<? super l6.s, ? super l6.c, ? extends l30.s<? extends w0<T>, ? extends T>> anchors;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private EnumC2622y1 orientation;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean didLookahead;

    public d1(y<T> yVar, z30.p<? super l6.s, ? super l6.c, ? extends l30.s<? extends w0<T>, ? extends T>> pVar, EnumC2622y1 enumC2622y1) {
        this.state = yVar;
        this.anchors = pVar;
        this.orientation = enumC2622y1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b3(InterfaceC2461x0 interfaceC2461x0, d1 d1Var, final AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        final float fC = interfaceC2461x0.C0() ? d1Var.state.p().c(d1Var.state.y()) : d1Var.state.C();
        EnumC2622y1 enumC2622y1 = d1Var.orientation;
        final float f11 = enumC2622y1 == EnumC2622y1.Horizontal ? fC : 0.0f;
        if (enumC2622y1 != EnumC2622y1.Vertical) {
            fC = 0.0f;
        }
        aVar.n0(new z30.l() { // from class: w3.c1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return d1.c3(abstractC2444s1, f11, fC, (AbstractC2444s1.a) obj);
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c3(AbstractC2444s1 abstractC2444s1, float f11, float f12, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, b40.a.e(f11), b40.a.e(f12), 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    @Override // o4.m.c
    public void J2() {
        this.didLookahead = false;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(final InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        if (!interfaceC2461x0.C0() || !this.didLookahead) {
            l30.s<? extends w0<T>, ? extends T> sVarInvoke = this.anchors.invoke(l6.s.b(l6.s.c((((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L) | (((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32))), l6.c.a(j11));
            this.state.M(sVarInvoke.c(), sVarInvoke.d());
        }
        this.didLookahead = interfaceC2461x0.C0() || this.didLookahead;
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: w3.b1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return d1.b3(interfaceC2461x0, this, abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public final void d3(z30.p<? super l6.s, ? super l6.c, ? extends l30.s<? extends w0<T>, ? extends T>> pVar) {
        this.anchors = pVar;
    }

    public final void e3(EnumC2622y1 enumC2622y1) {
        this.orientation = enumC2622y1;
    }

    public final void f3(y<T> yVar) {
        this.state = yVar;
    }
}
