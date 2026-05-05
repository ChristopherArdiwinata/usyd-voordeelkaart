package pc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.product.Product;
import da0.j;
import fc0.BecomeMemberState;
import java.util.Iterator;
import kotlin.C1434o;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C3156t4;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import n5.g;
import nl.kruidvat.customer.app.ui.account.mycard.a;
import nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import o4.m;
import t2.x3;
import wd0.SearchByScanState;

/* JADX INFO: compiled from: MainScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u001f²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/main/MainTabActivity;", "activity", "Le9/m0;", "navController", "Lpc0/z0;", "mainViewModel", "Lrb0/r;", "catalogViewModel", "Lwd0/j;", "barcodeScanViewModel", "Lnl/kruidvat/customer/app/ui/account/mycard/a;", "myCardViewModel", "Lfc0/h0;", "becomeMemberViewModel", "Ll30/j0;", "i", "(Lnl/kruidvat/customer/app/ui/main/MainTabActivity;Le9/m0;Lpc0/z0;Lrb0/r;Lwd0/j;Lnl/kruidvat/customer/app/ui/account/mycard/a;Lfc0/h0;Lz3/q;I)V", "Lpc0/b1;", "tabState", "Lna0/h;", "cartEntriesNumberState", "Lpc0/x0;", "uiState", "", "showSearchByScan", "Lwd0/h;", "scanState", "Lnl/kruidvat/customer/app/ui/account/mycard/a$a;", "myCardUiState", "Lfc0/e0;", "becomeMemberUiState", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {

    /* JADX INFO: compiled from: MainScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainScreenKt$MainScreen$1$1", f = "MainScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<C1815d0> f61268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z0 f61269c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3928t5<C1815d0> interfaceC3928t5, z0 z0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f61268b = interfaceC3928t5;
            this.f61269c = z0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f61268b, this.f61269c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            C1815d0 value;
            p next;
            q30.b.f();
            if (this.f61267a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            InterfaceC3928t5<C1815d0> interfaceC3928t5 = this.f61268b;
            if (interfaceC3928t5 == null || (value = interfaceC3928t5.getValue()) == null) {
                return l30.j0.f45804a;
            }
            Iterator<p> it = p.c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getDestinationId() == value.getDestination().n()) {
                    break;
                }
            }
            p pVar = next;
            if (pVar != null) {
                this.f61269c.a0(pVar);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        b(Object obj) {
            super(1, obj, fc0.h0.class, "attachPhysicalCard", "attachPhysicalCard(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((fc0.h0) this.receiver).H(p02);
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.l<fc0.y0, l30.j0> {
        c(Object obj) {
            super(1, obj, fc0.h0.class, "updateEnrollment", "updateEnrollment(Lnl/kruidvat/customer/app/ui/enrollment/RequestState;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(fc0.y0 y0Var) {
            m(y0Var);
            return l30.j0.f45804a;
        }

        public final void m(fc0.y0 p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((fc0.h0) this.receiver).M(p02);
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        d(Object obj) {
            super(1, obj, fc0.h0.class, "attachPhysicalCard", "attachPhysicalCard(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((fc0.h0) this.receiver).H(p02);
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        e(Object obj) {
            super(0, obj, fc0.h0.class, "clearErrors", "clearErrors()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((fc0.h0) this.receiver).J();
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        f(Object obj) {
            super(0, obj, z0.class, "closeSearchByScan", "closeSearchByScan()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((z0) this.receiver).K();
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class g extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        g(Object obj) {
            super(1, obj, wd0.j.class, "searchByCode", "searchByCode(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((wd0.j) this.receiver).L(p02);
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class h extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        h(Object obj) {
            super(0, obj, wd0.j.class, "clearScan", "clearScan()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((wd0.j) this.receiver).H();
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class i extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        i(Object obj) {
            super(0, obj, MainTabActivity.class, "openSearchProductList", "openSearchProductList()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((MainTabActivity) this.receiver).C1();
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class j extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        j(Object obj) {
            super(0, obj, z0.class, "closeMyLoyaltyCardSheet", "closeMyLoyaltyCardSheet()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((z0) this.receiver).J();
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class k extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        k(Object obj) {
            super(0, obj, nl.kruidvat.customer.app.ui.account.mycard.a.class, "updateUser", "updateUser()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((nl.kruidvat.customer.app.ui.account.mycard.a) this.receiver).N();
        }
    }

    /* JADX INFO: compiled from: MainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61270a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.FOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.SEARCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p.CLUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p.CART.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f61270a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x039a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final nl.kruidvat.customer.app.ui.main.MainTabActivity r33, final kotlin.C1851m0 r34, final pc0.z0 r35, final rb0.r r36, final wd0.j r37, final nl.kruidvat.customer.app.ui.account.mycard.a r38, final fc0.h0 r39, kotlin.InterfaceC3901q r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 1019
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pc0.o.i(nl.kruidvat.customer.app.ui.main.MainTabActivity, e9.m0, pc0.z0, rb0.r, wd0.j, nl.kruidvat.customer.app.ui.account.mycard.a, fc0.h0, z3.q, int):void");
    }

    private static final TabState j(InterfaceC3928t5<TabState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final na0.h k(InterfaceC3928t5<? extends na0.h> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(wd0.j jVar, MainTabActivity mainTabActivity, Product it) {
        kotlin.jvm.internal.s.i(it, "it");
        jVar.H();
        mainTabActivity.t1(it);
        return l30.j0.f45804a;
    }

    private static final a.MyCardUiState m(InterfaceC3928t5<a.MyCardUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final BecomeMemberState n(InterfaceC3928t5<BecomeMemberState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final MainUiState o(InterfaceC3928t5<MainUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(C1851m0 c1851m0) {
        if (c1851m0 != null) {
            C1434o.c(c1851m0, nl.kruidvat.voordeelkaart.R.id.action_MyCardFragment_to_MyKruidvatFragment, null, null, false, 14, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(C1851m0 c1851m0) {
        if (c1851m0 != null) {
            C1434o.c(c1851m0, nl.kruidvat.voordeelkaart.R.id.becomeMemberFragment, BecomeMemberFragment.Companion.b(BecomeMemberFragment.INSTANCE, j.g.f23725a, null, 2, null), null, false, 12, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(nl.kruidvat.customer.app.ui.account.mycard.a aVar, MainTabActivity mainTabActivity) {
        aVar.H(mainTabActivity);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(MainTabActivity mainTabActivity, C1851m0 c1851m0, z0 z0Var, rb0.r rVar, wd0.j jVar, nl.kruidvat.customer.app.ui.account.mycard.a aVar, fc0.h0 h0Var, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        i(mainTabActivity, c1851m0, z0Var, rVar, jVar, aVar, h0Var, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private static final boolean t(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(final MainTabActivity mainTabActivity, final C1851m0 c1851m0, final rb0.r rVar, InterfaceC3928t5 interfaceC3928t5, InterfaceC3928t5 interfaceC3928t52, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        Integer totalUnitCount;
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(-757146781, i11, -1, "nl.kruidvat.customer.app.ui.main.MainScreen.<anonymous> (MainScreen.kt:59)");
        }
        m.Companion companion = o4.m.INSTANCE;
        int iIntValue = 0;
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
        C3156t4.b(x3.h(companion, 0.0f, 1, null), 0L, 0.0f, false, interfaceC3901q, 6, 14);
        p currentTab = j(interfaceC3928t5).getCurrentTab();
        Cart cart = k(interfaceC3928t52).getCart();
        if (cart != null && (totalUnitCount = cart.getTotalUnitCount()) != null) {
            iIntValue = totalUnitCount.intValue();
        }
        int i12 = iIntValue;
        boolean zG = interfaceC3901q.G(mainTabActivity);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.l() { // from class: pc0.m
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return o.v(mainTabActivity, (p) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        z30.l lVar = (z30.l) objE;
        boolean zG2 = interfaceC3901q.G(c1851m0) | interfaceC3901q.G(rVar);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.l() { // from class: pc0.n
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return o.w(c1851m0, rVar, (p) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        w0.m(null, currentTab, i12, lVar, (z30.l) objE2, interfaceC3901q, 0, 1);
        interfaceC3901q.y();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(MainTabActivity mainTabActivity, p it) {
        kotlin.jvm.internal.s.i(it, "it");
        int i11 = l.f61270a[it.ordinal()];
        if (i11 == 1) {
            mainTabActivity.l1(false);
        } else if (i11 == 2) {
            MainTabActivity.i1(mainTabActivity, null, 1, null);
        } else if (i11 == 3) {
            mainTabActivity.B1();
        } else if (i11 == 4) {
            mainTabActivity.m1();
        } else {
            if (i11 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            MainTabActivity.d1(mainTabActivity, null, 1, null);
        }
        e90.a.f25306a.a(new r80.b(it));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 w(kotlin.C1851m0 r3, rb0.r r4, pc0.p r5) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.s.i(r5, r0)
            int[] r0 = pc0.o.l.f61270a
            int r1 = r5.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L31
            r1 = 2
            if (r0 == r1) goto L3a
            r1 = 3
            if (r0 == r1) goto L24
            r4 = 4
            if (r0 == r4) goto L31
            r4 = 5
            if (r0 != r4) goto L1e
            goto L31
        L1e:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L24:
            if (r3 == 0) goto L2d
            int r0 = r5.getDestinationId()
            r3.W(r0, r2)
        L2d:
            r4.H()
            goto L3a
        L31:
            if (r3 == 0) goto L3a
            int r4 = r5.getDestinationId()
            r3.W(r4, r2)
        L3a:
            e90.a r3 = e90.a.f25306a
            r80.b r4 = new r80.b
            r4.<init>(r5)
            r3.a(r4)
            l30.j0 r3 = l30.j0.f45804a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: pc0.o.w(e9.m0, rb0.r, pc0.p):l30.j0");
    }

    private static final SearchByScanState x(InterfaceC3928t5<SearchByScanState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }
}
