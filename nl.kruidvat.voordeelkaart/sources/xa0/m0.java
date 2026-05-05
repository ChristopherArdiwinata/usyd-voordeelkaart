package xa0;

import android.text.Spanned;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.consent.Consent;
import com.ovolab.asw.consumer2.network.model.consent.ConsentGrouped;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplateGroup;
import d90.b;
import java.util.List;
import kc0.a3;
import kotlin.C1440u;
import kotlin.C3158t6;
import kotlin.C3169u9;
import kotlin.C3238b7;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.lf;
import kotlin.ug;
import n2.v2;
import n5.g;
import ra0.AccountPreferencesState;
import t2.e3;
import t2.h3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: AccountUserPreferencesScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a9\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lra0/b1;", "preferencesState", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;", "Ll30/j0;", "onToggleConsent", "Lkotlin/Function0;", "onBack", "h", "(Lra0/b1;Lz30/l;Lz30/a;Lz3/q;I)V", "", "showErrorDialog", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0 {

    /* JADX INFO: compiled from: AccountUserPreferencesScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.misc.AccountUserPreferencesScreenKt$AccountUserPreferencesScreen$2$1$1$1", f = "AccountUserPreferencesScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f86409a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f86409a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.CommunicationPreferencesPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountUserPreferencesScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.misc.AccountUserPreferencesScreenKt$AccountUserPreferencesScreen$2$1$2$1", f = "AccountUserPreferencesScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f86410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AccountPreferencesState f86411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f86412c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AccountPreferencesState accountPreferencesState, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f86411b = accountPreferencesState;
            this.f86412c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f86411b, this.f86412c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f86410a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f86411b.getError() != null) {
                m0.m(this.f86412c, true);
            }
            return l30.j0.f45804a;
        }
    }

    public static final void h(final AccountPreferencesState preferencesState, final z30.l<? super ConsentTemplate, l30.j0> onToggleConsent, final z30.a<l30.j0> onBack, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(preferencesState, "preferencesState");
        kotlin.jvm.internal.s.i(onToggleConsent, "onToggleConsent");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(687581517);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(preferencesState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onToggleConsent) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onBack) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(687581517, i12, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountUserPreferencesScreen (AccountUserPreferencesScreen.kt:45)");
            }
            interfaceC3901q2 = interfaceC3901qJ;
            C3238b7.f(null, h4.m.e(-1165767407, true, new z30.p() { // from class: xa0.f0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m0.i(onBack, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, ce0.a.c(), 0L, null, h4.m.e(-1598605028, true, new z30.q() { // from class: xa0.g0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m0.j(preferencesState, onToggleConsent, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 806879280, 445);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xa0.h0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m0.q(preferencesState, onToggleConsent, onBack, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1165767407, i11, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountUserPreferencesScreen.<anonymous> (AccountUserPreferencesScreen.kt:49)");
            }
            ug.c(null, s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_communicate_preferences, interfaceC3901q, 6), null, null, null, null, false, 0L, 0L, 0.0f, 0.0f, null, true, null, 0L, null, false, aVar, null, interfaceC3901q, 1572864, 384, 389053);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(final AccountPreferencesState accountPreferencesState, final z30.l lVar, final h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(it, "it");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(it) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1598605028, i12, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountUserPreferencesScreen.<anonymous> (AccountUserPreferencesScreen.kt:58)");
            }
            C3169u9.i(h4.m.e(1554684064, true, new z30.p() { // from class: xa0.i0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m0.k(accountPreferencesState, it, lVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), h4.m.e(553628193, true, new z30.p() { // from class: xa0.j0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m0.p(it, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), null, null, null, null, interfaceC3901q, 54, 60);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(AccountPreferencesState accountPreferencesState, h3 h3Var, final z30.l lVar, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3848i2 interfaceC3848i2;
        int i12;
        int i13;
        float f11;
        Object obj;
        int i14;
        int i15;
        Spanned spannedC;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        int i16 = 1;
        if (interfaceC3901q2.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1554684064, i11, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountUserPreferencesScreen.<anonymous>.<anonymous> (AccountUserPreferencesScreen.kt:60)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901q2.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            Object obj2 = null;
            if (objE == companion.a()) {
                objE = new a(null);
                interfaceC3901q2.w(objE);
            }
            char c11 = 6;
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901q2, 6);
            Object objE2 = interfaceC3901q2.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q2.w(objE2);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE2;
            boolean zG = interfaceC3901q2.G(accountPreferencesState);
            Object objE3 = interfaceC3901q2.E();
            if (zG || objE3 == companion.a()) {
                objE3 = new b(accountPreferencesState, interfaceC3848i22, null);
                interfaceC3901q2.w(objE3);
            }
            C3833g1.f(accountPreferencesState, (z30.p) objE3, interfaceC3901q2, 0);
            int i17 = 16;
            float f12 = 16;
            o4.m mVarN = e3.n(e3.l(v2.i(o4.m.INSTANCE, v2.d(0, interfaceC3901q2, 0, 1), false, null, false, 14, null), h3Var), l6.i.j(f12));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarN);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var2 = t2.j0.f70646a;
            interfaceC3901q2.Y(-478916314);
            int i18 = 0;
            for (Object obj3 : accountPreferencesState.c()) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    kotlin.collections.u.x();
                }
                ConsentGrouped consentGrouped = (ConsentGrouped) obj3;
                List<ConsentTemplate> consentTemplate = consentGrouped.getConsentTemplate();
                if (consentTemplate == null || consentTemplate.isEmpty()) {
                    interfaceC3848i2 = interfaceC3848i22;
                    i12 = i16;
                    i13 = i17;
                    f11 = f12;
                    obj = obj2;
                } else {
                    ConsentTemplateGroup consentTemplateGroup = consentGrouped.getConsentTemplateGroup();
                    if (consentTemplateGroup == null) {
                        interfaceC3901q2.Y(-1539600975);
                        interfaceC3901q2.R();
                        interfaceC3848i2 = interfaceC3848i22;
                        i14 = i18;
                        i13 = i17;
                        f11 = f12;
                    } else {
                        interfaceC3901q2.Y(-1539600974);
                        InterfaceC3848i2 interfaceC3848i23 = interfaceC3848i22;
                        String name = consentTemplateGroup.getName();
                        if (name == null) {
                            interfaceC3901q2.Y(1802924407);
                            interfaceC3901q2.R();
                            interfaceC3848i2 = interfaceC3848i23;
                            i14 = i18;
                            i13 = i17;
                            f11 = f12;
                            i15 = 8;
                        } else {
                            interfaceC3901q2.Y(1802924408);
                            interfaceC3848i2 = interfaceC3848i23;
                            f11 = f12;
                            i13 = i17;
                            i14 = i18;
                            i15 = 8;
                            C3423nc.o(name, e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(f12), 0.0f, l6.i.j(8), 5, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
                            interfaceC3901q2 = interfaceC3901q;
                            l30.j0 j0Var3 = l30.j0.f45804a;
                            interfaceC3901q2.R();
                        }
                        String description = consentTemplateGroup.getDescription();
                        if (description == null) {
                            interfaceC3901q2.Y(1803577329);
                        } else {
                            interfaceC3901q2.Y(1803577330);
                            lf.h(description, e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(i15), 0.0f, l6.i.j(f11), 5, null), new TextStyle(ce0.a.u0(), l6.x.g(i13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), false, interfaceC3901q2, 48, 8);
                            l30.j0 j0Var4 = l30.j0.f45804a;
                        }
                        interfaceC3901q2.R();
                        interfaceC3901q2.R();
                    }
                    List<ConsentTemplate> consentTemplate2 = consentGrouped.getConsentTemplate();
                    if (consentTemplate2 == null) {
                        interfaceC3901q2.Y(-1538226652);
                        interfaceC3901q2.R();
                        i12 = 1;
                    } else {
                        interfaceC3901q2.Y(-1538226651);
                        for (final ConsentTemplate consentTemplate3 : consentTemplate2) {
                            Consent currentConsent = consentTemplate3.getCurrentConsent();
                            Boolean active = currentConsent != null ? currentConsent.getActive() : null;
                            if (active == null) {
                                interfaceC3901q2.Y(969519090);
                                interfaceC3901q2.R();
                            } else {
                                interfaceC3901q2.Y(969519091);
                                boolean zBooleanValue = active.booleanValue();
                                String name2 = consentTemplate3.getName();
                                String description2 = consentTemplate3.getDescription();
                                if (description2 == null) {
                                    description2 = consentTemplate3.getTooltip();
                                }
                                String string = (description2 == null || (spannedC = C1440u.c(description2)) == null) ? null : spannedC.toString();
                                if (string == null) {
                                    string = "";
                                }
                                o4.m mVarP = e3.p(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 1, null);
                                boolean zX = interfaceC3901q2.X(lVar) | interfaceC3901q2.G(consentTemplate3);
                                Object objE4 = interfaceC3901q2.E();
                                if (zX || objE4 == InterfaceC3901q.INSTANCE.a()) {
                                    objE4 = new z30.a() { // from class: xa0.k0
                                        @Override // z30.a
                                        public final Object invoke() {
                                            return m0.n(lVar, consentTemplate3);
                                        }
                                    };
                                    interfaceC3901q2.w(objE4);
                                }
                                a3.c(zBooleanValue, name2, string, mVarP, (z30.a) objE4, interfaceC3901q, 3072, 0);
                                interfaceC3901q2 = interfaceC3901q;
                                l30.j0 j0Var5 = l30.j0.f45804a;
                                interfaceC3901q2.R();
                            }
                        }
                        i12 = 1;
                        interfaceC3901q2.R();
                        l30.j0 j0Var6 = l30.j0.f45804a;
                    }
                    if (i14 < kotlin.collections.u.p(accountPreferencesState.c())) {
                        interfaceC3901q2.Y(-1537421860);
                        obj = null;
                        C3353j2.h(e3.p(o4.m.INSTANCE, 0.0f, l6.i.j(f11), i12, null), l6.i.j(i12), ce0.a.x(), interfaceC3901q2, 438, 0);
                    } else {
                        obj = null;
                        interfaceC3901q2.Y(-1542969031);
                    }
                    interfaceC3901q2.R();
                }
                obj2 = obj;
                i16 = i12;
                i18 = i19;
                i17 = i13;
                interfaceC3848i22 = interfaceC3848i2;
                f12 = f11;
                c11 = 6;
            }
            final InterfaceC3848i2 interfaceC3848i24 = interfaceC3848i22;
            interfaceC3901q2.R();
            if (l(interfaceC3848i24)) {
                interfaceC3901q2.Y(-478828319);
                String error = accountPreferencesState.getError();
                if (error == null) {
                    interfaceC3901q2.Y(-1958776000);
                } else {
                    interfaceC3901q2.Y(-1958775999);
                    String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_communicate_preferences, interfaceC3901q2, 6);
                    String strB2 = s5.f.b(android.R.string.ok, interfaceC3901q2, 6);
                    Object objE5 = interfaceC3901q2.E();
                    if (objE5 == InterfaceC3901q.INSTANCE.a()) {
                        objE5 = new z30.a() { // from class: xa0.l0
                            @Override // z30.a
                            public final Object invoke() {
                                return m0.o(interfaceC3848i24);
                            }
                        };
                        interfaceC3901q2.w(objE5);
                    }
                    C3158t6.v(null, strB, error, strB2, false, (z30.a) objE5, interfaceC3901q2, 196608, 17);
                    l30.j0 j0Var7 = l30.j0.f45804a;
                }
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1964673780);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return l30.j0.f45804a;
    }

    private static final boolean l(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(z30.l lVar, ConsentTemplate consentTemplate) {
        lVar.invoke(consentTemplate);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(InterfaceC3848i2 interfaceC3848i2) {
        m(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(h3 h3Var, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(553628193, i11, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountUserPreferencesScreen.<anonymous>.<anonymous> (AccountUserPreferencesScreen.kt:155)");
            }
            cd0.k.k(x3.f(e3.o(o4.m.INSTANCE, l6.i.j(16), h3Var.getTop()), 0.0f, 1, null), null, null, null, interfaceC3901q, 48, 12);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(AccountPreferencesState accountPreferencesState, z30.l lVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        h(accountPreferencesState, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
