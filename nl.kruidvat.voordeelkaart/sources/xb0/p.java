package xb0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import d90.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kc0.FormStepUIState;
import kotlin.C3007e2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.ToolbarItem;
import kotlin.Tooltip;
import kotlin.coroutines.Continuation;
import kotlin.rg;
import n2.v2;
import n5.g;
import o4.m;
import t2.e3;
import t2.h3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: AutoDetectEmailScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0089\u0001\u0010\u000e\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, d2 = {"Lkc0/a1;", "formStepUseCase", "", "isFromCheckout", "Lkotlin/Function0;", "Ll30/j0;", "onSignup", "onLogin", "Lkotlin/Function1;", "Ltb0/kh;", "onTooltip", "onForgottenEmail", "onOpenCustomerService", "onBack", "p", "(Lkc0/a1;ZLz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "Lkc0/y0;", "state", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: compiled from: AutoDetectEmailScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.steps.AutoDetectEmailScreenKt$AutoDetectEmailScreen$8$1", f = "AutoDetectEmailScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f86758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f86759b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f86759b = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f86759b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f86758a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f86759b) {
                d80.a.f23479a.e(new b.CheckoutEnterEmailPage(null, null, null, 7, null));
            } else {
                d80.a.f23479a.e(new b.EmailAutodetectPage(null, null, null, 7, null));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(kc0.a1 a1Var, boolean z11, z30.a aVar, z30.a aVar2, z30.l lVar, z30.a aVar3, z30.a aVar4, z30.a aVar5, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        p(a1Var, z11, aVar, aVar2, lVar, aVar3, aVar4, aVar5, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final FormStepUIState E(InterfaceC3928t5<FormStepUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(z30.a aVar, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-539997483, i11, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.AutoDetectEmailScreen.<anonymous> (AutoDetectEmailScreen.kt:76)");
            }
            rg.h(null, 0L, false, null, null, null, null, 0L, kotlin.collections.u.e(new ToolbarItem(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_helpdesk, interfaceC3901q, 6), ce0.a.B(), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_helpdesk, interfaceC3901q, 6), aVar, false, null, 48, null)), false, null, aVar2, interfaceC3901q, z4.c.f91912g << 24, 0, 1791);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(final kc0.a1 r23, boolean r24, z30.a<l30.j0> r25, z30.a<l30.j0> r26, z30.l<? super kotlin.Tooltip, l30.j0> r27, z30.a<l30.j0> r28, z30.a<l30.j0> r29, z30.a<l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xb0.p.p(kc0.a1, boolean, z30.a, z30.a, z30.l, z30.a, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(z30.l lVar, final kc0.a1 a1Var, final z30.a aVar, final z30.a aVar2, final z30.a aVar3, InterfaceC3928t5 interfaceC3928t5, h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(it, "it");
        int i12 = (i11 & 6) == 0 ? i11 | (interfaceC3901q.X(it) ? 4 : 2) : i11;
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-59108768, i12, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.AutoDetectEmailScreen.<anonymous> (AutoDetectEmailScreen.kt:92)");
            }
            float f11 = 16;
            o4.m mVarI = v2.i(x3.f(e3.n(e3.l(n2.j.d(o4.m.INSTANCE, ce0.a.c(), null, 2, null), it), l6.i.j(f11)), 0.0f, 1, null), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarI);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            boolean zX = interfaceC3901q.X(E(interfaceC3928t5).d());
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                List<Field> listD = E(interfaceC3928t5).d();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listD) {
                    if (c6.a0.n(kc0.k0.a((Field) obj), c6.a0.INSTANCE.c())) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(arrayList, 10)), 16));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    l30.s sVarA = l30.z.a(((Field) it2.next()).getName(), p4.x.INSTANCE.d());
                    linkedHashMap.put(sVarA.c(), sVarA.d());
                }
                interfaceC3901q.w(linkedHashMap);
                objE = linkedHashMap;
            }
            Map map = (Map) objE;
            List<Field> listD2 = E(interfaceC3928t5).d();
            Step stepC = E(interfaceC3928t5).c();
            String title = stepC != null ? stepC.getTitle() : null;
            List<FormError> listF = E(interfaceC3928t5).f();
            if (listF == null) {
                listF = kotlin.collections.u.n();
            }
            Map mapK = E(interfaceC3928t5).k();
            if (mapK == null) {
                mapK = new HashMap();
            }
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarP = e3.p(companion2, 0.0f, l6.i.j(f11), 1, null);
            boolean zG = interfaceC3901q.G(a1Var);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.p() { // from class: xb0.b
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return p.t(a1Var, (Field) obj2, obj3);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            kc0.j0.y(listD2, mVarP, title, null, null, listF, mapK, null, null, null, null, null, map, lVar, (z30.p) objE2, null, null, interfaceC3901q, 48, 0, 102296);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_autodetect_forgotten_email_action, interfaceC3901q, 6);
            TextStyle textStyle = new TextStyle(ce0.a.s0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, i6.k.INSTANCE.d(), null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16642008, null);
            boolean zX2 = interfaceC3901q.X(aVar);
            Object objE3 = interfaceC3901q.E();
            if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: xb0.c
                    @Override // z30.a
                    public final Object invoke() {
                        return p.u(aVar);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            o4.m mVarL = ee0.l0.l(companion2, (z30.a) objE3);
            Object objE4 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE4 == companion3.a()) {
                objE4 = new z30.l() { // from class: xb0.d
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return p.v((u5.i0) obj2);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            C3423nc.o(strB, u5.w.d(mVarL, false, (z30.l) objE4, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            boolean isStepValidated = E(interfaceC3928t5).getIsStepValidated();
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_autodetect_action, interfaceC3901q, 6);
            TextStyle textStyle2 = new TextStyle(ce0.a.r(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_brand, null, null, null, 14, null);
            o4.m mVarR = e3.r(x3.h(companion2, 0.0f, 1, null), 0.0f, l6.i.j(32), 0.0f, l6.i.j(f11), 5, null);
            boolean zG2 = interfaceC3901q.G(a1Var) | interfaceC3901q.X(aVar2) | interfaceC3901q.X(aVar3);
            Object objE5 = interfaceC3901q.E();
            if (zG2 || objE5 == companion3.a()) {
                objE5 = new z30.a() { // from class: xb0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return p.w(a1Var, aVar2, aVar3);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            C3007e2.h(strB2, textStyle2, mVarR, 0L, 0L, 0L, 0.0f, null, isStepValidated, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE5, interfaceC3901q, 384, 0, 0, 8387832);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(kc0.a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(final kc0.a1 a1Var, final z30.a aVar, final z30.a aVar2) {
        a1Var.D(new z30.l() { // from class: xb0.f
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.x(aVar, a1Var, aVar2, ((Boolean) obj).booleanValue());
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(z30.a aVar, kc0.a1 a1Var, z30.a aVar2, boolean z11) {
        if (z11) {
            aVar.invoke();
        } else {
            a1Var.g();
            aVar2.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(kc0.a1 a1Var, boolean z11, z30.a aVar, z30.a aVar2, z30.l lVar, z30.a aVar3, z30.a aVar4, z30.a aVar5, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        p(a1Var, z11, aVar, aVar2, lVar, aVar3, aVar4, aVar5, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(Tooltip tooltip) {
        kotlin.jvm.internal.s.i(tooltip, "<unused var>");
        return l30.j0.f45804a;
    }
}
