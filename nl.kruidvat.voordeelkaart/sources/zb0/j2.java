package zb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfAdditionalInformation;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import da0.CartUpdate;
import ie0.ProductUiState;
import java.util.List;
import kotlin.AbstractC1837i2;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C3317gb;
import kotlin.C3423nc;
import kotlin.C3525ua;
import kotlin.C3581ya;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3941v4;
import kotlin.C3970z5;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.TabPosition;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import kotlin.jg;
import kotlin.lf;
import kotlin.pd;
import n2.g3;
import n2.v2;
import n5.g;
import t2.e3;
import x5.TextStyle;

/* JADX INFO: compiled from: DigitalSavingsScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0081\u0001\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017²\u0006\u000e\u0010\u0016\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, d2 = {"Lzb0/l2;", "uiState", "", "Lie0/e0;", "productsState", "Lkotlin/Function0;", "Ll30/j0;", "onRefresh", "Lzb0/u1;", "productsDetails", "onBack", "Lkotlin/Function2;", "Lda0/f;", "Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;", "onUpdateCart", "onClearErrors", "onOpenClub", "q", "(Lzb0/l2;Ljava/util/List;Lz30/a;Lzb0/u1;Lz30/a;Lz30/p;Lz30/a;Lz30/a;Lz3/q;I)V", "o", "(Lzb0/l2;Lz3/q;I)V", "", "selectedDestination", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j2 {

    /* JADX INFO: compiled from: DigitalSavingsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreenKt$DigitalSavingsScreen$1$1", f = "DigitalSavingsScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DigitalSavingsUiState f92644b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(DigitalSavingsUiState digitalSavingsUiState, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f92644b = digitalSavingsUiState;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f92644b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String accountId;
            q30.b.f();
            if (this.f92643a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            String title = this.f92644b.getHeader().getTitle();
            if (title != null && !x60.r.q0(title) && (accountId = this.f92644b.getAccountId()) != null && accountId.length() != 0) {
                d80.a.f23479a.e(new b.DigitalSavingsCampaignPage(null, null, null, this.f92644b.getHeader().getTitle(), this.f92644b.getAccountId(), 7, null));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(DigitalSavingsDestinationsTab digitalSavingsDestinationsTab, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1872935997, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsScreen.kt:147)");
            }
            String label = digitalSavingsDestinationsTab.getLabel();
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(24);
            C3423nc.o(label, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 0, 24576, 114686);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(final List list, final DigitalSavingsUiState digitalSavingsUiState, final DigitalSavingsProductDetailsState digitalSavingsProductDetailsState, final g3 g3Var, final z30.p pVar, final z30.a aVar, C1864p1 NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        g9.s.c(NavHost, "REDEEM", null, null, null, null, null, null, null, h4.m.c(1809477300, true, new z30.r() { // from class: zb0.x1
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return j2.C(list, digitalSavingsUiState, digitalSavingsProductDetailsState, g3Var, pVar, aVar, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(NavHost, "CARDS", null, null, null, null, null, null, null, h4.m.c(1450329067, true, new z30.r() { // from class: zb0.y1
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return j2.D(digitalSavingsUiState, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(NavHost, "ABOUT", null, null, null, null, null, null, null, h4.m.c(1809743404, true, new z30.r() { // from class: zb0.z1
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return j2.E(digitalSavingsUiState, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(List list, DigitalSavingsUiState digitalSavingsUiState, DigitalSavingsProductDetailsState digitalSavingsProductDetailsState, g3 g3Var, z30.p pVar, z30.a aVar, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1809477300, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsScreen.kt:171)");
        }
        cc0.r.h(null, list, digitalSavingsUiState.i(), digitalSavingsProductDetailsState, digitalSavingsUiState.getPoints(), digitalSavingsUiState.getWarningDialogInfo(), g3Var.b(), pVar, aVar, interfaceC3901q, 0, 1);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(DigitalSavingsUiState digitalSavingsUiState, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1450329067, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsScreen.kt:184)");
        }
        DigitalSavingsBodyState bodyComponentState = digitalSavingsUiState.getBodyComponentState();
        if (bodyComponentState == null) {
            interfaceC3901q.Y(-617695895);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(-617695894);
            bc0.f.h(bodyComponentState.getStampSelectedImage(), bodyComponentState.getStampUnselectedImage(), digitalSavingsUiState.getPoints().getStampsForEachCard(), digitalSavingsUiState.getPoints().getPointsBalance(), interfaceC3901q, 0);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(DigitalSavingsUiState digitalSavingsUiState, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1809743404, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsScreen.kt:195)");
        }
        GandalfDigitalSavings infoComponentState = digitalSavingsUiState.getInfoComponentState();
        if (infoComponentState == null) {
            interfaceC3901q.Y(-658661796);
        } else {
            interfaceC3901q.Y(-658661795);
            ac0.l.d(infoComponentState, null, interfaceC3901q, 0, 2);
        }
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(DigitalSavingsUiState digitalSavingsUiState, List list, z30.a aVar, DigitalSavingsProductDetailsState digitalSavingsProductDetailsState, z30.a aVar2, z30.p pVar, z30.a aVar3, z30.a aVar4, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        q(digitalSavingsUiState, list, aVar, digitalSavingsProductDetailsState, aVar2, pVar, aVar3, aVar4, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private static final void o(final DigitalSavingsUiState digitalSavingsUiState, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1232758898);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(digitalSavingsUiState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1232758898, i12, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsInactiveComposable (DigitalSavingsScreen.kt:206)");
            }
            float f11 = 16;
            o4.m mVarN = e3.n(n2.j.d(o4.m.INSTANCE, ce0.a.c(), null, 2, null), l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.r(l6.i.j(f11)), o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            GandalfDigitalSavings infoComponentState = digitalSavingsUiState.getInfoComponentState();
            String termsConditionsTitle = infoComponentState != null ? infoComponentState.getTermsConditionsTitle() : null;
            if (termsConditionsTitle == null) {
                interfaceC3901qJ.Y(-1226626914);
                interfaceC3901qJ.R();
                i13 = 16;
            } else {
                interfaceC3901qJ.Y(-1226626913);
                String str = termsConditionsTitle;
                i13 = 16;
                C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.24d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(32), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 0, 0, 131070);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.R();
            }
            GandalfDigitalSavings infoComponentState2 = digitalSavingsUiState.getInfoComponentState();
            String termsConditionsContent = infoComponentState2 != null ? infoComponentState2.getTermsConditionsContent() : null;
            if (termsConditionsContent == null) {
                interfaceC3901qJ.Y(-1226153482);
            } else {
                interfaceC3901qJ.Y(-1226153481);
                lf.h(termsConditionsContent, null, new TextStyle(ce0.a.x0(), l6.x.g(i13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), false, interfaceC3901qJ, 0, 10);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.h2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j2.p(digitalSavingsUiState, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(DigitalSavingsUiState digitalSavingsUiState, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        o(digitalSavingsUiState, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void q(final DigitalSavingsUiState uiState, final List<ProductUiState> productsState, final z30.a<l30.j0> onRefresh, final DigitalSavingsProductDetailsState productsDetails, final z30.a<l30.j0> onBack, final z30.p<? super CartUpdate, ? super GandalfAdditionalInformation, l30.j0> onUpdateCart, final z30.a<l30.j0> onClearErrors, final z30.a<l30.j0> onOpenClub, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(productsState, "productsState");
        kotlin.jvm.internal.s.i(onRefresh, "onRefresh");
        kotlin.jvm.internal.s.i(productsDetails, "productsDetails");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        kotlin.jvm.internal.s.i(onUpdateCart, "onUpdateCart");
        kotlin.jvm.internal.s.i(onClearErrors, "onClearErrors");
        kotlin.jvm.internal.s.i(onOpenClub, "onOpenClub");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1715758337);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(uiState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(productsState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onRefresh) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(productsDetails) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onBack) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onUpdateCart) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onClearErrors) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onOpenClub) ? 8388608 : 4194304;
        }
        int i13 = i12;
        if (interfaceC3901qJ.q((4793491 & i13) != 4793490, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1715758337, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreen (DigitalSavingsScreen.kt:63)");
            }
            final List<DigitalSavingsDestinationsTab> listJ = uiState.j();
            final C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901qJ, 0);
            final g0 g0Var = g0.REDEEM;
            Object[] objArr = new Object[0];
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new z30.a() { // from class: zb0.v1
                    @Override // z30.a
                    public final Object invoke() {
                        return j2.r(g0Var);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3834g2 interfaceC3834g2 = (InterfaceC3834g2) k4.d.f(objArr, (z30.a) objE, interfaceC3901qJ, 48);
            Object[] objArr2 = {uiState.getHeader().getTitle(), uiState.getAccountId()};
            boolean zG = interfaceC3901qJ.G(uiState);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new a(uiState, null);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.g(objArr2, (z30.p) objE2, interfaceC3901qJ, 0);
            interfaceC3901q2 = interfaceC3901qJ;
            pd.k(null, h4.m.e(644658416, true, new z30.p() { // from class: zb0.a2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j2.u(onBack, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, ce0.a.c(), 0L, null, uiState.getIsLoading(), false, true, onRefresh, null, null, null, null, null, h4.m.e(-1508201751, true, new z30.q() { // from class: zb0.b2
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return j2.v(uiState, onClearErrors, (t2.x) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), h4.m.e(-216128457, true, new z30.r() { // from class: zb0.c2
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return j2.w(uiState, onOpenClub, listJ, g0Var, c1876s1B, productsState, productsDetails, onUpdateCart, onClearErrors, interfaceC3834g2, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 1572912, (i13 & 896) | 905969712, 255421);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.d2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j2.F(uiState, productsState, onRefresh, productsDetails, onBack, onUpdateCart, onClearErrors, onOpenClub, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3834g2 r(g0 g0Var) {
        return C3941v4.a(g0Var.ordinal());
    }

    private static final int s(InterfaceC3834g2 interfaceC3834g2) {
        return interfaceC3834g2.g();
    }

    private static final void t(InterfaceC3834g2 interfaceC3834g2, int i11) {
        interfaceC3834g2.k(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(644658416, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreen.<anonymous> (DigitalSavingsScreen.kt:87)");
            }
            jg.b(false, false, true, null, null, aVar, interfaceC3901q, 390, 26);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(DigitalSavingsUiState digitalSavingsUiState, z30.a aVar, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1508201751, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreen.<anonymous> (DigitalSavingsScreen.kt:94)");
            }
            String error = digitalSavingsUiState.getError();
            eg.u(null, digitalSavingsUiState.getError(), !(error == null || error.length() == 0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, aVar, interfaceC3901q, 0, 505);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(final DigitalSavingsUiState digitalSavingsUiState, z30.a aVar, final List list, g0 g0Var, final C1876s1 c1876s1, final List list2, final DigitalSavingsProductDetailsState digitalSavingsProductDetailsState, final z30.p pVar, final z30.a aVar2, final InterfaceC3834g2 interfaceC3834g2, t2.x KVScaffold, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if (interfaceC3901q2.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-216128457, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreen.<anonymous> (DigitalSavingsScreen.kt:102)");
            }
            final g3 g3VarD = v2.d(0, interfaceC3901q2, 0, 1);
            o4.m mVarI = v2.i(o4.m.INSTANCE, g3VarD, false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarI);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            a1.i(digitalSavingsUiState.getHeader(), digitalSavingsUiState.getPoints(), true, aVar, interfaceC3901q2, 384);
            if (list == null || list.isEmpty()) {
                interfaceC3901q2.Y(-1141773556);
                o(digitalSavingsUiState, interfaceC3901q2, 0);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1141572180);
                C3317gb.g(s(interfaceC3834g2), null, ce0.a.c(), 0L, l6.i.j(0), h4.m.e(347386289, true, new z30.q() { // from class: zb0.e2
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return j2.x(interfaceC3834g2, (List) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901q2, 54), g.f92585a.b(), h4.m.e(-538582095, true, new z30.p() { // from class: zb0.f2
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return j2.y(list, interfaceC3834g2, c1876s1, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q, 14377344, 10);
                String strName = g0Var.name();
                boolean zG = interfaceC3901q.G(list2) | interfaceC3901q.G(digitalSavingsUiState) | interfaceC3901q.G(digitalSavingsProductDetailsState) | interfaceC3901q.X(g3VarD) | interfaceC3901q.X(pVar) | interfaceC3901q.X(aVar2);
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    z30.l lVar = new z30.l() { // from class: zb0.g2
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return j2.B(list2, digitalSavingsUiState, digitalSavingsProductDetailsState, g3VarD, pVar, aVar2, (C1864p1) obj);
                        }
                    };
                    interfaceC3901q.w(lVar);
                    objE = lVar;
                }
                g9.s0.v(c1876s1, strName, null, null, null, null, null, null, null, null, (z30.l) objE, interfaceC3901q, 0, 0, 1020);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(InterfaceC3834g2 interfaceC3834g2, List tabPositions, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(tabPositions, "tabPositions");
        if (C3804c0.m()) {
            C3804c0.q(347386289, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreen.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsScreen.kt:123)");
        }
        C3581ya c3581ya = C3581ya.f79765a;
        c3581ya.b(e3.p(c3581ya.j(o4.m.INSTANCE, (TabPosition) tabPositions.get(s(interfaceC3834g2))), l6.i.j(8), 0.0f, 2, null), 0.0f, ce0.a.H(), interfaceC3901q, (C3581ya.f79768d << 9) | 384, 2);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(List list, final InterfaceC3834g2 interfaceC3834g2, final C1876s1 c1876s1, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        boolean z11 = true;
        if (interfaceC3901q2.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-538582095, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsScreen.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsScreen.kt:132)");
            }
            final int i12 = 0;
            for (Object obj : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    kotlin.collections.u.x();
                }
                final DigitalSavingsDestinationsTab digitalSavingsDestinationsTab = (DigitalSavingsDestinationsTab) obj;
                boolean z12 = s(interfaceC3834g2) == i12 ? z11 : false;
                boolean zX = interfaceC3901q2.X(interfaceC3834g2) | interfaceC3901q2.d(i12) | interfaceC3901q2.X(digitalSavingsDestinationsTab) | interfaceC3901q2.G(c1876s1);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: zb0.i2
                        @Override // z30.a
                        public final Object invoke() {
                            return j2.z(i12, digitalSavingsDestinationsTab, c1876s1, interfaceC3834g2);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3525ua.f(z12, (z30.a) objE, null, false, h4.m.e(-1872935997, z11, new z30.p() { // from class: zb0.w1
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return j2.A(digitalSavingsDestinationsTab, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901q2, 54), null, 0L, 0L, null, interfaceC3901q2, 24576, 492);
                interfaceC3901q2 = interfaceC3901q;
                i12 = i13;
                z11 = z11;
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(int i11, DigitalSavingsDestinationsTab digitalSavingsDestinationsTab, C1876s1 c1876s1, InterfaceC3834g2 interfaceC3834g2) {
        if (s(interfaceC3834g2) != i11) {
            d80.a.f23479a.d(new r80.a(digitalSavingsDestinationsTab.getLabel()));
        }
        C1851m0.T(c1876s1, digitalSavingsDestinationsTab.getDestination().name(), null, null, 6, null);
        t(interfaceC3834g2, i11);
        return l30.j0.f45804a;
    }
}
