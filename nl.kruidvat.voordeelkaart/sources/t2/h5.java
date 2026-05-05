package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R4\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lt2/h5;", "Ln5/e0;", "Lo4/m$c;", "Lt2/o0;", "direction", "", "unbounded", "Lkotlin/Function2;", "Ll6/s;", "Ll6/u;", "Ll6/o;", "alignmentCallback", "<init>", "(Lt2/o0;ZLz30/p;)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "Lt2/o0;", "getDirection", "()Lt2/o0;", "c3", "(Lt2/o0;)V", "q", "Z", "getUnbounded", "()Z", "d3", "(Z)V", "r", "Lz30/p;", "getAlignmentCallback", "()Lz30/p;", "b3", "(Lz30/p;)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class h5 extends m.c implements n5.e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private o0 direction;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean unbounded;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private z30.p<? super l6.s, ? super l6.u, l6.o> alignmentCallback;

    public h5(o0 o0Var, boolean z11, z30.p<? super l6.s, ? super l6.u, l6.o> pVar) {
        this.direction = o0Var;
        this.unbounded = z11;
        this.alignmentCallback = pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a3(h5 h5Var, int i11, AbstractC2444s1 abstractC2444s1, int i12, InterfaceC2461x0 interfaceC2461x0, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.G(aVar, abstractC2444s1, h5Var.alignmentCallback.invoke(l6.s.b(l6.s.c((((long) (i11 - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())) << 32) | (((long) (i12 - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())) & 4294967295L))), interfaceC2461x0.getLayoutDirection()).getPackedValue(), 0.0f, 2, null);
        return l30.j0.f45804a;
    }

    public final void b3(z30.p<? super l6.s, ? super l6.u, l6.o> pVar) {
        this.alignmentCallback = pVar;
    }

    public final void c3(o0 o0Var) {
        this.direction = o0Var;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(final InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        o0 o0Var = this.direction;
        o0 o0Var2 = o0.Vertical;
        int iN = o0Var != o0Var2 ? 0 : l6.c.n(j11);
        o0 o0Var3 = this.direction;
        o0 o0Var4 = o0.Horizontal;
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.d.a(iN, (this.direction == o0Var2 || !this.unbounded) ? l6.c.l(j11) : Integer.MAX_VALUE, o0Var3 == o0Var4 ? l6.c.m(j11) : 0, (this.direction == o0Var4 || !this.unbounded) ? l6.c.k(j11) : Integer.MAX_VALUE));
        final int iN2 = f40.k.n(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), l6.c.n(j11), l6.c.l(j11));
        final int iN3 = f40.k.n(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), l6.c.m(j11), l6.c.k(j11));
        return InterfaceC2461x0.U1(interfaceC2461x0, iN2, iN3, null, new z30.l() { // from class: t2.g5
            @Override // z30.l
            public final Object invoke(Object obj) {
                return h5.a3(this.f70586a, iN2, abstractC2444s1N0, iN3, interfaceC2461x0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public final void d3(boolean z11) {
        this.unbounded = z11;
    }
}
