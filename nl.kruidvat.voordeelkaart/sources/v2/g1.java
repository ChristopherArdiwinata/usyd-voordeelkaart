package v2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: LazyItemScopeImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e¨\u0006\""}, d2 = {"Lv2/g1;", "Ln5/e0;", "Lo4/m$c;", "", "fraction", "Lz3/t5;", "", "widthState", "heightState", "<init>", "(FLz3/t5;Lz3/t5;)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "F", "getFraction", "()F", "b3", "(F)V", "q", "Lz3/t5;", "getWidthState", "()Lz3/t5;", "d3", "(Lz3/t5;)V", "r", "getHeightState", "c3", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class g1 extends m.c implements n5.e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float fraction;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3928t5<Integer> widthState;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3928t5<Integer> heightState;

    public g1(float f11, InterfaceC3928t5<Integer> interfaceC3928t5, InterfaceC3928t5<Integer> interfaceC3928t52) {
        this.fraction = f11;
        this.widthState = interfaceC3928t5;
        this.heightState = interfaceC3928t52;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a3(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    public final void b3(float f11) {
        this.fraction = f11;
    }

    public final void c3(InterfaceC3928t5<Integer> interfaceC3928t5) {
        this.heightState = interfaceC3928t5;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        InterfaceC3928t5<Integer> interfaceC3928t5 = this.widthState;
        int iRound = (interfaceC3928t5 == null || interfaceC3928t5.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(interfaceC3928t5.getValue().floatValue() * this.fraction);
        InterfaceC3928t5<Integer> interfaceC3928t52 = this.heightState;
        int iRound2 = (interfaceC3928t52 == null || interfaceC3928t52.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(interfaceC3928t52.getValue().floatValue() * this.fraction);
        int iN = iRound != Integer.MAX_VALUE ? iRound : l6.c.n(j11);
        int iM = iRound2 != Integer.MAX_VALUE ? iRound2 : l6.c.m(j11);
        if (iRound == Integer.MAX_VALUE) {
            iRound = l6.c.l(j11);
        }
        if (iRound2 == Integer.MAX_VALUE) {
            iRound2 = l6.c.k(j11);
        }
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.d.a(iN, iRound, iM, iRound2));
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: v2.f1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g1.a3(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public final void d3(InterfaceC3928t5<Integer> interfaceC3928t5) {
        this.widthState = interfaceC3928t5;
    }
}
