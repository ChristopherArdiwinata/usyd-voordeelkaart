package sd0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import ee0.l0;
import fc0.BecomeMemberState;
import fc0.y0;
import kotlin.C3007e2;
import kotlin.C3047i2;
import kotlin.C3067k2;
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
import l30.j0;
import n2.k1;
import n2.v2;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.h3;
import t2.i0;
import t2.j;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: LoyaltyAddToCartBecomeMemberScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aÃ\u0001\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lfc0/e0;", "uiState", "Lkotlin/Function1;", "Lfc0/y0;", "Ll30/j0;", "onChangeEnrollment", "", "onAddExistingCard", "Lkotlin/Function0;", "onSubmitCardRequest", "onToggleOffers", "onToggleTerms", "onBack", "onEnrollmentDone", "onClickLink", "onClearErrors", "u", "(Lo4/m;Lfc0/e0;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz3/q;III)V", "", "showEnrollmentBottomSheet", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 {

    /* JADX INFO: compiled from: LoyaltyAddToCartBecomeMemberScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68896a;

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
            f68896a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(y0.OPT_IN);
        y(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(y0.CAMERA);
        y(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(z30.l lVar) {
        lVar.invoke(y0.CAMERA);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(BecomeMemberState becomeMemberState, z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (becomeMemberState.getRequest() == y0.ACTIVATED) {
            aVar.invoke();
        }
        y(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(BecomeMemberState becomeMemberState, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.l lVar, z30.l lVar2, final z30.l lVar3, z30.a aVar4, final InterfaceC3848i2 interfaceC3848i2, boolean z11, o4.m modifier, z30.a aVar5, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(595534421, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.loyalty.LoyaltyAddToCartBecomeMemberScreen.<anonymous>.<anonymous> (LoyaltyAddToCartBecomeMemberScreen.kt:245)");
            }
            int i13 = a.f68896a[becomeMemberState.getRequest().ordinal()];
            if (i13 == 1) {
                interfaceC3901q.Y(-943196265);
                String errorMsg = becomeMemberState.getErrorMsg();
                boolean zX = interfaceC3901q.X(lVar3);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: sd0.u
                        @Override // z30.a
                        public final Object invoke() {
                            return e0.I(lVar3);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                hc0.c.c(modifier, errorMsg, lVar2, (z30.a) objE, aVar4, interfaceC3901q, i12 & 14, 0);
                interfaceC3901q.R();
            } else if (i13 == 2) {
                interfaceC3901q.Y(-942748253);
                ic0.g.g(z11 ? x3.f(modifier, 0.0f, 1, null) : modifier, becomeMemberState.getCardNumberInput(), becomeMemberState.getErrorMsg(), 0, lVar2, aVar4, interfaceC3901q, 0, 8);
                interfaceC3901q.R();
            } else if (i13 == 3) {
                interfaceC3901q.Y(-943803090);
                o4.m mVarR = e3.r(modifier, 0.0f, 0.0f, 0.0f, l6.i.j(32), 7, null);
                Object objE2 = interfaceC3901q.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: sd0.t
                        @Override // z30.a
                        public final Object invoke() {
                            return e0.H(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                gc0.i.g(becomeMemberState, mVarR, aVar, aVar2, aVar3, (z30.a) objE2, lVar, interfaceC3901q, 196608, 0);
                interfaceC3901q.R();
            } else if (i13 == 4) {
                interfaceC3901q.Y(-942249122);
                gc0.b.b(true, modifier, interfaceC3901q, ((i12 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6, 0);
                interfaceC3901q.R();
            } else {
                if (i13 != 5) {
                    interfaceC3901q.Y(1077931757);
                    interfaceC3901q.R();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3901q.Y(-941992163);
                gc0.b.b(false, modifier, interfaceC3901q, ((i12 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 6, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(InterfaceC3848i2 interfaceC3848i2) {
        y(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(z30.l lVar) {
        lVar.invoke(y0.MANUAL);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(o4.m mVar, BecomeMemberState becomeMemberState, z30.l lVar, z30.l lVar2, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.l lVar3, z30.a aVar6, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        u(mVar, becomeMemberState, lVar, lVar2, aVar, aVar2, aVar3, aVar4, aVar5, lVar3, aVar6, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Q() {
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(o4.m r32, final fc0.BecomeMemberState r33, z30.l<? super fc0.y0, l30.j0> r34, z30.l<? super java.lang.String, l30.j0> r35, z30.a<l30.j0> r36, z30.a<l30.j0> r37, z30.a<l30.j0> r38, z30.a<l30.j0> r39, z30.a<l30.j0> r40, z30.l<? super java.lang.String, l30.j0> r41, z30.a<l30.j0> r42, kotlin.InterfaceC3901q r43, final int r44, final int r45, final int r46) {
        /*
            Method dump skipped, instruction units count: 814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sd0.e0.u(o4.m, fc0.e0, z30.l, z30.l, z30.a, z30.a, z30.a, z30.a, z30.a, z30.l, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(y0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return j0.f45804a;
    }

    private static final boolean x(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void y(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(o4.m mVar, final BecomeMemberState becomeMemberState, final z30.l lVar, final z30.a aVar, final z30.a aVar2, final InterfaceC3848i2 interfaceC3848i2, final z30.a aVar3, final z30.a aVar4, final z30.a aVar5, final z30.l lVar2, final z30.l lVar3, final z30.a aVar6, final boolean z11, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        z4.c cVar;
        z30.a aVar7;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-256571512, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.loyalty.LoyaltyAddToCartBecomeMemberScreen.<anonymous> (LoyaltyAddToCartBecomeMemberScreen.kt:84)");
            }
            t2.j jVar = t2.j.f70622a;
            float f11 = 16;
            j.f fVarR = jVar.r(l6.i.j(f11));
            e.Companion companion = o4.e.INSTANCE;
            e.b bVarJ = companion.j();
            o4.m mVarR = e3.r(n2.j.d(v2.i(x3.f(mVar, 0.0f, 1, null), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null), ce0.a.j0(), null, 2, null), 0.0f, l6.i.j(innerPadding.getTop() + l6.i.j(f11)), 0.0f, 0.0f, 13, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, bVarJ, interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarR);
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
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901q, 6);
            long jB = ce0.a.B();
            m.Companion companion3 = o4.m.INSTANCE;
            boolean zX = interfaceC3901q.X(aVar2);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: sd0.m
                    @Override // z30.a
                    public final Object invoke() {
                        return e0.A(aVar2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarR2 = e3.r(l0.l(companion3, (z30.a) objE), 0.0f, 0.0f, l6.i.j(f11), 0.0f, 11, null);
            int i13 = z4.c.f91912g;
            C3559x2.e(cVarC, null, mVarR2, jB, interfaceC3901q, i13 | 3120, 0);
            o4.m mVarE2 = i0.e(j0Var, e3.r(companion3, l6.i.j(f11), l6.i.j(44), l6.i.j(f11), 0.0f, 8, null), 1.0f, false, 2, null);
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar.k(), companion.k(), interfaceC3901q, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901q, mVarE2);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE3, companion2.e());
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.not_member_add_to_cart_title, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(32), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(38), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.not_member_add_to_cart_description, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            float f12 = 24;
            k1.c(s5.d.c(2131165323, interfaceC3901q, 6), null, e3.r(companion3, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), null, null, 0.0f, null, interfaceC3901q, i13 | 432, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            interfaceC3901q.y();
            j.f fVarR2 = jVar.r(l6.i.j(f11));
            float f13 = 10;
            o4.m mVarO = e3.o(n2.j.c(x3.h(companion3, 0.0f, 1, null), ce0.a.c0(), b3.g.e(l6.i.j(f13), l6.i.j(f13), 0.0f, 0.0f, 12, null)), l6.i.j(f11), l6.i.j(f12));
            InterfaceC2455v0 interfaceC2455v0A3 = f0.a(fVarR2, companion.k(), interfaceC3901q, 6);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901q, mVarO);
            z30.a<n5.g> aVarB3 = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB3);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A3, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion2.c());
            C3970z5.g(interfaceC3901qC3, companion2.a());
            C3970z5.i(interfaceC3901qC3, mVarE4, companion2.e());
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.enrollment_become_member_createcard, interfaceC3901q, 6);
            TextStyle textStyle = new TextStyle(ce0.a.r(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, null, null, null, 14, null);
            o4.m mVarH = x3.h(companion3, 0.0f, 1, null);
            boolean zX2 = interfaceC3901q.X(lVar);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: sd0.n
                    @Override // z30.a
                    public final Object invoke() {
                        return e0.B(lVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3007e2.h(strB, textStyle, mVarH, 0L, 0L, 0L, 0.0f, null, false, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901q, 384, 0, 0, 8388088);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.enrollment_become_member_linkcard, interfaceC3901q, 6);
            TextStyle textStyle2 = new TextStyle(ce0.a.s(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
            float fJ = l6.i.j(1);
            AccessibleIconParams accessibleIconParams2 = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, null, null, null, 14, null);
            o4.m mVarH2 = x3.h(companion3, 0.0f, 1, null);
            boolean zX3 = interfaceC3901q.X(lVar);
            Object objE3 = interfaceC3901q.E();
            if (zX3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: sd0.o
                    @Override // z30.a
                    public final Object invoke() {
                        return e0.C(lVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            C3047i2.b(strB2, mVarH2, textStyle2, false, accessibleIconParams2, false, 0.0f, 0.0f, 0.0f, fJ, (z30.a) objE3, interfaceC3901q, 805306416, 0, 488);
            C3067k2.b(s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_loyalty_option_none, interfaceC3901q, 6), x3.h(companion3, 0.0f, 1, null), new TextStyle(ce0.a.s(), l6.x.g(21), null, null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(24), null, null, null, 0, 0, null, 16613340, null), ce0.a.s(), 0L, false, 0.0f, 0.0f, aVar2, interfaceC3901q, 3120, 240);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (x(interfaceC3848i2)) {
                interfaceC3901q2.Y(1524702783);
                Object objE4 = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
                if (objE4 == companion4.a()) {
                    objE4 = new z30.l() { // from class: sd0.p
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(e0.D((EnumC3523u7) obj));
                        }
                    };
                    interfaceC3901q2.w(objE4);
                }
                C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE4, interfaceC3901q2, 54, 0);
                boolean z12 = becomeMemberState.getRequest() != y0.ACTIVATING;
                float fJ2 = l6.i.j(f11);
                y0 request = becomeMemberState.getRequest();
                int[] iArr = a.f68896a;
                long jU = iArr[request.ordinal()] == 1 ? ce0.a.u() : ce0.a.J();
                z4.c cVarC2 = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close2, interfaceC3901q2, 6);
                long jC = iArr[becomeMemberState.getRequest().ordinal()] == 1 ? ce0.a.C() : ce0.a.B();
                String errorMsg = iArr[becomeMemberState.getRequest().ordinal()] == 1 ? becomeMemberState.getErrorMsg() : null;
                if (iArr[becomeMemberState.getRequest().ordinal()] == 2) {
                    interfaceC3901q2.Y(1525838623);
                    boolean zX4 = interfaceC3901q2.X(lVar);
                    Object objE5 = interfaceC3901q2.E();
                    if (zX4 || objE5 == companion4.a()) {
                        objE5 = new z30.a() { // from class: sd0.q
                            @Override // z30.a
                            public final Object invoke() {
                                return e0.E(lVar);
                            }
                        };
                        interfaceC3901q2.w(objE5);
                    }
                    interfaceC3901q2.R();
                    cVar = cVarC2;
                    aVar7 = (z30.a) objE5;
                } else {
                    interfaceC3901q2.Y(1525957446);
                    interfaceC3901q2.R();
                    cVar = cVarC2;
                    aVar7 = null;
                }
                z30.p<InterfaceC3901q, Integer, j0> pVarB = iArr[becomeMemberState.getRequest().ordinal()] == 3 ? b.f68891a.b() : null;
                boolean zG = interfaceC3901q2.G(becomeMemberState) | interfaceC3901q2.X(aVar);
                Object objE6 = interfaceC3901q2.E();
                if (zG || objE6 == companion4.a()) {
                    objE6 = new z30.a() { // from class: sd0.r
                        @Override // z30.a
                        public final Object invoke() {
                            return e0.F(becomeMemberState, aVar, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE6);
                }
                a9.p(null, c3493s7T, cVar, null, jU, 0L, pVarB, errorMsg, jC, 0.0f, z12, fJ2, false, null, aVar7, (z30.a) objE6, null, null, null, null, h4.m.e(595534421, true, new z30.r() { // from class: sd0.s
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return e0.G(becomeMemberState, aVar3, aVar4, aVar5, lVar2, lVar3, lVar, aVar6, interfaceC3848i2, z11, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q2, i13 << 6, 48, 6, 995881);
                interfaceC3901q2 = interfaceC3901q2;
            } else {
                interfaceC3901q2.Y(1516181658);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }
}
