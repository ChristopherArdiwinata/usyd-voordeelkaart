package fd0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.CartPromotion;
import com.ovolab.asw.consumer2.network.model.order.GiftCard;
import com.ovolab.asw.consumer2.network.model.order.GiftCardTransaction;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import d90.b;
import fa0.UIError;
import hd0.PaymentModeUiModel;
import ib0.KVCartUiModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC1837i2;
import kotlin.AbstractC2194c0;
import kotlin.AbstractC2200e0;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C1886v1;
import kotlin.C2188a0;
import kotlin.C2220l;
import kotlin.C3042h7;
import kotlin.C3158t6;
import kotlin.C3238b7;
import kotlin.C3246c0;
import kotlin.C3353j2;
import kotlin.C3364jd;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2211i;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3830f5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.Tooltip;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.gh;
import lb0.KVOrderEntriesUiModel;
import n2.g3;
import n5.g;
import o4.m;
import sb0.DeliveryOrderEntryGroupUiModel;
import sb0.n6;
import t2.e3;
import t2.h3;
import t2.t3;
import t2.x3;

/* JADX INFO: compiled from: PaymentScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a¿\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\b2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\b2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006#²\u0006\u000e\u0010\u001f\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020!8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lfd0/s2;", "uiState", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "onClose", "Lkotlin/Function1;", "", "switchPayWithPoints", "Lhd0/d;", "onPaymentModeSelect", "Lkotlin/Function2;", "Lfd0/g0;", "onConsentSwitch", "onTermsCheck", "", "onGiftCardDetail", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "onAddGiftCardToCart", "onDeleteGiftCardFromCart", "onProceed", "onRetry", "onSetDeliveryPromiseError", "onGetProductsOverview", "onClearProductsOverview", "onSellerInfo", "onClickLink", "R", "(Lo4/m;Lfd0/s2;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/p;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz3/q;III)V", "showDiscountsOverview", "showGiftCardModal", "Lv4/r1;", "containerColor", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m2 {

    /* JADX INFO: compiled from: PaymentScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentScreenKt$PaymentScreen$2$1", f = "PaymentScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29955a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29955a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.CheckoutPaymentPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentScreenKt$PaymentScreen$3$1", f = "PaymentScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PaymentUiState f29957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f29958c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(PaymentUiState paymentUiState, z30.a<l30.j0> aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f29957b = paymentUiState;
            this.f29958c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f29957b, this.f29958c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29956a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f29957b.getDeliveryPromiseError() != null) {
                this.f29958c.invoke();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentScreenKt$PaymentScreen$4$1", f = "PaymentScreen.kt", l = {176}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4.d0 f29960b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(t4.d0 d0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f29960b = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f29960b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f29959a;
            if (i11 == 0) {
                l30.v.b(obj);
                this.f29959a = 1;
                if (f70.y0.b(100L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            t4.d0.g(this.f29960b, 0, 1, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentScreenKt$PaymentScreen$5$1", f = "PaymentScreen.kt", l = {181}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4.d0 f29962b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(t4.d0 d0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f29962b = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f29962b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f29961a;
            if (i11 == 0) {
                l30.v.b(obj);
                this.f29961a = 1;
                if (f70.y0.b(100L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            t4.d0.g(this.f29962b, 0, 1, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentScreenKt$PaymentScreen$7$2$1$1$1", f = "PaymentScreen.kt", l = {261}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PaymentUiState f29964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g3 f29965c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(PaymentUiState paymentUiState, g3 g3Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f29964b = paymentUiState;
            this.f29965c = g3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f29964b, this.f29965c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f29963a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (this.f29964b.getPaymentErrorTitle() != null) {
                    g3 g3Var = this.f29965c;
                    this.f29963a = 1;
                    if (g3.p(g3Var, 0, null, this, 2, null) == objF) {
                        return objF;
                    }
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

    /* JADX INFO: compiled from: PaymentScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentScreenKt$PaymentScreen$9$1$1", f = "PaymentScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PaymentUiState f29967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f29968c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(PaymentUiState paymentUiState, C1876s1 c1876s1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f29967b = paymentUiState;
            this.f29968c = c1876s1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f29967b, this.f29968c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29966a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f29967b.getGiftCardInfo() != null) {
                C1851m0.T(this.f29968c, "DETAILS", null, null, 6, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2200e0 A0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return InterfaceC2211i.d(NavHost, InterfaceC2211i.a.INSTANCE.d(), i2.l.l(200, 0, i2.g0.e(), 2, null), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B0(final z30.l lVar, final C1876s1 c1876s1, final InterfaceC3848i2 interfaceC3848i2, final PaymentUiState paymentUiState, final z30.l lVar2, final z30.a aVar, final InterfaceC3848i2 interfaceC3848i22, C1864p1 NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        g9.s.c(NavHost, "MANUAL_ADD", null, null, null, null, null, null, null, h4.m.c(1270412013, true, new z30.r() { // from class: fd0.z0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return m2.C0(lVar, c1876s1, interfaceC3848i2, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(NavHost, "DETAILS", null, null, null, null, null, null, null, h4.m.c(1802301284, true, new z30.r() { // from class: fd0.a1
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return m2.F0(paymentUiState, interfaceC3848i2, lVar2, aVar, interfaceC3848i22, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(NavHost, "SCAN", null, null, null, null, null, null, null, h4.m.c(1214909541, true, new z30.r() { // from class: fd0.b1
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return m2.I0(lVar, c1876s1, interfaceC3848i2, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C0(z30.l lVar, final C1876s1 c1876s1, InterfaceC3848i2 interfaceC3848i2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1270412013, i11, -1, "nl.kruidvat.customer.app.ui.payment.PaymentScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaymentScreen.kt:938)");
        }
        u0(interfaceC3848i2, ce0.a.c());
        o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: fd0.e1
                @Override // z30.a
                public final Object invoke() {
                    return m2.D0(c1876s1);
                }
            };
            interfaceC3901q.w(objE);
        }
        z30.a aVar = (z30.a) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: fd0.f1
                @Override // z30.a
                public final Object invoke() {
                    return m2.E0();
                }
            };
            interfaceC3901q.w(objE2);
        }
        d0.g(mVarH, null, null, 0, lVar, aVar, (z30.a) objE2, interfaceC3901q, 1572870, 14);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D0(C1876s1 c1876s1) {
        C1851m0.T(c1876s1, "SCAN", null, null, 6, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F0(PaymentUiState paymentUiState, InterfaceC3848i2 interfaceC3848i2, final z30.l lVar, final z30.a aVar, final InterfaceC3848i2 interfaceC3848i22, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1802301284, i11, -1, "nl.kruidvat.customer.app.ui.payment.PaymentScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaymentScreen.kt:950)");
        }
        u0(interfaceC3848i2, ce0.a.c());
        final GiftCard giftCardInfo = paymentUiState.getGiftCardInfo();
        if (giftCardInfo == null) {
            interfaceC3901q.Y(971501622);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(971501623);
            o4.m mVarH = x3.h(e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null), 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.G(giftCardInfo);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fd0.h1
                    @Override // z30.a
                    public final Object invoke() {
                        return m2.G0(lVar, giftCardInfo, interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar2 = (z30.a) objE;
            boolean zX2 = interfaceC3901q.X(aVar);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: fd0.i1
                    @Override // z30.a
                    public final Object invoke() {
                        return m2.H0(aVar, interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            w.i(mVarH, giftCardInfo, aVar2, (z30.a) objE2, interfaceC3901q, 6, 0);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G0(z30.l lVar, GiftCard giftCard, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(giftCard);
        T(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H0(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        T(interfaceC3848i2, false);
        if (aVar != null) {
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I0(z30.l lVar, final C1876s1 c1876s1, InterfaceC3848i2 interfaceC3848i2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1214909541, i11, -1, "nl.kruidvat.customer.app.ui.payment.PaymentScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaymentScreen.kt:970)");
        }
        u0(interfaceC3848i2, ce0.a.d());
        o4.m mVarH = x3.h(n2.j.d(o4.m.INSTANCE, ce0.a.d(), null, 2, null), 0.0f, 1, null);
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: fd0.l1
                @Override // z30.a
                public final Object invoke() {
                    return m2.J0(c1876s1);
                }
            };
            interfaceC3901q.w(objE);
        }
        z30.a aVar = (z30.a) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: fd0.m1
                @Override // z30.a
                public final Object invoke() {
                    return m2.K0();
                }
            };
            interfaceC3901q.w(objE2);
        }
        hc0.c.c(mVarH, null, lVar, aVar, (z30.a) objE2, interfaceC3901q, 24582, 2);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J0(C1876s1 c1876s1) {
        C1851m0.T(c1876s1, "MANUAL_ADD", C1886v1.a.l(new C1886v1.a(), "SCAN", true, false, 4, null).a(), null, 4, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L0(o4.m mVar, PaymentUiState paymentUiState, z30.a aVar, z30.a aVar2, z30.l lVar, z30.l lVar2, z30.p pVar, z30.l lVar3, z30.l lVar4, z30.l lVar5, z30.l lVar6, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.a aVar7, z30.l lVar7, z30.l lVar8, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        R(mVar, paymentUiState, aVar, aVar2, lVar, lVar2, pVar, lVar3, lVar4, lVar5, lVar6, aVar3, aVar4, aVar5, aVar6, aVar7, lVar7, lVar8, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    private static final boolean M0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void N0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean O0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    public static final void R(o4.m mVar, final PaymentUiState uiState, final z30.a<l30.j0> onBack, final z30.a<l30.j0> onClose, final z30.l<? super Boolean, l30.j0> switchPayWithPoints, final z30.l<? super PaymentModeUiModel, l30.j0> onPaymentModeSelect, final z30.p<? super g0, ? super Boolean, l30.j0> onConsentSwitch, final z30.l<? super g0, l30.j0> onTermsCheck, final z30.l<? super String, l30.j0> onGiftCardDetail, final z30.l<? super GiftCard, l30.j0> onAddGiftCardToCart, final z30.l<? super GiftCard, l30.j0> onDeleteGiftCardFromCart, final z30.a<l30.j0> onProceed, final z30.a<l30.j0> onRetry, final z30.a<l30.j0> onSetDeliveryPromiseError, final z30.a<l30.j0> onGetProductsOverview, final z30.a<l30.j0> onClearProductsOverview, final z30.l<? super String, l30.j0> onSellerInfo, z30.l<? super String, l30.j0> lVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar2;
        final z30.l<? super String, l30.j0> lVar2;
        final z30.l<? super String, l30.j0> lVar3;
        DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel;
        ArrayList arrayList;
        final ArrayList arrayList2;
        final DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel2;
        final boolean z11;
        final ArrayList arrayList3;
        final boolean z12;
        boolean z13;
        InterfaceC3830f5 interfaceC3830f5;
        Object next;
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        kotlin.jvm.internal.s.i(onClose, "onClose");
        kotlin.jvm.internal.s.i(switchPayWithPoints, "switchPayWithPoints");
        kotlin.jvm.internal.s.i(onPaymentModeSelect, "onPaymentModeSelect");
        kotlin.jvm.internal.s.i(onConsentSwitch, "onConsentSwitch");
        kotlin.jvm.internal.s.i(onTermsCheck, "onTermsCheck");
        kotlin.jvm.internal.s.i(onGiftCardDetail, "onGiftCardDetail");
        kotlin.jvm.internal.s.i(onAddGiftCardToCart, "onAddGiftCardToCart");
        kotlin.jvm.internal.s.i(onDeleteGiftCardFromCart, "onDeleteGiftCardFromCart");
        kotlin.jvm.internal.s.i(onProceed, "onProceed");
        kotlin.jvm.internal.s.i(onRetry, "onRetry");
        kotlin.jvm.internal.s.i(onSetDeliveryPromiseError, "onSetDeliveryPromiseError");
        kotlin.jvm.internal.s.i(onGetProductsOverview, "onGetProductsOverview");
        kotlin.jvm.internal.s.i(onClearProductsOverview, "onClearProductsOverview");
        kotlin.jvm.internal.s.i(onSellerInfo, "onSellerInfo");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2137910909);
        int i17 = i13 & 1;
        if (i17 != 0) {
            i14 = i11;
            i15 = i14 | 6;
        } else {
            i14 = i11;
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3901qJ.X(mVar) ? 4 : 2);
            } else {
                i15 = i14;
            }
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3901qJ.G(uiState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3901qJ.G(onBack) ? 256 : 128;
        }
        int i18 = i14 & 3072;
        int i19 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i18 == 0) {
            i15 |= interfaceC3901qJ.G(onClose) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3901qJ.G(switchPayWithPoints) ? 16384 : 8192;
        }
        if ((i14 & 196608) == 0) {
            i15 |= interfaceC3901qJ.G(onPaymentModeSelect) ? 131072 : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i14 & 1572864) == 0) {
            i15 |= interfaceC3901qJ.G(onConsentSwitch) ? 1048576 : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i15 |= interfaceC3901qJ.G(onTermsCheck) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i15 |= interfaceC3901qJ.G(onGiftCardDetail) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i15 |= interfaceC3901qJ.G(onAddGiftCardToCart) ? 536870912 : 268435456;
        }
        int i21 = i15;
        if ((i12 & 6) == 0) {
            i16 = i12 | (interfaceC3901qJ.G(onDeleteGiftCardFromCart) ? 4 : 2);
        } else {
            i16 = i12;
        }
        if ((i12 & 48) == 0) {
            i16 |= interfaceC3901qJ.G(onProceed) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i16 |= interfaceC3901qJ.G(onRetry) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            if (interfaceC3901qJ.G(onSetDeliveryPromiseError)) {
                i19 = 2048;
            }
            i16 |= i19;
        }
        if ((i12 & 24576) == 0) {
            i16 |= interfaceC3901qJ.G(onGetProductsOverview) ? 16384 : 8192;
        }
        if ((i12 & 196608) == 0) {
            i16 |= interfaceC3901qJ.G(onClearProductsOverview) ? 131072 : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i12 & 1572864) == 0) {
            i16 |= interfaceC3901qJ.G(onSellerInfo) ? 1048576 : 524288;
        }
        int i22 = i13 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
        if (i22 != 0) {
            i16 |= 12582912;
        } else if ((i12 & 12582912) == 0) {
            i16 |= interfaceC3901qJ.G(lVar) ? 8388608 : 4194304;
        }
        int i23 = i16;
        if (interfaceC3901qJ.q(((i21 & 306783379) == 306783378 && (4793491 & i23) == 4793490) ? false : true, i21 & 1)) {
            o4.m mVar3 = i17 != 0 ? o4.m.INSTANCE : mVar;
            if (i22 != 0) {
                Object objE = interfaceC3901qJ.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: fd0.n1
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return m2.S((String) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                lVar3 = (z30.l) objE;
            } else {
                lVar3 = lVar;
            }
            if (C3804c0.m()) {
                C3804c0.q(2137910909, i21, i23, "nl.kruidvat.customer.app.ui.payment.PaymentScreen (PaymentScreen.kt:128)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new a(null);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.f(j0Var, (z30.p) objE2, interfaceC3901qJ, 6);
            List<DeliveryOrderEntryGroupUiModel> listF = uiState.f();
            if (listF != null) {
                Iterator<T> it = listF.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((DeliveryOrderEntryGroupUiModel) next).getType() == n6.FP) {
                            break;
                        }
                    }
                }
                deliveryOrderEntryGroupUiModel = (DeliveryOrderEntryGroupUiModel) next;
            } else {
                deliveryOrderEntryGroupUiModel = null;
            }
            List<DeliveryOrderEntryGroupUiModel> listF2 = uiState.f();
            if (listF2 != null) {
                arrayList = new ArrayList();
                Iterator it2 = listF2.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel3 = deliveryOrderEntryGroupUiModel;
                    Iterator it3 = it2;
                    if (((DeliveryOrderEntryGroupUiModel) next2).getType() == n6.TP) {
                        arrayList.add(next2);
                    }
                    it2 = it3;
                    deliveryOrderEntryGroupUiModel = deliveryOrderEntryGroupUiModel3;
                }
            } else {
                arrayList = null;
            }
            DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel4 = deliveryOrderEntryGroupUiModel;
            List<DeliveryOrderEntryGroupUiModel> listF3 = uiState.f();
            if (listF3 != null) {
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = listF3.iterator();
                while (it4.hasNext()) {
                    Object next3 = it4.next();
                    Iterator it5 = it4;
                    ArrayList arrayList5 = arrayList;
                    if (((DeliveryOrderEntryGroupUiModel) next3).getType() == n6.DIGITAL) {
                        arrayList4.add(next3);
                    }
                    arrayList = arrayList5;
                    it4 = it5;
                }
                arrayList2 = arrayList4;
            } else {
                arrayList2 = null;
            }
            ArrayList arrayList6 = arrayList;
            final boolean z14 = (deliveryOrderEntryGroupUiModel4 == null || arrayList6 == null || arrayList6.isEmpty()) ? false : true;
            if (deliveryOrderEntryGroupUiModel4 == null || arrayList2 == null || arrayList2.isEmpty()) {
                deliveryOrderEntryGroupUiModel2 = deliveryOrderEntryGroupUiModel4;
                z11 = false;
            } else {
                deliveryOrderEntryGroupUiModel2 = deliveryOrderEntryGroupUiModel4;
                z11 = true;
            }
            if (deliveryOrderEntryGroupUiModel2 == null || arrayList6 == null || arrayList6.isEmpty() || arrayList2 == null || arrayList2.isEmpty()) {
                arrayList3 = arrayList6;
                z12 = false;
            } else {
                arrayList3 = arrayList6;
                z12 = true;
            }
            final boolean z15 = (arrayList3 == null || arrayList3.isEmpty() || arrayList2 == null || arrayList2.isEmpty()) ? false : true;
            boolean z16 = deliveryOrderEntryGroupUiModel2 != null && (arrayList3 == null || arrayList3.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty());
            final boolean z17 = deliveryOrderEntryGroupUiModel2 == null && arrayList3 != null && !arrayList3.isEmpty() && (arrayList2 == null || arrayList2.isEmpty());
            final boolean z18 = deliveryOrderEntryGroupUiModel2 == null && !((arrayList3 != null && !arrayList3.isEmpty()) || arrayList2 == null || arrayList2.isEmpty());
            Object objE3 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE3 == companion.a()) {
                z13 = z16;
                interfaceC3830f5 = null;
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE3);
            } else {
                z13 = z16;
                interfaceC3830f5 = null;
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = C3886n5.e(Boolean.FALSE, interfaceC3830f5, 2, interfaceC3830f5);
                interfaceC3901qJ.w(objE4);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE4;
            final Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = new t4.d0();
                interfaceC3901qJ.w(objE5);
            }
            final t4.d0 d0Var = (t4.d0) objE5;
            Object objE6 = interfaceC3901qJ.E();
            if (objE6 == companion.a()) {
                objE6 = new t4.d0();
                interfaceC3901qJ.w(objE6);
            }
            final t4.d0 d0Var2 = (t4.d0) objE6;
            UIError deliveryPromiseError = uiState.getDeliveryPromiseError();
            boolean zG = interfaceC3901qJ.G(uiState) | ((i23 & 7168) == 2048);
            Object objE7 = interfaceC3901qJ.E();
            if (zG || objE7 == companion.a()) {
                objE7 = new b(uiState, onSetDeliveryPromiseError, null);
                interfaceC3901qJ.w(objE7);
            }
            C3833g1.f(deliveryPromiseError, (z30.p) objE7, interfaceC3901qJ, 0);
            l30.j0 j0Var2 = l30.j0.f45804a;
            Object objE8 = interfaceC3901qJ.E();
            if (objE8 == companion.a()) {
                objE8 = new c(d0Var, null);
                interfaceC3901qJ.w(objE8);
            }
            C3833g1.f(j0Var2, (z30.p) objE8, interfaceC3901qJ, 6);
            Object objE9 = interfaceC3901qJ.E();
            if (objE9 == companion.a()) {
                objE9 = new d(d0Var2, null);
                interfaceC3901qJ.w(objE9);
            }
            C3833g1.f(j0Var2, (z30.p) objE9, interfaceC3901qJ, 6);
            o4.m mVarD = n2.j.d(x3.f(mVar3, 0.0f, 1, null), ce0.a.c(), null, 2, null);
            boolean zG2 = interfaceC3901qJ.G(context);
            Object objE10 = interfaceC3901qJ.E();
            if (zG2 || objE10 == companion.a()) {
                objE10 = new z30.l() { // from class: fd0.o1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m2.U(context, (Tooltip) obj);
                    }
                };
                interfaceC3901qJ.w(objE10);
            }
            z30.l lVar4 = (z30.l) objE10;
            final o4.m mVar4 = mVar3;
            final boolean z19 = z13;
            z30.l<? super String, l30.j0> lVar5 = lVar3;
            gh.h(mVarD, lVar4, h4.m.e(-374326836, true, new z30.r() { // from class: fd0.p1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return m2.V(uiState, onClearProductsOverview, onRetry, onBack, d0Var, context, onClose, d0Var2, mVar4, z19, deliveryOrderEntryGroupUiModel2, z17, arrayList3, z18, arrayList2, z12, z14, z11, z15, onSellerInfo, switchPayWithPoints, onGetProductsOverview, onConsentSwitch, onTermsCheck, onProceed, interfaceC3848i2, onPaymentModeSelect, onDeleteGiftCardFromCart, interfaceC3848i22, lVar3, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 384, 0);
            if (O0(interfaceC3848i22)) {
                interfaceC3901qJ.Y(471321695);
                Object objE11 = interfaceC3901qJ.E();
                if (objE11 == companion.a()) {
                    objE11 = C3886n5.e(v4.r1.j(ce0.a.c()), null, 2, null);
                    interfaceC3901qJ.w(objE11);
                }
                final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE11;
                long jT0 = t0(interfaceC3848i23);
                Object objE12 = interfaceC3901qJ.E();
                if (objE12 == companion.a()) {
                    objE12 = new z30.a() { // from class: fd0.q1
                        @Override // z30.a
                        public final Object invoke() {
                            return m2.v0(interfaceC3848i22);
                        }
                    };
                    interfaceC3901qJ.w(objE12);
                }
                a9.p(null, null, null, null, jT0, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE12, null, null, null, null, h4.m.e(-404977462, true, new z30.r() { // from class: fd0.s1
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return m2.w0(uiState, onGiftCardDetail, onAddGiftCardToCart, interfaceC3848i23, interfaceC3848i22, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 0, 196608, 6, 1015791);
                interfaceC3901q2 = interfaceC3901qJ;
            } else {
                interfaceC3901q2 = interfaceC3901qJ;
                interfaceC3901q2.Y(428181413);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            lVar2 = lVar5;
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar2 = mVar;
            lVar2 = lVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: fd0.t1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m2.L0(mVar2, uiState, onBack, onClose, switchPayWithPoints, onPaymentModeSelect, onConsentSwitch, onTermsCheck, onGiftCardDetail, onAddGiftCardToCart, onDeleteGiftCardFromCart, onProceed, onRetry, onSetDeliveryPromiseError, onGetProductsOverview, onClearProductsOverview, onSellerInfo, lVar2, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return l30.j0.f45804a;
    }

    private static final void T(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(Context context, Tooltip it) {
        kotlin.jvm.internal.s.i(it, "it");
        e90.a aVar = e90.a.f25306a;
        String string = context.getString(nl.kruidvat.voordeelkaart.R.string.cart_payment_tooltip_title);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        aVar.a(new s80.b(string, s80.d.INFORMATION, "page"));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(final PaymentUiState paymentUiState, final z30.a aVar, z30.a aVar2, final z30.a aVar3, final t4.d0 d0Var, final Context context, final z30.a aVar4, final t4.d0 d0Var2, final o4.m mVar, final boolean z11, final DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel, final boolean z12, final List list, final boolean z13, final List list2, final boolean z14, final boolean z15, final boolean z16, final boolean z17, final z30.l lVar, final z30.l lVar2, final z30.a aVar5, final z30.p pVar, final z30.l lVar3, final z30.a aVar6, final InterfaceC3848i2 interfaceC3848i2, final z30.l lVar4, final z30.l lVar5, final InterfaceC3848i2 interfaceC3848i22, final z30.l lVar6, t2.x KVTooltipScreen, final z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        m.Companion companion;
        m.Companion companion2;
        int i13;
        final PaymentUiState paymentUiState2;
        kotlin.jvm.internal.s.i(KVTooltipScreen, "$this$KVTooltipScreen");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 48) == 0) {
            i12 = i11 | (interfaceC3901q.G(onTooltip) ? 32 : 16);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 145) != 144, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-374326836, i12, -1, "nl.kruidvat.customer.app.ui.payment.PaymentScreen.<anonymous> (PaymentScreen.kt:198)");
            }
            m.Companion companion3 = o4.m.INSTANCE;
            C3238b7.f(x3.f(n2.j.d(companion3, ce0.a.c(), null, 2, null), 0.0f, 1, null), h4.m.e(-180058224, true, new z30.p() { // from class: fd0.z1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m2.W(aVar3, d0Var, context, aVar4, d0Var2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), null, null, null, 0, 0L, 0L, null, h4.m.e(-1758814437, true, new z30.q() { // from class: fd0.a2
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m2.d0(mVar, paymentUiState, z11, deliveryOrderEntryGroupUiModel, z12, list, z13, list2, z14, z15, z16, z17, lVar, lVar2, aVar5, pVar, lVar3, aVar6, interfaceC3848i2, context, onTooltip, lVar4, lVar5, interfaceC3848i22, lVar6, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 805306422, 508);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            if (paymentUiState.getIsLoading()) {
                interfaceC3901q2.Y(-1804005102);
                companion = companion3;
                C3042h7.b(n2.j.c(x3.f(companion, 0.0f, 1, null), v4.r1.n(ce0.a.c(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), b3.g.c(l6.i.j(16))), 0L, 0.0f, 0.0f, interfaceC3901q2, 0, 14);
            } else {
                companion = companion3;
                interfaceC3901q2.Y(-1844830986);
            }
            interfaceC3901q2.R();
            List<KVOrderEntriesUiModel> listS = paymentUiState.s();
            if (listS == null || listS.isEmpty()) {
                companion2 = companion;
                i13 = -1844830986;
                interfaceC3901q2.Y(-1844830986);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1803652911);
                long jC = ce0.a.c();
                boolean zX = interfaceC3901q2.X(aVar);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: fd0.b2
                        @Override // z30.a
                        public final Object invoke() {
                            return m2.p0(aVar);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                companion2 = companion;
                a9.p(null, null, null, null, jC, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE, null, null, null, null, h4.m.e(-578107114, true, new z30.r() { // from class: fd0.d2
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return m2.q0(paymentUiState, lVar, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q, 24576, 0, 6, 1015791);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.R();
                i13 = -1844830986;
            }
            if (M0(interfaceC3848i2)) {
                interfaceC3901q2.Y(-1803130964);
                long jC2 = ce0.a.c();
                Object objE2 = interfaceC3901q2.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: fd0.e2
                        @Override // z30.a
                        public final Object invoke() {
                            return m2.r0(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                paymentUiState2 = paymentUiState;
                a9.p(null, null, null, null, jC2, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE2, null, null, null, null, h4.m.e(-809369833, true, new z30.r() { // from class: fd0.f2
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return m2.s0(paymentUiState2, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q2, 24576, 196608, 6, 1015791);
            } else {
                paymentUiState2 = paymentUiState;
                interfaceC3901q2.Y(i13);
            }
            interfaceC3901q2.R();
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, companion2);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            C2220l.d(t2.j0.f70646a, paymentUiState2.getShowGiftCardPopup(), null, null, null, null, o.f29970a.c(), interfaceC3901q2, 1572870, 30);
            interfaceC3901q2.y();
            if (paymentUiState2.getError() != null) {
                interfaceC3901q2.Y(-1802135895);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.error_title, interfaceC3901q2, 6);
                String appMessage = paymentUiState2.getError().getAppMessage();
                if (appMessage == null) {
                    appMessage = "";
                }
                C3158t6.v(null, strB, appMessage, s5.f.b(nl.kruidvat.voordeelkaart.R.string.button_ok, interfaceC3901q2, 6), false, aVar2, interfaceC3901q2, 0, 17);
            } else {
                interfaceC3901q2.Y(i13);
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
    public static final l30.j0 W(final z30.a aVar, final t4.d0 d0Var, final Context context, final z30.a aVar2, final t4.d0 d0Var2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-180058224, i11, -1, "nl.kruidvat.customer.app.ui.payment.PaymentScreen.<anonymous>.<anonymous> (PaymentScreen.kt:203)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarH = x3.h(companion, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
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
            C3246c0.o(o.f29970a.d(), n2.j.d(companion, ce0.a.c(), null, 2, null), h4.m.e(-1489996627, true, new z30.p() { // from class: fd0.x0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m2.X(aVar, d0Var, context, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), h4.m.e(-1504282346, true, new z30.q() { // from class: fd0.y0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m2.a0(aVar2, d0Var2, (t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), 0.0f, null, C3364jd.f78397a.g(ce0.a.M(), 0L, 0L, 0L, 0L, interfaceC3901q, (C3364jd.f78407k << 15) | 6, 30), null, interfaceC3901q, 3510, 176);
            C3353j2.h(null, k00.a.g(1, interfaceC3901q, 6), ce0.a.j(), interfaceC3901q, 384, 1);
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
    public static final l30.j0 X(final z30.a aVar, t4.d0 d0Var, Context context, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1489996627, i11, -1, "nl.kruidvat.customer.app.ui.payment.PaymentScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaymentScreen.kt:209)");
            }
            o4.m mVarA = s4.f.a(e3.r(o4.m.INSTANCE, l6.i.j(16), 0.0f, 0.0f, 0.0f, 14, null), b3.g.f());
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fd0.j1
                    @Override // z30.a
                    public final Object invoke() {
                        return m2.Y(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarA2 = t4.g0.a(ee0.l0.l(mVarA, (z30.a) objE), d0Var);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: fd0.k1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m2.Z((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_arrow_back, interfaceC3901q, 6), context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_back), u5.w.d(mVarA2, false, (z30.l) objE2, 1, null), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.F0(semantics, -2.0f);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0(final z30.a aVar, t4.d0 d0Var, t3 CenterAlignedTopAppBar, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(CenterAlignedTopAppBar, "$this$CenterAlignedTopAppBar");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1504282346, i11, -1, "nl.kruidvat.customer.app.ui.payment.PaymentScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PaymentScreen.kt:226)");
            }
            o4.m mVarA = s4.f.a(e3.r(o4.m.INSTANCE, 0.0f, 0.0f, l6.i.j(16), 0.0f, 11, null), b3.g.f());
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fd0.c1
                    @Override // z30.a
                    public final Object invoke() {
                        return m2.b0(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarA2 = t4.g0.a(ee0.l0.l(mVarA, (z30.a) objE), d0Var);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: fd0.d1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m2.c0((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.close, interfaceC3901q, 6), u5.w.d(mVarA2, false, (z30.l) objE2, 1, null), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.F0(semantics, -1.0f);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:276:0x096a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x097f  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x111b  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x112d  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x114b  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x11b2  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x1265  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x1273  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x1437  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 d0(o4.m r108, fd0.PaymentUiState r109, boolean r110, sb0.DeliveryOrderEntryGroupUiModel r111, boolean r112, java.util.List r113, boolean r114, java.util.List r115, boolean r116, boolean r117, boolean r118, boolean r119, z30.l r120, final z30.l r121, final z30.a r122, z30.p r123, z30.l r124, z30.a r125, final kotlin.InterfaceC3848i2 r126, final android.content.Context r127, final z30.l r128, final z30.l r129, final z30.l r130, final kotlin.InterfaceC3848i2 r131, z30.l r132, t2.h3 r133, kotlin.InterfaceC3901q r134, int r135) {
        /*
            Method dump skipped, instruction units count: 5185
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fd0.m2.d0(o4.m, fd0.s2, boolean, sb0.o6, boolean, java.util.List, boolean, java.util.List, boolean, boolean, boolean, boolean, z30.l, z30.l, z30.a, z30.p, z30.l, z30.a, z3.i2, android.content.Context, z30.l, z30.l, z30.l, z3.i2, z30.l, t2.h3, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e0(z30.l lVar, boolean z11) {
        lVar.invoke(Boolean.valueOf(z11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f0(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g0(InterfaceC3848i2 interfaceC3848i2) {
        N0(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h0(Context context, z30.l lVar) {
        e90.a aVar = e90.a.f25306a;
        String string = context.getString(nl.kruidvat.voordeelkaart.R.string.cart_payment_tooltip_title);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        aVar.a(new s80.f(string, s80.d.INFORMATION, "page"));
        lVar.invoke(new Tooltip(context.getString(nl.kruidvat.voordeelkaart.R.string.cart_payment_tooltip_title), context.getString(nl.kruidvat.voordeelkaart.R.string.cart_payment_tooltip_subtitle), null, null, null, context.getString(nl.kruidvat.voordeelkaart.R.string.closed), null, 92, null));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i0(z30.l lVar, PaymentModeUiModel paymentModeUiModel) {
        lVar.invoke(paymentModeUiModel);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j0(InterfaceC3848i2 interfaceC3848i2) {
        T(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k0(z30.l lVar, GiftCardTransaction it) {
        kotlin.jvm.internal.s.i(it, "it");
        GiftCard giftCard = it.getGiftCard();
        if (giftCard != null) {
            lVar.invoke(giftCard);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l0(z30.p pVar, boolean z11) {
        pVar.invoke(g0.NEWSLETTER, Boolean.valueOf(z11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m0(z30.p pVar, boolean z11) {
        pVar.invoke(g0.MEMBER_NEWSLETTER, Boolean.valueOf(z11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n0(z30.l lVar, g0 g0Var) {
        lVar.invoke(g0Var);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o0(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.F0(semantics, 0.0f);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p0(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q0(PaymentUiState paymentUiState, z30.l lVar, o4.m modifier, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(modifier) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 131) != 130, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-578107114, i11, -1, "nl.kruidvat.customer.app.ui.payment.PaymentScreen.<anonymous>.<anonymous> (PaymentScreen.kt:845)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.payment_cart_entries_title, interfaceC3901q, 6);
            List<KVOrderEntriesUiModel> listS = paymentUiState.s();
            if (listS == null) {
                listS = kotlin.collections.u.n();
            }
            nd0.f0.G(modifier, strB, listS, lVar, interfaceC3901q, i11 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r0(InterfaceC3848i2 interfaceC3848i2) {
        N0(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s0(PaymentUiState paymentUiState, o4.m modifier, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(modifier) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-809369833, i12, -1, "nl.kruidvat.customer.app.ui.payment.PaymentScreen.<anonymous>.<anonymous> (PaymentScreen.kt:859)");
            }
            o4.m mVarR = e3.r(modifier, 0.0f, 0.0f, 0.0f, l6.i.j(52), 7, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_total_label, interfaceC3901q, 6);
            KVCartUiModel cartUiModel = paymentUiState.getCartUiModel();
            String totalDiscountsValue = cartUiModel != null ? cartUiModel.getTotalDiscountsValue() : null;
            if (totalDiscountsValue == null) {
                totalDiscountsValue = "";
            }
            KVCartUiModel cartUiModel2 = paymentUiState.getCartUiModel();
            List<CartPromotion> listI = cartUiModel2 != null ? cartUiModel2.i() : null;
            if (listI == null) {
                listI = kotlin.collections.u.n();
            }
            r.c(mVarR, strB, totalDiscountsValue, true, listI, interfaceC3901q, 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final long t0(InterfaceC3848i2<v4.r1> interfaceC3848i2) {
        return interfaceC3848i2.getValue().getValue();
    }

    private static final void u0(InterfaceC3848i2<v4.r1> interfaceC3848i2, long j11) {
        interfaceC3848i2.setValue(v4.r1.j(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v0(InterfaceC3848i2 interfaceC3848i2) {
        T(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w0(final PaymentUiState paymentUiState, final z30.l lVar, final z30.l lVar2, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        final C1876s1 c1876s1;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-404977462, i13, -1, "nl.kruidvat.customer.app.ui.payment.PaymentScreen.<anonymous> (PaymentScreen.kt:899)");
            }
            C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901q, 0);
            GiftCard giftCardInfo = paymentUiState.getGiftCardInfo();
            boolean zG = interfaceC3901q.G(paymentUiState) | interfaceC3901q.G(c1876s1B);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new f(paymentUiState, c1876s1B, null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(giftCardInfo, (z30.p) objE, interfaceC3901q, 0);
            Object objE2 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: fd0.u1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m2.x0((InterfaceC2211i) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.l lVar3 = (z30.l) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = new z30.l() { // from class: fd0.v1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m2.y0((InterfaceC2211i) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z30.l lVar4 = (z30.l) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = new z30.l() { // from class: fd0.w1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m2.z0((InterfaceC2211i) obj);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            z30.l lVar5 = (z30.l) objE4;
            Object objE5 = interfaceC3901q.E();
            if (objE5 == companion.a()) {
                objE5 = new z30.l() { // from class: fd0.x1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m2.A0((InterfaceC2211i) obj);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            z30.l lVar6 = (z30.l) objE5;
            boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.G(c1876s1B) | interfaceC3901q.G(paymentUiState) | interfaceC3901q.X(lVar2) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE6 = interfaceC3901q.E();
            if (zX || objE6 == companion.a()) {
                c1876s1 = c1876s1B;
                Object obj = new z30.l() { // from class: fd0.y1
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return m2.B0(lVar, c1876s1, interfaceC3848i2, paymentUiState, lVar2, aVar, interfaceC3848i22, (C1864p1) obj2);
                    }
                };
                interfaceC3901q.w(obj);
                objE6 = obj;
            } else {
                c1876s1 = c1876s1B;
            }
            g9.s0.v(c1876s1, "MANUAL_ADD", modifier, null, null, lVar3, lVar4, lVar5, lVar6, null, (z30.l) objE6, interfaceC3901q, ((i13 << 6) & 896) | 115015680, 0, 536);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2194c0 x0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return InterfaceC2211i.f(NavHost, InterfaceC2211i.a.INSTANCE.c(), i2.l.l(200, 0, i2.g0.e(), 2, null), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2200e0 y0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return C2188a0.q(i2.l.l(200, 0, i2.g0.e(), 2, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2194c0 z0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return C2188a0.o(i2.l.l(200, 0, i2.g0.e(), 2, null), 0.0f, 2, null);
    }
}
