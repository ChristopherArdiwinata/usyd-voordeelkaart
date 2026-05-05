package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"Lt2/l3;", "Ln5/e0;", "Lo4/m$c;", "Lt2/h3;", "paddingValues", "<init>", "(Lt2/h3;)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "Lt2/h3;", "getPaddingValues", "()Lt2/h3;", "b3", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class l3 extends m.c implements n5.e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private h3 paddingValues;

    public l3(h3 h3Var) {
        this.paddingValues = h3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a3(AbstractC2444s1 abstractC2444s1, int i11, int i12, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, i11, i12, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    public final void b3(h3 h3Var) {
        this.paddingValues = h3Var;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        float fB = this.paddingValues.b(interfaceC2461x0.getLayoutDirection());
        float top = this.paddingValues.getTop();
        float fC = this.paddingValues.c(interfaceC2461x0.getLayoutDirection());
        float bottom = this.paddingValues.getBottom();
        float f11 = 0;
        if (!((l6.i.i(bottom, l6.i.j(f11)) >= 0) & (l6.i.i(fB, l6.i.j(f11)) >= 0) & (l6.i.i(top, l6.i.j(f11)) >= 0) & (l6.i.i(fC, l6.i.j(f11)) >= 0))) {
            u2.a.a("Padding must be non-negative");
        }
        final int iO0 = interfaceC2461x0.O0(fB);
        int iO02 = interfaceC2461x0.O0(fC) + iO0;
        final int iO03 = interfaceC2461x0.O0(top);
        int iO04 = interfaceC2461x0.O0(bottom) + iO03;
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.d.i(j11, -iO02, -iO04));
        return InterfaceC2461x0.U1(interfaceC2461x0, l6.d.g(j11, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + iO02), l6.d.f(j11, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iO04), null, new z30.l() { // from class: t2.k3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l3.a3(abstractC2444s1N0, iO0, iO03, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }
}
