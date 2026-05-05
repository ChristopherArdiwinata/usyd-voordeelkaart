package ae0;

import android.os.Bundle;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsTab;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import java.util.List;
import kotlin.AbstractC1837i2;
import kotlin.AbstractC1895y1;
import kotlin.C1803a0;
import kotlin.C1815d0;
import kotlin.C1840j1;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C1878t;
import kotlin.C2188a0;
import kotlin.C2192b1;
import kotlin.C2199e;
import kotlin.C2220l;
import kotlin.C3238b7;
import kotlin.C3317gb;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3525ua;
import kotlin.C3559x2;
import kotlin.C3581ya;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3941v4;
import kotlin.C3970z5;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2257z0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.TabPosition;
import kotlin.coroutines.Continuation;
import kotlin.g9;
import n5.g;
import nl.kruidvat.customer.utils.ConnectionUiState;
import o4.m;
import t2.a4;
import t2.e3;
import t2.h3;
import t2.o4;
import t2.q3;
import t2.r4;
import t2.u3;
import t2.x3;
import t2.z4;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: TaxonomyCategoriesScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aË\u0001\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00072\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000426\u0010\u0012\u001a2\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u001e²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lae0/v;", "uiState", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "Lkotlin/Function2;", "", "", "onPageLoad", "", "onTileClick", "Lkotlin/Function1;", "onRequestCategoryScroll", "consumeScrollEvent", "Lkotlin/Function6;", "Ld80/b;", "onTrackPromo", "onClearTrackedPromo", "C", "(Lo4/m;Lae0/v;Lz30/a;Lz30/p;Lz30/p;Lz30/l;Lz30/a;Lz30/t;Lz30/a;Lz3/q;II)V", "Lnl/kruidvat/customer/utils/m;", "connectionState", "currentCategory", "selectedTab", "isPageScrolled", "scrollToTop", "Lae0/f;", "detailsUiState", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n1 {

    /* JADX INFO: compiled from: TaxonomyCategoriesScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreenKt$TaxonomyCategoriesScreen$2$1$2$1", f = "TaxonomyCategoriesScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ProductListerTaxonomyUiState f1908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3834g2 f1909c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ProductListerTaxonomyUiState productListerTaxonomyUiState, InterfaceC3834g2 interfaceC3834g2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1908b = productListerTaxonomyUiState;
            this.f1909c = interfaceC3834g2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f1908b, this.f1909c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f1907a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            n1.m0(this.f1909c, this.f1908b.getSelectedTabIndex());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TaxonomyCategoriesScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreenKt$TaxonomyCategoriesScreen$2$1$3$1", f = "TaxonomyCategoriesScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ProductListerTaxonomyUiState f1911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3834g2 f1912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<CategoriesPromotionsTab> f1913d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f1914e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.p<String, Integer, l30.j0> f1915f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(ProductListerTaxonomyUiState productListerTaxonomyUiState, InterfaceC3834g2 interfaceC3834g2, List<CategoriesPromotionsTab> list, z30.a<l30.j0> aVar, z30.p<? super String, ? super Integer, l30.j0> pVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f1911b = productListerTaxonomyUiState;
            this.f1912c = interfaceC3834g2;
            this.f1913d = list;
            this.f1914e = aVar;
            this.f1915f = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f1911b, this.f1912c, this.f1913d, this.f1914e, this.f1915f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f1910a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f1911b.i() != null) {
                int iL0 = n1.l0(this.f1912c);
                List<CategoriesPromotionsTab> list = this.f1913d;
                z30.a<l30.j0> aVar = this.f1914e;
                z30.p<String, Integer, l30.j0> pVar = this.f1915f;
                InterfaceC3834g2 interfaceC3834g2 = this.f1912c;
                String localizedUrlLink = list.get(iL0).getLocalizedUrlLink();
                if (localizedUrlLink != null) {
                    aVar.invoke();
                    pVar.invoke(localizedUrlLink, kotlin.coroutines.jvm.internal.b.d(n1.l0(interfaceC3834g2)));
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TaxonomyCategoriesScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreenKt$TaxonomyCategoriesScreen$3$1$1$1$1$1", f = "TaxonomyCategoriesScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1916a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f1916a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.PTLPPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TaxonomyCategoriesScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreenKt$TaxonomyCategoriesScreen$3$1$1$5$1$1", f = "TaxonomyCategoriesScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1815d0 f1918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f1919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f1920d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C1815d0 c1815d0, g gVar, InterfaceC3848i2<String> interfaceC3848i2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f1918b = c1815d0;
            this.f1919c = gVar;
            this.f1920d = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f1918b, this.f1919c, this.f1920d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f1917a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            InterfaceC3848i2<String> interfaceC3848i2 = this.f1920d;
            Bundle bundleB = this.f1918b.b();
            String string = bundleB != null ? bundleB.getString(OTUXParamsKeys.OT_UX_TITLE) : null;
            if (string == null) {
                string = "";
            }
            n1.j0(interfaceC3848i2, string);
            g gVar = this.f1919c;
            Bundle bundleB2 = this.f1918b.b();
            String string2 = bundleB2 != null ? bundleB2.getString("category") : null;
            if (string2 == null) {
                string2 = "";
            }
            Bundle bundleB3 = this.f1918b.b();
            String string3 = bundleB3 != null ? bundleB3.getString("uid") : null;
            gVar.v(string2, string3 != null ? string3 : "");
            return l30.j0.f45804a;
        }
    }

    public static final void C(o4.m mVar, final ProductListerTaxonomyUiState uiState, final z30.a<l30.j0> onBack, final z30.p<? super String, ? super Integer, l30.j0> onPageLoad, final z30.p<? super Boolean, ? super String, l30.j0> onTileClick, final z30.l<? super String, l30.j0> onRequestCategoryScroll, final z30.a<l30.j0> consumeScrollEvent, final z30.t<? super String, ? super String, ? super Integer, ? super String, ? super String, ? super d80.b, l30.j0> onTrackPromo, final z30.a<l30.j0> onClearTrackedPromo, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        final boolean zE;
        InterfaceC3928t5 interfaceC3928t5;
        InterfaceC3834g2 interfaceC3834g2;
        InterfaceC3848i2 interfaceC3848i2;
        C1840j1 destination;
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        kotlin.jvm.internal.s.i(onPageLoad, "onPageLoad");
        kotlin.jvm.internal.s.i(onTileClick, "onTileClick");
        kotlin.jvm.internal.s.i(onRequestCategoryScroll, "onRequestCategoryScroll");
        kotlin.jvm.internal.s.i(consumeScrollEvent, "consumeScrollEvent");
        kotlin.jvm.internal.s.i(onTrackPromo, "onTrackPromo");
        kotlin.jvm.internal.s.i(onClearTrackedPromo, "onClearTrackedPromo");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1160055144);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(uiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onBack) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onPageLoad) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onTileClick) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onRequestCategoryScroll) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(consumeScrollEvent) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onTrackPromo) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onClearTrackedPromo) ? 67108864 : 33554432;
        }
        if (interfaceC3901qJ.q((38347923 & i13) != 38347922, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1160055144, i13, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen (TaxonomyCategoriesScreen.kt:91)");
            }
            final C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1168520582);
            xj0.a aVarI = ij0.f.i(interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1633490746);
            boolean zX = interfaceC3901qJ.X(null) | interfaceC3901qJ.X(aVarI);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = xj0.a.c(aVarI, kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null, 4, null);
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.R();
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(((nl.kruidvat.customer.utils.n) objE).d(), null, null, null, interfaceC3901qJ, 0, 7);
            if (kotlin.jvm.internal.s.e(D(interfaceC3928t5C).getConnectionState(), "CONNECTED")) {
                interfaceC3901qJ.Y(-1878477189);
                C1815d0 value = g9.t.a(c1876s1B, interfaceC3901qJ, 0).getValue();
                zE = kotlin.jvm.internal.s.e((value == null || (destination = value.getDestination()) == null) ? null : destination.r(), o1.OVERVIEW.getDestination());
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(1896886947);
                interfaceC3901qJ.R();
                zE = true;
            }
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE2 == companion.a()) {
                interfaceC3928t5 = interfaceC3928t5C;
                InterfaceC3848i2 interfaceC3848i2E = C3886n5.e("", null, 2, null);
                interfaceC3901qJ.w(interfaceC3848i2E);
                objE2 = interfaceC3848i2E;
            } else {
                interfaceC3928t5 = interfaceC3928t5C;
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE2;
            Object[] objArr = new Object[0];
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = new z30.a() { // from class: ae0.l0
                    @Override // z30.a
                    public final Object invoke() {
                        return n1.k0();
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            InterfaceC3834g2 interfaceC3834g22 = (InterfaceC3834g2) k4.d.f(objArr, (z30.a) objE3, interfaceC3901qJ, 48);
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                interfaceC3834g2 = interfaceC3834g22;
                objE4 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE4);
            } else {
                interfaceC3834g2 = interfaceC3834g22;
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE4;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                interfaceC3848i2 = interfaceC3848i23;
                objE5 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE5);
            } else {
                interfaceC3848i2 = interfaceC3848i23;
            }
            final InterfaceC3848i2 interfaceC3848i24 = (InterfaceC3848i2) objE5;
            boolean zB = interfaceC3901qJ.b(zE) | ((i13 & 896) == 256) | interfaceC3901qJ.G(c1876s1B);
            Object objE6 = interfaceC3901qJ.E();
            if (zB || objE6 == companion.a()) {
                objE6 = new z30.a() { // from class: ae0.w0
                    @Override // z30.a
                    public final Object invoke() {
                        return n1.G(zE, onBack, c1876s1B);
                    }
                };
                interfaceC3901qJ.w(objE6);
            }
            d0.d.a(false, (z30.a) objE6, interfaceC3901qJ, 0, 1);
            interfaceC3901q2 = interfaceC3901qJ;
            final boolean z11 = zE;
            final InterfaceC3928t5 interfaceC3928t52 = interfaceC3928t5;
            final InterfaceC3848i2 interfaceC3848i25 = interfaceC3848i2;
            final InterfaceC3834g2 interfaceC3834g23 = interfaceC3834g2;
            final o4.m mVar5 = mVar4;
            C3238b7.f(x3.f(mVar4, 0.0f, 1, null), h4.m.e(-907963604, true, new z30.p() { // from class: ae0.f1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n1.H(z11, uiState, interfaceC3834g23, onClearTrackedPromo, onPageLoad, interfaceC3848i25, onBack, c1876s1B, interfaceC3848i22, interfaceC3928t52, interfaceC3848i24, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q2, 54), null, null, null, 0, 0L, 0L, null, h4.m.e(-520314953, true, new z30.q() { // from class: ae0.g1
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return n1.T(mVar5, c1876s1B, uiState, interfaceC3834g23, onTileClick, onRequestCategoryScroll, consumeScrollEvent, onTrackPromo, interfaceC3928t52, interfaceC3848i24, interfaceC3848i25, interfaceC3848i22, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q2, 54), interfaceC3901q2, 805306416, 508);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ae0.h1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n1.h0(mVar3, uiState, onBack, onPageLoad, onTileClick, onRequestCategoryScroll, consumeScrollEvent, onTrackPromo, onClearTrackedPromo, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ConnectionUiState D(InterfaceC3928t5<ConnectionUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final boolean E(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void F(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(boolean z11, z30.a aVar, C1876s1 c1876s1) {
        if (z11) {
            aVar.invoke();
        } else {
            c1876s1.V();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(final boolean z11, ProductListerTaxonomyUiState productListerTaxonomyUiState, final InterfaceC3834g2 interfaceC3834g2, z30.a aVar, z30.p pVar, final InterfaceC3848i2 interfaceC3848i2, final z30.a aVar2, final C1876s1 c1876s1, final InterfaceC3848i2 interfaceC3848i22, InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i23, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-907963604, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen.<anonymous> (TaxonomyCategoriesScreen.kt:127)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarR = e3.r(x3.h(n2.j.d(companion, ce0.a.v(), null, 2, null), 0.0f, 1, null), 0.0f, r4.g(z4.e(o4.INSTANCE, interfaceC3901q, 6), interfaceC3901q, 0).getTop(), 0.0f, 0.0f, 13, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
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
            C2192b1.a(null, h4.m.e(1336381408, true, new z30.q() { // from class: ae0.k1
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return n1.I(interfaceC3848i2, z11, aVar2, c1876s1, interfaceC3848i22, (InterfaceC2257z0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 48, 1);
            if (z11) {
                interfaceC3901q.Y(1550990280);
                if (kotlin.jvm.internal.s.e(D(interfaceC3928t5).getConnectionState(), "CONNECTED")) {
                    interfaceC3901q.Y(1551076615);
                    List<CategoriesPromotionsTab> listI = productListerTaxonomyUiState.i();
                    if (listI == null) {
                        listI = kotlin.collections.u.n();
                    }
                    final List<CategoriesPromotionsTab> list = listI;
                    Integer numValueOf = Integer.valueOf(productListerTaxonomyUiState.getSelectedTabIndex());
                    boolean zG = interfaceC3901q.G(productListerTaxonomyUiState) | interfaceC3901q.X(interfaceC3834g2);
                    Object objE = interfaceC3901q.E();
                    if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new a(productListerTaxonomyUiState, interfaceC3834g2, null);
                        interfaceC3901q.w(objE);
                    }
                    C3833g1.f(numValueOf, (z30.p) objE, interfaceC3901q, 0);
                    Integer numValueOf2 = Integer.valueOf(l0(interfaceC3834g2));
                    boolean zG2 = interfaceC3901q.G(productListerTaxonomyUiState) | interfaceC3901q.X(interfaceC3834g2) | interfaceC3901q.G(list) | interfaceC3901q.X(aVar) | interfaceC3901q.X(pVar);
                    Object objE2 = interfaceC3901q.E();
                    if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        b bVar = new b(productListerTaxonomyUiState, interfaceC3834g2, list, aVar, pVar, null);
                        interfaceC3901q.w(bVar);
                        objE2 = bVar;
                    }
                    C3833g1.f(numValueOf2, (z30.p) objE2, interfaceC3901q, 0);
                    C2220l.f(!list.isEmpty(), null, C2188a0.F(null, null, 3, null).c(C2188a0.o(null, 0.0f, 3, null)), C2188a0.K(null, null, 3, null).c(C2188a0.q(null, 0.0f, 3, null)), null, h4.m.e(580352618, true, new z30.q() { // from class: ae0.l1
                        @Override // z30.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return n1.O(interfaceC3834g2, list, interfaceC3848i23, (InterfaceC2223m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                        }
                    }, interfaceC3901q, 54), interfaceC3901q, 200064, 18);
                    interfaceC3901q.R();
                } else {
                    interfaceC3901q.Y(1555454280);
                    a4.a(n2.j.d(x3.i(x3.h(companion, 0.0f, 1, null), l6.i.j(16)), ce0.a.v(), null, 2, null), interfaceC3901q, 6);
                    interfaceC3901q.R();
                }
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1555871168);
                a4.a(n2.j.d(x3.i(x3.h(companion, 0.0f, 1, null), l6.i.j(16)), ce0.a.v(), null, 2, null), interfaceC3901q, 6);
                interfaceC3901q.R();
            }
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
    public static final l30.j0 I(InterfaceC3848i2 interfaceC3848i2, final boolean z11, final z30.a aVar, final C1876s1 c1876s1, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC2257z0 SharedTransitionLayout, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(SharedTransitionLayout, "$this$SharedTransitionLayout");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(SharedTransitionLayout) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1336381408, i12, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen.<anonymous>.<anonymous>.<anonymous> (TaxonomyCategoriesScreen.kt:139)");
            }
            C2199e.b(Boolean.valueOf(n0(interfaceC3848i2)), null, null, null, "pageScrolledTransition", null, h4.m.e(968166755, true, new z30.r() { // from class: ae0.n0
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return n1.J(SharedTransitionLayout, z11, aVar, c1876s1, interfaceC3848i22, (InterfaceC2205g) obj, ((Boolean) obj2).booleanValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1597440, 46);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(InterfaceC2257z0 interfaceC2257z0, final boolean z11, final z30.a aVar, final C1876s1 c1876s1, InterfaceC3848i2 interfaceC3848i2, InterfaceC2205g AnimatedContent, boolean z12, InterfaceC3901q interfaceC3901q, int i11) {
        m.Companion companion;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901q3;
        kotlin.jvm.internal.s.i(AnimatedContent, "$this$AnimatedContent");
        if (C3804c0.m()) {
            C3804c0.q(968166755, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaxonomyCategoriesScreen.kt:143)");
        }
        if (z12) {
            interfaceC3901q.Y(1955183132);
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarH = x3.h(companion2, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.h(), o4.e.INSTANCE.i(), interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            u3 u3Var = u3.f70811a;
            float f11 = 16;
            o4.m mVarA = s4.f.a(e3.q(InterfaceC2257z0.l(interfaceC2257z0, companion2, interfaceC2257z0.u("icon", interfaceC3901q, 6), AnimatedContent, null, null, false, 0.0f, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11)), b3.g.f());
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.X(aVar) | interfaceC3901q.G(c1876s1);
            Object objE = interfaceC3901q.E();
            if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ae0.c1
                    @Override // z30.a
                    public final Object invoke() {
                        return n1.N(z11, aVar, c1876s1);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_arrow_back, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_button_navigate_back, interfaceC3901q, 6), ee0.l0.l(mVarA, (z30.a) objE), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            if (z11) {
                interfaceC3901q.Y(-442614537);
                o4.m mVarL = InterfaceC2257z0.l(interfaceC2257z0, x3.h(e3.q(companion2, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11)), 0.0f, 1, null), interfaceC2257z0.u("header", interfaceC3901q, 6), AnimatedContent, null, null, false, 0.0f, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.taxonomy_categories, interfaceC3901q, 6);
                long jG = l6.x.g(24);
                long jG2 = l6.x.g(30);
                C3423nc.o(strB, mVarL, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.R();
                companion = companion2;
            } else {
                interfaceC3901q.Y(-441217243);
                o4.m mVarL2 = InterfaceC2257z0.l(interfaceC2257z0, e3.q(companion2, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11)), interfaceC2257z0.u("header", interfaceC3901q, 6), AnimatedContent, null, null, false, 0.0f, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
                String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.category_title, new Object[]{i0(interfaceC3848i2)}, interfaceC3901q, 6);
                long jG3 = l6.x.g(24);
                long jG4 = l6.x.g(30);
                companion = companion2;
                C3423nc.o(strC, mVarL2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG3, FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.R();
            }
            a4.a(u3Var.a(companion, 1.0f, false), interfaceC3901q2, 0);
            interfaceC3901q2.y();
            interfaceC3901q2.R();
        } else {
            interfaceC3901q.Y(1950606013);
            m.Companion companion4 = o4.m.INSTANCE;
            o4.m mVarH2 = x3.h(companion4, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarH2);
            g.Companion companion5 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB2 = companion5.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion5.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
            C3970z5.g(interfaceC3901qC2, companion5.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion5.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float f12 = 16;
            o4.m mVarA2 = s4.f.a(e3.q(InterfaceC2257z0.l(interfaceC2257z0, companion4, interfaceC2257z0.u("icon", interfaceC3901q, 6), AnimatedContent, null, null, false, 0.0f, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null), l6.i.j(f12), l6.i.j(f12), l6.i.j(f12), l6.i.j(f12)), b3.g.f());
            boolean zB2 = interfaceC3901q.b(z11) | interfaceC3901q.X(aVar) | interfaceC3901q.G(c1876s1);
            Object objE2 = interfaceC3901q.E();
            if (zB2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: ae0.z0
                    @Override // z30.a
                    public final Object invoke() {
                        return n1.K(z11, aVar, c1876s1);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_arrow_back, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_button_navigate_back, interfaceC3901q, 6), ee0.l0.l(mVarA2, (z30.a) objE2), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            if (z11) {
                interfaceC3901q.Y(-2050899928);
                o4.m mVarL3 = InterfaceC2257z0.l(interfaceC2257z0, e3.q(companion4, l6.i.j(f12), l6.i.j(8), l6.i.j(f12), l6.i.j(f12)), interfaceC2257z0.u("header", interfaceC3901q, 6), AnimatedContent, null, null, false, 0.0f, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
                Object objE3 = interfaceC3901q.E();
                if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.l() { // from class: ae0.a1
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return n1.L((u5.i0) obj);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                o4.m mVarD = u5.w.d(mVarL3, false, (z30.l) objE3, 1, null);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.taxonomy_categories, interfaceC3901q, 6);
                long jG5 = l6.x.g(24);
                long jG6 = l6.x.g(30);
                C3423nc.o(strB2, mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG5, FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG6, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
                interfaceC3901q3 = interfaceC3901q;
                interfaceC3901q3.R();
            } else {
                interfaceC3901q.Y(-2049413075);
                o4.m mVarL4 = InterfaceC2257z0.l(interfaceC2257z0, e3.q(companion4, l6.i.j(f12), l6.i.j(f12), l6.i.j(f12), l6.i.j(f12)), interfaceC2257z0.u("header", interfaceC3901q, 6), AnimatedContent, null, null, false, 0.0f, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
                Object objE4 = interfaceC3901q.E();
                if (objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new z30.l() { // from class: ae0.b1
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return n1.M((u5.i0) obj);
                        }
                    };
                    interfaceC3901q.w(objE4);
                }
                o4.m mVarD2 = u5.w.d(mVarL4, false, (z30.l) objE4, 1, null);
                String strC2 = s5.f.c(nl.kruidvat.voordeelkaart.R.string.category_title, new Object[]{i0(interfaceC3848i2)}, interfaceC3901q, 6);
                long jG7 = l6.x.g(24);
                long jG8 = l6.x.g(30);
                C3423nc.o(strC2, mVarD2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG7, FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG8, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
                interfaceC3901q3 = interfaceC3901q;
                interfaceC3901q3.R();
            }
            interfaceC3901q3.y();
            interfaceC3901q3.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(boolean z11, z30.a aVar, C1876s1 c1876s1) {
        if (z11) {
            aVar.invoke();
        } else {
            c1876s1.V();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(boolean z11, z30.a aVar, C1876s1 c1876s1) {
        if (z11) {
            aVar.invoke();
        } else {
            c1876s1.V();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(final InterfaceC3834g2 interfaceC3834g2, final List list, final InterfaceC3848i2 interfaceC3848i2, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(580352618, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen.<anonymous>.<anonymous>.<anonymous> (TaxonomyCategoriesScreen.kt:334)");
        }
        C3317gb.g(l0(interfaceC3834g2), x3.h(o4.m.INSTANCE, 0.0f, 1, null), ce0.a.v(), 0L, l6.i.j(0), h4.m.e(985579338, true, new z30.q() { // from class: ae0.m1
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return n1.P(interfaceC3834g2, (List) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, interfaceC3901q, 54), u.f1970a.b(), h4.m.e(-1640861366, true, new z30.p() { // from class: ae0.m0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return n1.Q(list, interfaceC3834g2, interfaceC3848i2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }, interfaceC3901q, 54), interfaceC3901q, 14377392, 8);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(InterfaceC3834g2 interfaceC3834g2, List tabPositions, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(tabPositions, "tabPositions");
        if (C3804c0.m()) {
            C3804c0.q(985579338, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaxonomyCategoriesScreen.kt:341)");
        }
        if (tabPositions.isEmpty()) {
            interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.Y(980654744);
        } else {
            interfaceC3901q.Y(997736147);
            interfaceC3901q2 = interfaceC3901q;
            C3353j2.h(C3581ya.f79765a.j(x3.h(o4.m.INSTANCE, 0.0f, 1, null), (TabPosition) tabPositions.get(l0(interfaceC3834g2))), l6.i.j(2), r1.INSTANCE.a(), interfaceC3901q2, 432, 0);
        }
        interfaceC3901q2.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(List list, final InterfaceC3834g2 interfaceC3834g2, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        final int i12 = 0;
        if (interfaceC3901q2.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1640861366, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaxonomyCategoriesScreen.kt:354)");
            }
            for (Object obj : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    kotlin.collections.u.x();
                }
                final CategoriesPromotionsTab categoriesPromotionsTab = (CategoriesPromotionsTab) obj;
                m.Companion companion = o4.m.INSTANCE;
                boolean zX = interfaceC3901q2.X(interfaceC3834g2) | interfaceC3901q2.d(i12);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: ae0.d1
                        @Override // z30.a
                        public final Object invoke() {
                            return n1.R(i12, interfaceC3834g2, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3525ua.f(false, (z30.a) objE, companion, false, h4.m.e(-1690562046, true, new z30.p() { // from class: ae0.e1
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return n1.S(categoriesPromotionsTab, i12, interfaceC3834g2, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901q2, 54), null, 0L, 0L, null, interfaceC3901q2, 24966, 488);
                interfaceC3901q2 = interfaceC3901q;
                i12 = i13;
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
    public static final l30.j0 R(int i11, InterfaceC3834g2 interfaceC3834g2, InterfaceC3848i2 interfaceC3848i2) {
        m0(interfaceC3834g2, i11);
        F(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(CategoriesPromotionsTab categoriesPromotionsTab, int i11, InterfaceC3834g2 interfaceC3834g2, InterfaceC3901q interfaceC3901q, int i12) {
        if (interfaceC3901q.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1690562046, i12, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaxonomyCategoriesScreen.kt:363)");
            }
            String title = categoriesPromotionsTab.getTitle();
            if (title == null) {
                interfaceC3901q.Y(-747282650);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-747282649);
                int iC = c80.d.c(1, null, interfaceC3901q, 6, 2);
                int iB = i6.v.INSTANCE.b();
                long jG = l6.x.g(16);
                long jG2 = l6.x.g(20);
                C3423nc.o(title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, iB, false, iC, 0, null, new TextStyle(ce0.a.u0(), jG, i11 == l0(interfaceC3834g2) ? FontWeight.INSTANCE.k() : FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 384, 110590);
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
    public static final l30.j0 T(o4.m mVar, final C1876s1 c1876s1, final ProductListerTaxonomyUiState productListerTaxonomyUiState, final InterfaceC3834g2 interfaceC3834g2, final z30.p pVar, final z30.l lVar, final z30.a aVar, final z30.t tVar, InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-520314953, i12, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen.<anonymous> (TaxonomyCategoriesScreen.kt:410)");
            }
            String connectionState = D(interfaceC3928t5).getConnectionState();
            if (kotlin.jvm.internal.s.e(connectionState, "CONNECTED")) {
                interfaceC3901q.Y(-165547076);
                o4.m mVarR = e3.r(n2.j.d(mVar, ce0.a.c(), null, 2, null), 0.0f, innerPadding.getTop(), 0.0f, 0.0f, 13, null);
                String destination = o1.OVERVIEW.getDestination();
                boolean zG = interfaceC3901q.G(productListerTaxonomyUiState) | interfaceC3901q.X(interfaceC3834g2) | interfaceC3901q.X(pVar) | interfaceC3901q.G(c1876s1) | interfaceC3901q.X(lVar) | interfaceC3901q.X(aVar) | interfaceC3901q.X(tVar);
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    z30.l lVar2 = new z30.l() { // from class: ae0.i1
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return n1.U(productListerTaxonomyUiState, pVar, c1876s1, lVar, aVar, tVar, interfaceC3848i2, interfaceC3834g2, interfaceC3848i22, interfaceC3848i23, (C1864p1) obj);
                        }
                    };
                    interfaceC3901q.w(lVar2);
                    objE = lVar2;
                }
                g9.f(c1876s1, destination, mVarR, null, null, null, null, null, null, (z30.l) objE, interfaceC3901q, 48, 504);
                interfaceC3901q.R();
            } else if (kotlin.jvm.internal.s.e(connectionState, "DISCONNECTED")) {
                interfaceC3901q.Y(-161895338);
                o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
                Object objE2 = interfaceC3901q.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: ae0.j1
                        @Override // z30.a
                        public final Object invoke() {
                            return n1.g0();
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                cd0.k.k(mVarF, null, (z30.a) objE2, null, interfaceC3901q, 390, 10);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-161699077);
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
    public static final l30.j0 U(final ProductListerTaxonomyUiState productListerTaxonomyUiState, final z30.p pVar, final C1876s1 c1876s1, final z30.l lVar, final z30.a aVar, final z30.t tVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3834g2 interfaceC3834g2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, C1864p1 KVNavHost) {
        kotlin.jvm.internal.s.i(KVNavHost, "$this$KVNavHost");
        g9.s.c(KVNavHost, o1.OVERVIEW.getDestination(), null, null, null, null, null, null, null, h4.m.c(-587052915, true, new z30.r() { // from class: ae0.o0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return n1.V(productListerTaxonomyUiState, pVar, c1876s1, lVar, aVar, tVar, interfaceC3848i2, interfaceC3834g2, interfaceC3848i22, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, o1.CATEGORY_DETAILS.getDestination(), kotlin.collections.u.q(C1878t.a("category", new z30.l() { // from class: ae0.p0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n1.Z((C1803a0) obj);
            }
        }), C1878t.a(OTUXParamsKeys.OT_UX_TITLE, new z30.l() { // from class: ae0.q0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n1.a0((C1803a0) obj);
            }
        }), C1878t.a("uid", new z30.l() { // from class: ae0.r0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n1.b0((C1803a0) obj);
            }
        })), null, null, null, null, null, null, h4.m.c(1773547204, true, new z30.r() { // from class: ae0.s0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return n1.c0(pVar, tVar, interfaceC3848i23, interfaceC3848i22, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 252, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(ProductListerTaxonomyUiState productListerTaxonomyUiState, z30.p pVar, final C1876s1 c1876s1, z30.l lVar, z30.a aVar, z30.t tVar, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3834g2 interfaceC3834g2, final InterfaceC3848i2 interfaceC3848i22, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        CategoriesPromotionsTab categoriesPromotionsTab;
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-587052915, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaxonomyCategoriesScreen.kt:419)");
        }
        l30.j0 j0Var = l30.j0.f45804a;
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        String localizedUrlLink = null;
        if (objE == companion.a()) {
            objE = new c(null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(j0Var, (z30.p) objE, interfaceC3901q, 6);
        m.Companion companion2 = o4.m.INSTANCE;
        boolean zE = E(interfaceC3848i2);
        List<CategoriesPromotionsTab> listI = productListerTaxonomyUiState.i();
        if (listI != null && (categoriesPromotionsTab = (CategoriesPromotionsTab) kotlin.collections.u.v0(listI, l0(interfaceC3834g2))) != null) {
            localizedUrlLink = categoriesPromotionsTab.getLocalizedUrlLink();
        }
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == companion.a()) {
            objE2 = new z30.q() { // from class: ae0.t0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return n1.W(c1876s1, (String) obj, (String) obj2, (String) obj3);
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.q qVar = (z30.q) objE2;
        Object objE3 = interfaceC3901q.E();
        if (objE3 == companion.a()) {
            objE3 = new z30.l() { // from class: ae0.u0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return n1.X(interfaceC3848i22, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3901q.w(objE3);
        }
        z30.l lVar2 = (z30.l) objE3;
        Object objE4 = interfaceC3901q.E();
        if (objE4 == companion.a()) {
            objE4 = new z30.a() { // from class: ae0.v0
                @Override // z30.a
                public final Object invoke() {
                    return n1.Y(interfaceC3848i2);
                }
            };
            interfaceC3901q.w(objE4);
        }
        i0.n(companion2, productListerTaxonomyUiState, localizedUrlLink, zE, pVar, qVar, lVar, aVar, lVar2, (z30.a) objE4, tVar, interfaceC3901q, 905969670, 0, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W(C1876s1 c1876s1, String urlLink, String title, String uid) {
        kotlin.jvm.internal.s.i(urlLink, "urlLink");
        kotlin.jvm.internal.s.i(title, "title");
        kotlin.jvm.internal.s.i(uid, "uid");
        C1851m0.T(c1876s1, "CATEGORY_DETAILS/" + urlLink + "/" + title + "/" + uid, null, null, 6, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        o0(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(InterfaceC3848i2 interfaceC3848i2) {
        F(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z(C1803a0 navArgument) {
        kotlin.jvm.internal.s.i(navArgument, "$this$navArgument");
        navArgument.d(AbstractC1895y1.f25285q);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0(C1803a0 navArgument) {
        kotlin.jvm.internal.s.i(navArgument, "$this$navArgument");
        navArgument.d(AbstractC1895y1.f25285q);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(C1803a0 navArgument) {
        kotlin.jvm.internal.s.i(navArgument, "$this$navArgument");
        navArgument.d(AbstractC1895y1.f25285q);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0(z30.p pVar, final z30.t tVar, InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1773547204, i11, -1, "nl.kruidvat.customer.app.ui.taxonomy.TaxonomyCategoriesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaxonomyCategoriesScreen.kt:453)");
        }
        interfaceC3901q.Y(-1614864554);
        androidx.view.g1 g1VarC = z8.b.f92029a.c(interfaceC3901q, z8.b.f92031c);
        if (g1VarC == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        androidx.view.d1 d1VarB = dk0.b.b(kotlin.jvm.internal.o0.c(g.class), g1VarC.getViewModelStore(), null, dk0.a.a(g1VarC), null, ij0.f.i(interfaceC3901q, 0), null);
        interfaceC3901q.R();
        g gVar = (g) d1VarB;
        InterfaceC3928t5 interfaceC3928t5C = v8.a.c(gVar.w(), null, null, null, interfaceC3901q, 0, 7);
        l30.j0 j0Var = l30.j0.f45804a;
        boolean zG = interfaceC3901q.G(it) | interfaceC3901q.G(gVar);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new d(it, gVar, interfaceC3848i2, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(j0Var, (z30.p) objE, interfaceC3901q, 6);
        o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        CategoryDetailState categoryDetailStateD0 = d0(interfaceC3928t5C);
        Bundle bundleB = it.b();
        String string = bundleB != null ? bundleB.getString(OTUXParamsKeys.OT_UX_TITLE) : null;
        if (string == null) {
            string = "";
        }
        Object objE2 = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE2 == companion.a()) {
            objE2 = new z30.l() { // from class: ae0.x0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return n1.e0(interfaceC3848i22, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.l lVar = (z30.l) objE2;
        boolean zX = interfaceC3901q.X(tVar);
        Object objE3 = interfaceC3901q.E();
        if (zX || objE3 == companion.a()) {
            objE3 = new z30.t() { // from class: ae0.y0
                @Override // z30.t
                public final Object j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    return n1.f0(tVar, (String) obj, (String) obj2, ((Integer) obj3).intValue(), (String) obj4, (String) obj5, (d80.b) obj6);
                }
            };
            interfaceC3901q.w(objE3);
        }
        q.h(mVarF, string, categoryDetailStateD0, pVar, lVar, (z30.t) objE3, interfaceC3901q, 24582, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    private static final CategoryDetailState d0(InterfaceC3928t5<CategoryDetailState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e0(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        o0(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f0(z30.t tVar, String str, String str2, int i11, String creativeSlotPrefix, String str3, d80.b trackingType) {
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        kotlin.jvm.internal.s.i(trackingType, "trackingType");
        tVar.j(str, str2, Integer.valueOf(i11), creativeSlotPrefix, str3, trackingType);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h0(o4.m mVar, ProductListerTaxonomyUiState productListerTaxonomyUiState, z30.a aVar, z30.p pVar, z30.p pVar2, z30.l lVar, z30.a aVar2, z30.t tVar, z30.a aVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        C(mVar, productListerTaxonomyUiState, aVar, pVar, pVar2, lVar, aVar2, tVar, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final String i0(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3834g2 k0() {
        return C3941v4.a(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l0(InterfaceC3834g2 interfaceC3834g2) {
        return interfaceC3834g2.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(InterfaceC3834g2 interfaceC3834g2, int i11) {
        interfaceC3834g2.k(i11);
    }

    private static final boolean n0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void o0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }
}
