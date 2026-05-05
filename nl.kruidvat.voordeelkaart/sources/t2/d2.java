package t2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Intrinsic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lt2/d2;", "Lt2/i2;", "Lt2/g2;", OTUXParamsKeys.OT_UX_HEIGHT, "", "enforceIncoming", "<init>", "(Lt2/g2;Z)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "a3", "(Ll5/x0;Ll5/u0;J)J", "Ll5/w;", "Ll5/v;", "", OTUXParamsKeys.OT_UX_WIDTH, "G", "(Ll5/w;Ll5/v;I)I", "C", "p", "Lt2/g2;", "getHeight", "()Lt2/g2;", "e3", "(Lt2/g2;)V", "q", "Z", "b3", "()Z", "d3", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d2 extends i2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private g2 height;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean enforceIncoming;

    public d2(g2 g2Var, boolean z11) {
        this.height = g2Var;
        this.enforceIncoming = z11;
    }

    @Override // t2.i2, n5.e0
    public int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return this.height == g2.Min ? interfaceC2454v.W(i11) : interfaceC2454v.s(i11);
    }

    @Override // t2.i2, n5.e0
    public int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return this.height == g2.Min ? interfaceC2454v.W(i11) : interfaceC2454v.s(i11);
    }

    @Override // t2.i2
    public long a3(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        int iW = this.height == g2.Min ? interfaceC2451u0.W(l6.c.l(j11)) : interfaceC2451u0.s(l6.c.l(j11));
        if (iW < 0) {
            iW = 0;
        }
        return l6.c.INSTANCE.d(iW);
    }

    @Override // t2.i2
    /* JADX INFO: renamed from: b3, reason: from getter */
    public boolean getEnforceIncoming() {
        return this.enforceIncoming;
    }

    public void d3(boolean z11) {
        this.enforceIncoming = z11;
    }

    public final void e3(g2 g2Var) {
        this.height = g2Var;
    }
}
