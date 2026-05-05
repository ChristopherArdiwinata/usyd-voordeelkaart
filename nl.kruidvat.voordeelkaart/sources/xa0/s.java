package xa0;

import bz.GandalfUICMessage;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.C1851m0;
import kotlin.C1876s1;
import kotlin.C2188a0;
import kotlin.C2220l;
import kotlin.C2984c;
import kotlin.C3042h7;
import kotlin.C3185w5;
import kotlin.C3232b1;
import kotlin.C3238b7;
import kotlin.C3559x2;
import kotlin.C3571y0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.ug;
import n2.g2;
import n5.g;
import o4.e;
import o4.m;
import ra0.AccountFooter;
import ra0.AccountGreetingsItem;
import ra0.AccountLoginItem;
import ra0.AccountNavItem;
import ra0.AccountTitleItem;
import ra0.AccountUiState;
import ra0.a;
import t2.a4;
import t2.e3;
import t2.h3;
import t2.s2;
import t2.x3;
import uc0.MyKvAdvantage;
import v4.r1;

/* JADX INFO: compiled from: AccountMainScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a£\u0001\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\rH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a5\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00002\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\rH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006#²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lra0/e1;", "uiState", "Le9/m0;", "navController", "Le9/s1;", "composeNavController", "Lkotlin/Function0;", "Ll30/j0;", "onOpenLanguageSettings", "onOpenLocationSettings", "onOpenStores", "onOpenCustomerService", "onLogout", "Lkotlin/Function1;", "", "onOpenExternalBrowser", "La70/c;", "Lbz/b;", "communicationMessages", "onPromoBannerLinkClicked", "w", "(Lra0/e1;Le9/m0;Le9/s1;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;La70/c;Lz30/l;Lz3/q;II)V", "Lo4/m;", "modifier", "accountUiState", "Lra0/a;", "onItemClick", "s", "(Lo4/m;Lra0/e1;Lz30/l;Lz3/q;II)V", "onClick", "O", "(Lo4/m;Lz30/a;Lz3/q;II)V", "", "showClubUSPDialog", "showLogoutDialog", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {

    /* JADX INFO: compiled from: AccountMainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<ra0.a, l30.j0> f86444a;

        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super ra0.a, l30.j0> lVar) {
            this.f86444a = lVar;
        }

        public final void a() {
            this.f86444a.invoke(a.l.f64969a);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountMainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ra0.x0 f86445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<ra0.a, l30.j0> f86446b;

        /* JADX WARN: Multi-variable type inference failed */
        b(ra0.x0 x0Var, z30.l<? super ra0.a, l30.j0> lVar) {
            this.f86445a = x0Var;
            this.f86446b = lVar;
        }

        public final void a() {
            ra0.a action = ((AccountNavItem) this.f86445a).getAction();
            if (action != null) {
                this.f86446b.invoke(action);
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountMainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.l<String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<ra0.a, l30.j0> f86447a;

        /* JADX WARN: Multi-variable type inference failed */
        c(z30.l<? super ra0.a, l30.j0> lVar) {
            this.f86447a = lVar;
        }

        public final void a(String it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f86447a.invoke(new a.v(it));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            a(str);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f86448a = new d();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(ra0.x0 x0Var) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f86449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f86450b;

        public e(z30.l lVar, List list) {
            this.f86449a = lVar;
            this.f86450b = list;
        }

        public final Object a(int i11) {
            return this.f86449a.invoke(this.f86450b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f86451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l f86452b;

        public f(List list, z30.l lVar) {
            this.f86451a = list;
            this.f86452b = lVar;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            z4.c cVar;
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            if ((i12 & 6) == 0) {
                i13 = i12 | (interfaceC3901q2.X(fVar) ? 4 : 2);
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q2.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q2.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q2.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            ra0.x0 x0Var = (ra0.x0) this.f86451a.get(i11);
            interfaceC3901q2.Y(-1314070314);
            if (x0Var instanceof AccountLoginItem) {
                interfaceC3901q2.Y(-1314088946);
                m.Companion companion = o4.m.INSTANCE;
                boolean zX = interfaceC3901q2.X(this.f86452b);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new a(this.f86452b);
                    interfaceC3901q2.w(objE);
                }
                sa0.i.b(companion, (z30.a) objE, interfaceC3901q2, 6, 0);
                interfaceC3901q2.R();
            } else {
                String strB = null;
                if (x0Var instanceof AccountGreetingsItem) {
                    interfaceC3901q2.Y(-1313828143);
                    C2984c.c((AccountGreetingsItem) x0Var, x3.h(e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null), 0.0f, 1, null), interfaceC3901q2, 48, 0);
                    interfaceC3901q2.R();
                } else if (x0Var instanceof AccountNavItem) {
                    interfaceC3901q2.Y(-1313413208);
                    m.Companion companion2 = o4.m.INSTANCE;
                    boolean zX2 = interfaceC3901q2.X(x0Var) | interfaceC3901q2.X(this.f86452b);
                    Object objE2 = interfaceC3901q2.E();
                    if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new b(x0Var, this.f86452b);
                        interfaceC3901q2.w(objE2);
                    }
                    o4.m mVarH = x3.h(e3.p(ee0.l0.l(companion2, (z30.a) objE2), l6.i.j(16), 0.0f, 2, null), 0.0f, 1, null);
                    AccountNavItem accountNavItem = (AccountNavItem) x0Var;
                    Integer icon = accountNavItem.getIcon();
                    if (icon == null) {
                        interfaceC3901q2.Y(-1313099365);
                        interfaceC3901q2.R();
                        cVar = null;
                    } else {
                        interfaceC3901q2.Y(-1313099364);
                        z4.c cVarC = s5.d.c(icon.intValue(), interfaceC3901q2, 0);
                        interfaceC3901q2.R();
                        cVar = cVarC;
                    }
                    Integer title = accountNavItem.getTitle();
                    if (title == null) {
                        interfaceC3901q2.Y(-1313014239);
                    } else {
                        interfaceC3901q2.Y(-1313014238);
                        strB = s5.f.b(title.intValue(), interfaceC3901q2, 0);
                    }
                    interfaceC3901q2.R();
                    sa0.k.b(mVarH, accountNavItem.getBadgeText(), null, cVar, strB, null, kotlin.jvm.internal.s.e(accountNavItem.getAction(), a.m.f64970a) ? ce0.a.s0() : ce0.a.u0(), interfaceC3901q2, z4.c.f91912g << 9, 36);
                    interfaceC3901q2 = interfaceC3901q2;
                    interfaceC3901q2.R();
                } else {
                    if (x0Var instanceof AccountTitleItem) {
                        interfaceC3901q2.Y(-1312686041);
                        float f11 = 16;
                        o4.m mVarQ = e3.q(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(f11), l6.i.j(32), l6.i.j(f11), l6.i.j(f11));
                        Integer title2 = ((AccountTitleItem) x0Var).getTitle();
                        if (title2 == null) {
                            interfaceC3901q2.Y(-1312202783);
                        } else {
                            interfaceC3901q2.Y(-1312202782);
                            strB = s5.f.b(title2.intValue(), interfaceC3901q2, 0);
                        }
                        interfaceC3901q2.R();
                        sa0.m.b(mVarQ, strB != null ? strB : "", interfaceC3901q2, 0, 0);
                        interfaceC3901q2.R();
                    } else if (x0Var instanceof AccountFooter) {
                        interfaceC3901q2.Y(-1312050231);
                        float f12 = 16;
                        o4.m mVarR = e3.r(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(f12), l6.i.j(32), l6.i.j(f12), 0.0f, 8, null);
                        String appVersion = ((AccountFooter) x0Var).getAppVersion();
                        String str = appVersion != null ? appVersion : "";
                        boolean zX3 = interfaceC3901q2.X(this.f86452b);
                        Object objE3 = interfaceC3901q2.E();
                        if (zX3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                            objE3 = new c(this.f86452b);
                            interfaceC3901q2.w(objE3);
                        }
                        sa0.g.g(mVarR, str, false, (z30.l) objE3, interfaceC3901q2, 0, 4);
                        interfaceC3901q2.R();
                    } else {
                        interfaceC3901q2.Y(-1311503205);
                        a4.a(x3.i(o4.m.INSTANCE, l6.i.j(42)), interfaceC3901q2, 6);
                        interfaceC3901q2.R();
                    }
                }
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    private static final void A(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean B(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void C(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(AccountUiState accountUiState, final C1851m0 c1851m0, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1692312652, i11, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountMainScreen.<anonymous>.<anonymous> (AccountMainScreen.kt:109)");
            }
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, companion);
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
            o4.m mVarH = x3.h(companion, 0.0f, 1, null);
            long jO0 = accountUiState.n() ? ce0.a.O0() : ce0.a.F0();
            long jO02 = accountUiState.n() ? ce0.a.O0() : ce0.a.F0();
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.profile, interfaceC3901q, 6);
            long jC = ce0.a.C();
            float fJ = l6.i.j(16);
            boolean zG = interfaceC3901q.G(c1851m0);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xa0.q
                    @Override // z30.a
                    public final Object invoke() {
                        return s.E(c1851m0);
                    }
                };
                interfaceC3901q.w(objE);
            }
            ug.c(mVarH, strB, null, null, null, null, false, jO0, jO02, 0.0f, fJ, null, false, null, jC, null, false, (z30.a) objE, null, interfaceC3901q, 6, 24582, 375420);
            if (accountUiState.n()) {
                interfaceC3901q.Y(1063410981);
                o4.m mVarF = s2.f(x3.h(companion, 0.0f, 1, null), 0.0f, l6.i.j(-24), 1, null);
                Object objE2 = interfaceC3901q.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: xa0.r
                        @Override // z30.a
                        public final Object invoke() {
                            return s.F(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                O(mVarF, (z30.a) objE2, interfaceC3901q, 54, 0);
            } else {
                interfaceC3901q.Y(1057580036);
            }
            interfaceC3901q.R();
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
    public static final l30.j0 E(C1851m0 c1851m0) {
        c1851m0.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(InterfaceC3848i2 interfaceC3848i2) {
        A(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(final AccountUiState accountUiState, final C1851m0 c1851m0, final C1876s1 c1876s1, final z30.a aVar, final z30.a aVar2, final z30.a aVar3, final z30.a aVar4, final z30.l lVar, final InterfaceC3848i2 interfaceC3848i2, final h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(146685001, i12, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountMainScreen.<anonymous>.<anonymous> (AccountMainScreen.kt:136)");
            }
            C2220l.f(kotlin.jvm.internal.s.e(accountUiState.getIsLoading(), Boolean.FALSE), null, C2188a0.o(null, 0.0f, 3, null), C2188a0.q(null, 0.0f, 3, null), null, h4.m.e(454871329, true, new z30.q() { // from class: xa0.b
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return s.H(innerPadding, accountUiState, c1851m0, c1876s1, aVar, aVar2, aVar3, aVar4, lVar, interfaceC3848i2, (InterfaceC2223m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 200064, 18);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(h3 h3Var, final AccountUiState accountUiState, final C1851m0 c1851m0, final C1876s1 c1876s1, final z30.a aVar, final z30.a aVar2, final z30.a aVar3, final z30.a aVar4, final z30.l lVar, final InterfaceC3848i2 interfaceC3848i2, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(454871329, i11, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountMainScreen.<anonymous>.<anonymous>.<anonymous> (AccountMainScreen.kt:141)");
        }
        o4.m mVarL = e3.l(o4.m.INSTANCE, h3Var);
        if (accountUiState.n()) {
            mVarL = ee0.l0.r(mVarL, l6.i.j(42));
        }
        boolean zG = interfaceC3901q.G(accountUiState) | interfaceC3901q.G(c1851m0) | interfaceC3901q.G(c1876s1) | interfaceC3901q.X(aVar) | interfaceC3901q.X(aVar2) | interfaceC3901q.X(aVar3) | interfaceC3901q.X(aVar4) | interfaceC3901q.X(lVar);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.l() { // from class: xa0.e
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return s.I(accountUiState, c1851m0, c1876s1, aVar, aVar2, aVar3, aVar4, interfaceC3848i2, lVar, (ra0.a) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        s(mVarL, accountUiState, (z30.l) objE, interfaceC3901q, 0, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(AccountUiState accountUiState, C1851m0 c1851m0, C1876s1 c1876s1, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, final InterfaceC3848i2 interfaceC3848i2, final z30.l lVar, ra0.a action) {
        kotlin.jvm.internal.s.i(action, "action");
        ra0.b.b(action, accountUiState, c1851m0, c1876s1, new z30.a() { // from class: xa0.h
            @Override // z30.a
            public final Object invoke() {
                return s.J(interfaceC3848i2);
            }
        }, aVar, null, aVar2, null, aVar3, aVar4, new z30.l() { // from class: xa0.i
            @Override // z30.l
            public final Object invoke(Object obj) {
                return s.K(lVar, (String) obj);
            }
        }, 160, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(InterfaceC3848i2 interfaceC3848i2) {
        C(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(z30.l lVar, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        lVar.invoke(url);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(InterfaceC3848i2 interfaceC3848i2) {
        A(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(C1851m0 c1851m0) {
        c1851m0.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(InterfaceC3848i2 interfaceC3848i2) {
        C(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    private static final void O(o4.m mVar, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1988607101);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1988607101, i13, -1, "nl.kruidvat.customer.app.ui.account.misc.ClubUSPBanner (AccountMainScreen.kt:304)");
            }
            float f11 = 8;
            o4.m mVarN = e3.n(mVar3, l6.i.j(f11));
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarN2 = e3.n(companion3, l6.i.j(f11));
            boolean z11 = (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xa0.c
                    @Override // z30.a
                    public final Object invoke() {
                        return s.P(aVar);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVarN2, (z30.a) objE);
            o4.m mVar4 = mVar3;
            C3571y0 c3571y0 = C3571y0.f79730a;
            long jJ0 = ce0.a.j0();
            int i15 = C3571y0.f79731b;
            interfaceC3901q2 = interfaceC3901qJ;
            C3232b1.b(mVarL, b3.g.c(l6.i.j(f11)), c3571y0.b(jJ0, 0L, 0L, 0L, interfaceC3901qJ, (i15 << 12) | 6, 14), c3571y0.c(l6.i.j(4), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, interfaceC3901qJ, (i15 << 18) | 6, 62), null, a1.f86326a.b(), interfaceC3901q2, 196608, 16);
            C3559x2.e(s5.d.c(2131165464, interfaceC3901q2, 6), "activating icon", s2.f(yVar.j(e3.r(x3.i(companion3, l6.i.j(R.styleable.AppCompatTheme_toolbarNavigationButtonStyle)), 0.0f, 0.0f, l6.i.j(32), 0.0f, 11, null), companion.n()), 0.0f, l6.i.j(-16), 1, null), r1.INSTANCE.h(), interfaceC3901q2, z4.c.f91912g | 3120, 0);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xa0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.Q(mVar2, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        O(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void s(final o4.m mVar, final AccountUiState accountUiState, final z30.l<? super ra0.a, l30.j0> lVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-341476869);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(accountUiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(-341476869, i13, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountItemsList (AccountMainScreen.kt:223)");
            }
            C3881n0.c(g2.c().d(null), h4.m.e(-614736581, true, new z30.p() { // from class: xa0.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.t(mVar, accountUiState, lVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, C3877m3.f91614i | 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final o4.m mVar2 = mVar;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xa0.g
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.v(mVar2, accountUiState, lVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(o4.m mVar, final AccountUiState accountUiState, final z30.l lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-614736581, i11, -1, "nl.kruidvat.customer.app.ui.account.misc.AccountItemsList.<anonymous> (AccountMainScreen.kt:227)");
            }
            o4.m mVarF = x3.f(n2.j.d(mVar, ce0.a.c(), null, 2, null), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.m(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion2 = o4.m.INSTANCE;
            h3 h3VarG = e3.g(0.0f, l6.i.j(16), 1, null);
            boolean zG = interfaceC3901q.G(accountUiState) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: xa0.a
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return s.u(accountUiState, lVar, (v2.r0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            v2.e.d(companion2, null, h3VarG, false, null, null, null, false, null, (z30.l) objE, interfaceC3901q, 390, 506);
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
    public static final l30.j0 u(AccountUiState accountUiState, z30.l lVar, v2.r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        List<ra0.x0> listC = accountUiState.c();
        if (listC == null) {
            listC = kotlin.collections.u.n();
        }
        LazyColumn.c(listC.size(), null, new e(d.f86448a, listC), h4.m.c(802480018, true, new f(listC, lVar)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(o4.m mVar, AccountUiState accountUiState, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        s(mVar, accountUiState, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void w(final AccountUiState uiState, final C1851m0 navController, final C1876s1 composeNavController, final z30.a<l30.j0> onOpenLanguageSettings, final z30.a<l30.j0> onOpenLocationSettings, final z30.a<l30.j0> onOpenStores, final z30.a<l30.j0> onOpenCustomerService, final z30.a<l30.j0> onLogout, final z30.l<? super String, l30.j0> onOpenExternalBrowser, final a70.c<GandalfUICMessage> communicationMessages, final z30.l<? super String, l30.j0> onPromoBannerLinkClicked, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        int i14;
        InterfaceC3901q interfaceC3901q2;
        int i15;
        Object obj;
        final InterfaceC3848i2 interfaceC3848i2;
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(navController, "navController");
        kotlin.jvm.internal.s.i(composeNavController, "composeNavController");
        kotlin.jvm.internal.s.i(onOpenLanguageSettings, "onOpenLanguageSettings");
        kotlin.jvm.internal.s.i(onOpenLocationSettings, "onOpenLocationSettings");
        kotlin.jvm.internal.s.i(onOpenStores, "onOpenStores");
        kotlin.jvm.internal.s.i(onOpenCustomerService, "onOpenCustomerService");
        kotlin.jvm.internal.s.i(onLogout, "onLogout");
        kotlin.jvm.internal.s.i(onOpenExternalBrowser, "onOpenExternalBrowser");
        kotlin.jvm.internal.s.i(communicationMessages, "communicationMessages");
        kotlin.jvm.internal.s.i(onPromoBannerLinkClicked, "onPromoBannerLinkClicked");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(767700158);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(uiState) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(navController) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(composeNavController) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenLanguageSettings) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenLocationSettings) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenStores) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenCustomerService) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onLogout) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenExternalBrowser) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i13 |= (1073741824 & i11) == 0 ? interfaceC3901qJ.X(communicationMessages) : interfaceC3901qJ.G(communicationMessages) ? 536870912 : 268435456;
        }
        int i16 = i13;
        if ((i12 & 6) == 0) {
            i14 = i12 | (interfaceC3901qJ.G(onPromoBannerLinkClicked) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if (interfaceC3901qJ.q(((i16 & 306783379) == 306783378 && (i14 & 3) == 2) ? false : true, i16 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(767700158, i16, i14, "nl.kruidvat.customer.app.ui.account.misc.AccountMainScreen (AccountMainScreen.kt:98)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                i15 = i16;
                obj = null;
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE2);
            } else {
                i15 = i16;
                obj = null;
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE2;
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarF = x3.f(companion2, 0.0f, 1, obj);
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarF);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.y yVar = t2.y.f70889a;
            int i17 = i14;
            int i18 = i15;
            C3238b7.f(x3.f(companion2, 0.0f, 1, null), h4.m.e(-1692312652, true, new z30.p() { // from class: xa0.j
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return s.D(uiState, navController, interfaceC3848i22, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, ce0.a.c(), 0L, null, h4.m.e(146685001, true, new z30.q() { // from class: xa0.k
                @Override // z30.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return s.G(uiState, navController, composeNavController, onOpenLocationSettings, onOpenLanguageSettings, onOpenStores, onOpenCustomerService, onOpenExternalBrowser, interfaceC3848i23, (h3) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 806879286, 444);
            if (kotlin.jvm.internal.s.e(uiState.getIsLoading(), Boolean.TRUE)) {
                interfaceC3901qJ.Y(-1011720243);
                C3042h7.b(n2.j.d(x3.f(companion2, 0.0f, 1, null), r1.n(r1.INSTANCE.i(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), 0L, l6.i.j(40), 0.0f, interfaceC3901qJ, 390, 10);
            } else {
                interfaceC3901qJ.Y(-1019322838);
            }
            interfaceC3901qJ.R();
            o4.m mVarJ = yVar.j(x3.h(companion2, 0.0f, 1, null), companion3.b());
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion3.o(), false);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarJ);
            z30.a<n5.g> aVarB2 = companion4.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I2, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
            b00.b.b(communicationMessages, bz.e.profile, true, false, true, onPromoBannerLinkClicked, null, interfaceC3901qJ, GandalfUICMessage.f11447i | 28080 | ((i18 >> 27) & 14) | ((i17 << 15) & 458752), 64);
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (x(interfaceC3848i22)) {
                interfaceC3901q2.Y(-141473771);
                List<MyKvAdvantage> listD = uiState.d();
                if (listD == null) {
                    listD = kotlin.collections.u.n();
                }
                Object objE3 = interfaceC3901q2.E();
                if (objE3 == companion.a()) {
                    objE3 = new z30.a() { // from class: xa0.l
                        @Override // z30.a
                        public final Object invoke() {
                            return s.L(interfaceC3848i22);
                        }
                    };
                    interfaceC3901q2.w(objE3);
                }
                z30.a aVar = (z30.a) objE3;
                boolean zG = interfaceC3901q2.G(navController);
                Object objE4 = interfaceC3901q2.E();
                if (zG || objE4 == companion.a()) {
                    objE4 = new z30.a() { // from class: xa0.m
                        @Override // z30.a
                        public final Object invoke() {
                            return s.M(navController);
                        }
                    };
                    interfaceC3901q2.w(objE4);
                }
                za0.g0.N(listD, aVar, (z30.a) objE4, interfaceC3901q2, 48);
            } else {
                interfaceC3901q2.Y(-149793148);
            }
            interfaceC3901q2.R();
            if (B(interfaceC3848i23)) {
                interfaceC3901q2.Y(-141188168);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_logout, interfaceC3901q2, 6);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_logout_text, interfaceC3901q2, 6);
                String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_logout_button, interfaceC3901q2, 6);
                long jQ = ce0.a.Q();
                String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_logout_button_abort, interfaceC3901q2, 6);
                Object objE5 = interfaceC3901q2.E();
                if (objE5 == companion.a()) {
                    interfaceC3848i2 = interfaceC3848i23;
                    objE5 = new z30.a() { // from class: xa0.n
                        @Override // z30.a
                        public final Object invoke() {
                            return s.N(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE5);
                } else {
                    interfaceC3848i2 = interfaceC3848i23;
                }
                z30.a aVar2 = (z30.a) objE5;
                boolean z11 = (i18 & 29360128) == 8388608;
                Object objE6 = interfaceC3901q2.E();
                if (z11 || objE6 == companion.a()) {
                    objE6 = new z30.a() { // from class: xa0.o
                        @Override // z30.a
                        public final Object invoke() {
                            return s.y(onLogout, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE6);
                }
                C3185w5.h(companion2, strB, strB2, strB3, strB4, 0L, 0L, jQ, 0L, 0L, aVar2, (z30.a) objE6, interfaceC3901q2, 12582918, 6, 864);
            } else {
                interfaceC3901q2.Y(-149793148);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xa0.p
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return s.z(uiState, navController, composeNavController, onOpenLanguageSettings, onOpenLocationSettings, onOpenStores, onOpenCustomerService, onLogout, onOpenExternalBrowser, communicationMessages, onPromoBannerLinkClicked, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean x(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        C(interfaceC3848i2, false);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(AccountUiState accountUiState, C1851m0 c1851m0, C1876s1 c1876s1, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.l lVar, a70.c cVar, z30.l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        w(accountUiState, c1851m0, c1876s1, aVar, aVar2, aVar3, aVar4, aVar5, lVar, cVar, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12));
        return l30.j0.f45804a;
    }
}
