package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2370a;
import kotlin.AbstractC2444s1;
import kotlin.C2374b;
import kotlin.C2434q;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlignmentLine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0017\u001a\u00020\u0014*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lo4/m;", "Ll5/a;", "alignmentLine", "Ll6/i;", "before", "after", "f", "(Lo4/m;Ll5/a;FF)Lo4/m;", "top", "bottom", "h", "(Lo4/m;FF)Lo4/m;", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "c", "(Ll5/x0;Ll5/a;FFLl5/u0;J)Ll5/w0;", "", "e", "(Ll5/a;)Z", "horizontal", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class a extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2370a f70493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f70494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f70495d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC2370a abstractC2370a, float f11, float f12) {
            super(1);
            this.f70493b = abstractC2370a;
            this.f70494c = f11;
            this.f70495d = f12;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("paddingFrom");
            a2Var.getProperties().b("alignmentLine", this.f70493b);
            a2Var.getProperties().b("before", l6.i.d(this.f70494c));
            a2Var.getProperties().b("after", l6.i.d(this.f70495d));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 c(InterfaceC2461x0 interfaceC2461x0, final AbstractC2370a abstractC2370a, final float f11, float f12, InterfaceC2451u0 interfaceC2451u0, long j11) {
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(e(abstractC2370a) ? l6.c.d(j11, 0, 0, 0, 0, 11, null) : l6.c.d(j11, 0, 0, 0, 0, 14, null));
        int iP = abstractC2444s1N0.P(abstractC2370a);
        if (iP == Integer.MIN_VALUE) {
            iP = 0;
        }
        int i11 = e(abstractC2370a) ? abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        int iK = (e(abstractC2370a) ? l6.c.k(j11) : l6.c.l(j11)) - i11;
        final int iN = f40.k.n((!Float.isNaN(f11) ? interfaceC2461x0.O0(f11) : 0) - iP, 0, iK);
        final int iN2 = f40.k.n(((!Float.isNaN(f12) ? interfaceC2461x0.O0(f12) : 0) - i11) + iP, 0, iK - iN);
        final int i12 = e(abstractC2370a) ? abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : Math.max(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + iN + iN2, l6.c.n(j11));
        final int iMax = e(abstractC2370a) ? Math.max(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iN + iN2, l6.c.m(j11)) : abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        return InterfaceC2461x0.U1(interfaceC2461x0, i12, iMax, null, new z30.l() { // from class: t2.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return b.d(abstractC2370a, f11, iN, i12, iN2, abstractC2444s1N0, iMax, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(AbstractC2370a abstractC2370a, float f11, int i11, int i12, int i13, AbstractC2444s1 abstractC2444s1, int i14, AbstractC2444s1.a aVar) {
        int i15;
        int i16 = e(abstractC2370a) ? 0 : !l6.i.l(f11, l6.i.INSTANCE.c()) ? i11 : (i12 - i13) - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        if (e(abstractC2370a)) {
            if (l6.i.l(f11, l6.i.INSTANCE.c())) {
                i11 = (i14 - i13) - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            }
            i15 = i11;
        } else {
            i15 = 0;
        }
        AbstractC2444s1.a.M(aVar, abstractC2444s1, i16, i15, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    private static final boolean e(AbstractC2370a abstractC2370a) {
        return abstractC2370a instanceof C2434q;
    }

    public static final o4.m f(o4.m mVar, AbstractC2370a abstractC2370a, float f11, float f12) {
        return mVar.x(new c(abstractC2370a, f11, f12, androidx.compose.ui.platform.y1.b() ? new a(abstractC2370a, f11, f12) : androidx.compose.ui.platform.y1.a(), null));
    }

    public static /* synthetic */ o4.m g(o4.m mVar, AbstractC2370a abstractC2370a, float f11, float f12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f11 = l6.i.INSTANCE.c();
        }
        if ((i11 & 4) != 0) {
            f12 = l6.i.INSTANCE.c();
        }
        return f(mVar, abstractC2370a, f11, f12);
    }

    public static final o4.m h(o4.m mVar, float f11, float f12) {
        return mVar.x(!Float.isNaN(f11) ? g(o4.m.INSTANCE, C2374b.a(), f11, 0.0f, 4, null) : o4.m.INSTANCE).x(!Float.isNaN(f12) ? g(o4.m.INSTANCE, C2374b.b(), 0.0f, f12, 2, null) : o4.m.INSTANCE);
    }
}
