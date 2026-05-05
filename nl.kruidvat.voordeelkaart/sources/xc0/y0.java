package xc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfBlogInspirationComponent;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfContentHubTileComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfImageTextBannerComponent;
import com.ovolab.aswgandalf.model.GandalfMobile;
import ha0.AccountBannerCarouselComponent;
import ha0.AccountPromoComponent;
import ie0.DigitalSavingsBalanceState;
import ie0.DigitalSavingsBalancesState;
import ie0.Shop4NopProductDetails;
import ie0.Shop4NopProductsDetailsState;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import kotlin.jg;
import lc0.b3;
import n5.g;
import nl.kruidvat.customer.app.ui.gandalf.composable.u3;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.x3;
import uc0.AccountOffersState;
import uc0.MyKvAccountState;
import uc0.MyKvUserPersonalOffer;

/* JADX INFO: compiled from: MyKVMemberScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a÷\u0002\u0010%\u001a\u00020\u00102\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u00122\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u00100\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00100\u00122\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u001826\u0010$\u001a2\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00100\"H\u0007¢\u0006\u0004\b%\u0010&\u001a9\u0010(\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010'\u001a\u00020\u000f2\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b(\u0010)¨\u0006-²\u0006\u000e\u0010*\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u00020+8\nX\u008a\u0084\u0002"}, d2 = {"Llc0/b3;", "gandalfPageUseCase", "Lie0/l0;", "shop4NopOnlineProductsUseCase", "Lo4/m;", "modifier", "", "name", "", "points", "Luc0/h1;", "myKvAccountState", "Luc0/a;", "accountOffersState", "Lkotlin/Function2;", "", "Ll30/j0;", "onShowAll", "Lkotlin/Function1;", "onDonate", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onOpenProduct", "Lnl/kruidvat/customer/app/model/Shop4NopType;", "onOpenFreedProducts", "Lkotlin/Function0;", "onGratisExtraKorting", "onBabyClub", "onOpenDigitalSavings", "onUrlClick", "onBannerDismiss", "onAccountClick", "onMyCardClick", "onCheckLoyaltyPoints", "onRefresh", "Lkotlin/Function6;", "Ld80/b;", "onTrackPromo", m20.a.f49006c, "(Llc0/b3;Lie0/l0;Lo4/m;Ljava/lang/String;ILuc0/h1;Luc0/a;Lz30/p;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/t;Lz3/q;IIII)V", "isOffline", "B", "(Lo4/m;Ljava/lang/String;ZILz3/q;II)V", "showMacQuantityWarning", "Lie0/n0;", "detailsState", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {

    /* JADX INFO: compiled from: MyKVMemberScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreenKt$MyKVMemberScreen$1$1", f = "MyKVMemberScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f87165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f87166b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z30.a<l30.j0> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f87166b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f87166b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f87165a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f87166b.invoke();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKVMemberScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.a implements z30.l<Product, l30.j0> {
        b(Object obj) {
            super(1, obj, ie0.l0.class, "approvePromotionWithFreeProduct", "approvePromotionWithFreeProduct(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lkotlinx/coroutines/Job;", 8);
        }

        public final void a(Product p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ie0.l0) this.f45098a).g(p02);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Product product) {
            a(product);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKVMemberScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.a implements z30.l<Product, l30.j0> {
        c(Object obj) {
            super(1, obj, ie0.l0.class, "declinePromotionWithFreeProduct", "declinePromotionWithFreeProduct(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lkotlinx/coroutines/Job;", 8);
        }

        public final void a(Product p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ie0.l0) this.f45098a).h(p02);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Product product) {
            a(product);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKVMemberScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.l<Product, l30.j0> {
        d(Object obj) {
            super(1, obj, ie0.l0.class, "getProductDetail", "getProductDetail(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Product product) {
            m(product);
            return l30.j0.f45804a;
        }

        public final void m(Product p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ie0.l0) this.receiver).n(p02);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void B(o4.m r67, java.lang.String r68, boolean r69, int r70, kotlin.InterfaceC3901q r71, final int r72, final int r73) {
        /*
            Method dump skipped, instruction units count: 1142
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xc0.y0.B(o4.m, java.lang.String, boolean, int, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(o4.m mVar, String str, boolean z11, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        B(mVar, str, z11, i11, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void D(final lc0.b3 r34, final ie0.l0 r35, o4.m r36, java.lang.String r37, int r38, final uc0.MyKvAccountState r39, final uc0.AccountOffersState r40, final z30.p<? super java.lang.String, ? super java.lang.Boolean, l30.j0> r41, final z30.l<? super java.lang.String, l30.j0> r42, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r43, final z30.l<? super nl.kruidvat.customer.app.model.Shop4NopType, l30.j0> r44, final z30.a<l30.j0> r45, final z30.a<l30.j0> r46, final z30.l<? super java.lang.String, l30.j0> r47, final z30.l<? super java.lang.String, l30.j0> r48, final z30.l<? super java.lang.String, l30.j0> r49, final z30.a<l30.j0> r50, final z30.a<l30.j0> r51, final z30.a<l30.j0> r52, final z30.a<l30.j0> r53, final z30.t<? super java.lang.String, ? super java.lang.String, ? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, ? super d80.b, l30.j0> r54, kotlin.InterfaceC3901q r55, final int r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instruction units count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xc0.y0.D(lc0.b3, ie0.l0, o4.m, java.lang.String, int, uc0.h1, uc0.a, z30.p, z30.l, z30.l, z30.l, z30.a, z30.a, z30.l, z30.l, z30.l, z30.a, z30.a, z30.a, z30.a, z30.t, z3.q, int, int, int, int):void");
    }

    private static final boolean E(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void F(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(final z30.a aVar, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1975740529, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreen.<anonymous> (MyKVMemberScreen.kt:110)");
            }
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xc0.w0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.H(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            jg.b(false, true, false, (z30.a) objE, aVar2, null, interfaceC3901q, 48, 37);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(MyKvAccountState myKvAccountState, String str, int i11, z30.a aVar, InterfaceC3901q interfaceC3901q, int i12) {
        if (interfaceC3901q.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-706315224, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreen.<anonymous> (MyKVMemberScreen.kt:413)");
            }
            Object obj = null;
            o4.m mVarD = n2.j.d(x3.f(o4.m.INSTANCE, 0.0f, 1, null), ce0.a.c(), null, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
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
            List<GandalfComponent> listE = myKvAccountState.e();
            if (listE != null) {
                Iterator<T> it = listE.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((GandalfComponent) next) instanceof ha0.b) {
                        obj = next;
                        break;
                    }
                }
                obj = (GandalfComponent) obj;
            }
            if (obj != null) {
                interfaceC3901q.Y(1208688392);
                B(null, str, true, i11, interfaceC3901q, 384, 1);
            } else {
                interfaceC3901q.Y(1185848336);
            }
            interfaceC3901q.R();
            float f11 = 16;
            cd0.k.k(e3.r(n2.j.d(o4.m.INSTANCE, ce0.a.c(), null, 2, null), l6.i.j(f11), l6.i.j(80), l6.i.j(f11), 0.0f, 8, null), null, aVar, null, interfaceC3901q, 0, 10);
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
    public static final l30.j0 J(final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1638204726, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreen.<anonymous> (MyKVMemberScreen.kt:119)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.shop4nop_warning_max_quantity, interfaceC3901q, 6);
            boolean zE = E(interfaceC3848i2);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xc0.u0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.K(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.u(null, strB, zE, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) objE, interfaceC3901q, 805306368, 505);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(InterfaceC3848i2 interfaceC3848i2) {
        F(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(final MyKvAccountState myKvAccountState, final String str, final int i11, final AccountOffersState accountOffersState, final z30.p pVar, final z30.l lVar, final z30.t tVar, final z30.l lVar2, final z30.l lVar3, final ie0.l0 l0Var, final z30.l lVar4, final b3 b3Var, final z30.l lVar5, final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, z30.l it, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q.q((i12 & 129) != 128, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1617556312, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreen.<anonymous> (MyKVMemberScreen.kt:126)");
            }
            o4.m mVarF = x3.f(n2.j.d(o4.m.INSTANCE, ce0.a.c(), null, 2, null), 0.0f, 1, null);
            t2.j jVar = t2.j.f70622a;
            float fJ = l6.i.j(16);
            e.Companion companion = o4.e.INSTANCE;
            j.m mVarT = jVar.t(fJ, companion.l());
            e.b bVarG = companion.g();
            boolean zG = interfaceC3901q.G(myKvAccountState) | interfaceC3901q.X(str) | interfaceC3901q.d(i11) | interfaceC3901q.G(accountOffersState) | interfaceC3901q.X(pVar) | interfaceC3901q.X(lVar) | interfaceC3901q.X(tVar) | interfaceC3901q.X(lVar2) | interfaceC3901q.X(lVar3) | interfaceC3901q.G(l0Var) | interfaceC3901q.X(lVar4) | interfaceC3901q.G(b3Var) | interfaceC3901q.X(lVar5);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                z30.l lVar6 = new z30.l() { // from class: xc0.t0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y0.M(myKvAccountState, accountOffersState, str, i11, pVar, lVar, tVar, lVar2, lVar3, l0Var, lVar4, interfaceC3848i2, b3Var, lVar5, (v2.r0) obj);
                    }
                };
                interfaceC3901q.w(lVar6);
                objE = lVar6;
            }
            v2.e.d(mVarF, null, null, false, mVarT, bVarG, null, false, null, (z30.l) objE, interfaceC3901q, 221190, 462);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 M(final uc0.MyKvAccountState r16, uc0.AccountOffersState r17, final java.lang.String r18, final int r19, final z30.p r20, final z30.l r21, final z30.t r22, final z30.l r23, final z30.l r24, final ie0.l0 r25, final z30.l r26, final kotlin.InterfaceC3848i2 r27, final lc0.b3 r28, final z30.l r29, v2.r0 r30) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xc0.y0.M(uc0.h1, uc0.a, java.lang.String, int, z30.p, z30.l, z30.t, z30.l, z30.l, ie0.l0, z30.l, z3.i2, lc0.b3, z30.l, v2.r0):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(String str, int i11, v2.f item, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i12 & 17) != 16, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-871530475, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyKVMemberScreen.kt:139)");
            }
            B(null, str, false, i11, interfaceC3901q, 0, 5);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(final GandalfComponent gandalfComponent, MyKvUserPersonalOffer myKvUserPersonalOffer, final z30.p pVar, z30.l lVar, final z30.t tVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-22623657, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyKVMemberScreen.kt:151)");
            }
            o4.m mVarH = x3.h(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            boolean showBabyClubBackground = ((GandalfAccountPersonalOffersComponent) gandalfComponent).getShowBabyClubBackground();
            boolean zG = interfaceC3901q.G(gandalfComponent) | interfaceC3901q.X(pVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: xc0.e0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y0.P(gandalfComponent, pVar, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.l lVar2 = (z30.l) objE;
            boolean zX = interfaceC3901q.X(tVar);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.s() { // from class: xc0.f0
                    @Override // z30.s
                    public final Object y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                        return y0.Q(tVar, (String) obj, (String) obj2, ((Integer) obj3).intValue(), (String) obj4, (String) obj5);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            u3.l(mVarH, gandalfComponent, myKvUserPersonalOffer, showBabyClubBackground, lVar2, lVar, (z30.s) objE2, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(GandalfComponent gandalfComponent, z30.p pVar, boolean z11) {
        String uid = gandalfComponent.getUid();
        if (uid != null) {
            pVar.invoke(uid, Boolean.valueOf(z11));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(z30.t tVar, String str, String str2, int i11, String creativeSlotPrefix, String str3) {
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        tVar.j(str, str2, Integer.valueOf(i11), creativeSlotPrefix, str3, d80.b.VIEW);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(GandalfComponent gandalfComponent, z30.l lVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1051057421, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyKVMemberScreen.kt:181)");
            }
            o4.m mVarR = e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null);
            List<GandalfContentHubTileComponent> gandalfTiles = ((GandalfBlogInspirationComponent) gandalfComponent).getGandalfTiles();
            if (gandalfTiles == null) {
                gandalfTiles = kotlin.collections.u.n();
            }
            List<GandalfContentHubTileComponent> list = gandalfTiles;
            String header = gandalfComponent.getHeader();
            if (header == null) {
                header = "";
            }
            nl.kruidvat.customer.app.ui.gandalf.composable.l.h(mVarR, header, list, lVar, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(final GandalfComponent gandalfComponent, final z30.l lVar, final z30.l lVar2, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        GandalfMobile responsiveMedia;
        GandalfImage mobile;
        GandalfButtonComponent button;
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(573770702, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyKVMemberScreen.kt:193)");
            }
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            String url = null;
            if (objE == companion.a()) {
                List<GandalfImageTextBannerComponent> gandalfBanners = ((AccountPromoComponent) gandalfComponent).getGandalfBanners();
                objE = gandalfBanners != null ? (GandalfImageTextBannerComponent) kotlin.collections.u.u0(gandalfBanners) : null;
                interfaceC3901q.w(objE);
            }
            final GandalfImageTextBannerComponent gandalfImageTextBannerComponent = (GandalfImageTextBannerComponent) objE;
            o4.m mVarK = x3.k(e3.r(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(8), l6.i.j(16), 0.0f, 0.0f, 12, null), l6.i.j(140), 0.0f, 2, null);
            String headline = gandalfImageTextBannerComponent != null ? gandalfImageTextBannerComponent.getHeadline() : null;
            if (headline == null) {
                headline = "";
            }
            String content = gandalfImageTextBannerComponent != null ? gandalfImageTextBannerComponent.getContent() : null;
            if (content == null) {
                content = "";
            }
            String buttonText = (gandalfImageTextBannerComponent == null || (button = gandalfImageTextBannerComponent.getButton()) == null) ? null : button.getButtonText();
            if (buttonText == null) {
                buttonText = "";
            }
            if (gandalfImageTextBannerComponent != null && (responsiveMedia = gandalfImageTextBannerComponent.getResponsiveMedia()) != null && (mobile = responsiveMedia.getMobile()) != null) {
                url = mobile.getUrl();
            }
            String str = url != null ? url : "";
            boolean zE = kotlin.jvm.internal.s.e(gandalfComponent.getLayout(), ga0.c.DISMISSIBLE.getValue());
            boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.G(gandalfImageTextBannerComponent);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: xc0.o0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.T(lVar, gandalfImageTextBannerComponent);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar = (z30.a) objE2;
            boolean zG = interfaceC3901q.G(gandalfComponent) | interfaceC3901q.X(lVar2);
            Object objE3 = interfaceC3901q.E();
            if (zG || objE3 == companion.a()) {
                objE3 = new z30.a() { // from class: xc0.p0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.U(gandalfComponent, lVar2);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            xc0.c.c(mVarK, headline, content, buttonText, str, zE, aVar, (z30.a) objE3, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(z30.l lVar, GandalfImageTextBannerComponent gandalfImageTextBannerComponent) {
        String urlLink = gandalfImageTextBannerComponent != null ? gandalfImageTextBannerComponent.getUrlLink() : null;
        if (urlLink == null || urlLink.length() <= 0) {
            urlLink = null;
        }
        if (urlLink == null) {
            String gandalfPageLink = gandalfImageTextBannerComponent != null ? gandalfImageTextBannerComponent.getGandalfPageLink() : null;
            urlLink = gandalfPageLink == null ? "" : gandalfPageLink;
        }
        lVar.invoke(urlLink);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(GandalfComponent gandalfComponent, z30.l lVar) {
        String uid = gandalfComponent.getUid();
        if (uid != null) {
            lVar.invoke(uid);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(final GandalfComponent gandalfComponent, final z30.p pVar, final z30.l lVar, z30.t tVar, final z30.l lVar2, ie0.l0 l0Var, MyKvAccountState myKvAccountState, int i11, z30.l lVar3, final InterfaceC3848i2 interfaceC3848i2, v2.f item, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i12 & 17) != 16, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(96483983, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyKVMemberScreen.kt:222)");
            }
            String layout = gandalfComponent.getLayout();
            if (kotlin.jvm.internal.s.e(layout, ga0.c.DEFAULT.getValue())) {
                interfaceC3901q.Y(1021385698);
                AccountBannerCarouselComponent accountBannerCarouselComponent = (AccountBannerCarouselComponent) gandalfComponent;
                if (ee0.q.a(accountBannerCarouselComponent.getGandalfBanners())) {
                    interfaceC3901q.Y(1021508148);
                    o4.m mVarH = x3.h(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                    boolean zG = interfaceC3901q.G(gandalfComponent) | interfaceC3901q.X(pVar);
                    Object objE = interfaceC3901q.E();
                    if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.a() { // from class: xc0.g0
                            @Override // z30.a
                            public final Object invoke() {
                                return y0.W(gandalfComponent, pVar);
                            }
                        };
                        interfaceC3901q.w(objE);
                    }
                    z30.a aVar = (z30.a) objE;
                    boolean zX = interfaceC3901q.X(lVar);
                    Object objE2 = interfaceC3901q.E();
                    if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new z30.l() { // from class: xc0.h0
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return y0.X(lVar, (String) obj);
                            }
                        };
                        interfaceC3901q.w(objE2);
                    }
                    v1.s(mVarH, accountBannerCarouselComponent, false, null, aVar, (z30.l) objE2, tVar, interfaceC3901q, 6, 12);
                } else {
                    interfaceC3901q.Y(1010373971);
                }
                interfaceC3901q.R();
                interfaceC3901q.R();
            } else if (kotlin.jvm.internal.s.e(layout, ga0.c.DONATE_POINTS.getValue())) {
                interfaceC3901q.Y(1022819789);
                AccountBannerCarouselComponent accountBannerCarouselComponent2 = (AccountBannerCarouselComponent) gandalfComponent;
                if (ee0.q.a(accountBannerCarouselComponent2.getGandalfBanners())) {
                    interfaceC3901q.Y(1022899335);
                    m.Companion companion = o4.m.INSTANCE;
                    boolean zX2 = interfaceC3901q.X(lVar2);
                    Object objE3 = interfaceC3901q.E();
                    if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                        objE3 = new z30.l() { // from class: xc0.j0
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return y0.Y(lVar2, (String) obj);
                            }
                        };
                        interfaceC3901q.w(objE3);
                    }
                    g.d(companion, accountBannerCarouselComponent2, false, (z30.l) objE3, interfaceC3901q, 390, 0);
                } else {
                    interfaceC3901q.Y(1010373971);
                }
                interfaceC3901q.R();
                interfaceC3901q.R();
            } else if (kotlin.jvm.internal.s.e(layout, ga0.c.FREE_PRODUCTS.getValue())) {
                interfaceC3901q.Y(1023594231);
                if (l0Var == null) {
                    interfaceC3901q.R();
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                    return l30.j0.f45804a;
                }
                m9.a aVarB = m9.b.b(l0Var.l(), null, interfaceC3901q, 0, 1);
                Map<String, Shop4NopProductDetails> mapN = Z(v8.a.c(l0Var.k(), null, null, null, interfaceC3901q, 0, 7)).b().n();
                boolean z11 = myKvAccountState.getError() != null;
                boolean zG2 = interfaceC3901q.G(l0Var);
                Object objE4 = interfaceC3901q.E();
                if (zG2 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new b(l0Var);
                    interfaceC3901q.w(objE4);
                }
                z30.l lVar4 = (z30.l) objE4;
                boolean zG3 = interfaceC3901q.G(l0Var);
                Object objE5 = interfaceC3901q.E();
                if (zG3 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                    objE5 = new c(l0Var);
                    interfaceC3901q.w(objE5);
                }
                z30.l lVar5 = (z30.l) objE5;
                boolean zG4 = interfaceC3901q.G(l0Var);
                Object objE6 = interfaceC3901q.E();
                if (zG4 || objE6 == InterfaceC3901q.INSTANCE.a()) {
                    objE6 = new d(l0Var);
                    interfaceC3901q.w(objE6);
                }
                g40.g gVar = (g40.g) objE6;
                Object objE7 = interfaceC3901q.E();
                if (objE7 == InterfaceC3901q.INSTANCE.a()) {
                    objE7 = new z30.a() { // from class: xc0.k0
                        @Override // z30.a
                        public final Object invoke() {
                            return y0.a0(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE7);
                }
                t.d(aVarB, i11, mapN, z11, lVar5, lVar4, lVar3, (z30.a) objE7, (z30.l) gVar, interfaceC3901q, m9.a.f49656f | 12582912);
                interfaceC3901q.R();
            } else if (kotlin.jvm.internal.s.e(layout, ga0.c.EXTRA_POINTS.getValue())) {
                interfaceC3901q.Y(1028672620);
                AccountBannerCarouselComponent accountBannerCarouselComponent3 = (AccountBannerCarouselComponent) gandalfComponent;
                if (ee0.q.a(accountBannerCarouselComponent3.getGandalfBanners())) {
                    interfaceC3901q.Y(1028795070);
                    o4.m mVarH2 = x3.h(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                    boolean zG5 = interfaceC3901q.G(gandalfComponent) | interfaceC3901q.X(pVar);
                    Object objE8 = interfaceC3901q.E();
                    if (zG5 || objE8 == InterfaceC3901q.INSTANCE.a()) {
                        objE8 = new z30.a() { // from class: xc0.l0
                            @Override // z30.a
                            public final Object invoke() {
                                return y0.b0(gandalfComponent, pVar);
                            }
                        };
                        interfaceC3901q.w(objE8);
                    }
                    z30.a aVar2 = (z30.a) objE8;
                    boolean zX3 = interfaceC3901q.X(lVar);
                    Object objE9 = interfaceC3901q.E();
                    if (zX3 || objE9 == InterfaceC3901q.INSTANCE.a()) {
                        objE9 = new z30.l() { // from class: xc0.m0
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return y0.c0(lVar, (String) obj);
                            }
                        };
                        interfaceC3901q.w(objE9);
                    }
                    v1.s(mVarH2, accountBannerCarouselComponent3, false, null, aVar2, (z30.l) objE9, tVar, interfaceC3901q, 390, 8);
                } else {
                    interfaceC3901q.Y(1010373971);
                }
                interfaceC3901q.R();
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1030079307);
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
    public static final l30.j0 W(GandalfComponent gandalfComponent, z30.p pVar) {
        String uid = gandalfComponent.getUid();
        if (uid != null) {
            pVar.invoke(uid, Boolean.valueOf(kotlin.jvm.internal.s.e(gandalfComponent.getLayout(), ga0.c.CLUB_OFFERS.getValue())));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(z30.l lVar, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        lVar.invoke(url);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(z30.l lVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(it);
        return l30.j0.f45804a;
    }

    private static final Shop4NopProductsDetailsState Z(InterfaceC3928t5<Shop4NopProductsDetailsState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0(InterfaceC3848i2 interfaceC3848i2) {
        F(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(GandalfComponent gandalfComponent, z30.p pVar) {
        String uid = gandalfComponent.getUid();
        if (uid != null) {
            pVar.invoke(uid, Boolean.valueOf(kotlin.jvm.internal.s.e(gandalfComponent.getLayout(), ga0.c.CLUB_OFFERS.getValue())));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0(z30.l lVar, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        lVar.invoke(url);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 d0(lc0.b3 r11, com.ovolab.aswgandalf.model.GandalfComponent r12, java.lang.String r13, z30.l r14, v2.f r15, kotlin.InterfaceC3901q r16, int r17) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xc0.y0.d0(lc0.b3, com.ovolab.aswgandalf.model.GandalfComponent, java.lang.String, z30.l, v2.f, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e0(b3 b3Var, GandalfComponent gandalfComponent, final z30.l lVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3928t5 interfaceC3928t5B;
        InterfaceC3901q interfaceC3901q2;
        DigitalSavingsBalancesState digitalSavingsBalancesState;
        ie0.u digitalSavingsUseCase;
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-858089455, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.MyKVMemberScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyKVMemberScreen.kt:393)");
            }
            List<DigitalSavingsBalanceState> listN = null;
            i70.g<DigitalSavingsBalancesState> gVarC = (b3Var == null || (digitalSavingsUseCase = b3Var.getDigitalSavingsUseCase()) == null) ? null : digitalSavingsUseCase.c();
            if (gVarC == null) {
                interfaceC3901q.Y(302600022);
                interfaceC3901q.R();
                interfaceC3928t5B = null;
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q.Y(9761291);
                interfaceC3928t5B = v8.a.b(gVarC, new DigitalSavingsBalancesState(null, 1, null), null, null, null, interfaceC3901q, 0, 14);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.R();
            }
            GandalfDigitalSavingsCarouselComponent gandalfDigitalSavingsCarouselComponent = (GandalfDigitalSavingsCarouselComponent) gandalfComponent;
            if (interfaceC3928t5B != null && (digitalSavingsBalancesState = (DigitalSavingsBalancesState) interfaceC3928t5B.getValue()) != null) {
                listN = digitalSavingsBalancesState.a();
            }
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
            List<DigitalSavingsBalanceState> list = listN;
            boolean zX = interfaceC3901q2.X(lVar);
            Object objE = interfaceC3901q2.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: xc0.n0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.f0(lVar);
                    }
                };
                interfaceC3901q2.w(objE);
            }
            zb0.c0.f(null, gandalfDigitalSavingsCarouselComponent, list, lVar, (z30.a) objE, interfaceC3901q2, 0, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f0(z30.l lVar) {
        lVar.invoke(null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g0(b3 b3Var, ie0.l0 l0Var, o4.m mVar, String str, int i11, MyKvAccountState myKvAccountState, AccountOffersState accountOffersState, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.a aVar, z30.a aVar2, z30.l lVar4, z30.l lVar5, z30.l lVar6, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.t tVar, int i12, int i13, int i14, int i15, InterfaceC3901q interfaceC3901q, int i16) {
        D(b3Var, l0Var, mVar, str, i11, myKvAccountState, accountOffersState, pVar, lVar, lVar2, lVar3, aVar, aVar2, lVar4, lVar5, lVar6, aVar3, aVar4, aVar5, aVar6, tVar, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), C3905q3.a(i14), i15);
        return l30.j0.f45804a;
    }
}
