package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.m;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lt2/g3;", "Ln5/e0;", "Lo4/m$c;", "Ll6/i;", "start", "top", "end", "bottom", "", "rtlAware", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "F", "getStart-D9Ej5fM", "()F", "e3", "(F)V", "q", "getTop-D9Ej5fM", "f3", "r", "getEnd-D9Ej5fM", "c3", "x", "getBottom-D9Ej5fM", "b3", "y", "Z", "getRtlAware", "()Z", "d3", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class g3 extends m.c implements n5.e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float start;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float top;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float end;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private float bottom;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean rtlAware;

    public /* synthetic */ g3(float f11, float f12, float f13, float f14, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11, f12, f13, f14, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a3(g3 g3Var, AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        if (g3Var.rtlAware) {
            AbstractC2444s1.a.M(aVar, abstractC2444s1, aVar.O0(g3Var.start), aVar.O0(g3Var.top), 0.0f, 4, null);
        } else {
            AbstractC2444s1.a.C(aVar, abstractC2444s1, aVar.O0(g3Var.start), aVar.O0(g3Var.top), 0.0f, 4, null);
        }
        return l30.j0.f45804a;
    }

    public final void b3(float f11) {
        this.bottom = f11;
    }

    public final void c3(float f11) {
        this.end = f11;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        int iO0 = interfaceC2461x0.O0(this.start) + interfaceC2461x0.O0(this.end);
        int iO02 = interfaceC2461x0.O0(this.top) + interfaceC2461x0.O0(this.bottom);
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.d.i(j11, -iO0, -iO02));
        return InterfaceC2461x0.U1(interfaceC2461x0, l6.d.g(j11, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + iO0), l6.d.f(j11, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iO02), null, new z30.l() { // from class: t2.f3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return g3.a3(this.f70561a, abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public final void d3(boolean z11) {
        this.rtlAware = z11;
    }

    public final void e3(float f11) {
        this.start = f11;
    }

    public final void f3(float f11) {
        this.top = f11;
    }

    private g3(float f11, float f12, float f13, float f14, boolean z11) {
        this.start = f11;
        this.top = f12;
        this.end = f13;
        this.bottom = f14;
        this.rtlAware = z11;
    }
}
