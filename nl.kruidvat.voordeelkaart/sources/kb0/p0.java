package kb0;

import android.content.Context;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.loyalty.PromotionLoyaltyPoints;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import d90.b;
import ib0.KVOnlineOrderEntryUiModel;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C1994c7;
import kotlin.C2403i0;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3007e2;
import kotlin.C3082l7;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lb0.KVOrderEntriesUiModel;
import lb0.KVOrderStepUiModel;
import lb0.KVOrderUiModel;
import n5.g;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import o4.m;
import t2.e3;
import t2.h3;
import t2.x3;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: OrderConfirmationScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001au\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u001b²\u0006\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00138\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkb0/t0;", "orderConfirmationUiState", "Lkotlin/Function0;", "Ll30/j0;", "onClose", "Lkotlin/Function1;", "Lkb0/a;", "onBannerButtonClick", "onNewsletterBannerClosed", "onOpenCustomerService", "", "onSellerInfo", "n", "(Lo4/m;Lkb0/t0;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz3/q;II)V", "onComplete", "l", "(Lo4/m;Lz30/a;Lz3/q;II)V", "Lkb0/l;", "newsletterModalType", "", "recapEntriesIndex", "", "showEntriesList", "purchaseEventTracked", "showLottieAnimation", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p0 {

    /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreenKt$OrderConfirmationScreen$2$1", f = "OrderConfirmationScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f43666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OrderConfirmationUiState f43667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<l> f43668c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(OrderConfirmationUiState orderConfirmationUiState, InterfaceC3848i2<l> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f43667b = orderConfirmationUiState;
            this.f43668c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f43667b, this.f43668c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f43666a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f43667b.getIsMemberNewslettersSubscriptionSuccessful()) {
                p0.D(this.f43668c, l.OFFERS_SUBSCRIPTION);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreenKt$OrderConfirmationScreen$3$1", f = "OrderConfirmationScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f43669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OrderConfirmationUiState f43670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<l> f43671c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(OrderConfirmationUiState orderConfirmationUiState, InterfaceC3848i2<l> interfaceC3848i2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f43670b = orderConfirmationUiState;
            this.f43671c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f43670b, this.f43671c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f43669a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f43670b.getIsInternalNewslettersSubscriptionSuccessful()) {
                p0.D(this.f43671c, l.NEWSLETTER_SUBSCRIPTION);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreenKt$OrderConfirmationScreen$5$1", f = "OrderConfirmationScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f43672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OrderConfirmationUiState f43673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f43674c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(OrderConfirmationUiState orderConfirmationUiState, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f43673b = orderConfirmationUiState;
            this.f43674c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f43673b, this.f43674c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Order order;
            Double value;
            q30.b.f();
            if (this.f43672a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (!p0.s(this.f43674c)) {
                KVOrderUiModel order2 = this.f43673b.getOrder();
                if (order2 == null || (order = order2.getOrder()) == null) {
                    return l30.j0.f45804a;
                }
                d80.a.f23479a.e(new b.OrderConfirmationPage(null, null, null, this.f43673b.getOrder(), 7, null));
                e90.a.f25306a.a(new l80.i(order));
                Price totalPrice = order.getTotalPrice();
                if (totalPrice != null && (value = totalPrice.getValue()) != null) {
                    e80.a.f25052a.c(value.doubleValue());
                }
                p0.t(this.f43674c, true);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2498l f43675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2491f f43676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2491f f43677c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ OrderConfirmationUiState f43678d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f43679e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f43680f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l<kb0.a, l30.j0> f43681g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f43682h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f43683i;

        /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.l<C2489e, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2491f f43684a;

            a(C2491f c2491f) {
                this.f43684a = c2491f;
            }

            public final void a(C2489e constrainAs) {
                kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
                InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC2509w.b(constrainAs.getBottom(), this.f43684a.getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
                constrainAs.o(companion.a());
                constrainAs.r(companion.a());
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
                a(c2489e);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b implements z30.l<v2.r0, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ OrderConfirmationUiState f43685a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.l<String, l30.j0> f43686b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<Boolean> f43687c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<Integer> f43688d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ z30.a<l30.j0> f43689e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ z30.l<kb0.a, l30.j0> f43690f;

            /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class a implements z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ OrderConfirmationUiState f43691a;

                a(OrderConfirmationUiState orderConfirmationUiState) {
                    this.f43691a = orderConfirmationUiState;
                }

                public final void a(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
                    kotlin.jvm.internal.s.i(item, "$this$item");
                    if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(-1352686656, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:186)");
                    }
                    m.Companion companion = o4.m.INSTANCE;
                    List<KVOrderStepUiModel> listG = this.f43691a.g();
                    if (listG == null) {
                        listG = kotlin.collections.u.n();
                    }
                    m1.f(companion, listG, interfaceC3901q, 6, 0);
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                }

                @Override // z30.q
                public /* bridge */ /* synthetic */ l30.j0 invoke(v2.f fVar, InterfaceC3901q interfaceC3901q, Integer num) {
                    a(fVar, interfaceC3901q, num.intValue());
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: kb0.p0$d$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0623b implements z30.a<l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ int f43692a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2<Boolean> f43693b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2<Integer> f43694c;

                C0623b(int i11, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<Integer> interfaceC3848i22) {
                    this.f43692a = i11;
                    this.f43693b = interfaceC3848i2;
                    this.f43694c = interfaceC3848i22;
                }

                public final void a() {
                    p0.H(this.f43693b, true);
                    p0.F(this.f43694c, Integer.valueOf(this.f43692a));
                }

                @Override // z30.a
                public /* bridge */ /* synthetic */ l30.j0 invoke() {
                    a();
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class c implements z30.a<l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ int f43695a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2<Integer> f43696b;

                c(int i11, InterfaceC3848i2<Integer> interfaceC3848i2) {
                    this.f43695a = i11;
                    this.f43696b = interfaceC3848i2;
                }

                public final void a() {
                    p0.F(this.f43696b, Integer.valueOf(this.f43695a));
                }

                @Override // z30.a
                public /* bridge */ /* synthetic */ l30.j0 invoke() {
                    a();
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: kb0.p0$d$b$d, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0624d implements z30.a<l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ int f43697a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2<Integer> f43698b;

                C0624d(int i11, InterfaceC3848i2<Integer> interfaceC3848i2) {
                    this.f43697a = i11;
                    this.f43698b = interfaceC3848i2;
                }

                public final void a() {
                    p0.F(this.f43698b, Integer.valueOf(this.f43697a));
                }

                @Override // z30.a
                public /* bridge */ /* synthetic */ l30.j0 invoke() {
                    a();
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class e implements z30.a<l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ KVOrderEntriesUiModel f43699a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ z30.l<String, l30.j0> f43700b;

                /* JADX WARN: Multi-variable type inference failed */
                e(KVOrderEntriesUiModel kVOrderEntriesUiModel, z30.l<? super String, l30.j0> lVar) {
                    this.f43699a = kVOrderEntriesUiModel;
                    this.f43700b = lVar;
                }

                public final void a() {
                    String shopId = this.f43699a.getShopId();
                    if (shopId != null) {
                        this.f43700b.invoke(shopId);
                    }
                }

                @Override // z30.a
                public /* bridge */ /* synthetic */ l30.j0 invoke() {
                    a();
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class f implements z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ z30.a<l30.j0> f43701a;

                /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class a implements z30.a<l30.j0> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ z30.a<l30.j0> f43702a;

                    a(z30.a<l30.j0> aVar) {
                        this.f43702a = aVar;
                    }

                    public final void a() {
                        this.f43702a.invoke();
                    }

                    @Override // z30.a
                    public /* bridge */ /* synthetic */ l30.j0 invoke() {
                        a();
                        return l30.j0.f45804a;
                    }
                }

                f(z30.a<l30.j0> aVar) {
                    this.f43701a = aVar;
                }

                public final void a(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
                    kotlin.jvm.internal.s.i(item, "$this$item");
                    if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(-364570595, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:246)");
                    }
                    float f11 = 16;
                    o4.m mVarH = x3.h(e3.r(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(24), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null);
                    boolean zX = interfaceC3901q.X(this.f43701a);
                    z30.a<l30.j0> aVar = this.f43701a;
                    Object objE = interfaceC3901q.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new a(aVar);
                        interfaceC3901q.w(objE);
                    }
                    u.k(mVarH, null, (z30.a) objE, interfaceC3901q, 0, 2);
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                }

                @Override // z30.q
                public /* bridge */ /* synthetic */ l30.j0 invoke(v2.f fVar, InterfaceC3901q interfaceC3901q, Integer num) {
                    a(fVar, interfaceC3901q, num.intValue());
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class g implements z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ int f43703a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ String f43704b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ List<PromotionLoyaltyPoints> f43705c;

                g(int i11, String str, List<PromotionLoyaltyPoints> list) {
                    this.f43703a = i11;
                    this.f43704b = str;
                    this.f43705c = list;
                }

                public final void a(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
                    kotlin.jvm.internal.s.i(item, "$this$item");
                    if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(1811772191, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:266)");
                    }
                    m.Companion companion = o4.m.INSTANCE;
                    float f11 = 8;
                    o4.m mVarR = e3.r(companion, l6.i.j(f11), l6.i.j(16), l6.i.j(f11), 0.0f, 8, null);
                    int i12 = this.f43703a;
                    String str = this.f43704b;
                    List<PromotionLoyaltyPoints> list = this.f43705c;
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
                    o4.m mVarR2 = e3.r(companion, l6.i.j(f11), 0.0f, 0.0f, 0.0f, 14, null);
                    C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.loyalty_program, interfaceC3901q, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
                    C1994c7.c(n2.j.c(e3.r(companion, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), ce0.a.G0(), b3.g.c(l6.i.j(f11))), String.valueOf(i12), str, list, interfaceC3901q, 0, 0);
                    interfaceC3901q.y();
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                }

                @Override // z30.q
                public /* bridge */ /* synthetic */ l30.j0 invoke(v2.f fVar, InterfaceC3901q interfaceC3901q, Integer num) {
                    a(fVar, interfaceC3901q, num.intValue());
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class h implements z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ z30.l<kb0.a, l30.j0> f43706a;

                /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class a implements z30.a<l30.j0> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ z30.l<kb0.a, l30.j0> f43707a;

                    /* JADX WARN: Multi-variable type inference failed */
                    a(z30.l<? super kb0.a, l30.j0> lVar) {
                        this.f43707a = lVar;
                    }

                    public final void a() {
                        this.f43707a.invoke(kb0.a.BECOME_MEMBER);
                    }

                    @Override // z30.a
                    public /* bridge */ /* synthetic */ l30.j0 invoke() {
                        a();
                        return l30.j0.f45804a;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                h(z30.l<? super kb0.a, l30.j0> lVar) {
                    this.f43706a = lVar;
                }

                public final void a(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
                    kotlin.jvm.internal.s.i(item, "$this$item");
                    if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(-1594254026, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:306)");
                    }
                    float f11 = 16;
                    float f12 = 8;
                    o4.m mVarR = e3.r(o4.m.INSTANCE, l6.i.j(f12), l6.i.j(f11), l6.i.j(f12), 0.0f, 8, null);
                    String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.loyalty_program, interfaceC3901q, 6);
                    String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.order_confirmation_join_kv_club_title, interfaceC3901q, 6);
                    interfaceC3901q.Y(1225218639);
                    e.b bVar = new e.b(0, 1, null);
                    bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.order_confirmation_join_kv_club_benefits, interfaceC3901q, 6));
                    x5.e eVarR = bVar.r();
                    interfaceC3901q.R();
                    String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.order_confirmation_join_kv_club_button, interfaceC3901q, 6);
                    float fJ = l6.i.j(R.styleable.AppCompatTheme_windowFixedHeightMajor);
                    float fJ2 = l6.i.j(f11);
                    float fJ3 = l6.i.j(154);
                    z4.c cVarC = s5.d.c(2131165568, interfaceC3901q, 6);
                    l6.i iVarD = l6.i.d(fJ2);
                    l6.i iVarD2 = l6.i.d(fJ);
                    boolean zX = interfaceC3901q.X(this.f43706a);
                    z30.l<kb0.a, l30.j0> lVar = this.f43706a;
                    Object objE = interfaceC3901q.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new a(lVar);
                        interfaceC3901q.w(objE);
                    }
                    o.c(mVarR, strB, strB2, eVarR, strB3, 0L, null, fJ3, 0.0f, iVarD, iVarD2, cVarC, false, (z30.a) objE, interfaceC3901q, 817889280, (z4.c.f91912g << 3) | 6, 4448);
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                }

                @Override // z30.q
                public /* bridge */ /* synthetic */ l30.j0 invoke(v2.f fVar, InterfaceC3901q interfaceC3901q, Integer num) {
                    a(fVar, interfaceC3901q, num.intValue());
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class i implements z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ z30.l<kb0.a, l30.j0> f43708a;

                /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class a implements z30.a<l30.j0> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ z30.l<kb0.a, l30.j0> f43709a;

                    /* JADX WARN: Multi-variable type inference failed */
                    a(z30.l<? super kb0.a, l30.j0> lVar) {
                        this.f43709a = lVar;
                    }

                    public final void a() {
                        this.f43709a.invoke(kb0.a.NEWSLETTER);
                    }

                    @Override // z30.a
                    public /* bridge */ /* synthetic */ l30.j0 invoke() {
                        a();
                        return l30.j0.f45804a;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                i(z30.l<? super kb0.a, l30.j0> lVar) {
                    this.f43708a = lVar;
                }

                public final void a(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
                    kotlin.jvm.internal.s.i(item, "$this$item");
                    if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(-1570427364, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:330)");
                    }
                    float f11 = 8;
                    o4.m mVarR = e3.r(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(16), l6.i.j(f11), 0.0f, 8, null);
                    String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.newsletter_title, interfaceC3901q, 6);
                    String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.newsletter_banner_title, interfaceC3901q, 6);
                    interfaceC3901q.Y(-1647164203);
                    e.b bVar = new e.b(0, 1, null);
                    bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.newsletter_banner_subtitle, interfaceC3901q, 6));
                    x5.e eVarR = bVar.r();
                    interfaceC3901q.R();
                    String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.join_newsletter, interfaceC3901q, 6);
                    long jM0 = ce0.a.M0();
                    float fJ = l6.i.j(144);
                    float fJ2 = l6.i.j(100);
                    float fJ3 = l6.i.j(180);
                    float fJ4 = l6.i.j(24);
                    z4.c cVarC = s5.d.c(2131165615, interfaceC3901q, 6);
                    l6.i iVarD = l6.i.d(fJ4);
                    l6.i iVarD2 = l6.i.d(fJ2);
                    boolean zX = interfaceC3901q.X(this.f43708a);
                    z30.l<kb0.a, l30.j0> lVar = this.f43708a;
                    Object objE = interfaceC3901q.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new a(lVar);
                        interfaceC3901q.w(objE);
                    }
                    o.c(mVarR, strB, strB2, eVarR, strB3, jM0, iVarD, fJ, fJ3, null, iVarD2, cVarC, false, (z30.a) objE, interfaceC3901q, 115015680, (z4.c.f91912g << 3) | 390, 512);
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                }

                @Override // z30.q
                public /* bridge */ /* synthetic */ l30.j0 invoke(v2.f fVar, InterfaceC3901q interfaceC3901q, Integer num) {
                    a(fVar, interfaceC3901q, num.intValue());
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class j implements z30.q<v2.f, InterfaceC3901q, Integer, l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ OrderConfirmationUiState f43710a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ z30.l<kb0.a, l30.j0> f43711b;

                /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class a implements z30.a<l30.j0> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ z30.l<kb0.a, l30.j0> f43712a;

                    /* JADX WARN: Multi-variable type inference failed */
                    a(z30.l<? super kb0.a, l30.j0> lVar) {
                        this.f43712a = lVar;
                    }

                    public final void a() {
                        this.f43712a.invoke(kb0.a.MEMBER_NEWSLETTER);
                    }

                    @Override // z30.a
                    public /* bridge */ /* synthetic */ l30.j0 invoke() {
                        a();
                        return l30.j0.f45804a;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                j(OrderConfirmationUiState orderConfirmationUiState, z30.l<? super kb0.a, l30.j0> lVar) {
                    this.f43710a = orderConfirmationUiState;
                    this.f43711b = lVar;
                }

                public final void a(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
                    kotlin.jvm.internal.s.i(item, "$this$item");
                    if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(-1736167291, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:351)");
                    }
                    float f11 = 8;
                    o4.m mVarR = e3.r(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
                    String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.member_newsletter_banner_title, interfaceC3901q, 6);
                    interfaceC3901q.Y(-2009440187);
                    e.b bVar = new e.b(0, 1, null);
                    bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.member_newsletter_banner_subtitle, interfaceC3901q, 6));
                    x5.e eVarR = bVar.r();
                    interfaceC3901q.R();
                    String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.join_newsletter, interfaceC3901q, 6);
                    float fJ = l6.i.j(144);
                    float fJ2 = l6.i.j(100);
                    float fJ3 = l6.i.j(16);
                    float fJ4 = l6.i.j(150);
                    boolean isInMemberNewsletter = this.f43710a.getIsInMemberNewsletter();
                    z4.c cVarC = s5.d.c(2131165595, interfaceC3901q, 6);
                    l6.i iVarD = l6.i.d(fJ3);
                    l6.i iVarD2 = l6.i.d(fJ2);
                    boolean zX = interfaceC3901q.X(this.f43711b);
                    z30.l<kb0.a, l30.j0> lVar = this.f43711b;
                    Object objE = interfaceC3901q.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new a(lVar);
                        interfaceC3901q.w(objE);
                    }
                    o.c(mVarR, null, strB, eVarR, strB2, 0L, null, fJ, fJ4, iVarD, iVarD2, cVarC, isInMemberNewsletter, (z30.a) objE, interfaceC3901q, 918552576, (z4.c.f91912g << 3) | 6, 98);
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                }

                @Override // z30.q
                public /* bridge */ /* synthetic */ l30.j0 invoke(v2.f fVar, InterfaceC3901q interfaceC3901q, Integer num) {
                    a(fVar, interfaceC3901q, num.intValue());
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: LazyDsl.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class k implements z30.l<Integer, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ List f43713a;

                public k(List list) {
                    this.f43713a = list;
                }

                public final Object a(int i11) {
                    this.f43713a.get(i11);
                    return null;
                }

                @Override // z30.l
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return a(num.intValue());
                }
            }

            /* JADX INFO: compiled from: LazyDsl.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class l implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ List f43714a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ OrderConfirmationUiState f43715b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ z30.l f43716c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2 f43717d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ InterfaceC3848i2 f43718e;

                public l(List list, OrderConfirmationUiState orderConfirmationUiState, z30.l lVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
                    this.f43714a = list;
                    this.f43715b = orderConfirmationUiState;
                    this.f43716c = lVar;
                    this.f43717d = interfaceC3848i2;
                    this.f43718e = interfaceC3848i22;
                }

                public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
                    int i13;
                    int i14;
                    boolean z11;
                    if ((i12 & 6) == 0) {
                        i13 = i12 | (interfaceC3901q.X(fVar) ? 4 : 2);
                    } else {
                        i13 = i12;
                    }
                    if ((i12 & 48) == 0) {
                        i13 |= interfaceC3901q.d(i11) ? 32 : 16;
                    }
                    if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                    }
                    KVOrderEntriesUiModel kVOrderEntriesUiModel = (KVOrderEntriesUiModel) this.f43714a.get(i11);
                    interfaceC3901q.Y(-459539869);
                    float f11 = 16;
                    o4.m mVarH = x3.h(e3.r(o4.m.INSTANCE, l6.i.j(f11), 0.0f, l6.i.j(f11), 0.0f, 10, null), 0.0f, 1, null);
                    boolean showTooltip = kVOrderEntriesUiModel.getShowTooltip();
                    List<KVOrderEntriesUiModel> listE = this.f43715b.e();
                    if ((listE != null ? listE.size() : 0) > 1) {
                        i14 = i13;
                        z11 = true;
                    } else {
                        i14 = i13;
                        z11 = false;
                    }
                    int i15 = (i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48;
                    boolean z12 = (i15 > 32 && interfaceC3901q.d(i11)) || (i14 & 48) == 32;
                    Object objE = interfaceC3901q.E();
                    if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new C0623b(i11, this.f43717d, this.f43718e);
                        interfaceC3901q.w(objE);
                    }
                    z30.a aVar = (z30.a) objE;
                    boolean z13 = (i15 > 32 && interfaceC3901q.d(i11)) || (i14 & 48) == 32;
                    Object objE2 = interfaceC3901q.E();
                    if (z13 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new c(i11, this.f43718e);
                        interfaceC3901q.w(objE2);
                    }
                    z30.a aVar2 = (z30.a) objE2;
                    boolean z14 = (i15 > 32 && interfaceC3901q.d(i11)) || (i14 & 48) == 32;
                    Object objE3 = interfaceC3901q.E();
                    if (z14 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                        objE3 = new C0624d(i11, this.f43718e);
                        interfaceC3901q.w(objE3);
                    }
                    z30.a aVar3 = (z30.a) objE3;
                    boolean zG = interfaceC3901q.G(kVOrderEntriesUiModel) | interfaceC3901q.X(this.f43716c);
                    Object objE4 = interfaceC3901q.E();
                    if (zG || objE4 == InterfaceC3901q.INSTANCE.a()) {
                        objE4 = new e(kVOrderEntriesUiModel, this.f43716c);
                        interfaceC3901q.w(objE4);
                    }
                    g1.m(mVarH, z11, false, showTooltip, null, 0.0f, kVOrderEntriesUiModel, aVar, aVar2, aVar3, (z30.a) objE4, interfaceC3901q, 6, 0, 52);
                    interfaceC3901q.R();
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

            /* JADX WARN: Multi-variable type inference failed */
            b(OrderConfirmationUiState orderConfirmationUiState, z30.l<? super String, l30.j0> lVar, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<Integer> interfaceC3848i22, z30.a<l30.j0> aVar, z30.l<? super kb0.a, l30.j0> lVar2) {
                this.f43685a = orderConfirmationUiState;
                this.f43686b = lVar;
                this.f43687c = interfaceC3848i2;
                this.f43688d = interfaceC3848i22;
                this.f43689e = aVar;
                this.f43690f = lVar2;
            }

            public final void a(v2.r0 LazyColumn) {
                Order order;
                Integer earnedDigitalSavingsStamps;
                Integer rewardLoyaltyPoints;
                kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
                kb0.g gVar = kb0.g.f43534a;
                v2.r0.g(LazyColumn, null, null, gVar.g(), 3, null);
                v2.r0.g(LazyColumn, null, null, h4.m.c(-1352686656, true, new a(this.f43685a)), 3, null);
                v2.r0.g(LazyColumn, null, null, gVar.i(), 3, null);
                List<KVOrderEntriesUiModel> listE = this.f43685a.e();
                if (listE == null) {
                    listE = kotlin.collections.u.n();
                }
                List<KVOrderEntriesUiModel> list = listE;
                List<PromotionLoyaltyPoints> promotionsLoyaltyPoints = null;
                LazyColumn.c(list.size(), null, new k(list), h4.m.c(2039820996, true, new l(list, this.f43685a, this.f43686b, this.f43687c, this.f43688d)));
                v2.r0.g(LazyColumn, null, null, gVar.j(), 3, null);
                v2.r0.g(LazyColumn, null, null, h4.m.c(-364570595, true, new f(this.f43689e)), 3, null);
                KVOrderUiModel order2 = this.f43685a.getOrder();
                int iIntValue = (order2 == null || (rewardLoyaltyPoints = order2.getRewardLoyaltyPoints()) == null) ? 0 : rewardLoyaltyPoints.intValue();
                KVOrderUiModel order3 = this.f43685a.getOrder();
                String strValueOf = (order3 == null || (earnedDigitalSavingsStamps = order3.getEarnedDigitalSavingsStamps()) == null) ? null : String.valueOf(earnedDigitalSavingsStamps.intValue());
                KVOrderUiModel order4 = this.f43685a.getOrder();
                if (order4 != null && (order = order4.getOrder()) != null) {
                    promotionsLoyaltyPoints = order.getPromotionsLoyaltyPoints();
                }
                if (this.f43685a.getIsUserKvClubMember()) {
                    v2.r0.g(LazyColumn, null, null, h4.m.c(1811772191, true, new g(iIntValue, strValueOf, promotionsLoyaltyPoints)), 3, null);
                } else {
                    v2.r0.g(LazyColumn, null, null, h4.m.c(-1594254026, true, new h(this.f43690f)), 3, null);
                }
                if (!this.f43685a.getIsInInternalNewsletter()) {
                    v2.r0.g(LazyColumn, null, null, h4.m.c(-1570427364, true, new i(this.f43690f)), 3, null);
                }
                if (this.f43685a.getShowKVBanner()) {
                    v2.r0.g(LazyColumn, null, null, h4.m.c(-1736167291, true, new j(this.f43685a, this.f43690f)), 3, null);
                }
                v2.r0.g(LazyColumn, null, null, gVar.f(), 3, null);
                v2.r0.g(LazyColumn, null, null, gVar.h(), 3, null);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(v2.r0 r0Var) {
                a(r0Var);
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(C2498l c2498l, C2491f c2491f, C2491f c2491f2, OrderConfirmationUiState orderConfirmationUiState, z30.l<? super String, l30.j0> lVar, z30.a<l30.j0> aVar, z30.l<? super kb0.a, l30.j0> lVar2, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<Integer> interfaceC3848i22) {
            this.f43675a = c2498l;
            this.f43676b = c2491f;
            this.f43677c = c2491f2;
            this.f43678d = orderConfirmationUiState;
            this.f43679e = lVar;
            this.f43680f = aVar;
            this.f43681g = lVar2;
            this.f43682h = interfaceC3848i2;
            this.f43683i = interfaceC3848i22;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1116834124, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:170)");
            }
            C2498l c2498l = this.f43675a;
            m.Companion companion = o4.m.INSTANCE;
            C2491f c2491f = this.f43676b;
            boolean zX = interfaceC3901q.X(this.f43677c);
            C2491f c2491f2 = this.f43677c;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(c2491f2);
                interfaceC3901q.w(objE);
            }
            o4.m mVarE = c2498l.e(companion, c2491f, (z30.l) objE);
            boolean zG = interfaceC3901q.G(this.f43678d) | interfaceC3901q.X(this.f43679e) | interfaceC3901q.X(this.f43680f) | interfaceC3901q.X(this.f43681g);
            OrderConfirmationUiState orderConfirmationUiState = this.f43678d;
            z30.l<String, l30.j0> lVar = this.f43679e;
            InterfaceC3848i2<Boolean> interfaceC3848i2 = this.f43682h;
            InterfaceC3848i2<Integer> interfaceC3848i22 = this.f43683i;
            z30.a<l30.j0> aVar = this.f43680f;
            z30.l<kb0.a, l30.j0> lVar2 = this.f43681g;
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new b(orderConfirmationUiState, lVar, interfaceC3848i2, interfaceC3848i22, aVar, lVar2);
                interfaceC3901q.w(objE2);
            }
            v2.e.d(mVarE, null, null, false, null, null, null, false, null, (z30.l) objE2, interfaceC3901q, 0, 510);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f43719a = new e();

        e() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class f implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f43721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f43722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f43723d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43724e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f43725b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f43726c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f43727d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f43725b = c2512z;
                this.f43726c = list;
                this.f43727d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f43725b.h(aVar, this.f43726c, this.f43727d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public f(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f43720a = interfaceC3848i2;
            this.f43721b = c2512z;
            this.f43722c = c2502p;
            this.f43723d = i11;
            this.f43724e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f43720a.getValue();
            long jI = this.f43721b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f43722c, list, linkedHashMap, this.f43723d);
            this.f43724e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f43721b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f43729c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f43728b = interfaceC3848i2;
            this.f43729c = c2502p;
        }

        public final void a() {
            this.f43728b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f43729c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f43730b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2512z c2512z) {
            super(1);
            this.f43730b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f43730b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class i extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f43732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f43733d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ OrderConfirmationUiState f43734e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l f43735f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.a f43736g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.l f43737h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43738i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43739j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z30.a f43740k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, OrderConfirmationUiState orderConfirmationUiState, z30.l lVar, z30.a aVar2, z30.l lVar2, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23, z30.a aVar3) {
            super(2);
            this.f43731b = interfaceC3848i2;
            this.f43732c = c2498l;
            this.f43733d = aVar;
            this.f43734e = orderConfirmationUiState;
            this.f43735f = lVar;
            this.f43736g = aVar2;
            this.f43737h = lVar2;
            this.f43738i = interfaceC3848i22;
            this.f43739j = interfaceC3848i23;
            this.f43740k = aVar3;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f43731b.setValue(l30.j0.f45804a);
            int helpersHashCode = this.f43732c.getHelpersHashCode();
            this.f43732c.d();
            C2498l c2498l = this.f43732c;
            interfaceC3901q.Y(-249627836);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C3881n0.c(n2.g2.c().d(null), h4.m.e(1116834124, true, new d(c2498l, c2491fA, c2491fB, this.f43734e, this.f43735f, this.f43736g, this.f43737h, this.f43738i, this.f43739j), interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarB = s4.x.b(companion, l6.i.j(8), null, false, 0L, v4.r1.INSTANCE.g(), 14, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = e.f43719a;
                interfaceC3901q.w(objE);
            }
            o4.m mVarE = c2498l.e(mVarB, c2491fB, (z30.l) objE);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarE);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE2, companion2.e());
            t2.y yVar = t2.y.f70889a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.tooltip_action, interfaceC3901q, 6);
            long jG = l6.x.g(21);
            long jG2 = l6.x.g(24);
            float f11 = 16;
            C3007e2.h(strB, new TextStyle(ce0.a.s(), jG, new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), e3.o(x3.h(companion, 0.0f, 1, null), l6.i.j(f11), l6.i.j(f11)), ce0.a.Y(), 0L, ce0.a.i(), 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, this.f43740k, interfaceC3901q, 199680, 0, 0, 8388560);
            interfaceC3901q.y();
            interfaceC3901q.R();
            if (this.f43732c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f43733d, interfaceC3901q, 6);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(Context context, InterfaceC3848i2 interfaceC3848i2) {
        z(interfaceC3848i2, false);
        MainTabActivity mainTabActivity = context instanceof MainTabActivity ? (MainTabActivity) context : null;
        if (mainTabActivity != null) {
            mainTabActivity.j0();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(o4.m mVar, OrderConfirmationUiState orderConfirmationUiState, z30.a aVar, z30.l lVar, z30.a aVar2, z30.a aVar3, z30.l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) throws FileNotFoundException {
        n(mVar, orderConfirmationUiState, aVar, lVar, aVar2, aVar3, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final l C(InterfaceC3848i2<l> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(InterfaceC3848i2<l> interfaceC3848i2, l lVar) {
        interfaceC3848i2.setValue(lVar);
    }

    private static final Integer E(InterfaceC3848i2<Integer> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(InterfaceC3848i2<Integer> interfaceC3848i2, Integer num) {
        interfaceC3848i2.setValue(num);
    }

    private static final boolean G(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    public static final void l(final o4.m mVar, z30.a<l30.j0> onComplete, InterfaceC3901q interfaceC3901q, final int i11, final int i12) throws FileNotFoundException {
        int i13;
        final z30.a<l30.j0> aVar;
        kotlin.jvm.internal.s.i(onComplete, "onComplete");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(307931428);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(onComplete) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(307931428, i13, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationAnimation (OrderConfirmationScreen.kt:486)");
            }
            aVar = onComplete;
            C3082l7.d(x3.f(mVar, 0.0f, 1, null), nl.kruidvat.voordeelkaart.R.raw.order_animation, aVar, interfaceC3901qJ, ((i13 << 3) & 896) | 48, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            aVar = onComplete;
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.o0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return p0.m(mVar, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) throws FileNotFoundException {
        l(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cf  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, kotlin.coroutines.Continuation, z3.f5] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r45, final kb0.OrderConfirmationUiState r46, final z30.a<l30.j0> r47, final z30.l<? super kb0.a, l30.j0> r48, final z30.a<l30.j0> r49, final z30.a<l30.j0> r50, z30.l<? super java.lang.String, l30.j0> r51, kotlin.InterfaceC3901q r52, final int r53, final int r54) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instruction units count: 1264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.p0.n(o4.m, kb0.t0, z30.a, z30.l, z30.a, z30.a, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        aVar.invoke();
        D(interfaceC3848i2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(l lVar, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(modifier) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-722620166, i12, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:116)");
            }
            o4.m mVarH = x3.h(modifier, 0.0f, 1, null);
            boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: kb0.f0
                    @Override // z30.a
                    public final Object invoke() {
                        return p0.r(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            d0.b(mVarH, lVar, (z30.a) objE, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(z30.a aVar) {
        if (aVar != null) {
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(OrderConfirmationUiState orderConfirmationUiState, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1167161016, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:149)");
            }
            o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
            KVOrderUiModel order = orderConfirmationUiState.getOrder();
            String strG = order != null ? order.g() : null;
            if (strG == null) {
                strG = "";
            }
            s0.c(mVarH, strG, aVar, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(OrderConfirmationUiState orderConfirmationUiState, z30.l lVar, z30.a aVar, z30.l lVar2, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, z30.a aVar2, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-494290685, i12, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:158)");
            }
            o4.m mVarL = e3.l(x3.f(n2.j.d(o4.m.INSTANCE, ce0.a.c(), null, 2, null), 0.0f, 1, null), innerPadding);
            interfaceC3901q.Y(-1003410150);
            interfaceC3901q.Y(212064437);
            interfaceC3901q.R();
            l6.e eVar = (l6.e) interfaceC3901q.Q(androidx.compose.ui.platform.c1.h());
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new C2512z(eVar);
                interfaceC3901q.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new C2498l();
                interfaceC3901q.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901q.w(objE4);
            }
            C2502p c2502p = (C2502p) objE4;
            Object objE5 = interfaceC3901q.E();
            if (objE5 == companion.a()) {
                objE5 = C3837g5.i(l30.j0.f45804a, C3837g5.k());
                interfaceC3901q.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i24 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901q.G(c2512z) | interfaceC3901q.d(257);
            Object objE6 = interfaceC3901q.E();
            if (zG || objE6 == companion.a()) {
                Object fVar = new f(interfaceC3848i24, c2512z, c2502p, 257, interfaceC3848i23);
                interfaceC3901q.w(fVar);
                objE6 = fVar;
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901q.E();
            if (objE7 == companion.a()) {
                objE7 = new g(interfaceC3848i23, c2502p);
                interfaceC3901q.w(objE7);
            }
            z30.a aVar3 = (z30.a) objE7;
            boolean zG2 = interfaceC3901q.G(c2512z);
            Object objE8 = interfaceC3901q.E();
            if (zG2 || objE8 == companion.a()) {
                objE8 = new h(c2512z);
                interfaceC3901q.w(objE8);
            }
            C2403i0.a(u5.w.d(mVarL, false, (z30.l) objE8, 1, null), h4.m.e(1200550679, true, new i(interfaceC3848i24, c2498l, aVar3, orderConfirmationUiState, lVar, aVar, lVar2, interfaceC3848i2, interfaceC3848i22, aVar2), interfaceC3901q, 54), interfaceC2455v0, interfaceC3901q, 48, 0);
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
    public static final l30.j0 w(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        H(interfaceC3848i2, false);
        F(interfaceC3848i22, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(OrderConfirmationUiState orderConfirmationUiState, InterfaceC3848i2 interfaceC3848i2, o4.m modifier, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        String strC;
        String strC2;
        Order order;
        List<OrderEntry> entries;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-205575746, i12, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationScreen.<anonymous>.<anonymous> (OrderConfirmationScreen.kt:440)");
            }
            List<KVOrderEntriesUiModel> listE = orderConfirmationUiState.e();
            if (listE == null) {
                listE = kotlin.collections.u.n();
            }
            Integer numE = E(interfaceC3848i2);
            KVOrderEntriesUiModel kVOrderEntriesUiModel = (KVOrderEntriesUiModel) kotlin.collections.u.v0(listE, numE != null ? numE.intValue() : 0);
            ArrayList arrayList = null;
            List<KVOnlineOrderEntryUiModel> listC = kVOrderEntriesUiModel != null ? kVOrderEntriesUiModel.c() : null;
            if (listC == null) {
                listC = kotlin.collections.u.n();
            }
            List<KVOnlineOrderEntryUiModel> listC2 = kVOrderEntriesUiModel != null ? kVOrderEntriesUiModel.c() : null;
            if (listC2 == null) {
                listC2 = kotlin.collections.u.n();
            }
            int size = listC2.size();
            Integer numE2 = E(interfaceC3848i2);
            if (numE2 == null) {
                interfaceC3901q.Y(316807198);
                interfaceC3901q.R();
                strC = null;
            } else {
                interfaceC3901q.Y(316807199);
                strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.item_number, new Object[]{Integer.valueOf(numE2.intValue() + 1)}, interfaceC3901q, 6);
                interfaceC3901q.R();
            }
            String seller = kVOrderEntriesUiModel != null ? kVOrderEntriesUiModel.getSeller() : null;
            if (seller == null) {
                seller = "";
            }
            if (size > 1) {
                interfaceC3901q.Y(10226621);
                strC2 = s5.f.c(nl.kruidvat.voordeelkaart.R.string.products_label, new Object[]{Integer.valueOf(size)}, interfaceC3901q, 6);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(10230806);
                strC2 = s5.f.c(nl.kruidvat.voordeelkaart.R.string.product_label, new Object[]{Integer.valueOf(size)}, interfaceC3901q, 6);
                interfaceC3901q.R();
            }
            if (E(interfaceC3848i2) == null) {
                KVOrderUiModel order2 = orderConfirmationUiState.getOrder();
                if (order2 != null && (order = order2.getOrder()) != null && (entries = order.getEntries()) != null) {
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(entries, 10));
                    Iterator<T> it = entries.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(ib0.k.h((OrderEntry) it.next(), null, 1, null));
                    }
                    arrayList = arrayList2;
                }
                listC = arrayList == null ? kotlin.collections.u.n() : arrayList;
            }
            nd0.f0.K(modifier, strC, seller, strC2, listC, null, null, false, null, false, false, interfaceC3901q, i12 & 14, 0, 2016);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final boolean y(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void z(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }
}
