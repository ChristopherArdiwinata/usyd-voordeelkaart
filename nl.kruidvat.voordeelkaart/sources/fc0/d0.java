package fc0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3007e2;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.a9;
import kotlin.rg;
import n2.k1;
import n2.v2;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.h3;
import t2.j;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: BecomeMemberScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aç\u0001\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\n2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\n2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lfc0/e0;", "uiState", "", OTUXParamsKeys.OT_UX_TITLE, OTUXParamsKeys.OT_UX_DESCRIPTION, "", "showTopBar", "isModal", "Lkotlin/Function1;", "Lfc0/y0;", "Ll30/j0;", "onChangeEnrollment", "onAddExistingCard", "Lkotlin/Function0;", "onSubmitCardRequest", "onToggleOffers", "onToggleTerms", "onBack", "onEnrollmentDone", "onClickLink", "onClearErrors", "w", "(Lo4/m;Lfc0/e0;Ljava/lang/String;Ljava/lang/String;ZZLz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz3/q;III)V", "showEnrollmentBottomSheet", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {

    /* JADX INFO: compiled from: BecomeMemberScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29641a;

        static {
            int[] iArr = new int[y0.values().length];
            try {
                iArr[y0.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y0.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y0.OPT_IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[y0.ACTIVATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[y0.ACTIVATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f29641a = iArr;
        }
    }

    private static final void A(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(boolean z11, final boolean z12, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1625860781, i11, -1, "nl.kruidvat.customer.app.ui.enrollment.BecomeMemberScreen.<anonymous> (BecomeMemberScreen.kt:82)");
            }
            if (z11) {
                interfaceC3901q.Y(-1672258911);
                rg.h(null, ce0.a.N0(), !z12, s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_kvclub_logo, interfaceC3901q, 6), null, null, null, 0L, null, false, h4.m.e(-874921782, true, new z30.p() { // from class: fc0.q
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.C(z12, aVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q, 54), !z12 ? aVar : null, interfaceC3901q, (z4.c.f91912g << 9) | 48, 6, 1009);
            } else {
                interfaceC3901q.Y(-1675862289);
            }
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(boolean z11, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-874921782, i11, -1, "nl.kruidvat.customer.app.ui.enrollment.BecomeMemberScreen.<anonymous>.<anonymous> (BecomeMemberScreen.kt:89)");
            }
            if (z11) {
                interfaceC3901q.Y(1361790108);
                z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901q, 6);
                long jB = ce0.a.B();
                m.Companion companion = o4.m.INSTANCE;
                boolean zX = interfaceC3901q.X(aVar);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: fc0.u
                        @Override // z30.a
                        public final Object invoke() {
                            return d0.D(aVar);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                interfaceC3901q2 = interfaceC3901q;
                C3559x2.e(cVarC, null, ee0.l0.l(companion, (z30.a) objE), jB, interfaceC3901q2, z4.c.f91912g | 3120, 0);
            } else {
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.Y(1357835128);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(o4.m mVar, final BecomeMemberState becomeMemberState, final z30.l lVar, final z30.a aVar, String str, String str2, final InterfaceC3848i2 interfaceC3848i2, final z30.a aVar2, final z30.a aVar3, final z30.a aVar4, final z30.l lVar2, final z30.l lVar3, final z30.a aVar5, final boolean z11, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        long j11;
        z30.a aVar6;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2007562408, i12, -1, "nl.kruidvat.customer.app.ui.enrollment.BecomeMemberScreen.<anonymous> (BecomeMemberScreen.kt:103)");
            }
            float f11 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            o4.m mVarQ = e3.q(n2.j.d(v2.i(x3.f(mVar, 0.0f, 1, null), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null), ce0.a.j0(), null, 2, null), l6.i.j(f11), l6.i.j(innerPadding.getTop() + l6.i.j(f11)), l6.i.j(f11), l6.i.j(f11));
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, companion.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarQ);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            z4.c cVarC = s5.d.c(2131165323, interfaceC3901q, 6);
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarC = j0Var.c(companion3, companion.j());
            int i13 = z4.c.f91912g;
            z30.p<InterfaceC3901q, Integer, l30.j0> pVarB = null;
            k1.c(cVarC, null, mVarC, null, null, 0.0f, null, interfaceC3901q, i13 | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(32), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(38), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            C3423nc.o(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.enrollment_become_member_createcard, interfaceC3901q, 6);
            TextStyle textStyle = new TextStyle(ce0.a.r(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, null, null, null, 14, null);
            o4.m mVarH = x3.h(companion3, 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fc0.k
                    @Override // z30.a
                    public final Object invoke() {
                        return d0.F(lVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3007e2.h(strB, textStyle, mVarH, 0L, 0L, 0L, 0.0f, null, false, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE, interfaceC3901q, 384, 0, 0, 8388088);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.enrollment_become_member_linkcard, interfaceC3901q, 6);
            TextStyle textStyle2 = new TextStyle(ce0.a.s(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
            AccessibleIconParams accessibleIconParams2 = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, null, null, null, 14, null);
            long jY = ce0.a.Y();
            o4.m mVarH2 = x3.h(companion3, 0.0f, 1, null);
            boolean zX2 = interfaceC3901q.X(lVar);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: fc0.l
                    @Override // z30.a
                    public final Object invoke() {
                        return d0.G(lVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3007e2.h(strB2, textStyle2, mVarH2, jY, 0L, 0L, 0.0f, null, false, accessibleIconParams2, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901q, 3456, 0, 0, 8388080);
            interfaceC3901q.y();
            if (z(interfaceC3848i2)) {
                interfaceC3901q.Y(-124862721);
                Object objE3 = interfaceC3901q.E();
                InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
                if (objE3 == companion4.a()) {
                    objE3 = new z30.l() { // from class: fc0.m
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(d0.H((EnumC3523u7) obj));
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE3, interfaceC3901q, 54, 0);
                boolean z12 = becomeMemberState.getRequest() != y0.ACTIVATING;
                float fJ = l6.i.j(f11);
                y0 request = becomeMemberState.getRequest();
                int[] iArr = a.f29641a;
                long jU = iArr[request.ordinal()] == 1 ? ce0.a.u() : ce0.a.J();
                z4.c cVarC2 = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close2, interfaceC3901q, 6);
                long jC = iArr[becomeMemberState.getRequest().ordinal()] == 1 ? ce0.a.C() : ce0.a.B();
                String errorMsg = iArr[becomeMemberState.getRequest().ordinal()] == 1 ? becomeMemberState.getErrorMsg() : null;
                if (iArr[becomeMemberState.getRequest().ordinal()] == 2) {
                    interfaceC3901q.Y(-123726881);
                    boolean zX3 = interfaceC3901q.X(lVar);
                    Object objE4 = interfaceC3901q.E();
                    if (zX3 || objE4 == companion4.a()) {
                        objE4 = new z30.a() { // from class: fc0.n
                            @Override // z30.a
                            public final Object invoke() {
                                return d0.I(lVar);
                            }
                        };
                        interfaceC3901q.w(objE4);
                    }
                    interfaceC3901q.R();
                    j11 = jU;
                    aVar6 = (z30.a) objE4;
                } else {
                    interfaceC3901q.Y(-123608058);
                    interfaceC3901q.R();
                    j11 = jU;
                    aVar6 = null;
                }
                if (iArr[becomeMemberState.getRequest().ordinal()] == 3) {
                    pVarB = j0.f29702a.b();
                }
                z30.p<InterfaceC3901q, Integer, l30.j0> pVar = pVarB;
                boolean zG = interfaceC3901q.G(becomeMemberState) | interfaceC3901q.X(aVar);
                Object objE5 = interfaceC3901q.E();
                if (zG || objE5 == companion4.a()) {
                    objE5 = new z30.a() { // from class: fc0.o
                        @Override // z30.a
                        public final Object invoke() {
                            return d0.J(becomeMemberState, aVar, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE5);
                }
                a9.p(null, c3493s7T, cVarC2, null, j11, 0L, pVar, errorMsg, jC, 0.0f, z12, fJ, false, null, aVar6, (z30.a) objE5, null, null, null, null, h4.m.e(2120897723, true, new z30.r() { // from class: fc0.p
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return d0.K(becomeMemberState, aVar2, aVar3, aVar4, lVar2, lVar3, lVar, aVar5, interfaceC3848i2, z11, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q, 54), interfaceC3901q, i13 << 6, 48, 6, 995881);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.Y(-132283718);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(y0.OPT_IN);
        A(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(y0.CAMERA);
        A(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(z30.l lVar) {
        lVar.invoke(y0.CAMERA);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(BecomeMemberState becomeMemberState, z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (becomeMemberState.getRequest() == y0.ACTIVATED) {
            aVar.invoke();
        }
        A(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(BecomeMemberState becomeMemberState, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.l lVar, z30.l lVar2, final z30.l lVar3, z30.a aVar4, final InterfaceC3848i2 interfaceC3848i2, boolean z11, o4.m modifier, z30.a aVar5, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2120897723, i12, -1, "nl.kruidvat.customer.app.ui.enrollment.BecomeMemberScreen.<anonymous>.<anonymous> (BecomeMemberScreen.kt:226)");
            }
            int i13 = a.f29641a[becomeMemberState.getRequest().ordinal()];
            if (i13 == 1) {
                interfaceC3901q.Y(400941937);
                String errorMsg = becomeMemberState.getErrorMsg();
                boolean zX = interfaceC3901q.X(lVar3);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: fc0.t
                        @Override // z30.a
                        public final Object invoke() {
                            return d0.M(lVar3);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                hc0.c.c(modifier, errorMsg, lVar2, (z30.a) objE, aVar4, interfaceC3901q, i12 & 14, 0);
                interfaceC3901q.R();
            } else if (i13 == 2) {
                interfaceC3901q.Y(401389949);
                ic0.g.g(z11 ? x3.f(modifier, 0.0f, 1, null) : modifier, becomeMemberState.getCardNumberInput(), becomeMemberState.getErrorMsg(), 0, lVar2, aVar4, interfaceC3901q, 0, 8);
                interfaceC3901q.R();
            } else if (i13 == 3) {
                interfaceC3901q.Y(400335112);
                o4.m mVarR = e3.r(modifier, 0.0f, 0.0f, 0.0f, l6.i.j(32), 7, null);
                Object objE2 = interfaceC3901q.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: fc0.r
                        @Override // z30.a
                        public final Object invoke() {
                            return d0.L(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                gc0.i.g(becomeMemberState, mVarR, aVar, aVar2, aVar3, (z30.a) objE2, lVar, interfaceC3901q, 196608, 0);
                interfaceC3901q.R();
            } else if (i13 == 4) {
                interfaceC3901q.Y(401889080);
                gc0.b.b(true, modifier, interfaceC3901q, ((i12 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6, 0);
                interfaceC3901q.R();
            } else {
                if (i13 != 5) {
                    interfaceC3901q.Y(-1926750253);
                    interfaceC3901q.R();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3901q.Y(402146039);
                gc0.b.b(false, modifier, interfaceC3901q, ((i12 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6, 0);
                interfaceC3901q.R();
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
    public static final l30.j0 L(InterfaceC3848i2 interfaceC3848i2) {
        A(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(z30.l lVar) {
        lVar.invoke(y0.MANUAL);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(o4.m mVar, BecomeMemberState becomeMemberState, String str, String str2, boolean z11, boolean z12, z30.l lVar, z30.l lVar2, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.l lVar3, z30.a aVar6, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        w(mVar, becomeMemberState, str, str2, z11, z12, lVar, lVar2, aVar, aVar2, aVar3, aVar4, aVar5, lVar3, aVar6, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U() {
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void w(o4.m r36, final fc0.BecomeMemberState r37, final java.lang.String r38, final java.lang.String r39, boolean r40, boolean r41, z30.l<? super fc0.y0, l30.j0> r42, z30.l<? super java.lang.String, l30.j0> r43, z30.a<l30.j0> r44, z30.a<l30.j0> r45, z30.a<l30.j0> r46, z30.a<l30.j0> r47, z30.a<l30.j0> r48, z30.l<? super java.lang.String, l30.j0> r49, z30.a<l30.j0> r50, kotlin.InterfaceC3901q r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instruction units count: 1039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fc0.d0.w(o4.m, fc0.e0, java.lang.String, java.lang.String, boolean, boolean, z30.l, z30.l, z30.a, z30.a, z30.a, z30.a, z30.a, z30.l, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(y0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    private static final boolean z(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }
}
