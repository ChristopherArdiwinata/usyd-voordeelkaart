package lm;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.t;
import n5.e0;
import o4.m;

/* JADX INFO: compiled from: LottieAnimationSizeNode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000e\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"Llm/g;", "Lo4/m$c;", "Ln5/e0;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(II)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "I", "getWidth", "()I", "a3", "(I)V", "q", "getHeight", "Z2", "lottie-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends m.c implements e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int width;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int height;

    /* JADX INFO: compiled from: LottieAnimationSizeNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements z30.l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f48650b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC2444s1 abstractC2444s1) {
            super(1);
            this.f48650b = abstractC2444s1;
        }

        public final void a(AbstractC2444s1.a layout) {
            s.i(layout, "$this$layout");
            AbstractC2444s1.a.M(layout, this.f48650b, 0, 0, 0.0f, 4, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    public g(int i11, int i12) {
        this.width = i11;
        this.height = i12;
    }

    public final void Z2(int i11) {
        this.height = i11;
    }

    public final void a3(int i11) {
        this.width = i11;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 measure, InterfaceC2451u0 measurable, long j11) {
        s.i(measure, "$this$measure");
        s.i(measurable, "measurable");
        long jD = l6.d.d(j11, t.a(this.width, this.height));
        AbstractC2444s1 abstractC2444s1N0 = measurable.n0((l6.c.k(j11) != Integer.MAX_VALUE || l6.c.l(j11) == Integer.MAX_VALUE) ? (l6.c.l(j11) != Integer.MAX_VALUE || l6.c.k(j11) == Integer.MAX_VALUE) ? l6.d.a(l6.s.g(jD), l6.s.g(jD), l6.s.f(jD), l6.s.f(jD)) : l6.d.a((l6.s.f(jD) * this.width) / this.height, (l6.s.f(jD) * this.width) / this.height, l6.s.f(jD), l6.s.f(jD)) : l6.d.a(l6.s.g(jD), l6.s.g(jD), (l6.s.g(jD) * this.height) / this.width, (l6.s.g(jD) * this.height) / this.width));
        return InterfaceC2461x0.U1(measure, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC2444s1N0), 4, null);
    }
}
