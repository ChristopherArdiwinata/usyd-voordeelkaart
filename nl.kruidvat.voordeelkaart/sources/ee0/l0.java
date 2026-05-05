package ee0;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.C2375b0;
import kotlin.C2396g1;
import kotlin.C2415l0;
import kotlin.C3507t6;
import kotlin.C3804c0;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModifierExt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0010\u001a7\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lo4/m;", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "l", "(Lo4/m;Lz30/a;)Lo4/m;", "", "enabled", "m", "(Lo4/m;ZLz30/a;)Lo4/m;", "visible", "B", "(Lo4/m;Z)Lo4/m;", "Ll6/i;", "vertical", "r", "(Lo4/m;F)Lo4/m;", "", "message", "y", "(Lo4/m;Ljava/lang/String;ZLz3/q;II)Lo4/m;", "horizontal", "o", "", "threshold", "Lee0/a1;", "visibilityModifierType", "Lkotlin/Function1;", "onVisibilityChange", "u", "(Lo4/m;ILee0/a1;Lz30/l;)Lo4/m;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 {

    /* JADX INFO: compiled from: ModifierExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26253a;

        static {
            int[] iArr = new int[a1.values().length];
            try {
                iArr[a1.HEIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f26253a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A() {
        return l30.j0.f45804a;
    }

    public static final o4.m B(o4.m mVar, final boolean z11) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        return C2415l0.a(mVar, new z30.q() { // from class: ee0.j0
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return l0.C(z11, (InterfaceC2461x0) obj, (InterfaceC2451u0) obj2, (l6.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 C(final boolean z11, InterfaceC2461x0 layout, InterfaceC2451u0 measurable, l6.c cVar) {
        kotlin.jvm.internal.s.i(layout, "$this$layout");
        kotlin.jvm.internal.s.i(measurable, "measurable");
        final AbstractC2444s1 abstractC2444s1N0 = measurable.n0(cVar.getValue());
        return InterfaceC2461x0.U1(layout, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: ee0.k0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l0.D(z11, abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(boolean z11, AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a layout) {
        kotlin.jvm.internal.s.i(layout, "$this$layout");
        if (z11) {
            AbstractC2444s1.a.M(layout, abstractC2444s1, 0, 0, 0.0f, 4, null);
        }
        return l30.j0.f45804a;
    }

    public static final o4.m l(o4.m mVar, final z30.a<l30.j0> onClick) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        return o4.k.c(mVar, null, new z30.q() { // from class: ee0.e0
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return l0.n(onClick, (o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    public static final o4.m m(o4.m mVar, boolean z11, z30.a<l30.j0> onClick) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        return z11 ? l(mVar, onClick) : mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m n(z30.a aVar, o4.m composed, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composed, "$this$composed");
        interfaceC3901q.Y(-739761245);
        if (C3804c0.m()) {
            C3804c0.q(-739761245, i11, -1, "nl.kruidvat.customer.app.ui.utils.clickableRippleEffect.<anonymous> (ModifierExt.kt:23)");
        }
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = r2.l.a();
            interfaceC3901q.w(objE);
        }
        o4.m mVarL = n2.f0.l(composed, (r2.m) objE, C3507t6.e(false, 0.0f, 0L, 7, null), false, null, null, aVar, 28, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarL;
    }

    public static final o4.m o(o4.m ignoreHorizontalPadding, final float f11) {
        kotlin.jvm.internal.s.i(ignoreHorizontalPadding, "$this$ignoreHorizontalPadding");
        return C2415l0.a(ignoreHorizontalPadding, new z30.q() { // from class: ee0.h0
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return l0.p(f11, (InterfaceC2461x0) obj, (InterfaceC2451u0) obj2, (l6.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 p(float f11, InterfaceC2461x0 layout, InterfaceC2451u0 measurable, l6.c cVar) {
        kotlin.jvm.internal.s.i(layout, "$this$layout");
        kotlin.jvm.internal.s.i(measurable, "measurable");
        final AbstractC2444s1 abstractC2444s1N0 = measurable.n0(l6.c.d(cVar.getValue(), 0, l6.c.l(cVar.getValue()) + (layout.O0(f11) * 2), 0, 0, 13, null));
        return InterfaceC2461x0.U1(layout, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: ee0.i0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l0.q(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a layout) {
        kotlin.jvm.internal.s.i(layout, "$this$layout");
        AbstractC2444s1.a.C(layout, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    public static final o4.m r(o4.m ignoreVerticalPadding, final float f11) {
        kotlin.jvm.internal.s.i(ignoreVerticalPadding, "$this$ignoreVerticalPadding");
        return C2415l0.a(ignoreVerticalPadding, new z30.q() { // from class: ee0.b0
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return l0.s(f11, (InterfaceC2461x0) obj, (InterfaceC2451u0) obj2, (l6.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 s(float f11, InterfaceC2461x0 layout, InterfaceC2451u0 measurable, l6.c cVar) {
        kotlin.jvm.internal.s.i(layout, "$this$layout");
        kotlin.jvm.internal.s.i(measurable, "measurable");
        final AbstractC2444s1 abstractC2444s1N0 = measurable.n0(l6.c.d(cVar.getValue(), 0, 0, 0, l6.c.k(cVar.getValue()) + (layout.O0(f11) * 2), 7, null));
        return InterfaceC2461x0.U1(layout, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: ee0.a0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l0.t(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a layout) {
        kotlin.jvm.internal.s.i(layout, "$this$layout");
        AbstractC2444s1.a.C(layout, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    public static final o4.m u(o4.m mVar, final int i11, a1 visibilityModifierType, final z30.l<? super Boolean, l30.j0> onVisibilityChange) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        kotlin.jvm.internal.s.i(visibilityModifierType, "visibilityModifierType");
        kotlin.jvm.internal.s.i(onVisibilityChange, "onVisibilityChange");
        return a.f26253a[visibilityModifierType.ordinal()] == 1 ? mVar.x(C2396g1.a(mVar, new z30.l() { // from class: ee0.f0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l0.w(i11, onVisibilityChange, (InterfaceC2371a0) obj);
            }
        })) : mVar.x(C2396g1.a(mVar, new z30.l() { // from class: ee0.g0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l0.x(i11, onVisibilityChange, (InterfaceC2371a0) obj);
            }
        }));
    }

    public static /* synthetic */ o4.m v(o4.m mVar, int i11, a1 a1Var, z30.l lVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            a1Var = a1.HEIGHT;
        }
        return u(mVar, i11, a1Var, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(int i11, z30.l lVar, InterfaceC2371a0 layoutCoordinates) {
        u4.g gVarB;
        kotlin.jvm.internal.s.i(layoutCoordinates, "layoutCoordinates");
        int iB = (int) (layoutCoordinates.b() & 4294967295L);
        int i12 = (i11 * iB) / 100;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (C2375b0.h(layoutCoordinates) & 4294967295L));
        float f11 = iB + fIntBitsToFloat;
        InterfaceC2371a0 interfaceC2371a0S0 = layoutCoordinates.s0();
        if (interfaceC2371a0S0 != null && (gVarB = C2375b0.b(interfaceC2371a0S0)) != null) {
            float top = gVarB.getTop();
            float f12 = i12;
            if (gVarB.getBottom() - fIntBitsToFloat <= f12 || top >= f11 - f12) {
                lVar.invoke(Boolean.FALSE);
            } else {
                lVar.invoke(Boolean.TRUE);
            }
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(int i11, z30.l lVar, InterfaceC2371a0 layoutCoordinates) {
        u4.g gVarB;
        kotlin.jvm.internal.s.i(layoutCoordinates, "layoutCoordinates");
        int iB = (int) (layoutCoordinates.b() >> 32);
        int i12 = (i11 * iB) / 100;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (C2375b0.h(layoutCoordinates) >> 32));
        float f11 = iB + fIntBitsToFloat;
        InterfaceC2371a0 interfaceC2371a0C = layoutCoordinates.C();
        if (interfaceC2371a0C != null && (gVarB = C2375b0.b(interfaceC2371a0C)) != null) {
            float left = gVarB.getLeft();
            float f12 = i12;
            if (gVarB.getRight() - fIntBitsToFloat <= f12 || left >= f11 - f12) {
                lVar.invoke(Boolean.FALSE);
            } else {
                lVar.invoke(Boolean.TRUE);
            }
        }
        return l30.j0.f45804a;
    }

    public static final o4.m y(o4.m mVar, final String message, boolean z11, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        o4.m mVarU;
        kotlin.jvm.internal.s.i(mVar, "<this>");
        kotlin.jvm.internal.s.i(message, "message");
        boolean z12 = true;
        boolean z13 = (i12 & 2) != 0 ? true : z11;
        if (C3804c0.m()) {
            C3804c0.q(168203983, i11, -1, "nl.kruidvat.customer.app.ui.utils.toastOnLongClick (ModifierExt.kt:66)");
        }
        final Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        if (z13) {
            interfaceC3901q.Y(-1564723815);
            boolean zG = interfaceC3901q.G(context);
            if ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) <= 32 || !interfaceC3901q.X(message)) && (i11 & 48) != 32) {
                z12 = false;
            }
            boolean z14 = zG | z12;
            Object objE = interfaceC3901q.E();
            if (z14 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ee0.c0
                    @Override // z30.a
                    public final Object invoke() {
                        return l0.z(context, message);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar = (z30.a) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: ee0.d0
                    @Override // z30.a
                    public final Object invoke() {
                        return l0.A();
                    }
                };
                interfaceC3901q.w(objE2);
            }
            mVarU = n2.f0.u(mVar, false, null, null, message, aVar, null, false, null, (z30.a) objE2, 231, null);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(-1564724621);
            interfaceC3901q.R();
            mVarU = mVar;
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return mVarU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(Context context, String str) {
        Toast.makeText(context, str, 0).show();
        return l30.j0.f45804a;
    }
}
