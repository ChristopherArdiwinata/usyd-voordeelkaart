package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0006J#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lt2/z1;", "Lt2/v1;", "Ln5/e0;", "Lt2/o4;", "insets", "<init>", "(Lt2/o4;)V", "ancestorConsumedInsets", "b3", "(Lt2/o4;)Lt2/o4;", "Ll30/j0;", "e3", "()V", "l3", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "r", "Lt2/o4;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class z1 extends v1 implements n5.e0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private o4 insets;

    public z1(o4 o4Var) {
        this.insets = o4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k3(AbstractC2444s1 abstractC2444s1, int i11, int i12, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, i11, i12, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    @Override // t2.v1
    public o4 b3(o4 ancestorConsumedInsets) {
        return r4.j(ancestorConsumedInsets, this.insets);
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        final int iA = getConsumedInsets().a(interfaceC2461x0, interfaceC2461x0.getLayoutDirection()) - getAncestorConsumedInsets().a(interfaceC2461x0, interfaceC2461x0.getLayoutDirection());
        final int iD = getConsumedInsets().d(interfaceC2461x0) - getAncestorConsumedInsets().d(interfaceC2461x0);
        int iC = (getConsumedInsets().c(interfaceC2461x0, interfaceC2461x0.getLayoutDirection()) - getAncestorConsumedInsets().c(interfaceC2461x0, interfaceC2461x0.getLayoutDirection())) + iA;
        int iB = (getConsumedInsets().b(interfaceC2461x0) - getAncestorConsumedInsets().b(interfaceC2461x0)) + iD;
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.d.i(j11, -iC, -iB));
        return InterfaceC2461x0.U1(interfaceC2461x0, l6.d.g(j11, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + iC), l6.d.f(j11, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iB), null, new z30.l() { // from class: t2.y1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return z1.k3(abstractC2444s1N0, iA, iD, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    @Override // t2.v1
    public void e3() {
        super.e3();
        n5.h0.b(this);
    }

    public final void l3(o4 insets) {
        if (kotlin.jvm.internal.s.e(insets, this.insets)) {
            return;
        }
        this.insets = insets;
        e3();
    }
}
