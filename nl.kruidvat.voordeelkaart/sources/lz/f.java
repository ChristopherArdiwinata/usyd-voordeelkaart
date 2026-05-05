package lz;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.C2415l0;
import kotlin.C3507t6;
import kotlin.C3804c0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import n2.f0;
import o4.k;
import o4.m;
import r2.l;
import z30.q;

/* JADX INFO: compiled from: ModifierExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lo4/m;", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "d", "(Lo4/m;Lz30/a;)Lo4/m;", "", "visible", "f", "(Lo4/m;Z)Lo4/m;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final m d(m mVar, final z30.a<j0> onClick) {
        s.i(mVar, "<this>");
        s.i(onClick, "onClick");
        return k.c(mVar, null, new q() { // from class: lz.d
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f.e(onClick, (m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m e(z30.a aVar, m composed, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composed, "$this$composed");
        interfaceC3901q.Y(1351544045);
        if (C3804c0.m()) {
            C3804c0.q(1351544045, i11, -1, "com.ovolab.aswgandalf.ui.core.ext.clickableRippleEffect.<anonymous> (ModifierExt.kt:44)");
        }
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = l.a();
            interfaceC3901q.w(objE);
        }
        m mVarL = f0.l(composed, (r2.m) objE, C3507t6.e(false, 0.0f, 0L, 7, null), false, null, null, aVar, 28, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarL;
    }

    public static final m f(m mVar, final boolean z11) {
        s.i(mVar, "<this>");
        return C2415l0.a(mVar, new q() { // from class: lz.c
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f.g(z11, (InterfaceC2461x0) obj, (InterfaceC2451u0) obj2, (l6.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 g(final boolean z11, InterfaceC2461x0 layout, InterfaceC2451u0 measurable, l6.c cVar) {
        s.i(layout, "$this$layout");
        s.i(measurable, "measurable");
        final AbstractC2444s1 abstractC2444s1N0 = measurable.n0(cVar.getValue());
        return InterfaceC2461x0.U1(layout, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: lz.e
            @Override // z30.l
            public final Object invoke(Object obj) {
                return f.h(z11, abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(boolean z11, AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a layout) {
        s.i(layout, "$this$layout");
        if (z11) {
            AbstractC2444s1.a.M(layout, abstractC2444s1, 0, 0, 0.0f, 4, null);
        }
        return j0.f45804a;
    }
}
