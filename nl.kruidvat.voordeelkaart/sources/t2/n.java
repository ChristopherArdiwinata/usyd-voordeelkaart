package t2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import l6.s;
import o4.m;

/* JADX INFO: compiled from: AspectRatio.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ#\u0010\u0018\u001a\u00020\u0017*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ#\u0010\"\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010\u001fJ#\u0010#\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lt2/n;", "Ln5/e0;", "Lo4/m$c;", "", "aspectRatio", "", "matchHeightConstraintsFirst", "<init>", "(FZ)V", "Ll6/c;", "Ll6/s;", "a3", "(J)J", "enforceConstraints", "f3", "(JZ)J", "e3", "h3", "g3", "Ll5/x0;", "Ll5/u0;", "measurable", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "", OTUXParamsKeys.OT_UX_HEIGHT, "v", "(Ll5/w;Ll5/v;I)I", "M", OTUXParamsKeys.OT_UX_WIDTH, "G", "C", "p", "F", "getAspectRatio", "()F", "c3", "(F)V", "q", "Z", "getMatchHeightConstraintsFirst", "()Z", "d3", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class n extends m.c implements n5.e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float aspectRatio;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean matchHeightConstraintsFirst;

    public n(float f11, boolean z11) {
        this.aspectRatio = f11;
        this.matchHeightConstraintsFirst = z11;
    }

    private final long a3(long j11) {
        if (this.matchHeightConstraintsFirst) {
            long jE3 = e3(j11, true);
            s.Companion companion = l6.s.INSTANCE;
            if (!l6.s.e(jE3, companion.a())) {
                return jE3;
            }
            long jF3 = f3(j11, true);
            if (!l6.s.e(jF3, companion.a())) {
                return jF3;
            }
            long jG3 = g3(j11, true);
            if (!l6.s.e(jG3, companion.a())) {
                return jG3;
            }
            long jH3 = h3(j11, true);
            if (!l6.s.e(jH3, companion.a())) {
                return jH3;
            }
            long jE32 = e3(j11, false);
            if (!l6.s.e(jE32, companion.a())) {
                return jE32;
            }
            long jF32 = f3(j11, false);
            if (!l6.s.e(jF32, companion.a())) {
                return jF32;
            }
            long jG32 = g3(j11, false);
            if (!l6.s.e(jG32, companion.a())) {
                return jG32;
            }
            long jH32 = h3(j11, false);
            if (!l6.s.e(jH32, companion.a())) {
                return jH32;
            }
        } else {
            long jF33 = f3(j11, true);
            s.Companion companion2 = l6.s.INSTANCE;
            if (!l6.s.e(jF33, companion2.a())) {
                return jF33;
            }
            long jE33 = e3(j11, true);
            if (!l6.s.e(jE33, companion2.a())) {
                return jE33;
            }
            long jH33 = h3(j11, true);
            if (!l6.s.e(jH33, companion2.a())) {
                return jH33;
            }
            long jG33 = g3(j11, true);
            if (!l6.s.e(jG33, companion2.a())) {
                return jG33;
            }
            long jF34 = f3(j11, false);
            if (!l6.s.e(jF34, companion2.a())) {
                return jF34;
            }
            long jE34 = e3(j11, false);
            if (!l6.s.e(jE34, companion2.a())) {
                return jE34;
            }
            long jH34 = h3(j11, false);
            if (!l6.s.e(jH34, companion2.a())) {
                return jH34;
            }
            long jG34 = g3(j11, false);
            if (!l6.s.e(jG34, companion2.a())) {
                return jG34;
            }
        }
        return l6.s.INSTANCE.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b3(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.M(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    private final long e3(long j11, boolean z11) {
        int iRound;
        int iK = l6.c.k(j11);
        return (iK == Integer.MAX_VALUE || (iRound = Math.round(((float) iK) * this.aspectRatio)) <= 0 || (z11 && !l.c(j11, iRound, iK))) ? l6.s.INSTANCE.a() : l6.s.c((((long) iRound) << 32) | (((long) iK) & 4294967295L));
    }

    private final long f3(long j11, boolean z11) {
        int iRound;
        int iL = l6.c.l(j11);
        return (iL == Integer.MAX_VALUE || (iRound = Math.round(((float) iL) / this.aspectRatio)) <= 0 || (z11 && !l.c(j11, iL, iRound))) ? l6.s.INSTANCE.a() : l6.s.c((((long) iL) << 32) | (((long) iRound) & 4294967295L));
    }

    private final long g3(long j11, boolean z11) {
        int iM = l6.c.m(j11);
        int iRound = Math.round(iM * this.aspectRatio);
        return (iRound <= 0 || (z11 && !l.c(j11, iRound, iM))) ? l6.s.INSTANCE.a() : l6.s.c((((long) iRound) << 32) | (((long) iM) & 4294967295L));
    }

    private final long h3(long j11, boolean z11) {
        int iN = l6.c.n(j11);
        int iRound = Math.round(iN / this.aspectRatio);
        return (iRound <= 0 || (z11 && !l.c(j11, iN, iRound))) ? l6.s.INSTANCE.a() : l6.s.c((((long) iN) << 32) | (((long) iRound) & 4294967295L));
    }

    @Override // n5.e0
    public int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return i11 != Integer.MAX_VALUE ? Math.round(i11 / this.aspectRatio) : interfaceC2454v.s(i11);
    }

    @Override // n5.e0
    public int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return i11 != Integer.MAX_VALUE ? Math.round(i11 / this.aspectRatio) : interfaceC2454v.W(i11);
    }

    @Override // n5.e0
    public int M(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return i11 != Integer.MAX_VALUE ? Math.round(i11 * this.aspectRatio) : interfaceC2454v.m0(i11);
    }

    public final void c3(float f11) {
        this.aspectRatio = f11;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        long jA3 = a3(j11);
        if (!l6.s.e(jA3, l6.s.INSTANCE.a())) {
            j11 = l6.c.INSTANCE.c((int) (jA3 >> 32), (int) (jA3 & 4294967295L));
        }
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: t2.m
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n.b3(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public final void d3(boolean z11) {
        this.matchHeightConstraintsFirst = z11;
    }

    @Override // n5.e0
    public int v(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return i11 != Integer.MAX_VALUE ? Math.round(i11 * this.aspectRatio) : interfaceC2454v.j0(i11);
    }
}
