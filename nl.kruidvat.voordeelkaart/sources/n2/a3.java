package n2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.AbstractC2444s1;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import o4.m;
import u5.ScrollAxisRange;

/* JADX INFO: compiled from: Scroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J#\u0010\u001b\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J#\u0010\u001c\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b\b\u0010*\"\u0004\b.\u0010,¨\u0006/"}, d2 = {"Ln2/a3;", "Ln5/e0;", "Ln5/a2;", "Lo4/m$c;", "Ln2/g3;", "state", "", "reverseScrolling", "isVertical", "<init>", "(Ln2/g3;ZZ)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "", OTUXParamsKeys.OT_UX_HEIGHT, "v", "(Ll5/w;Ll5/v;I)I", OTUXParamsKeys.OT_UX_WIDTH, "G", "M", "C", "Lu5/i0;", "Ll30/j0;", "s2", "(Lu5/i0;)V", "p", "Ln2/g3;", "getState", "()Ln2/g3;", "i3", "(Ln2/g3;)V", "q", "Z", "getReverseScrolling", "()Z", "h3", "(Z)V", "r", "j3", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a3 extends m.c implements n5.e0, n5.a2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private g3 state;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean reverseScrolling;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isVertical;

    public a3(g3 g3Var, boolean z11, boolean z12) {
        this.state = g3Var;
        this.reverseScrolling = z11;
        this.isVertical = z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d3(a3 a3Var) {
        return a3Var.state.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e3(a3 a3Var) {
        return a3Var.state.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f3(a3 a3Var, int i11, final AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        int iU = a3Var.state.u();
        if (iU < 0) {
            iU = 0;
        }
        if (iU > i11) {
            iU = i11;
        }
        int i12 = a3Var.reverseScrolling ? iU - i11 : -iU;
        boolean z11 = a3Var.isVertical;
        final int i13 = z11 ? 0 : i12;
        final int i14 = z11 ? i12 : 0;
        aVar.n0(new z30.l() { // from class: n2.z2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a3.g3(abstractC2444s1, i13, i14, (AbstractC2444s1.a) obj);
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g3(AbstractC2444s1 abstractC2444s1, int i11, int i12, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.T(aVar, abstractC2444s1, i11, i12, 0.0f, null, 12, null);
        return l30.j0.f45804a;
    }

    @Override // n5.e0
    public int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        if (!this.isVertical) {
            i11 = Integer.MAX_VALUE;
        }
        return interfaceC2454v.s(i11);
    }

    @Override // n5.e0
    public int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        if (!this.isVertical) {
            i11 = Integer.MAX_VALUE;
        }
        return interfaceC2454v.W(i11);
    }

    @Override // n5.e0
    public int M(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        if (this.isVertical) {
            i11 = Integer.MAX_VALUE;
        }
        return interfaceC2454v.m0(i11);
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        b0.a(j11, this.isVertical ? EnumC2622y1.Vertical : EnumC2622y1.Horizontal);
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.c.d(j11, 0, this.isVertical ? l6.c.l(j11) : Integer.MAX_VALUE, 0, this.isVertical ? Integer.MAX_VALUE : l6.c.k(j11), 5, null));
        int iJ = f40.k.j(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), l6.c.l(j11));
        int iJ2 = f40.k.j(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), l6.c.k(j11));
        final int i11 = abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() - iJ2;
        int i12 = abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() - iJ;
        if (!this.isVertical) {
            i11 = i12;
        }
        this.state.x(i11);
        this.state.z(this.isVertical ? iJ2 : iJ);
        this.state.w(this.isVertical ? abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        return InterfaceC2461x0.U1(interfaceC2461x0, iJ, iJ2, null, new z30.l() { // from class: n2.w2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a3.f3(this.f50833a, i11, abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public final void h3(boolean z11) {
        this.reverseScrolling = z11;
    }

    public final void i3(g3 g3Var) {
        this.state = g3Var;
    }

    public final void j3(boolean z11) {
        this.isVertical = z11;
    }

    @Override // n5.a2
    public void s2(u5.i0 i0Var) {
        u5.g0.E0(i0Var, true);
        ScrollAxisRange scrollAxisRange = new ScrollAxisRange(new z30.a() { // from class: n2.x2
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(a3.d3(this.f50841a));
            }
        }, new z30.a() { // from class: n2.y2
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(a3.e3(this.f50844a));
            }
        }, this.reverseScrolling);
        if (this.isVertical) {
            u5.g0.G0(i0Var, scrollAxisRange);
        } else {
            u5.g0.i0(i0Var, scrollAxisRange);
        }
    }

    @Override // n5.e0
    public int v(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        if (this.isVertical) {
            i11 = Integer.MAX_VALUE;
        }
        return interfaceC2454v.j0(i11);
    }
}
