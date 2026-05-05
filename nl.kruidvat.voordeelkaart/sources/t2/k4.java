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
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.m;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J#\u0010\u0018\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J#\u0010\u0019\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001f¨\u0006#"}, d2 = {"Lt2/k4;", "Ln5/e0;", "Lo4/m$c;", "Ll6/i;", "minWidth", "minHeight", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "", OTUXParamsKeys.OT_UX_HEIGHT, "v", "(Ll5/w;Ll5/v;I)I", "M", OTUXParamsKeys.OT_UX_WIDTH, "G", "C", "p", "F", "getMinWidth-D9Ej5fM", "()F", "c3", "(F)V", "q", "getMinHeight-D9Ej5fM", "b3", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class k4 extends m.c implements n5.e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float minWidth;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float minHeight;

    public /* synthetic */ k4(float f11, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11, f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a3(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.M(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    @Override // n5.e0
    public int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        int iS = interfaceC2454v.s(i11);
        int iO0 = !Float.isNaN(this.minHeight) ? interfaceC2457w.O0(this.minHeight) : 0;
        return iS < iO0 ? iO0 : iS;
    }

    @Override // n5.e0
    public int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        int iW = interfaceC2454v.W(i11);
        int iO0 = !Float.isNaN(this.minHeight) ? interfaceC2457w.O0(this.minHeight) : 0;
        return iW < iO0 ? iO0 : iW;
    }

    @Override // n5.e0
    public int M(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        int iM0 = interfaceC2454v.m0(i11);
        int iO0 = !Float.isNaN(this.minWidth) ? interfaceC2457w.O0(this.minWidth) : 0;
        return iM0 < iO0 ? iO0 : iM0;
    }

    public final void b3(float f11) {
        this.minHeight = f11;
    }

    public final void c3(float f11) {
        this.minWidth = f11;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        int iN;
        int iM;
        if (Float.isNaN(this.minWidth) || l6.c.n(j11) != 0) {
            iN = l6.c.n(j11);
        } else {
            int iO0 = interfaceC2461x0.O0(this.minWidth);
            iN = l6.c.l(j11);
            if (iO0 < 0) {
                iO0 = 0;
            }
            if (iO0 <= iN) {
                iN = iO0;
            }
        }
        int iL = l6.c.l(j11);
        if (Float.isNaN(this.minHeight) || l6.c.m(j11) != 0) {
            iM = l6.c.m(j11);
        } else {
            int iO02 = interfaceC2461x0.O0(this.minHeight);
            iM = l6.c.k(j11);
            int i11 = iO02 >= 0 ? iO02 : 0;
            if (i11 <= iM) {
                iM = i11;
            }
        }
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.d.a(iN, iL, iM, l6.c.k(j11)));
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: t2.j4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return k4.a3(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    @Override // n5.e0
    public int v(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        int iJ0 = interfaceC2454v.j0(i11);
        int iO0 = !Float.isNaN(this.minWidth) ? interfaceC2457w.O0(this.minWidth) : 0;
        return iJ0 < iO0 ? iO0 : iJ0;
    }

    private k4(float f11, float f12) {
        this.minWidth = f11;
        this.minHeight = f12;
    }
}
