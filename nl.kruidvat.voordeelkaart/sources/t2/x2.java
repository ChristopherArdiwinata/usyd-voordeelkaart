package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: Offset.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\nJ#\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e¨\u0006$"}, d2 = {"Lt2/x2;", "Ln5/e0;", "Lo4/m$c;", "Lkotlin/Function1;", "Ll6/e;", "Ll6/o;", "offset", "", "rtlAware", "<init>", "(Lz30/l;Z)V", "Ll30/j0;", "b3", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "Lz30/l;", "getOffset", "()Lz30/l;", "setOffset", "(Lz30/l;)V", "q", "Z", "getRtlAware", "()Z", "setRtlAware", "(Z)V", "r", "D2", "shouldAutoInvalidate", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class x2 extends m.c implements n5.e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super l6.e, l6.o> offset;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean rtlAware;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    public x2(z30.l<? super l6.e, l6.o> lVar, boolean z11) {
        this.offset = lVar;
        this.rtlAware = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a3(x2 x2Var, AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        long packedValue = x2Var.offset.invoke(aVar).getPackedValue();
        if (x2Var.rtlAware) {
            AbstractC2444s1.a.T(aVar, abstractC2444s1, l6.o.i(packedValue), l6.o.j(packedValue), 0.0f, null, 12, null);
        } else {
            AbstractC2444s1.a.d0(aVar, abstractC2444s1, l6.o.i(packedValue), l6.o.j(packedValue), 0.0f, null, 12, null);
        }
        return l30.j0.f45804a;
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    public final void b3(z30.l<? super l6.e, l6.o> offset, boolean rtlAware) {
        if (this.offset != offset || this.rtlAware != rtlAware) {
            n5.h0.c(this);
        }
        this.offset = offset;
        this.rtlAware = rtlAware;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: t2.w2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return x2.a3(this.f70844a, abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }
}
