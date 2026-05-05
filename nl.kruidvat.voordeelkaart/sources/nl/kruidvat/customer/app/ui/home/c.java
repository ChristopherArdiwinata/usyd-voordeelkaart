package nl.kruidvat.customer.app.ui.home;

import android.net.Uri;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfProductRecallComponent;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import d90.b;
import f70.o0;
import id0.ProductListParams;
import java.util.List;
import kotlin.C1426g;
import kotlin.C1434o;
import kotlin.C1851m0;
import kotlin.C3042h7;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import lb0.KVConsignmentUiModel;
import lc0.LoadingState;
import lc0.LoyaltySignUpState;
import lc0.StoreState;
import n2.j;
import n5.g;
import na0.GandalfUIState;
import nc0.HomeUIState;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.home.a;
import nl.kruidvat.customer.app.ui.main.LoginState;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.model.PLPType;
import o4.e;
import o4.k;
import o4.m;
import pc0.z0;
import t2.s;
import t2.x3;
import t2.y;
import v4.r1;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a½\u0001\u0010\u0018\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u00062²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001f\u001a\u00020\u001e8\nX\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u00020 8\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\"8\nX\u008a\u0084\u0002²\u0006\u000e\u0010%\u001a\u0004\u0018\u00010$8\nX\u008a\u0084\u0002²\u0006\u000e\u0010'\u001a\u0004\u0018\u00010&8\nX\u008a\u0084\u0002²\u0006\u0014\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(8\nX\u008a\u0084\u0002²\u0006\u000e\u0010,\u001a\u0004\u0018\u00010+8\nX\u008a\u0084\u0002²\u0006\u0010\u0010.\u001a\u0004\u0018\u00010-8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010/\u001a\u0004\u0018\u00010\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u0002008\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/main/MainTabActivity;", "activity", "Le9/m0;", "navController", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lnl/kruidvat/customer/app/ui/home/d;", "homeViewModel", "Lpc0/z0;", "mainViewModel", "Lkotlin/Function1;", "", "Ll30/j0;", "onOpenLoyaltyCard", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onProductAddedToCart", "onPromotionUrlOpen", "Lkotlin/Function0;", "onFetchHomePlacements", "onOpenOrderDetails", "La70/c;", "Lbz/b;", "communicationMessages", "onPromoBannerLinkClicked", i.f21760u, "(Lnl/kruidvat/customer/app/ui/main/MainTabActivity;Le9/m0;Lnl/kruidvat/customer/app/core/c;Lnl/kruidvat/customer/app/ui/home/d;Lpc0/z0;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/l;La70/c;Lz30/l;Lz3/q;III)V", "J", "(Lz3/q;I)V", "Lnl/kruidvat/customer/app/ui/main/a;", "loginState", "Llc0/k3;", "uiState", "Lnc0/t0;", "gandalfUIState", "Lna0/q;", "gandalfState", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Llc0/m3;", "loyaltyState", "", "Llb0/b;", "consignmentsForOrdersRecap", "Llc0/q3;", "nearestStoreState", "Lcom/ovolab/aswgandalf/model/GandalfProductRecallComponent;", "productRecallDetails", "showLoyaltyCardSheet", "", "showPickupOrderSheet", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: HomeScreen.kt */
    @f(c = "nl.kruidvat.customer.app.ui.home.HomeScreenKt$HomeScreen$3$1", f = "HomeScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<LoginState> f54103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<String, j0> f54104c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(InterfaceC3928t5<LoginState> interfaceC3928t5, l<? super String, j0> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f54103b = interfaceC3928t5;
            this.f54104c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f54103b, this.f54104c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54102a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            String promotionUrl = c.N(this.f54103b).getPromotionUrl();
            if (promotionUrl != null) {
                this.f54104c.invoke(promotionUrl);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeScreen.kt */
    @f(c = "nl.kruidvat.customer.app.ui.home.HomeScreenKt$HomeScreen$4$1", f = "HomeScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54105a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54105a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            d80.a.f23479a.e(new b.HomePage(null, null, null, null, 15, null));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.home.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HomeScreen.kt */
    @f(c = "nl.kruidvat.customer.app.ui.home.HomeScreenKt$HomeScreen$5$1", f = "HomeScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0835c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f54107b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0835c(z30.a<j0> aVar, Continuation<? super C0835c> continuation) {
            super(2, continuation);
            this.f54107b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C0835c(this.f54107b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0835c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54106a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f54107b.invoke();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements l<Boolean, j0> {
        d(Object obj) {
            super(1, obj, nl.kruidvat.customer.app.ui.home.d.class, "updateLoading", "updateLoading(Z)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Boolean bool) {
            m(bool.booleanValue());
            return j0.f45804a;
        }

        public final void m(boolean z11) {
            ((nl.kruidvat.customer.app.ui.home.d) this.receiver).o1(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A0(InterfaceC3848i2 interfaceC3848i2) {
        S(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B0(MainTabActivity mainTabActivity, C1851m0 c1851m0, nl.kruidvat.customer.app.core.c cVar, nl.kruidvat.customer.app.ui.home.d dVar, z0 z0Var, l lVar, l lVar2, l lVar3, z30.a aVar, l lVar4, a70.c cVar2, l lVar5, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        L(mainTabActivity, c1851m0, cVar, dVar, z0Var, lVar, lVar2, lVar3, aVar, lVar4, cVar2, lVar5, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    private static final GandalfUIState C0(InterfaceC3928t5<GandalfUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final User D0(InterfaceC3928t5<User> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final LoyaltySignUpState E0(InterfaceC3928t5<LoyaltySignUpState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final List<KVConsignmentUiModel> F0(InterfaceC3928t5<? extends List<KVConsignmentUiModel>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    public static final void J(InterfaceC3901q interfaceC3901q, final int i11) {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1738675456);
        if (interfaceC3901qJ.q(i11 != 0, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1738675456, i11, -1, "nl.kruidvat.customer.app.ui.home.HomeLoadingScreen (HomeScreen.kt:286)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarD = j.d(x3.f(companion, 0.0f, 1, null), ce0.a.c(), null, 2, null);
            InterfaceC2455v0 interfaceC2455v0I = s.i(e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = k.e(interfaceC3901qJ, mVarD);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            y yVar = y.f70889a;
            C3042h7.b(j.d(x3.f(companion, 0.0f, 1, null), r1.n(r1.INSTANCE.i(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), 0L, l6.i.j(40), 0.0f, interfaceC3901qJ, 390, 10);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: nc0.l0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return nl.kruidvat.customer.app.ui.home.c.K(i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        J(interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0813  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void L(final nl.kruidvat.customer.app.ui.main.MainTabActivity r63, final kotlin.C1851m0 r64, final nl.kruidvat.customer.app.core.c r65, final nl.kruidvat.customer.app.ui.home.d r66, final pc0.z0 r67, final z30.l<? super java.lang.String, l30.j0> r68, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r69, final z30.l<? super java.lang.String, l30.j0> r70, final z30.a<l30.j0> r71, final z30.l<? super java.lang.String, l30.j0> r72, a70.c<bz.GandalfUICMessage> r73, z30.l<? super java.lang.String, l30.j0> r74, kotlin.InterfaceC3901q r75, final int r76, final int r77, final int r78) {
        /*
            Method dump skipped, instruction units count: 2128
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.home.c.L(nl.kruidvat.customer.app.ui.main.MainTabActivity, e9.m0, nl.kruidvat.customer.app.core.c, nl.kruidvat.customer.app.ui.home.d, pc0.z0, z30.l, z30.l, z30.l, z30.a, z30.l, a70.c, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginState N(InterfaceC3928t5<LoginState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final StoreState O(InterfaceC3928t5<StoreState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final GandalfProductRecallComponent P(InterfaceC3848i2<GandalfProductRecallComponent> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void Q(InterfaceC3848i2<GandalfProductRecallComponent> interfaceC3848i2, GandalfProductRecallComponent gandalfProductRecallComponent) {
        interfaceC3848i2.setValue(gandalfProductRecallComponent);
    }

    private static final boolean R(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void S(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T(MainTabActivity mainTabActivity, C1851m0 c1851m0, nl.kruidvat.customer.app.core.c cVar, nl.kruidvat.customer.app.ui.home.d dVar, z0 z0Var, l lVar, l lVar2, l lVar3, z30.a aVar, l lVar4, a70.c cVar2, l lVar5, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        L(mainTabActivity, c1851m0, cVar, dVar, z0Var, lVar, lVar2, lVar3, aVar, lVar4, cVar2, lVar5, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 U(User user, z0 z0Var, MainTabActivity mainTabActivity) {
        if (kotlin.jvm.internal.s.e(user.getLoyalty(), Boolean.TRUE)) {
            z0.e0(z0Var, false, 1, null);
        } else if (mainTabActivity != null) {
            mainTabActivity.m1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(C1851m0 c1851m0) {
        C1434o.c(c1851m0, nl.kruidvat.voordeelkaart.R.id.accountFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            mainTabActivity.C1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X(z0 z0Var) {
        z0Var.f0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y(nl.kruidvat.customer.app.core.c cVar, MainTabActivity mainTabActivity, Uri uri, String str) {
        nl.kruidvat.customer.app.core.c.x(cVar, mainTabActivity, uri, str, false, 8, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z(MainTabActivity mainTabActivity, Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        if (mainTabActivity != null) {
            mainTabActivity.t1(product);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a0(MainTabActivity mainTabActivity, Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        if (mainTabActivity != null) {
            mainTabActivity.t1(product);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            mainTabActivity.I1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c0(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            mainTabActivity.m1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d0(nl.kruidvat.customer.app.ui.home.d dVar) {
        dVar.j1();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            MainTabActivity.i1(mainTabActivity, null, 1, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f0(nl.kruidvat.customer.app.ui.home.d dVar) {
        dVar.E0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g0(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            C1426g.d(mainTabActivity);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h0(StoreStock it) {
        kotlin.jvm.internal.s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i0(MainTabActivity mainTabActivity, StoreStock store) {
        String phone;
        kotlin.jvm.internal.s.i(store, "store");
        Address address = store.getAddress();
        if (address != null && (phone = address.getPhone()) != null && mainTabActivity != null) {
            C1426g.f(mainTabActivity, phone);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j0(nl.kruidvat.customer.app.ui.home.d dVar, StoreStock it) {
        kotlin.jvm.internal.s.i(it, "it");
        dVar.l1(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k0(nl.kruidvat.customer.app.ui.home.d dVar) {
        dVar.J0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l0(MainTabActivity mainTabActivity, nl.kruidvat.customer.app.core.c cVar) {
        String str = (String) KVApp.INSTANCE.a(mainTabActivity, aa0.a.OrdersUrl);
        if (str != null) {
            nl.kruidvat.customer.app.core.c.y(cVar, mainTabActivity, str, null, false, 8, null);
        }
        return j0.f45804a;
    }

    private static final LoadingState m0(InterfaceC3928t5<LoadingState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n0(MainTabActivity mainTabActivity, nl.kruidvat.customer.app.core.c cVar, String orderCode) {
        kotlin.jvm.internal.s.i(orderCode, "orderCode");
        String str = (String) KVApp.INSTANCE.a(mainTabActivity, aa0.a.OrderDetailUrl);
        if (str != null) {
            nl.kruidvat.customer.app.core.c.x(cVar, mainTabActivity, Uri.parse(str + "/" + orderCode), null, false, 8, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o0(InterfaceC3848i2 interfaceC3848i2) {
        S(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p0(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            mainTabActivity.w1(new ProductListParams(PLPType.PURCHASED_PRODUCTS_IN_OFFER, null, null, null, null, null, false, false, null, 510, null));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q0(InterfaceC3848i2 interfaceC3848i2, GandalfComponent component) {
        kotlin.jvm.internal.s.i(component, "component");
        if (component instanceof GandalfProductRecallComponent) {
            Q(interfaceC3848i2, (GandalfProductRecallComponent) component);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r0(C1851m0 c1851m0, String cmsId, boolean z11) {
        kotlin.jvm.internal.s.i(cmsId, "cmsId");
        c1851m0.O(b80.a.INSTANCE.a(cmsId, z11));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s0(final nl.kruidvat.customer.app.ui.home.d dVar, InterfaceC3928t5 interfaceC3928t5, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(504836295, i11, -1, "nl.kruidvat.customer.app.ui.home.HomeScreen.<anonymous> (HomeScreen.kt:214)");
            }
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            User userD0 = D0(interfaceC3928t5);
            boolean zG = interfaceC3901q.G(dVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nc0.k0
                    @Override // z30.a
                    public final Object invoke() {
                        return nl.kruidvat.customer.app.ui.home.c.t0(dVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            cd0.k.k(mVarF, userD0, (z30.a) objE, null, interfaceC3901q, 6, 8);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t0(nl.kruidvat.customer.app.ui.home.d dVar) {
        dVar.H0().C();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u0(MainTabActivity mainTabActivity, String str) {
        if (mainTabActivity != null) {
            mainTabActivity.e1(str);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v0(nl.kruidvat.customer.app.ui.home.d dVar, KVConsignmentUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        dVar.X0(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w0(nl.kruidvat.customer.app.ui.home.d dVar) {
        dVar.S0(a.w.f54083a);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x0(nl.kruidvat.customer.app.ui.home.d dVar, int i11, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        dVar.S0(new a.j(i11, url));
        return j0.f45804a;
    }

    private static final HomeUIState y0(InterfaceC3928t5<HomeUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z0(InterfaceC3848i2 interfaceC3848i2) {
        Q(interfaceC3848i2, null);
        return j0.f45804a;
    }
}
