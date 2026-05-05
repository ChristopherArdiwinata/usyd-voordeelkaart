package sb0;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.error.Errors;
import com.ovolab.asw.consumer2.network.model.order.GiftCard;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.store.PickupLocation;
import com.ovolab.asw.consumer2.network.model.store.PickupStoreResponse;
import com.ovolab.asw.consumer2.network.model.store.StoreMasterData;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.j;
import fa0.UIError;
import fa0.a;
import fd0.PaymentUiState;
import hd0.PaymentModeUiModel;
import he0.WishListUiState;
import ib0.KVCartUiModel;
import ib0.KVOnlineOrderEntryUiModel;
import ib0.MarketplaceSellerInfoUiModel;
import java.io.FileNotFoundException;
import java.util.List;
import kb0.OrderConfirmationUiState;
import kotlin.AbstractC1837i2;
import kotlin.AbstractC1895y1;
import kotlin.AbstractC2194c0;
import kotlin.AbstractC2200e0;
import kotlin.C1424e;
import kotlin.C1803a0;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C1878t;
import kotlin.C1886v1;
import kotlin.C2188a0;
import kotlin.C3158t6;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2211i;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3830f5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import kotlin.g9;
import n5.g;
import nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment;
import o4.e;
import o4.m;
import tk.CheckoutSession;
import yd0.DeliveryPromiseUiModel;
import yd0.PickupStoreResponseUiModel;
import yd0.StoreStockUiModel;

/* JADX INFO: compiled from: CheckoutHostScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a§\u0001\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\"²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020 8\nX\u008a\u0084\u0002²\u0006\u000e\u0010!\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Le9/m0;", "appNavController", "cartNavController", "Lkotlin/Function0;", "Ll30/j0;", "onClose", "onOrderConfirmationClose", "Lkotlin/Function1;", "", "onMissingPromotionClick", "onOpenCustomerService", "onBenefitsClick", "onMedGuideClick", "onClickLink", "onCartEmptied", "r0", "(Lo4/m;Le9/m0;Le9/m0;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz3/q;III)V", "Lsb0/s5;", "checkoutUiState", "Lsb0/c7;", "uiState", "Lhe0/c;", "wishlistUiState", "", "isTalkbackEnabled", "Lfd0/s2;", "Leg/n;", "adyenResult", "Ltk/a;", "state", "Lkb0/t0;", "showBackIcon", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i3 {

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        a(Object obj) {
            super(0, obj, v5.class, "getSuggestedAddress", "getSuggestedAddress()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((v5) this.receiver).n0();
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a0 extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        a0(Object obj) {
            super(0, obj, v5.class, "consumeError", "consumeError()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((v5) this.receiver).X();
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        b(Object obj) {
            super(0, obj, v5.class, "updateAddress", "updateAddress()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((v5) this.receiver).H0();
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b0 extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        b0(Object obj) {
            super(0, obj, v5.class, "consumeError", "consumeError()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((v5) this.receiver).X();
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$2$1$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v5 f67839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f67840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CheckoutUiState> f67841d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(v5 v5Var, C1876s1 c1876s1, InterfaceC3928t5<CheckoutUiState> interfaceC3928t5, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f67839b = v5Var;
            this.f67840c = c1876s1;
            this.f67841d = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f67839b, this.f67840c, this.f67841d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67838a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i3.t0(this.f67841d).getGoToPayment()) {
                this.f67839b.G0();
                C1851m0.T(this.f67840c, "PAYMENT/" + i3.t0(this.f67841d).getSelectedType().getCode(), null, null, 6, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$5$1$1", f = "CheckoutHostScreen.kt", l = {565}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f67843b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c0(C3493s7 c3493s7, Continuation<? super c0> continuation) {
            super(2, continuation);
            this.f67843b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c0(this.f67843b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f67842a;
            if (i11 == 0) {
                l30.v.b(obj);
                C3493s7 c3493s7 = this.f67843b;
                this.f67842a = 1;
                if (c3493s7.o(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$2$2$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f70.o0 f67845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CheckoutUiState> f67846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v5 f67847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C1876s1 f67848e;

        /* JADX INFO: compiled from: CheckoutHostScreen.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$2$2$1$1", f = "CheckoutHostScreen.kt", l = {133}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f67849a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v5 f67850b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C1876s1 f67851c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(v5 v5Var, C1876s1 c1876s1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f67850b = v5Var;
                this.f67851c = c1876s1;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f67850b, this.f67851c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f67849a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    v5 v5Var = this.f67850b;
                    this.f67849a = 1;
                    if (v5Var.F0(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                C1851m0.T(this.f67851c, "MISSING_PROMOTIONS", null, null, 6, null);
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(f70.o0 o0Var, InterfaceC3928t5<CheckoutUiState> interfaceC3928t5, v5 v5Var, C1876s1 c1876s1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f67845b = o0Var;
            this.f67846c = interfaceC3928t5;
            this.f67847d = v5Var;
            this.f67848e = c1876s1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f67845b, this.f67846c, this.f67847d, this.f67848e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67844a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i3.t0(this.f67846c).getGoToMissingPromotionPage()) {
                f70.k.d(this.f67845b, null, null, new a(this.f67847d, this.f67848e, null), 3, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$6$1$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CheckoutUiState> f67853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f67854c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d0(InterfaceC3928t5<CheckoutUiState> interfaceC3928t5, C1876s1 c1876s1, Continuation<? super d0> continuation) {
            super(2, continuation);
            this.f67853b = interfaceC3928t5;
            this.f67854c = c1876s1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d0(this.f67853b, this.f67854c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67852a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i3.t0(this.f67853b).getStoreDetail() != null) {
                C1851m0.T(this.f67854c, "STORE_DETAIL", null, null, 6, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$2$3$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1876s1 f67856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CheckoutUiState> f67857c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(C1876s1 c1876s1, InterfaceC3928t5<CheckoutUiState> interfaceC3928t5, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f67856b = c1876s1;
            this.f67857c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f67856b, this.f67857c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67855a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i3.t0(this.f67857c).getGoToMissingProductsPage()) {
                C1851m0.T(this.f67856b, sb0.z.MISSING_PRODUCTS_FOR_PICKUP.getDestination(), null, null, 6, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e0 extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        e0(Object obj) {
            super(0, obj, v5.class, "getClosestStores", "getClosestStores()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((v5) this.receiver).a0();
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$2$4$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f67859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CheckoutUiState> f67860c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(z30.a<l30.j0> aVar, InterfaceC3928t5<CheckoutUiState> interfaceC3928t5, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f67859b = aVar;
            this.f67860c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f67859b, this.f67860c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67858a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i3.t0(this.f67860c).getCart() != null) {
                Cart cart = i3.t0(this.f67860c).getCart();
                List<OrderEntry> entries = cart != null ? cart.getEntries() : null;
                if (entries == null || entries.isEmpty()) {
                    this.f67859b.invoke();
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$6$7$1$2$1$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1876s1 f67862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CheckoutUiState> f67863c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f0(C1876s1 c1876s1, InterfaceC3928t5<CheckoutUiState> interfaceC3928t5, Continuation<? super f0> continuation) {
            super(2, continuation);
            this.f67862b = c1876s1;
            this.f67863c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new f0(this.f67862b, this.f67863c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67861a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i3.t0(this.f67863c).getStoreDetail() == null) {
                this.f67862b.V();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$2$5$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v5 f67865b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(v5 v5Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f67865b = v5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f67865b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67864a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f67865b.Q();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$6$7$1$2$2$1$1", f = "CheckoutHostScreen.kt", l = {664}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g0 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f67867b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g0(C3493s7 c3493s7, Continuation<? super g0> continuation) {
            super(2, continuation);
            this.f67867b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new g0(this.f67867b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g0) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f67866a;
            if (i11 == 0) {
                l30.v.b(obj);
                C3493s7 c3493s7 = this.f67867b;
                this.f67866a = 1;
                if (c3493s7.o(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class h extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        h(Object obj) {
            super(0, obj, v5.class, "getSuggestedAddress", "getSuggestedAddress()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((v5) this.receiver).n0();
        }
    }

    /* JADX INFO: compiled from: OrderNavType.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\"\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"sb0/i3$h0", "Le9/y1;", "Landroid/os/Bundle;", "bundle", "", "key", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Parcelable;", "value", "l", "(Ljava/lang/String;)Landroid/os/Parcelable;", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Parcelable;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h0 extends AbstractC1895y1<Order> {
        public h0(boolean z11) {
            super(z11);
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.os.Parcelable, com.ovolab.asw.consumer2.network.model.order.Order] */
        /* JADX WARN: Type inference failed for: r3v3, types: [android.os.Parcelable, com.ovolab.asw.consumer2.network.model.order.Order] */
        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Order a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            return Build.VERSION.SDK_INT < 33 ? bundle.getParcelable(key) : (Parcelable) bundle.getParcelable(key, Order.class);
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.os.Parcelable, com.ovolab.asw.consumer2.network.model.order.Order] */
        @Override // kotlin.AbstractC1895y1
        public Order l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            Object objFromJson = new Gson().fromJson(value, (Class<Object>) Order.class);
            kotlin.jvm.internal.s.h(objFromJson, "fromJson(...)");
            return (Parcelable) objFromJson;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, Order value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            kotlin.jvm.internal.s.i(value, "value");
            bundle.putParcelable(key, value);
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class i extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        i(Object obj) {
            super(0, obj, v5.class, "clearEditProfileErrors", "clearEditProfileErrors()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((v5) this.receiver).T();
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"sb0/i3$i0", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i0 implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e7 f67868a;

        public i0(e7 e7Var) {
            this.f67868a = e7Var;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f67868a.z();
            this.f67868a.E();
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$2$8$1$1", f = "CheckoutHostScreen.kt", l = {161}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v5 f67870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeliveryModeUiModel f67871c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(v5 v5Var, DeliveryModeUiModel deliveryModeUiModel, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f67870b = v5Var;
            this.f67871c = deliveryModeUiModel;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new j(this.f67870b, this.f67871c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f67869a;
            if (i11 == 0) {
                l30.v.b(obj);
                v5 v5Var = this.f67870b;
                DeliveryModeUiModel deliveryModeUiModel = this.f67871c;
                this.f67869a = 1;
                if (v5Var.B0(deliveryModeUiModel, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"sb0/i3$j0", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j0 implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ fd0.t2 f67872a;

        public j0(fd0.t2 t2Var) {
            this.f67872a = t2Var;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f67872a.g0();
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$3$1$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1876s1 f67874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CheckoutUiState> f67875c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(C1876s1 c1876s1, InterfaceC3928t5<CheckoutUiState> interfaceC3928t5, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f67874b = c1876s1;
            this.f67875c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new k(this.f67874b, this.f67875c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67873a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i3.t0(this.f67875c).getGoBackToCheckout()) {
                C1876s1 c1876s1 = this.f67874b;
                sb0.z zVar = sb0.z.CHECKOUT_PAGE;
                C1851m0.T(c1876s1, zVar.getDestination(), C1886v1.a.l(new C1886v1.a(), zVar.getDestination(), true, false, 4, null).a(), null, 4, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f67876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f67877b;

        static {
            int[] iArr = new int[kb0.a.values().length];
            try {
                iArr[kb0.a.BECOME_MEMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kb0.a.BENEFITS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kb0.a.NEWSLETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[kb0.a.MEMBER_NEWSLETTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f67876a = iArr;
            int[] iArr2 = new int[UIError.b.values().length];
            try {
                iArr2[UIError.b.Dialog.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[UIError.b.Screen.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[UIError.b.Toast.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f67877b = iArr2;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$3$2$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v5 f67879b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(v5 v5Var, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f67879b = v5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new l(this.f67879b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((l) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67878a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f67879b.Q();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$4$1$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e7 f67881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f67882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<MissingOffersUiState> f67883d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(e7 e7Var, boolean z11, InterfaceC3928t5<MissingOffersUiState> interfaceC3928t5, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f67881b = e7Var;
            this.f67882c = z11;
            this.f67883d = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new m(this.f67881b, this.f67882c, this.f67883d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((m) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67880a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i3.e1(this.f67883d).getCartState() == null) {
                this.f67881b.z();
                this.f67881b.D(this.f67882c);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$4$2$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class n extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e7 f67885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1851m0 f67886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<MissingOffersUiState> f67887d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(e7 e7Var, C1851m0 c1851m0, InterfaceC3928t5<MissingOffersUiState> interfaceC3928t5, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f67885b = e7Var;
            this.f67886c = c1851m0;
            this.f67887d = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new n(this.f67885b, this.f67886c, this.f67887d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((n) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67884a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (kotlin.jvm.internal.s.e(i3.e1(this.f67887d).getGoBack(), kotlin.coroutines.jvm.internal.b.a(true))) {
                this.f67885b.z();
                C1851m0.T(this.f67886c, "CHECKOUT", C1886v1.a.l(new C1886v1.a(), "CHECKOUT", true, false, 4, null).a(), null, 4, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$4$4$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class o extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v5 f67889b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(v5 v5Var, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f67889b = v5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new o(this.f67889b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((o) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67888a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f67889b.Q();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class p extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        p(Object obj) {
            super(0, obj, e7.class, "restore", "restore()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((e7) this.receiver).C();
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class q extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        q(Object obj) {
            super(0, obj, e7.class, "clearErrors", "clearErrors()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((e7) this.receiver).w();
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$6$1$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class r extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ fd0.t2 f67891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1815d0 f67892c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(fd0.t2 t2Var, C1815d0 c1815d0, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f67891b = t2Var;
            this.f67892c = c1815d0;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new r(this.f67891b, this.f67892c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((r) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67890a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            fd0.t2 t2Var = this.f67891b;
            Bundle bundleB = this.f67892c.b();
            t2Var.f0(bundleB != null ? bundleB.getString("checkoutType") : null);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$6$16$1$1", f = "CheckoutHostScreen.kt", l = {411, 414}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class s extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f67894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v5 f67895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ fd0.t2 f67896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CheckoutUiState> f67897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ C1876s1 f67898f;

        /* JADX INFO: compiled from: CheckoutHostScreen.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$6$16$1$1$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f67899a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C1876s1 f67900b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C1876s1 c1876s1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f67900b = c1876s1;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f67900b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f67899a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f67900b.V();
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(v5 v5Var, fd0.t2 t2Var, InterfaceC3928t5<CheckoutUiState> interfaceC3928t5, C1876s1 c1876s1, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f67895c = v5Var;
            this.f67896d = t2Var;
            this.f67897e = interfaceC3928t5;
            this.f67898f = c1876s1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new s(this.f67895c, this.f67896d, this.f67897e, this.f67898f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((s) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            if (r7 == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        
            if (f70.i.g(r7, r1, r6) == r0) goto L23;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f67894b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r7)
                goto L6b
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                l30.v.b(r7)
                goto L42
            L1e:
                l30.v.b(r7)
                z3.t5<sb0.s5> r7 = r6.f67897e
                sb0.s5 r7 = sb0.i3.T1(r7)
                boolean r7 = r7.getHasOnlyMarketplaceOrDigitalProducts()
                if (r7 != 0) goto L4c
                sb0.v5 r7 = r6.f67895c
                z3.t5<sb0.s5> r1 = r6.f67897e
                sb0.s5 r1 = sb0.i3.T1(r1)
                java.lang.String r1 = r1.i()
                r6.f67894b = r3
                java.lang.Object r7 = r7.q0(r1, r6)
                if (r7 != r0) goto L42
                goto L6a
            L42:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L4b
                goto L4c
            L4b:
                r3 = 0
            L4c:
                if (r3 == 0) goto L54
                fd0.t2 r7 = r6.f67896d
                r7.S()
                goto L6b
            L54:
                f70.k2 r7 = f70.e1.c()
                sb0.i3$s$a r1 = new sb0.i3$s$a
                e9.s1 r4 = r6.f67898f
                r5 = 0
                r1.<init>(r4, r5)
                r6.f67893a = r3
                r6.f67894b = r2
                java.lang.Object r7 = f70.i.g(r7, r1, r6)
                if (r7 != r0) goto L6b
            L6a:
                return r0
            L6b:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.i3.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$6$3$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class t extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f70.o0 f67902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<PaymentUiState> f67903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ fd0.c f67904d;

        /* JADX INFO: compiled from: CheckoutHostScreen.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$6$3$1$1", f = "CheckoutHostScreen.kt", l = {351}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f67905a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ fd0.c f67906b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<PaymentUiState> f67907c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(fd0.c cVar, InterfaceC3928t5<PaymentUiState> interfaceC3928t5, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f67906b = cVar;
                this.f67907c = interfaceC3928t5;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f67906b, this.f67907c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Cart cart;
                Object objF = q30.b.f();
                int i11 = this.f67905a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    KVCartUiModel cartUiModel = i3.p1(this.f67907c).getCartUiModel();
                    if (cartUiModel != null && (cart = cartUiModel.getCart()) != null) {
                        e90.a.f25306a.a(new l80.c(cart));
                    }
                    fd0.c cVar = this.f67906b;
                    this.f67905a = 1;
                    if (cVar.o(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(f70.o0 o0Var, InterfaceC3928t5<PaymentUiState> interfaceC3928t5, fd0.c cVar, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f67902b = o0Var;
            this.f67903c = interfaceC3928t5;
            this.f67904d = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new t(this.f67902b, this.f67903c, this.f67904d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((t) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67901a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i3.p1(this.f67903c).getStartPayment()) {
                f70.k.d(this.f67902b, null, null, new a(this.f67904d, this.f67903c, null), 3, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$6$4$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class u extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v5 f67909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f67910c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<PaymentUiState> f67911d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(v5 v5Var, C1876s1 c1876s1, InterfaceC3928t5<PaymentUiState> interfaceC3928t5, Continuation<? super u> continuation) {
            super(2, continuation);
            this.f67909b = v5Var;
            this.f67910c = c1876s1;
            this.f67911d = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new u(this.f67909b, this.f67910c, this.f67911d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((u) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67908a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (i3.p1(this.f67911d).getGoToOrderConfirmation()) {
                this.f67909b.C0(i3.p1(this.f67911d).getOrder());
                C1851m0.T(this.f67910c, sb0.z.ORDER_CONFIRMATION.getDestination(), null, null, 6, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$6$5$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class v extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ fd0.t2 f67913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<eg.n> f67914c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        v(fd0.t2 t2Var, InterfaceC3928t5<? extends eg.n> interfaceC3928t5, Continuation<? super v> continuation) {
            super(2, continuation);
            this.f67913b = t2Var;
            this.f67914c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new v(this.f67913b, this.f67914c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((v) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67912a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            eg.n nVarQ1 = i3.q1(this.f67914c);
            if (nVarQ1 != null) {
                this.f67913b.c0(nVarQ1);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$6$6$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class w extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v5 f67916b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(v5 v5Var, Continuation<? super w> continuation) {
            super(2, continuation);
            this.f67916b = v5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new w(this.f67916b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((w) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67915a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f67916b.Q();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class x extends kotlin.jvm.internal.p implements z30.l<Boolean, l30.j0> {
        x(Object obj) {
            super(1, obj, fd0.t2.class, "switchPayWithPoints", "switchPayWithPoints(Z)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
            m(bool.booleanValue());
            return l30.j0.f45804a;
        }

        public final void m(boolean z11) {
            ((fd0.t2) this.receiver).j0(z11);
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$7$1$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class y extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v5 f67918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kb0.u0 f67919c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(v5 v5Var, kb0.u0 u0Var, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f67918b = v5Var;
            this.f67919c = u0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new y(this.f67918b, this.f67919c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((y) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67917a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            Order order = this.f67918b.getOrder();
            if (order != null) {
                this.f67919c.H(order);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CheckoutHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreenKt$CheckoutHostScreen$2$1$7$3$1", f = "CheckoutHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class z extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v5 f67921b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(v5 v5Var, Continuation<? super z> continuation) {
            super(2, continuation);
            this.f67921b = v5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new z(this.f67921b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((z) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f67920a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f67921b.Q();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2200e0 A0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return InterfaceC2211i.d(NavHost, InterfaceC2211i.a.INSTANCE.d(), i2.l.l(200, 0, i2.g0.e(), 2, null), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A1(C1876s1 c1876s1) {
        c1876s1.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B0(final v5 v5Var, final InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i2, final C1876s1 c1876s1, final f70.o0 o0Var, final C3493s7 c3493s7, final z30.a aVar, C1864p1 NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        g9.s.c(NavHost, "STORES_LIST", null, null, null, null, null, null, null, h4.m.c(-2008087608, true, new z30.r() { // from class: sb0.l2
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i3.C0(v5Var, interfaceC3928t5, interfaceC3848i2, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(NavHost, "STORE_DETAIL", null, null, null, null, null, null, null, h4.m.c(-2030186177, true, new z30.r() { // from class: sb0.m2
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i3.J0(interfaceC3928t5, c1876s1, o0Var, c3493s7, v5Var, aVar, interfaceC3848i2, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B1(fd0.t2 t2Var) {
        t2Var.Z();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C0(final v5 v5Var, InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-2008087608, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutHostScreen.kt:614)");
        }
        o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        yd0.x filterType = t0(interfaceC3928t5).getFilterType();
        boolean showEmptyPage = t0(interfaceC3928t5).getShowEmptyPage();
        String currentAddress = t0(interfaceC3928t5).getCurrentAddress();
        if (currentAddress == null) {
            currentAddress = "";
        }
        String userPositionAddress = t0(interfaceC3928t5).getUserPositionAddress();
        List<PickupStoreResponseUiModel> listF = t0(interfaceC3928t5).f();
        if (listF == null) {
            listF = kotlin.collections.u.n();
        }
        boolean isLoading = t0(interfaceC3928t5).getIsLoading();
        boolean zG = interfaceC3901q.G(v5Var);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new e0(v5Var);
            interfaceC3901q.w(objE);
        }
        g40.g gVar = (g40.g) objE;
        boolean zG2 = interfaceC3901q.G(v5Var);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.l() { // from class: sb0.y2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.D0(v5Var, (String) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.l lVar = (z30.l) objE2;
        z30.a aVar = (z30.a) gVar;
        boolean zG3 = interfaceC3901q.G(v5Var);
        Object objE3 = interfaceC3901q.E();
        if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.p() { // from class: sb0.z2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i3.E0(v5Var, (PickupStoreResponseUiModel) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3901q.w(objE3);
        }
        z30.p pVar = (z30.p) objE3;
        boolean zG4 = interfaceC3901q.G(v5Var);
        Object objE4 = interfaceC3901q.E();
        if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new z30.a() { // from class: sb0.a3
                @Override // z30.a
                public final Object invoke() {
                    return i3.F0(v5Var);
                }
            };
            interfaceC3901q.w(objE4);
        }
        z30.a aVar2 = (z30.a) objE4;
        boolean zG5 = interfaceC3901q.G(v5Var);
        Object objE5 = interfaceC3901q.E();
        if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
            objE5 = new z30.l() { // from class: sb0.b3
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.G0(v5Var, (PickupStoreResponseUiModel) obj);
                }
            };
            interfaceC3901q.w(objE5);
        }
        z30.l lVar2 = (z30.l) objE5;
        Object objE6 = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE6 == companion.a()) {
            objE6 = new z30.a() { // from class: sb0.c3
                @Override // z30.a
                public final Object invoke() {
                    return i3.H0(interfaceC3848i2);
                }
            };
            interfaceC3901q.w(objE6);
        }
        z30.a aVar3 = (z30.a) objE6;
        boolean zG6 = interfaceC3901q.G(v5Var);
        Object objE7 = interfaceC3901q.E();
        if (zG6 || objE7 == companion.a()) {
            objE7 = new z30.l() { // from class: sb0.d3
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.I0(v5Var, (yd0.x) obj);
                }
            };
            interfaceC3901q.w(objE7);
        }
        yd0.m1.n(mVarF, listF, showEmptyPage, currentAddress, userPositionAddress, filterType, isLoading, lVar, aVar, pVar, aVar2, lVar2, aVar3, (z30.l) objE7, interfaceC3901q, 6, 384, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C1(fd0.t2 t2Var) {
        t2Var.P();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D0(v5 v5Var, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        v5Var.w0(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D1(v5 v5Var, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        v5Var.j0(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E0(v5 v5Var, PickupStoreResponseUiModel store, int i11) {
        kotlin.jvm.internal.s.i(store, "store");
        PickupLocation pickupLocation = store.getPickupStoreResponse().getPickupLocation();
        v5Var.D0(pickupLocation != null ? pickupLocation.getStoreMasterData() : null, i11 + 1);
        return l30.j0.f45804a;
    }

    private static final CheckoutSession E1(InterfaceC3928t5<CheckoutSession> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F0(v5 v5Var) {
        v5Var.p0();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 F1(fd0.t2 t2Var, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        return new j0(t2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G0(v5 v5Var, PickupStoreResponseUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        v5Var.u0(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G1(C1876s1 c1876s1) {
        c1876s1.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H0(InterfaceC3848i2 interfaceC3848i2) {
        R1(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H1(final v5 v5Var, final z30.a aVar, final C1851m0 c1851m0, final z30.a aVar2, final z30.a aVar3, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) throws FileNotFoundException {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1439780513, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreen.<anonymous>.<anonymous>.<anonymous> (CheckoutHostScreen.kt:452)");
        }
        interfaceC3901q.Y(-1614864554);
        androidx.view.g1 g1VarC = z8.b.f92029a.c(interfaceC3901q, z8.b.f92031c);
        if (g1VarC == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        androidx.view.d1 d1VarB = dk0.b.b(kotlin.jvm.internal.o0.c(kb0.u0.class), g1VarC.getViewModelStore(), null, dk0.a.a(g1VarC), null, ij0.f.i(interfaceC3901q, 0), null);
        interfaceC3901q.R();
        final kb0.u0 u0Var = (kb0.u0) d1VarB;
        InterfaceC3928t5 interfaceC3928t5C = v8.a.c(u0Var.M(), null, null, null, interfaceC3901q, 0, 7);
        l30.j0 j0Var = l30.j0.f45804a;
        boolean zG = interfaceC3901q.G(v5Var) | interfaceC3901q.G(u0Var);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new y(v5Var, u0Var, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(j0Var, (z30.p) objE, interfaceC3901q, 6);
        boolean zG2 = interfaceC3901q.G(v5Var) | interfaceC3901q.X(aVar);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: sb0.p2
                @Override // z30.a
                public final Object invoke() {
                    return i3.J1(v5Var, aVar);
                }
            };
            interfaceC3901q.w(objE2);
        }
        d0.d.a(false, (z30.a) objE2, interfaceC3901q, 0, 1);
        boolean zG3 = interfaceC3901q.G(v5Var);
        Object objE3 = interfaceC3901q.E();
        if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z(v5Var, null);
            interfaceC3901q.w(objE3);
        }
        C1424e.c(null, (z30.p) objE3, interfaceC3901q, 0, 1);
        o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        OrderConfirmationUiState orderConfirmationUiStateI1 = I1(interfaceC3928t5C);
        boolean zG4 = interfaceC3901q.G(v5Var) | interfaceC3901q.X(aVar);
        Object objE4 = interfaceC3901q.E();
        if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new z30.a() { // from class: sb0.q2
                @Override // z30.a
                public final Object invoke() {
                    return i3.K1(v5Var, aVar);
                }
            };
            interfaceC3901q.w(objE4);
        }
        z30.a aVar4 = (z30.a) objE4;
        boolean zG5 = interfaceC3901q.G(c1851m0) | interfaceC3901q.X(aVar2) | interfaceC3901q.G(u0Var);
        Object objE5 = interfaceC3901q.E();
        if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
            objE5 = new z30.l() { // from class: sb0.r2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.L1(c1851m0, aVar2, u0Var, (kb0.a) obj);
                }
            };
            interfaceC3901q.w(objE5);
        }
        z30.l lVar = (z30.l) objE5;
        boolean zG6 = interfaceC3901q.G(u0Var);
        Object objE6 = interfaceC3901q.E();
        if (zG6 || objE6 == InterfaceC3901q.INSTANCE.a()) {
            objE6 = new z30.a() { // from class: sb0.s2
                @Override // z30.a
                public final Object invoke() {
                    return i3.M1(u0Var);
                }
            };
            interfaceC3901q.w(objE6);
        }
        z30.a aVar5 = (z30.a) objE6;
        boolean zX = interfaceC3901q.X(aVar3);
        Object objE7 = interfaceC3901q.E();
        if (zX || objE7 == InterfaceC3901q.INSTANCE.a()) {
            objE7 = new z30.a() { // from class: sb0.t2
                @Override // z30.a
                public final Object invoke() {
                    return i3.N1(aVar3);
                }
            };
            interfaceC3901q.w(objE7);
        }
        z30.a aVar6 = (z30.a) objE7;
        boolean zG7 = interfaceC3901q.G(v5Var);
        Object objE8 = interfaceC3901q.E();
        if (zG7 || objE8 == InterfaceC3901q.INSTANCE.a()) {
            objE8 = new z30.l() { // from class: sb0.v2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.O1(v5Var, (String) obj);
                }
            };
            interfaceC3901q.w(objE8);
        }
        kb0.p0.n(mVarF, orderConfirmationUiStateI1, aVar4, lVar, aVar5, aVar6, (z30.l) objE8, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I0(v5 v5Var, yd0.x xVar) {
        v5Var.Y(xVar);
        return l30.j0.f45804a;
    }

    private static final OrderConfirmationUiState I1(InterfaceC3928t5<OrderConfirmationUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J0(final InterfaceC3928t5 interfaceC3928t5, C1876s1 c1876s1, final f70.o0 o0Var, final C3493s7 c3493s7, final v5 v5Var, z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-2030186177, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckoutHostScreen.kt:650)");
        }
        StoreStockUiModel storeDetail = t0(interfaceC3928t5).getStoreDetail();
        boolean zX = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new f0(c1876s1, interfaceC3928t5, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(storeDetail, (z30.p) objE, interfaceC3901q, 0);
        o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        StoreStockUiModel storeDetail2 = t0(interfaceC3928t5).getStoreDetail();
        List<x7> listJ = t0(interfaceC3928t5).J();
        boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(c3493s7) | interfaceC3901q.G(v5Var) | interfaceC3901q.X(interfaceC3928t5);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: sb0.w2
                @Override // z30.a
                public final Object invoke() {
                    return i3.K0(o0Var, v5Var, c3493s7, interfaceC3928t5);
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.a aVar2 = (z30.a) objE2;
        Object objE3 = interfaceC3901q.E();
        if (objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.a() { // from class: sb0.x2
                @Override // z30.a
                public final Object invoke() {
                    return i3.L0(interfaceC3848i2);
                }
            };
            interfaceC3901q.w(objE3);
        }
        yd0.n0.r(mVarF, storeDetail2, null, listJ, aVar2, (z30.a) objE3, aVar, null, interfaceC3901q, 196614, 132);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J1(v5 v5Var, z30.a aVar) {
        v5Var.C0(null);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K0(f70.o0 o0Var, v5 v5Var, C3493s7 c3493s7, InterfaceC3928t5 interfaceC3928t5) {
        PickupStoreResponseUiModel pickupStoreResponse;
        PickupStoreResponse pickupStoreResponse2;
        PickupLocation pickupLocation;
        StoreMasterData storeMasterData = null;
        f70.k.d(o0Var, null, null, new g0(c3493s7, null), 3, null);
        StoreStockUiModel storeDetail = t0(interfaceC3928t5).getStoreDetail();
        if (storeDetail != null && (pickupStoreResponse = storeDetail.getPickupStoreResponse()) != null && (pickupStoreResponse2 = pickupStoreResponse.getPickupStoreResponse()) != null && (pickupLocation = pickupStoreResponse2.getPickupLocation()) != null) {
            storeMasterData = pickupLocation.getStoreMasterData();
        }
        v5Var.D0(storeMasterData, -1);
        v5Var.R();
        v5Var.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K1(v5 v5Var, z30.a aVar) {
        v5Var.C0(null);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L0(InterfaceC3848i2 interfaceC3848i2) {
        R1(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L1(C1851m0 c1851m0, z30.a aVar, kb0.u0 u0Var, kb0.a it) {
        kotlin.jvm.internal.s.i(it, "it");
        int i11 = k0.f67876a[it.ordinal()];
        if (i11 == 1) {
            c1851m0.L(nl.kruidvat.voordeelkaart.R.id.becomeMemberFragment, BecomeMemberFragment.Companion.b(BecomeMemberFragment.INSTANCE, j.h.f23727a, null, 2, null), C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.cartFragment, true, false, 4, null).a());
        } else if (i11 == 2) {
            aVar.invoke();
        } else if (i11 == 3) {
            kb0.u0.Q(u0Var, kb0.l.NEWSLETTER_SUBSCRIPTION, false, 2, null);
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            kb0.u0.Q(u0Var, kb0.l.OFFERS_SUBSCRIPTION, false, 2, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M0(v5 v5Var) {
        v5Var.U();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M1(kb0.u0 u0Var) {
        kb0.u0.O(u0Var, false, false, 3, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N0(o4.m mVar, C1851m0 c1851m0, C1851m0 c1851m02, z30.a aVar, z30.a aVar2, z30.l lVar, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.l lVar2, z30.a aVar6, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        r0(mVar, c1851m0, c1851m02, aVar, aVar2, lVar, aVar3, aVar4, aVar5, lVar2, aVar6, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N1(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O0(final v5 v5Var, final z30.a aVar, final InterfaceC3928t5 interfaceC3928t5, final C1876s1 c1876s1, final z30.a aVar2, final C1851m0 c1851m0, final z30.l lVar, final z30.l lVar2, final z30.a aVar3, final C1851m0 c1851m02, final z30.a aVar4, final z30.a aVar5, C1864p1 KVNavHost) {
        kotlin.jvm.internal.s.i(KVNavHost, "$this$KVNavHost");
        g9.s.c(KVNavHost, sb0.z.COMPLETE_PROFILE.getDestination(), null, null, null, null, null, null, null, h4.m.c(-1714650330, true, new z30.r() { // from class: sb0.g3
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i3.P0(v5Var, aVar, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, sb0.z.CHECKOUT_PAGE.getDestination(), null, null, null, null, null, null, null, h4.m.c(1345476253, true, new z30.r() { // from class: sb0.h3
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i3.Q0(interfaceC3928t5, v5Var, c1876s1, aVar2, aVar, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, sb0.z.MISSING_PRODUCTS_FOR_PICKUP.getDestination(), null, null, null, null, null, null, null, h4.m.c(-1852173154, true, new z30.r() { // from class: sb0.s0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i3.a1(interfaceC3928t5, c1876s1, v5Var, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, sb0.z.MISSING_PROMOTIONS.getDestination(), null, null, null, null, null, null, null, h4.m.c(-754855265, true, new z30.r() { // from class: sb0.t0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i3.d1(v5Var, c1851m0, lVar, c1876s1, interfaceC3928t5, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, sb0.z.PAYMENT.getDestination(), kotlin.collections.u.e(C1878t.a("checkoutType", new z30.l() { // from class: sb0.u0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return i3.n1((C1803a0) obj);
            }
        })), null, null, null, null, null, null, h4.m.c(342462624, true, new z30.r() { // from class: sb0.v0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i3.o1(v5Var, c1876s1, interfaceC3928t5, lVar2, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 252, null);
        g9.s.c(KVNavHost, sb0.z.ORDER_CONFIRMATION.getDestination(), null, null, null, null, null, null, null, h4.m.c(1439780513, true, new z30.r() { // from class: sb0.w0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i3.H1(v5Var, aVar3, c1851m02, aVar4, aVar5, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O1(v5 v5Var, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        v5Var.j0(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P0(v5 v5Var, z30.a aVar, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-1714650330, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreen.<anonymous>.<anonymous>.<anonymous> (CheckoutHostScreen.kt:107)");
        }
        o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        kc0.a1 completeProfileUseCase = v5Var.getCompleteProfileUseCase();
        boolean zG = interfaceC3901q.G(v5Var);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new a(v5Var);
            interfaceC3901q.w(objE);
        }
        z30.a aVar2 = (z30.a) ((g40.g) objE);
        boolean zG2 = interfaceC3901q.G(v5Var);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new b(v5Var);
            interfaceC3901q.w(objE2);
        }
        sb0.u.l(mVarF, completeProfileUseCase, aVar2, (z30.a) ((g40.g) objE2), aVar, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P1(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q0(InterfaceC3928t5 interfaceC3928t5, final v5 v5Var, C1876s1 c1876s1, z30.a aVar, z30.a aVar2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1345476253, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreen.<anonymous>.<anonymous>.<anonymous> (CheckoutHostScreen.kt:118)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3833g1.j(p30.i.f60821a, interfaceC3901q);
            interfaceC3901q.w(objE);
        }
        final f70.o0 o0Var = (f70.o0) objE;
        Boolean boolValueOf = Boolean.valueOf(t0(interfaceC3928t5).getGoToPayment());
        boolean zX = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.G(v5Var) | interfaceC3901q.G(c1876s1);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == companion.a()) {
            objE2 = new c(v5Var, c1876s1, interfaceC3928t5, null);
            interfaceC3901q.w(objE2);
        }
        C3833g1.f(boolValueOf, (z30.p) objE2, interfaceC3901q, 0);
        Boolean boolValueOf2 = Boolean.valueOf(t0(interfaceC3928t5).getGoToMissingPromotionPage());
        boolean zX2 = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.G(o0Var) | interfaceC3901q.G(v5Var) | interfaceC3901q.G(c1876s1);
        Object objE3 = interfaceC3901q.E();
        if (zX2 || objE3 == companion.a()) {
            Object dVar = new d(o0Var, interfaceC3928t5, v5Var, c1876s1, null);
            interfaceC3901q.w(dVar);
            objE3 = dVar;
        }
        C3833g1.f(boolValueOf2, (z30.p) objE3, interfaceC3901q, 0);
        Boolean boolValueOf3 = Boolean.valueOf(t0(interfaceC3928t5).getGoToMissingProductsPage());
        boolean zX3 = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.G(c1876s1);
        Object objE4 = interfaceC3901q.E();
        if (zX3 || objE4 == companion.a()) {
            objE4 = new e(c1876s1, interfaceC3928t5, null);
            interfaceC3901q.w(objE4);
        }
        C3833g1.f(boolValueOf3, (z30.p) objE4, interfaceC3901q, 0);
        Cart cart = t0(interfaceC3928t5).getCart();
        boolean zX4 = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.X(aVar);
        Object objE5 = interfaceC3901q.E();
        if (zX4 || objE5 == companion.a()) {
            objE5 = new f(aVar, interfaceC3928t5, null);
            interfaceC3901q.w(objE5);
        }
        C3833g1.f(cart, (z30.p) objE5, interfaceC3901q, 0);
        boolean zG = interfaceC3901q.G(v5Var);
        Object objE6 = interfaceC3901q.E();
        if (zG || objE6 == companion.a()) {
            objE6 = new g(v5Var, null);
            interfaceC3901q.w(objE6);
        }
        C1424e.c(null, (z30.p) objE6, interfaceC3901q, 0, 1);
        o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        CheckoutUiState checkoutUiStateT0 = t0(interfaceC3928t5);
        kc0.a1 editAddressUseCase = v5Var.getEditAddressUseCase();
        boolean zG2 = interfaceC3901q.G(v5Var);
        Object objE7 = interfaceC3901q.E();
        if (zG2 || objE7 == companion.a()) {
            objE7 = new h(v5Var);
            interfaceC3901q.w(objE7);
        }
        g40.g gVar = (g40.g) objE7;
        boolean zG3 = interfaceC3901q.G(v5Var);
        Object objE8 = interfaceC3901q.E();
        if (zG3 || objE8 == companion.a()) {
            objE8 = new i(v5Var);
            interfaceC3901q.w(objE8);
        }
        g40.g gVar2 = (g40.g) objE8;
        boolean zG4 = interfaceC3901q.G(o0Var) | interfaceC3901q.G(v5Var);
        Object objE9 = interfaceC3901q.E();
        if (zG4 || objE9 == companion.a()) {
            objE9 = new z30.l() { // from class: sb0.k1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.X0(o0Var, v5Var, (DeliveryModeUiModel) obj);
                }
            };
            interfaceC3901q.w(objE9);
        }
        z30.l lVar = (z30.l) objE9;
        boolean zG5 = interfaceC3901q.G(v5Var);
        Object objE10 = interfaceC3901q.E();
        if (zG5 || objE10 == companion.a()) {
            objE10 = new z30.a() { // from class: sb0.l1
                @Override // z30.a
                public final Object invoke() {
                    return i3.Y0(v5Var);
                }
            };
            interfaceC3901q.w(objE10);
        }
        z30.a aVar3 = (z30.a) objE10;
        boolean zG6 = interfaceC3901q.G(v5Var);
        Object objE11 = interfaceC3901q.E();
        if (zG6 || objE11 == companion.a()) {
            objE11 = new z30.l() { // from class: sb0.m1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.Z0(v5Var, (DeliverySlotUiModel) obj);
                }
            };
            interfaceC3901q.w(objE11);
        }
        z30.l lVar2 = (z30.l) objE11;
        z30.a aVar4 = (z30.a) gVar;
        boolean zG7 = interfaceC3901q.G(v5Var);
        Object objE12 = interfaceC3901q.E();
        if (zG7 || objE12 == companion.a()) {
            objE12 = new z30.l() { // from class: sb0.o1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.R0(v5Var, (a) obj);
                }
            };
            interfaceC3901q.w(objE12);
        }
        z30.l lVar3 = (z30.l) objE12;
        boolean zG8 = interfaceC3901q.G(v5Var);
        Object objE13 = interfaceC3901q.E();
        if (zG8 || objE13 == companion.a()) {
            objE13 = new z30.a() { // from class: sb0.p1
                @Override // z30.a
                public final Object invoke() {
                    return i3.S0(v5Var);
                }
            };
            interfaceC3901q.w(objE13);
        }
        z30.a aVar5 = (z30.a) objE13;
        z30.a aVar6 = (z30.a) gVar2;
        boolean zG9 = interfaceC3901q.G(v5Var);
        Object objE14 = interfaceC3901q.E();
        if (zG9 || objE14 == companion.a()) {
            objE14 = new z30.l() { // from class: sb0.q1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.T0(v5Var, (DeliveryPromiseUiModel) obj);
                }
            };
            interfaceC3901q.w(objE14);
        }
        z30.l lVar4 = (z30.l) objE14;
        boolean zG10 = interfaceC3901q.G(v5Var);
        Object objE15 = interfaceC3901q.E();
        if (zG10 || objE15 == companion.a()) {
            objE15 = new z30.l() { // from class: sb0.r1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.U0(v5Var, (DeliveryPromiseUiModel) obj);
                }
            };
            interfaceC3901q.w(objE15);
        }
        z30.l lVar5 = (z30.l) objE15;
        boolean zG11 = interfaceC3901q.G(v5Var);
        Object objE16 = interfaceC3901q.E();
        if (zG11 || objE16 == companion.a()) {
            objE16 = new z30.a() { // from class: sb0.s1
                @Override // z30.a
                public final Object invoke() {
                    return i3.V0(v5Var);
                }
            };
            interfaceC3901q.w(objE16);
        }
        z30.a aVar7 = (z30.a) objE16;
        boolean zG12 = interfaceC3901q.G(v5Var);
        Object objE17 = interfaceC3901q.E();
        if (zG12 || objE17 == companion.a()) {
            objE17 = new z30.l() { // from class: sb0.t1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.W0(v5Var, (String) obj);
                }
            };
            interfaceC3901q.w(objE17);
        }
        t4.x(mVarF, checkoutUiStateT0, editAddressUseCase, lVar, aVar3, lVar2, aVar4, lVar3, aVar5, aVar2, aVar6, lVar4, lVar5, aVar7, (z30.l) objE17, interfaceC3901q, 6, 0, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    private static final boolean Q1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R0(v5 v5Var, sb0.a it) {
        kotlin.jvm.internal.s.i(it, "it");
        v5Var.I0(it);
        return l30.j0.f45804a;
    }

    private static final void R1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S0(v5 v5Var) {
        v5Var.v0();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S1(v5 v5Var) {
        v5Var.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T0(v5 v5Var, DeliveryPromiseUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        v5Var.x0(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U0(v5 v5Var, DeliveryPromiseUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        v5.g0(v5Var, it, true, false, 4, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V0(v5 v5Var) {
        v5Var.S();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W0(v5 v5Var, String shopId) {
        kotlin.jvm.internal.s.i(shopId, "shopId");
        v5Var.j0(shopId);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X0(f70.o0 o0Var, v5 v5Var, DeliveryModeUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        f70.k.d(o0Var, null, null, new j(v5Var, it, null), 3, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y0(v5 v5Var) {
        v5Var.a0();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z0(v5 v5Var, DeliverySlotUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        v5Var.y0(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a1(InterfaceC3928t5 interfaceC3928t5, final C1876s1 c1876s1, final v5 v5Var, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-1852173154, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreen.<anonymous>.<anonymous>.<anonymous> (CheckoutHostScreen.kt:194)");
        }
        final DeliveryPromiseProducts deliveryPromiseProducts = t0(interfaceC3928t5).getDeliveryPromiseProducts();
        Boolean boolValueOf = Boolean.valueOf(t0(interfaceC3928t5).getGoBackToCheckout());
        boolean zX = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new k(c1876s1, interfaceC3928t5, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(boolValueOf, (z30.p) objE, interfaceC3901q, 0);
        boolean zG = interfaceC3901q.G(v5Var);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new l(v5Var, null);
            interfaceC3901q.w(objE2);
        }
        C1424e.c(null, (z30.p) objE2, interfaceC3901q, 0, 1);
        o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        List<KVOnlineOrderEntryUiModel> listC = deliveryPromiseProducts != null ? deliveryPromiseProducts.c() : null;
        if (listC == null) {
            listC = kotlin.collections.u.n();
        }
        boolean isLoading = t0(interfaceC3928t5).getIsLoading();
        boolean zG2 = interfaceC3901q.G(v5Var) | interfaceC3901q.G(c1876s1);
        Object objE3 = interfaceC3901q.E();
        if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.a() { // from class: sb0.n2
                @Override // z30.a
                public final Object invoke() {
                    return i3.b1(v5Var, c1876s1);
                }
            };
            interfaceC3901q.w(objE3);
        }
        z30.a aVar = (z30.a) objE3;
        boolean zG3 = interfaceC3901q.G(v5Var) | interfaceC3901q.G(deliveryPromiseProducts);
        Object objE4 = interfaceC3901q.E();
        if (zG3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new z30.a() { // from class: sb0.o2
                @Override // z30.a
                public final Object invoke() {
                    return i3.c1(v5Var, deliveryPromiseProducts);
                }
            };
            interfaceC3901q.w(objE4);
        }
        v7.e(mVarF, listC, isLoading, aVar, (z30.a) objE4, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b1(v5 v5Var, C1876s1 c1876s1) {
        v5Var.S();
        c1876s1.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c1(v5 v5Var, DeliveryPromiseProducts deliveryPromiseProducts) {
        List<KVOnlineOrderEntryUiModel> listA = deliveryPromiseProducts != null ? deliveryPromiseProducts.a() : null;
        if (listA == null) {
            listA = kotlin.collections.u.n();
        }
        v5Var.K0(listA);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d1(v5 v5Var, final C1851m0 c1851m0, z30.l lVar, final C1876s1 c1876s1, final InterfaceC3928t5 interfaceC3928t5, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-754855265, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreen.<anonymous>.<anonymous>.<anonymous> (CheckoutHostScreen.kt:227)");
        }
        interfaceC3901q.Y(-1614864554);
        z8.b bVar = z8.b.f92029a;
        int i12 = z8.b.f92031c;
        androidx.view.g1 g1VarC = bVar.c(interfaceC3901q, i12);
        if (g1VarC == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        androidx.view.d1 d1VarB = dk0.b.b(kotlin.jvm.internal.o0.c(e7.class), g1VarC.getViewModelStore(), null, dk0.a.a(g1VarC), null, ij0.f.i(interfaceC3901q, 0), null);
        interfaceC3901q.R();
        final e7 e7Var = (e7) d1VarB;
        interfaceC3901q.Y(-1614864554);
        androidx.view.g1 g1VarC2 = bVar.c(interfaceC3901q, i12);
        if (g1VarC2 == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        androidx.view.d1 d1VarB2 = dk0.b.b(kotlin.jvm.internal.o0.c(he0.o0.class), g1VarC2.getViewModelStore(), null, dk0.a.a(g1VarC2), null, ij0.f.i(interfaceC3901q, 0), null);
        interfaceC3901q.R();
        final he0.o0 o0Var = (he0.o0) d1VarB2;
        final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(e7Var.B(), null, null, null, interfaceC3901q, 0, 7);
        InterfaceC3928t5 interfaceC3928t5B = v8.a.b(o0Var.K(), new WishListUiState(null, false, false, null, 0, 0, 63, null), null, null, null, interfaceC3901q, 0, 14);
        boolean zE0 = v5Var.E0();
        final InterfaceC3848i2<Boolean> interfaceC3848i2D = k00.d.d(null, interfaceC3901q, 0, 1);
        KVCartUiModel cartState = e1(interfaceC3928t5C).getCartState();
        boolean zX = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(e7Var) | interfaceC3901q.b(zE0);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new m(e7Var, zE0, interfaceC3928t5C, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(cartState, (z30.p) objE, interfaceC3901q, 0);
        Boolean goBack = e1(interfaceC3928t5C).getGoBack();
        boolean zX2 = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(e7Var) | interfaceC3901q.G(c1851m0);
        Object objE2 = interfaceC3901q.E();
        if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new n(e7Var, c1851m0, interfaceC3928t5C, null);
            interfaceC3901q.w(objE2);
        }
        C3833g1.f(goBack, (z30.p) objE2, interfaceC3901q, 0);
        l30.j0 j0Var = l30.j0.f45804a;
        boolean zG = interfaceC3901q.G(e7Var);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.l() { // from class: sb0.e1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.l1(e7Var, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE3);
        }
        C3833g1.c(j0Var, (z30.l) objE3, interfaceC3901q, 6);
        boolean zG2 = interfaceC3901q.G(v5Var);
        Object objE4 = interfaceC3901q.E();
        if (zG2 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new o(v5Var, null);
            interfaceC3901q.w(objE4);
        }
        C1424e.c(null, (z30.p) objE4, interfaceC3901q, 0, 1);
        o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        MissingOffersUiState missingOffersUiStateE1 = e1(interfaceC3928t5C);
        WishListUiState wishListUiStateF1 = f1(interfaceC3928t5B);
        boolean zG3 = interfaceC3901q.G(e7Var);
        Object objE5 = interfaceC3901q.E();
        if (zG3 || objE5 == InterfaceC3901q.INSTANCE.a()) {
            objE5 = new p(e7Var);
            interfaceC3901q.w(objE5);
        }
        g40.g gVar = (g40.g) objE5;
        boolean zG4 = interfaceC3901q.G(e7Var);
        Object objE6 = interfaceC3901q.E();
        if (zG4 || objE6 == InterfaceC3901q.INSTANCE.a()) {
            objE6 = new q(e7Var);
            interfaceC3901q.w(objE6);
        }
        g40.g gVar2 = (g40.g) objE6;
        boolean zG5 = interfaceC3901q.G(e7Var);
        Object objE7 = interfaceC3901q.E();
        if (zG5 || objE7 == InterfaceC3901q.INSTANCE.a()) {
            objE7 = new z30.q() { // from class: sb0.f1
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return i3.m1(e7Var, (KVOnlineOrderEntryUiModel) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            };
            interfaceC3901q.w(objE7);
        }
        z30.q qVar = (z30.q) objE7;
        boolean zG6 = interfaceC3901q.G(e7Var) | interfaceC3901q.X(interfaceC3848i2D);
        Object objE8 = interfaceC3901q.E();
        if (zG6 || objE8 == InterfaceC3901q.INSTANCE.a()) {
            objE8 = new z30.p() { // from class: sb0.g1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i3.g1(e7Var, interfaceC3848i2D, (KVOnlineOrderEntryUiModel) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3901q.w(objE8);
        }
        z30.p pVar = (z30.p) objE8;
        z30.a aVar = (z30.a) gVar;
        boolean zG7 = interfaceC3901q.G(o0Var);
        Object objE9 = interfaceC3901q.E();
        if (zG7 || objE9 == InterfaceC3901q.INSTANCE.a()) {
            objE9 = new z30.l() { // from class: sb0.h1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.h1(o0Var, (KVOnlineOrderEntryUiModel) obj);
                }
            };
            interfaceC3901q.w(objE9);
        }
        z30.l lVar2 = (z30.l) objE9;
        boolean zX3 = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(c1876s1) | interfaceC3901q.G(c1851m0);
        Object objE10 = interfaceC3901q.E();
        if (zX3 || objE10 == InterfaceC3901q.INSTANCE.a()) {
            objE10 = new z30.a() { // from class: sb0.i1
                @Override // z30.a
                public final Object invoke() {
                    return i3.i1(c1876s1, c1851m0, interfaceC3928t5C);
                }
            };
            interfaceC3901q.w(objE10);
        }
        z30.a aVar2 = (z30.a) objE10;
        boolean zG8 = interfaceC3901q.G(c1876s1) | interfaceC3901q.X(interfaceC3928t5);
        Object objE11 = interfaceC3901q.E();
        if (zG8 || objE11 == InterfaceC3901q.INSTANCE.a()) {
            objE11 = new z30.a() { // from class: sb0.j1
                @Override // z30.a
                public final Object invoke() {
                    return i3.j1(c1876s1, interfaceC3928t5);
                }
            };
            interfaceC3901q.w(objE11);
        }
        v3.l(mVarF, missingOffersUiStateE1, wishListUiStateF1, zE0, qVar, pVar, aVar, lVar2, lVar, aVar2, (z30.a) objE11, (z30.a) gVar2, interfaceC3901q, 6, 0, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MissingOffersUiState e1(InterfaceC3928t5<MissingOffersUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final WishListUiState f1(InterfaceC3928t5<WishListUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g1(e7 e7Var, InterfaceC3848i2 interfaceC3848i2, KVOnlineOrderEntryUiModel entry, int i11) {
        kotlin.jvm.internal.s.i(entry, "entry");
        e7Var.A(entry, i11, k1(interfaceC3848i2));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h1(he0.o0 o0Var, KVOnlineOrderEntryUiModel entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        o0Var.L(entry);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i1(C1876s1 c1876s1, C1851m0 c1851m0, InterfaceC3928t5 interfaceC3928t5) {
        if (e1(interfaceC3928t5).getShowSkipButton()) {
            c1876s1.V();
        } else {
            C1851m0.T(c1851m0, "CHECKOUT", C1886v1.a.l(new C1886v1.a(), "CHECKOUT", true, false, 4, null).a(), null, 4, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j1(C1876s1 c1876s1, InterfaceC3928t5 interfaceC3928t5) {
        C1851m0.T(c1876s1, "PAYMENT/" + t0(interfaceC3928t5).getSelectedType().getCode(), null, null, 6, null);
        return l30.j0.f45804a;
    }

    private static final boolean k1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 l1(e7 e7Var, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        return new i0(e7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m1(e7 e7Var, KVOnlineOrderEntryUiModel entry, int i11, int i12) {
        kotlin.jvm.internal.s.i(entry, "entry");
        e7Var.F(i11, entry, i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n1(C1803a0 navArgument) {
        kotlin.jvm.internal.s.i(navArgument, "$this$navArgument");
        navArgument.d(AbstractC1895y1.f25285q);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o1(final v5 v5Var, final C1876s1 c1876s1, final InterfaceC3928t5 interfaceC3928t5, z30.l lVar, InterfaceC2205g composable, final C1815d0 navBackStackEntry, InterfaceC3901q interfaceC3901q, int i11) {
        final fd0.t2 t2Var;
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(navBackStackEntry, "navBackStackEntry");
        if (C3804c0.m()) {
            C3804c0.q(342462624, i11, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreen.<anonymous>.<anonymous>.<anonymous> (CheckoutHostScreen.kt:317)");
        }
        interfaceC3901q.Y(-1614864554);
        androidx.view.g1 g1VarC = z8.b.f92029a.c(interfaceC3901q, z8.b.f92031c);
        if (g1VarC == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        androidx.view.d1 d1VarB = dk0.b.b(kotlin.jvm.internal.o0.c(fd0.t2.class), g1VarC.getViewModelStore(), null, dk0.a.a(g1VarC), null, ij0.f.i(interfaceC3901q, 0), null);
        interfaceC3901q.R();
        final fd0.t2 t2Var2 = (fd0.t2) d1VarB;
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3833g1.j(p30.i.f60821a, interfaceC3901q);
            interfaceC3901q.w(objE);
        }
        final f70.o0 o0Var = (f70.o0) objE;
        interfaceC3901q.Y(-1168520582);
        xj0.a aVarI = ij0.f.i(interfaceC3901q, 0);
        interfaceC3901q.Y(-1633490746);
        boolean zX = interfaceC3901q.X(null) | interfaceC3901q.X(aVarI);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == companion.a()) {
            objE2 = xj0.a.c(aVarI, kotlin.jvm.internal.o0.c(fd0.c.class), null, null, 4, null);
            interfaceC3901q.w(objE2);
        }
        interfaceC3901q.R();
        interfaceC3901q.R();
        fd0.c cVar = (fd0.c) objE2;
        InterfaceC3928t5 interfaceC3928t5C = v8.a.c(t2Var2.b0(), null, null, null, interfaceC3901q, 0, 7);
        InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(cVar.j(), null, null, null, interfaceC3901q, 0, 7);
        l30.j0 j0Var = l30.j0.f45804a;
        boolean zG = interfaceC3901q.G(t2Var2) | interfaceC3901q.G(navBackStackEntry);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == companion.a()) {
            objE3 = new r(t2Var2, navBackStackEntry, null);
            interfaceC3901q.w(objE3);
        }
        C3833g1.f(j0Var, (z30.p) objE3, interfaceC3901q, 6);
        boolean zG2 = interfaceC3901q.G(t2Var2);
        Object objE4 = interfaceC3901q.E();
        if (zG2 || objE4 == companion.a()) {
            objE4 = new z30.l() { // from class: sb0.u1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.F1(t2Var2, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE4);
        }
        C3833g1.c(j0Var, (z30.l) objE4, interfaceC3901q, 6);
        Boolean boolValueOf = Boolean.valueOf(p1(interfaceC3928t5C).getStartPayment());
        boolean zX2 = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(o0Var) | interfaceC3901q.G(cVar);
        Object objE5 = interfaceC3901q.E();
        if (zX2 || objE5 == companion.a()) {
            objE5 = new t(o0Var, interfaceC3928t5C, cVar, null);
            interfaceC3901q.w(objE5);
        }
        C3833g1.f(boolValueOf, (z30.p) objE5, interfaceC3901q, 0);
        Boolean boolValueOf2 = Boolean.valueOf(p1(interfaceC3928t5C).getGoToOrderConfirmation());
        boolean zX3 = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(v5Var) | interfaceC3901q.G(c1876s1);
        Object objE6 = interfaceC3901q.E();
        if (zX3 || objE6 == companion.a()) {
            objE6 = new u(v5Var, c1876s1, interfaceC3928t5C, null);
            interfaceC3901q.w(objE6);
        }
        C3833g1.f(boolValueOf2, (z30.p) objE6, interfaceC3901q, 0);
        eg.n nVarQ1 = q1(interfaceC3928t5C2);
        boolean zX4 = interfaceC3901q.X(interfaceC3928t5C2) | interfaceC3901q.G(t2Var2);
        Object objE7 = interfaceC3901q.E();
        if (zX4 || objE7 == companion.a()) {
            objE7 = new v(t2Var2, interfaceC3928t5C2, null);
            interfaceC3901q.w(objE7);
        }
        C3833g1.f(nVarQ1, (z30.p) objE7, interfaceC3901q, 0);
        boolean zG3 = interfaceC3901q.G(v5Var);
        Object objE8 = interfaceC3901q.E();
        if (zG3 || objE8 == companion.a()) {
            objE8 = new w(v5Var, null);
            interfaceC3901q.w(objE8);
        }
        C1424e.c(null, (z30.p) objE8, interfaceC3901q, 0, 1);
        o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        PaymentUiState paymentUiStateP1 = p1(interfaceC3928t5C);
        boolean zG4 = interfaceC3901q.G(t2Var2);
        Object objE9 = interfaceC3901q.E();
        if (zG4 || objE9 == companion.a()) {
            objE9 = new x(t2Var2);
            interfaceC3901q.w(objE9);
        }
        g40.g gVar = (g40.g) objE9;
        boolean zG5 = interfaceC3901q.G(c1876s1);
        Object objE10 = interfaceC3901q.E();
        if (zG5 || objE10 == companion.a()) {
            objE10 = new z30.a() { // from class: sb0.b2
                @Override // z30.a
                public final Object invoke() {
                    return i3.G1(c1876s1);
                }
            };
            interfaceC3901q.w(objE10);
        }
        z30.a aVar = (z30.a) objE10;
        boolean zG6 = interfaceC3901q.G(c1876s1) | interfaceC3901q.G(navBackStackEntry);
        Object objE11 = interfaceC3901q.E();
        if (zG6 || objE11 == companion.a()) {
            objE11 = new z30.a() { // from class: sb0.c2
                @Override // z30.a
                public final Object invoke() {
                    return i3.r1(c1876s1, navBackStackEntry);
                }
            };
            interfaceC3901q.w(objE11);
        }
        z30.a aVar2 = (z30.a) objE11;
        z30.l lVar2 = (z30.l) gVar;
        boolean zG7 = interfaceC3901q.G(t2Var2);
        Object objE12 = interfaceC3901q.E();
        if (zG7 || objE12 == companion.a()) {
            objE12 = new z30.l() { // from class: sb0.d2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.s1(t2Var2, (PaymentModeUiModel) obj);
                }
            };
            interfaceC3901q.w(objE12);
        }
        z30.l lVar3 = (z30.l) objE12;
        boolean zG8 = interfaceC3901q.G(t2Var2);
        Object objE13 = interfaceC3901q.E();
        if (zG8 || objE13 == companion.a()) {
            objE13 = new z30.p() { // from class: sb0.e2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i3.t1(t2Var2, (fd0.g0) obj, ((Boolean) obj2).booleanValue());
                }
            };
            interfaceC3901q.w(objE13);
        }
        z30.p pVar = (z30.p) objE13;
        boolean zG9 = interfaceC3901q.G(t2Var2);
        Object objE14 = interfaceC3901q.E();
        if (zG9 || objE14 == companion.a()) {
            objE14 = new z30.l() { // from class: sb0.f2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.u1(t2Var2, (fd0.g0) obj);
                }
            };
            interfaceC3901q.w(objE14);
        }
        z30.l lVar4 = (z30.l) objE14;
        boolean zG10 = interfaceC3901q.G(t2Var2);
        Object objE15 = interfaceC3901q.E();
        if (zG10 || objE15 == companion.a()) {
            objE15 = new z30.l() { // from class: sb0.g2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.v1(t2Var2, (String) obj);
                }
            };
            interfaceC3901q.w(objE15);
        }
        z30.l lVar5 = (z30.l) objE15;
        boolean zG11 = interfaceC3901q.G(t2Var2);
        Object objE16 = interfaceC3901q.E();
        if (zG11 || objE16 == companion.a()) {
            objE16 = new z30.l() { // from class: sb0.h2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.w1(t2Var2, (GiftCard) obj);
                }
            };
            interfaceC3901q.w(objE16);
        }
        z30.l lVar6 = (z30.l) objE16;
        boolean zG12 = interfaceC3901q.G(t2Var2);
        Object objE17 = interfaceC3901q.E();
        if (zG12 || objE17 == companion.a()) {
            objE17 = new z30.l() { // from class: sb0.i2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.x1(t2Var2, (GiftCard) obj);
                }
            };
            interfaceC3901q.w(objE17);
        }
        z30.l lVar7 = (z30.l) objE17;
        boolean zG13 = interfaceC3901q.G(o0Var) | interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.G(v5Var) | interfaceC3901q.G(t2Var2) | interfaceC3901q.G(c1876s1);
        Object objE18 = interfaceC3901q.E();
        if (zG13 || objE18 == companion.a()) {
            t2Var = t2Var2;
            objE18 = new z30.a() { // from class: sb0.k2
                @Override // z30.a
                public final Object invoke() {
                    return i3.y1(o0Var, v5Var, t2Var, interfaceC3928t5, c1876s1);
                }
            };
            interfaceC3901q.w(objE18);
        } else {
            t2Var = t2Var2;
        }
        z30.a aVar3 = (z30.a) objE18;
        boolean zG14 = interfaceC3901q.G(t2Var);
        Object objE19 = interfaceC3901q.E();
        if (zG14 || objE19 == companion.a()) {
            objE19 = new z30.a() { // from class: sb0.v1
                @Override // z30.a
                public final Object invoke() {
                    return i3.z1(t2Var);
                }
            };
            interfaceC3901q.w(objE19);
        }
        z30.a aVar4 = (z30.a) objE19;
        boolean zG15 = interfaceC3901q.G(c1876s1);
        Object objE20 = interfaceC3901q.E();
        if (zG15 || objE20 == companion.a()) {
            objE20 = new z30.a() { // from class: sb0.w1
                @Override // z30.a
                public final Object invoke() {
                    return i3.A1(c1876s1);
                }
            };
            interfaceC3901q.w(objE20);
        }
        z30.a aVar5 = (z30.a) objE20;
        boolean zG16 = interfaceC3901q.G(t2Var);
        Object objE21 = interfaceC3901q.E();
        if (zG16 || objE21 == companion.a()) {
            objE21 = new z30.a() { // from class: sb0.x1
                @Override // z30.a
                public final Object invoke() {
                    return i3.B1(t2Var);
                }
            };
            interfaceC3901q.w(objE21);
        }
        z30.a aVar6 = (z30.a) objE21;
        boolean zG17 = interfaceC3901q.G(t2Var);
        Object objE22 = interfaceC3901q.E();
        if (zG17 || objE22 == companion.a()) {
            objE22 = new z30.a() { // from class: sb0.z1
                @Override // z30.a
                public final Object invoke() {
                    return i3.C1(t2Var);
                }
            };
            interfaceC3901q.w(objE22);
        }
        z30.a aVar7 = (z30.a) objE22;
        boolean zG18 = interfaceC3901q.G(v5Var);
        Object objE23 = interfaceC3901q.E();
        if (zG18 || objE23 == companion.a()) {
            objE23 = new z30.l() { // from class: sb0.a2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i3.D1(v5Var, (String) obj);
                }
            };
            interfaceC3901q.w(objE23);
        }
        fd0.m2.R(mVarF, paymentUiStateP1, aVar, aVar2, lVar2, lVar3, pVar, lVar4, lVar5, lVar6, lVar7, aVar3, aVar4, aVar5, aVar6, aVar7, (z30.l) objE23, lVar, interfaceC3901q, 6, 0, 0);
        CheckoutSession checkoutSessionE1 = E1(C3837g5.a(cVar.f(), null, null, interfaceC3901q, 48, 2));
        if (checkoutSessionE1 == null) {
            interfaceC3901q.Y(1761503222);
        } else {
            interfaceC3901q.Y(1761503223);
            lk0.a.INSTANCE.a("AdyenPaymentComposable", new Object[0]);
            fd0.e.b(checkoutSessionE1, cVar.l(), cVar.g(), interfaceC3901q, 0);
        }
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentUiState p1(InterfaceC3928t5<PaymentUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final eg.n q1(InterfaceC3928t5<? extends eg.n> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [z30.a] */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void r0(o4.m mVar, final C1851m0 appNavController, final C1851m0 cartNavController, final z30.a<l30.j0> onClose, final z30.a<l30.j0> onOrderConfirmationClose, final z30.l<? super String, l30.j0> onMissingPromotionClick, final z30.a<l30.j0> onOpenCustomerService, final z30.a<l30.j0> onBenefitsClick, final z30.a<l30.j0> onMedGuideClick, z30.l<? super String, l30.j0> lVar, final z30.a<l30.j0> onCartEmptied, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13) {
        o4.m mVar2;
        int i14;
        z30.l<? super String, l30.j0> lVar2;
        int i15;
        int i16;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        final z30.l<? super String, l30.j0> lVar3;
        String strName;
        Object obj;
        InterfaceC3901q interfaceC3901q3;
        int i17;
        int i18;
        final C1876s1 c1876s1;
        final v5 v5Var;
        InterfaceC3928t5 interfaceC3928t5;
        InterfaceC3830f5 interfaceC3830f5;
        final v5 v5Var2;
        InterfaceC3928t5 interfaceC3928t52;
        ?? r33;
        kotlin.jvm.internal.s.i(appNavController, "appNavController");
        kotlin.jvm.internal.s.i(cartNavController, "cartNavController");
        kotlin.jvm.internal.s.i(onClose, "onClose");
        kotlin.jvm.internal.s.i(onOrderConfirmationClose, "onOrderConfirmationClose");
        kotlin.jvm.internal.s.i(onMissingPromotionClick, "onMissingPromotionClick");
        kotlin.jvm.internal.s.i(onOpenCustomerService, "onOpenCustomerService");
        kotlin.jvm.internal.s.i(onBenefitsClick, "onBenefitsClick");
        kotlin.jvm.internal.s.i(onMedGuideClick, "onMedGuideClick");
        kotlin.jvm.internal.s.i(onCartEmptied, "onCartEmptied");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(679210840);
        int i19 = i13 & 1;
        if (i19 != 0) {
            i14 = i11 | 6;
            mVar2 = mVar;
        } else {
            mVar2 = mVar;
            if ((i11 & 6) == 0) {
                i14 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
            } else {
                i14 = i11;
            }
        }
        if ((i11 & 48) == 0) {
            i14 |= interfaceC3901qJ.G(appNavController) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i14 |= interfaceC3901qJ.G(cartNavController) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= interfaceC3901qJ.G(onClose) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i14 |= interfaceC3901qJ.G(onOrderConfirmationClose) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onMissingPromotionClick) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onOpenCustomerService) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onBenefitsClick) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onMedGuideClick) ? 67108864 : 33554432;
        }
        int i21 = i13 & 512;
        if (i21 != 0) {
            i14 |= 805306368;
            lVar2 = lVar;
        } else {
            lVar2 = lVar;
            if ((i11 & 805306368) == 0) {
                i14 |= interfaceC3901qJ.G(lVar2) ? 536870912 : 268435456;
            }
        }
        int i22 = i14;
        if ((i12 & 6) == 0) {
            i15 = i21;
            i16 = i12 | (interfaceC3901qJ.G(onCartEmptied) ? 4 : 2);
        } else {
            i15 = i21;
            i16 = i12;
        }
        if (interfaceC3901qJ.q(((i22 & 306783379) == 306783378 && (i16 & 3) == 2) ? false : true, i22 & 1)) {
            o4.m mVar4 = i19 != 0 ? o4.m.INSTANCE : mVar2;
            if (i15 != 0) {
                Object objE = interfaceC3901qJ.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: sb0.r0
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return i3.s0((String) obj2);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                lVar3 = (z30.l) objE;
            } else {
                lVar3 = lVar2;
            }
            if (C3804c0.m()) {
                C3804c0.q(679210840, i22, i16, "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreen (CheckoutHostScreen.kt:87)");
            }
            C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1614864554);
            androidx.view.g1 g1VarC = z8.b.f92029a.c(interfaceC3901qJ, z8.b.f92031c);
            if (g1VarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            androidx.view.d1 d1VarB = dk0.b.b(kotlin.jvm.internal.o0.c(v5.class), g1VarC.getViewModelStore(), null, dk0.a.a(g1VarC), null, ij0.f.i(interfaceC3901qJ, 0), null);
            interfaceC3901qJ.R();
            final v5 v5Var3 = (v5) d1VarB;
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(v5Var3.o0(), null, null, null, interfaceC3901qJ, 0, 7);
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE2 == companion.a()) {
                objE2 = new h0(true);
                interfaceC3901qJ.w(objE2);
            }
            sb0.z destination = t0(interfaceC3928t5C).getDestination();
            if (destination == null || (strName = destination.name()) == null) {
                strName = "CHECKOUT_PAGE";
            }
            String str = strName;
            boolean zG = ((i16 & 14) == 4) | interfaceC3901qJ.G(v5Var3) | ((i22 & 7168) == 2048) | interfaceC3901qJ.X(interfaceC3928t5C) | interfaceC3901qJ.G(c1876s1B) | interfaceC3901qJ.G(cartNavController) | ((458752 & i22) == 131072) | ((1879048192 & i22) == 536870912) | ((57344 & i22) == 16384) | interfaceC3901qJ.G(appNavController) | ((29360128 & i22) == 8388608) | ((3670016 & i22) == 1048576);
            Object objE3 = interfaceC3901qJ.E();
            if (zG || objE3 == companion.a()) {
                interfaceC3901q3 = interfaceC3901qJ;
                i17 = i22;
                i18 = 2;
                c1876s1 = c1876s1B;
                obj = new z30.l() { // from class: sb0.c1
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return i3.O0(v5Var3, onClose, interfaceC3928t5C, c1876s1, onCartEmptied, cartNavController, onMissingPromotionClick, lVar3, onOrderConfirmationClose, appNavController, onBenefitsClick, onOpenCustomerService, (C1864p1) obj2);
                    }
                };
                v5Var = v5Var3;
                interfaceC3928t5 = interfaceC3928t5C;
                lVar2 = lVar3;
                interfaceC3901q3.w(obj);
            } else {
                interfaceC3928t5 = interfaceC3928t5C;
                lVar2 = lVar3;
                interfaceC3901q3 = interfaceC3901qJ;
                obj = objE3;
                i17 = i22;
                i18 = 2;
                v5Var = v5Var3;
                c1876s1 = c1876s1B;
            }
            InterfaceC3901q interfaceC3901q4 = interfaceC3901q3;
            o4.m mVar5 = mVar4;
            g9.f(c1876s1, str, mVar5, null, null, null, null, null, null, (z30.l) obj, interfaceC3901q4, (i17 << 6) & 896, 504);
            interfaceC3901q2 = interfaceC3901q4;
            UIError error = t0(interfaceC3928t5).getError();
            if (error == null) {
                interfaceC3901q2.Y(796159613);
                interfaceC3901q2.R();
                interfaceC3830f5 = null;
            } else {
                interfaceC3901q2.Y(796159614);
                int i23 = k0.f67877b[error.getPresentation().ordinal()];
                if (i23 == 1 || i23 == i18) {
                    interfaceC3901q2.Y(450877539);
                    fa0.a cause = error.getCause();
                    kotlin.jvm.internal.s.g(cause, "null cannot be cast to non-null type nl.kruidvat.customer.app.model.error.AppException.ApiError");
                    String errorMessage = ((a.C0403a) cause).getErrorMessage();
                    boolean zG2 = interfaceC3901q2.G(v5Var);
                    Object objE4 = interfaceC3901q2.E();
                    if (zG2 || objE4 == companion.a()) {
                        objE4 = new a0(v5Var);
                        interfaceC3901q2.w(objE4);
                    }
                    interfaceC3830f5 = null;
                    C3158t6.v(null, "Error", errorMessage, "Ok", false, (z30.a) ((g40.g) objE4), interfaceC3901q2, 3120, 17);
                    interfaceC3901q2.R();
                    l30.j0 j0Var = l30.j0.f45804a;
                } else {
                    if (i23 != 3) {
                        interfaceC3901q2.Y(-1786573680);
                        interfaceC3901q2.R();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3901q2.Y(451234442);
                    m.Companion companion2 = o4.m.INSTANCE;
                    o4.m mVarF = t2.x3.f(companion2, 0.0f, 1, null);
                    e.Companion companion3 = o4.e.INSTANCE;
                    InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), false);
                    int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                    InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                    o4.m mVarE = o4.k.e(interfaceC3901q2, mVarF);
                    g.Companion companion4 = n5.g.INSTANCE;
                    z30.a<n5.g> aVarB = companion4.b();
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
                    C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion4.d());
                    C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
                    C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
                    C3970z5.g(interfaceC3901qC, companion4.a());
                    C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
                    t2.y yVar = t2.y.f70889a;
                    Errors errors = error.getErrors();
                    String message = errors != null ? errors.getMessage() : null;
                    boolean zG3 = interfaceC3901q2.G(v5Var);
                    Object objE5 = interfaceC3901q2.E();
                    if (zG3 || objE5 == companion.a()) {
                        objE5 = new b0(v5Var);
                        interfaceC3901q2.w(objE5);
                    }
                    eg.u(yVar.j(t2.x3.C(t2.x3.h(companion2, 0.0f, 1, null), null, false, 3, null), companion3.m()), message, true, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) ((g40.g) objE5), interfaceC3901q2, 384, 504);
                    interfaceC3901q2.y();
                    interfaceC3901q2.R();
                    l30.j0 j0Var2 = l30.j0.f45804a;
                    interfaceC3830f5 = null;
                }
                interfaceC3901q2.R();
            }
            if (t0(interfaceC3928t5).f() != null) {
                interfaceC3901q2.Y(797346852);
                Object objE6 = interfaceC3901q2.E();
                if (objE6 == companion.a()) {
                    objE6 = new z30.l() { // from class: sb0.n1
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(i3.P1((EnumC3523u7) obj2));
                        }
                    };
                    interfaceC3901q2.w(objE6);
                }
                final C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE6, interfaceC3901q2, 54, 0);
                Object objE7 = interfaceC3901q2.E();
                if (objE7 == companion.a()) {
                    objE7 = C3886n5.e(Boolean.FALSE, interfaceC3830f5, 2, interfaceC3830f5);
                    interfaceC3901q2.w(objE7);
                }
                final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE7;
                Object objE8 = interfaceC3901q2.E();
                if (objE8 == companion.a()) {
                    objE8 = C3833g1.j(p30.i.f60821a, interfaceC3901q2);
                    interfaceC3901q2.w(objE8);
                }
                final f70.o0 o0Var = (f70.o0) objE8;
                long jC = ce0.a.c();
                if (Q1(interfaceC3848i2)) {
                    interfaceC3901q2.Y(797677157);
                    boolean zG4 = interfaceC3901q2.G(v5Var);
                    Object objE9 = interfaceC3901q2.E();
                    if (zG4 || objE9 == companion.a()) {
                        objE9 = new z30.a() { // from class: sb0.y1
                            @Override // z30.a
                            public final Object invoke() {
                                return i3.S1(v5Var);
                            }
                        };
                        interfaceC3901q2.w(objE9);
                    }
                    interfaceC3901q2.R();
                    r33 = (z30.a) objE9;
                } else {
                    interfaceC3901q2.Y(797750533);
                    interfaceC3901q2.R();
                    r33 = interfaceC3830f5;
                }
                z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901q2, 6);
                boolean zG5 = interfaceC3901q2.G(o0Var) | interfaceC3901q2.X(c3493s7T) | interfaceC3901q2.G(v5Var);
                Object objE10 = interfaceC3901q2.E();
                if (zG5 || objE10 == companion.a()) {
                    objE10 = new z30.a() { // from class: sb0.j2
                        @Override // z30.a
                        public final Object invoke() {
                            return i3.u0(o0Var, v5Var, c3493s7T);
                        }
                    };
                    interfaceC3901q2.w(objE10);
                }
                z30.a aVar = (z30.a) objE10;
                final v5 v5Var4 = v5Var;
                final InterfaceC3928t5 interfaceC3928t53 = interfaceC3928t5;
                z30.r rVar = new z30.r() { // from class: sb0.u2
                    @Override // z30.r
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                        return i3.v0(interfaceC3928t53, v5Var4, o0Var, c3493s7T, onMedGuideClick, interfaceC3848i2, (o4.m) obj2, (z30.a) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                    }
                };
                interfaceC3928t52 = interfaceC3928t53;
                v5Var2 = v5Var4;
                a9.p(null, c3493s7T, cVarC, null, jC, 0L, null, null, 0L, 0.0f, false, 0.0f, true, null, r33, aVar, null, null, null, null, h4.m.e(760665253, true, rVar, interfaceC3901q2, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 24576, 384, 6, 995305);
            } else {
                v5Var2 = v5Var;
                interfaceC3928t52 = interfaceC3928t5;
                interfaceC3901q2.Y(775452234);
            }
            interfaceC3901q2.R();
            if (t0(interfaceC3928t52).getShopDetail() != null) {
                interfaceC3901q2.Y(802795908);
                MarketplaceSellerInfoUiModel shopDetail = t0(interfaceC3928t52).getShopDetail();
                boolean zG6 = interfaceC3901q2.G(v5Var2);
                Object objE11 = interfaceC3901q2.E();
                if (zG6 || objE11 == companion.a()) {
                    objE11 = new z30.a() { // from class: sb0.e3
                        @Override // z30.a
                        public final Object invoke() {
                            return i3.M0(v5Var2);
                        }
                    };
                    interfaceC3901q2.w(objE11);
                }
                rc0.g.i(shopDetail, (z30.a) objE11, interfaceC3901q2, 0);
            } else {
                interfaceC3901q2.Y(775452234);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        final z30.l<? super String, l30.j0> lVar4 = lVar2;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.f3
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return i3.N0(mVar3, appNavController, cartNavController, onClose, onOrderConfirmationClose, onMissingPromotionClick, onOpenCustomerService, onBenefitsClick, onMedGuideClick, lVar4, onCartEmptied, i11, i12, i13, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r1(C1876s1 c1876s1, C1815d0 c1815d0) {
        String destination = sb0.z.CHECKOUT_PAGE.getDestination();
        C1886v1.a aVar = new C1886v1.a();
        Bundle bundleB = c1815d0.b();
        C1851m0.T(c1876s1, destination, C1886v1.a.l(aVar, "PAYMENT/" + (bundleB != null ? bundleB.getString("checkoutType") : null), true, false, 4, null).a(), null, 4, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s0(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s1(fd0.t2 t2Var, PaymentModeUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        t2Var.e0(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CheckoutUiState t0(InterfaceC3928t5<CheckoutUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t1(fd0.t2 t2Var, fd0.g0 consent, boolean z11) {
        kotlin.jvm.internal.s.i(consent, "consent");
        t2Var.h0(consent, Boolean.valueOf(z11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u0(f70.o0 o0Var, v5 v5Var, C3493s7 c3493s7) {
        f70.k.d(o0Var, null, null, new c0(c3493s7, null), 3, null);
        v5Var.R();
        v5Var.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u1(fd0.t2 t2Var, fd0.g0 consent) {
        kotlin.jvm.internal.s.i(consent, "consent");
        fd0.t2.i0(t2Var, consent, null, 2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v0(final InterfaceC3928t5 interfaceC3928t5, final v5 v5Var, final f70.o0 o0Var, final C3493s7 c3493s7, final z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, o4.m modifier, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        final C1876s1 c1876s1;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(760665253, i12, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutHostScreen.<anonymous> (CheckoutHostScreen.kt:572)");
            }
            final C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901q, 0);
            StoreStockUiModel storeDetail = t0(interfaceC3928t5).getStoreDetail();
            boolean zX = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.G(c1876s1B);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new d0(interfaceC3928t5, c1876s1B, null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(storeDetail, (z30.p) objE, interfaceC3901q, 0);
            boolean zG = interfaceC3901q.G(c1876s1B);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: sb0.x0
                    @Override // z30.a
                    public final Object invoke() {
                        return i3.w0(c1876s1B);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            d0.d.a(false, (z30.a) objE2, interfaceC3901q, 0, 1);
            Object objE3 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE3 == companion.a()) {
                objE3 = new z30.l() { // from class: sb0.y0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i3.x0((InterfaceC2211i) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z30.l lVar = (z30.l) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = new z30.l() { // from class: sb0.z0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i3.y0((InterfaceC2211i) obj);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            z30.l lVar2 = (z30.l) objE4;
            Object objE5 = interfaceC3901q.E();
            if (objE5 == companion.a()) {
                objE5 = new z30.l() { // from class: sb0.a1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i3.z0((InterfaceC2211i) obj);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            z30.l lVar3 = (z30.l) objE5;
            Object objE6 = interfaceC3901q.E();
            if (objE6 == companion.a()) {
                objE6 = new z30.l() { // from class: sb0.b1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i3.A0((InterfaceC2211i) obj);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            z30.l lVar4 = (z30.l) objE6;
            boolean zX2 = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.G(v5Var) | interfaceC3901q.G(c1876s1B) | interfaceC3901q.G(o0Var) | interfaceC3901q.X(c3493s7) | interfaceC3901q.X(aVar);
            Object objE7 = interfaceC3901q.E();
            if (zX2 || objE7 == companion.a()) {
                c1876s1 = c1876s1B;
                Object obj = new z30.l() { // from class: sb0.d1
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return i3.B0(v5Var, interfaceC3928t5, interfaceC3848i2, c1876s1, o0Var, c3493s7, aVar, (C1864p1) obj2);
                    }
                };
                interfaceC3901q.w(obj);
                objE7 = obj;
            } else {
                c1876s1 = c1876s1B;
            }
            g9.s0.v(c1876s1, "STORES_LIST", modifier, null, null, lVar, lVar2, lVar3, lVar4, null, (z30.l) objE7, interfaceC3901q, ((i12 << 6) & 896) | 115015680, 0, 536);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v1(fd0.t2 t2Var, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        t2Var.W(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w0(C1876s1 c1876s1) {
        c1876s1.U();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w1(fd0.t2 t2Var, GiftCard it) {
        kotlin.jvm.internal.s.i(it, "it");
        t2Var.N(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2194c0 x0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return InterfaceC2211i.f(NavHost, InterfaceC2211i.a.INSTANCE.c(), i2.l.l(200, 0, i2.g0.e(), 2, null), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x1(fd0.t2 t2Var, GiftCard it) {
        kotlin.jvm.internal.s.i(it, "it");
        t2Var.d0(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2200e0 y0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return C2188a0.q(i2.l.l(200, 0, i2.g0.e(), 2, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y1(f70.o0 o0Var, v5 v5Var, fd0.t2 t2Var, InterfaceC3928t5 interfaceC3928t5, C1876s1 c1876s1) {
        f70.k.d(o0Var, f70.e1.b(), null, new s(v5Var, t2Var, interfaceC3928t5, c1876s1, null), 2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2194c0 z0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return C2188a0.o(i2.l.l(200, 0, i2.g0.e(), 2, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z1(fd0.t2 t2Var) {
        t2Var.R();
        return l30.j0.f45804a;
    }
}
