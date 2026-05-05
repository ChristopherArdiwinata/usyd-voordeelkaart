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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000f\u001a\u00020\u000e*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lt2/s0;", "Ln5/e0;", "Lo4/m$c;", "Lt2/o0;", "direction", "", "fraction", "<init>", "(Lt2/o0;F)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "Lt2/o0;", "getDirection", "()Lt2/o0;", "b3", "(Lt2/o0;)V", "q", "F", "getFraction", "()F", "c3", "(F)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class s0 extends m.c implements n5.e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private o0 direction;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float fraction;

    public s0(o0 o0Var, float f11) {
        this.direction = o0Var;
        this.fraction = f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a3(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.M(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    public final void b3(o0 o0Var) {
        this.direction = o0Var;
    }

    public final void c3(float f11) {
        this.fraction = f11;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        int iN;
        int iL;
        int iK;
        int iK2;
        if (!l6.c.h(j11) || this.direction == o0.Vertical) {
            iN = l6.c.n(j11);
            iL = l6.c.l(j11);
        } else {
            int iRound = Math.round(l6.c.l(j11) * this.fraction);
            int iN2 = l6.c.n(j11);
            iN = l6.c.l(j11);
            if (iRound < iN2) {
                iRound = iN2;
            }
            if (iRound <= iN) {
                iN = iRound;
            }
            iL = iN;
        }
        if (!l6.c.g(j11) || this.direction == o0.Horizontal) {
            int iM = l6.c.m(j11);
            iK = l6.c.k(j11);
            iK2 = iM;
        } else {
            int iRound2 = Math.round(l6.c.k(j11) * this.fraction);
            int iM2 = l6.c.m(j11);
            iK2 = l6.c.k(j11);
            if (iRound2 < iM2) {
                iRound2 = iM2;
            }
            if (iRound2 <= iK2) {
                iK2 = iRound2;
            }
            iK = iK2;
        }
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.d.a(iN, iL, iK2, iK));
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: t2.r0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return s0.a3(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }
}
