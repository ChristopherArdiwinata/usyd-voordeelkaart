package fd0;

import android.app.Application;
import androidx.view.C1387b;
import androidx.view.C1408o;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.order.GiftCard;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup;
import com.ovolab.asw.consumer2.network.model.order.payment.PayWithPointsPaymentMode;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentModeList;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.CartController;
import com.ovolab.asw.consumer2.network.network.controller.GiftcardController;
import com.ovolab.asw.consumer2.network.network.controller.OrderController;
import com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.utils.Credentials;
import f70.b2;
import fa0.UIError;
import fd0.t2;
import hd0.PaymentModeUiModel;
import ib0.KVCartUiModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C1420a;
import kotlin.C1993c6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lb0.KVOrderEntriesUiModel;
import nl.kruidvat.customer.app.core.KVApp;
import sb0.DeliveryOrderEntryGroupUiModel;
import sb0.h5;
import sb0.n6;
import sb0.p6;

/* JADX INFO: compiled from: PaymentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0010¢\u0006\u0004\b%\u0010\u0014J\u0015\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b*\u0010)J\r\u0010+\u001a\u00020\u0012¢\u0006\u0004\b+\u0010#J\u0017\u0010.\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0012¢\u0006\u0004\b0\u0010#J\r\u00101\u001a\u00020\u0012¢\u0006\u0004\b1\u0010#J\r\u00102\u001a\u00020\u0012¢\u0006\u0004\b2\u0010#J\u000f\u00103\u001a\u00020\u0012H\u0002¢\u0006\u0004\b3\u0010#J\u000f\u00104\u001a\u00020\u0012H\u0002¢\u0006\u0004\b4\u0010#J\u0019\u00106\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b6\u0010\u0014J\u000f\u00107\u001a\u00020\u0012H\u0002¢\u0006\u0004\b7\u0010#J\u000f\u00108\u001a\u00020\u0012H\u0002¢\u0006\u0004\b8\u0010#J\u000f\u00109\u001a\u00020\u0012H\u0002¢\u0006\u0004\b9\u0010#J$\u0010>\u001a\u0004\u0018\u00010\u00102\u0006\u0010;\u001a\u00020:2\b\u0010=\u001a\u0004\u0018\u00010<H\u0082@¢\u0006\u0004\b>\u0010?J-\u0010F\u001a\b\u0012\u0004\u0012\u00020E0@2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@2\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020U0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020U0Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010p\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u00101¨\u0006q"}, d2 = {"Lfd0/t2;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "app", "Lfb0/c6;", "cartUseCase", "Lfd0/c;", "adyenManager", "Lna0/f;", "cartRepository", "Lub0/a;", "consentsUseCase", "Lna0/k;", "configurationsRepository", "<init>", "(Landroid/app/Application;Lfb0/c6;Lfd0/c;Lna0/f;Lub0/a;Lna0/k;)V", "", "selectedCheckoutType", "Ll30/j0;", "f0", "(Ljava/lang/String;)V", "", "isSwitched", "j0", "(Z)V", "Lfd0/g0;", OTVendorUtils.CONSENT_TYPE, "isChecked", "h0", "(Lfd0/g0;Ljava/lang/Boolean;)V", "Lhd0/d;", "paymentMode", "e0", "(Lhd0/d;)V", "g0", "()V", "giftCardNumber", "W", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "giftCard", "N", "(Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;)V", "d0", m20.a.f49005b, "Leg/n;", "result", "c0", "(Leg/n;)V", "R", "Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "T", "X", "currentPaymentCode", "Y", "Q", "O", "a0", "Lsb0/h5;", "checkoutType", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "cart", "V", "(Lsb0/h5;Lcom/ovolab/asw/consumer2/network/model/cart/Cart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "deliveryOrderGroups", "Lib0/f;", "cartUiModel", "Lsb0/o6;", "U", "(Ljava/util/List;Lib0/f;)Ljava/util/List;", "c", "Landroid/app/Application;", "d", "Lfb0/c6;", "e", "Lfd0/c;", "f", "Lna0/f;", "g", "Lub0/a;", "h", "Lna0/k;", "Li70/b0;", "Lfd0/s2;", "i", "Li70/b0;", "_uiState", "Li70/p0;", "j", "Li70/p0;", "b0", "()Li70/p0;", "uiState", "Lf70/a0;", "k", "Lf70/a0;", "cartJob", "Lcom/ovolab/asw/consumer2/network/network/controller/CartController;", "l", "Lcom/ovolab/asw/consumer2/network/network/controller/CartController;", "cartController", "Lcom/ovolab/asw/consumer2/network/network/controller/GiftcardController;", "m", "Lcom/ovolab/asw/consumer2/network/network/controller/GiftcardController;", "giftCardController", "Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "n", "Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "orderController", "o", "ignoreCartError", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t2 extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C1993c6 cartUseCase;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final fd0.c adyenManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ub0.a consentsUseCase;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<PaymentUiState> _uiState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<PaymentUiState> uiState;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private f70.a0 cartJob;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final CartController cartController;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final GiftcardController giftCardController;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final OrderController orderController;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean ignoreCartError;

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$2", f = "PaymentViewModel.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleIndicator}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30111a;

        /* JADX INFO: renamed from: fd0.t2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PaymentViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0413a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ t2 f30113a;

            C0413a(t2 t2Var) {
                this.f30113a = t2Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(User user, Continuation<? super l30.j0> continuation) {
                Object value;
                i70.b0 b0Var = this.f30113a._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, PaymentUiState.b((PaymentUiState) value, false, null, null, null, null, null, user, null, null, null, 0L, null, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 67108799, null)));
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f30111a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = C1408o.a(KVApp.INSTANCE.get().getUser());
                C0413a c0413a = new C0413a(t2.this);
                this.f30111a = 1;
                if (gVarA.collect(c0413a, this) == objF) {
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

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30114a;

        static {
            int[] iArr = new int[h5.values().length];
            try {
                iArr[h5.PICKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h5.DELIVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f30114a = iArr;
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$addGiftCardToCart$1", f = "PaymentViewModel.kt", l = {331}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f30115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f30116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ GiftCard f30117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ t2 f30118d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(GiftCard giftCard, t2 t2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f30117c = giftCard;
            this.f30118d = t2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f30117c, this.f30118d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objAddGiftCard$default;
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f30116b;
            if (i11 == 0) {
                l30.v.b(obj);
                String cardNumber = this.f30117c.getCardNumber();
                if (cardNumber == null) {
                    return l30.j0.f45804a;
                }
                CartController cartController = this.f30118d.cartController;
                this.f30115a = kotlin.coroutines.jvm.internal.l.a(cardNumber);
                this.f30116b = 1;
                objAddGiftCard$default = CartController.addGiftCard$default(cartController, cardNumber, (FieldsRequested) null, this, 2, (Object) null);
                if (objAddGiftCard$default == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                objAddGiftCard$default = obj;
            }
            ResponseApi responseApi = (ResponseApi) objAddGiftCard$default;
            if (responseApi.isSuccessful()) {
                this.f30118d.O();
                this.f30118d.cartUseCase.t();
            } else {
                i70.b0 b0Var = this.f30118d._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, PaymentUiState.b((PaymentUiState) value, false, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, null, null, fa0.e.e(responseApi, null, 1, null), false, null, false, false, null, null, null, null, 66977791, null)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$createOrder$1", f = "PaymentViewModel.kt", l = {391, 392}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f30119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f30120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f30121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f30122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f30123e;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x0187, code lost:
        
            if (r0 == r11) goto L56;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r48) {
            /*
                Method dump skipped, instruction units count: 732
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: fd0.t2.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$getConsentStatus$1", f = "PaymentViewModel.kt", l = {183}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f30126b;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x00d7 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:75:? A[LOOP:2: B:39:0x00a4->B:75:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7, types: [int] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r38) {
            /*
                Method dump skipped, instruction units count: 317
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: fd0.t2.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel", f = "PaymentViewModel.kt", l = {768, 769, 792, 793}, m = "getFirstPartyDeliveryString", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f30128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f30129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f30130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f30131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f30132e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f30133f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f30134g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f30135h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f30136i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f30137j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f30139l;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f30137j = obj;
            this.f30139l |= Integer.MIN_VALUE;
            return t2.this.V(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$getGiftCardInfo$1", f = "PaymentViewModel.kt", l = {289}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f30141b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f30143d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f30143d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            g gVar = t2.this.new g(this.f30143d, continuation);
            gVar.f30141b = obj;
            return gVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x012a  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r39) {
            /*
                Method dump skipped, instruction units count: 363
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: fd0.t2.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$getPayWithPoints$1", f = "PaymentViewModel.kt", l = {228}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30144a;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new h(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Exception {
            Object payWithPoints;
            Object value;
            PaymentUiState paymentUiState;
            PayWithPointsPaymentMode payWithPointsPaymentMode;
            Object objF = q30.b.f();
            int i11 = this.f30144a;
            if (i11 == 0) {
                l30.v.b(obj);
                CartController cartController = t2.this.cartController;
                this.f30144a = 1;
                payWithPoints = cartController.getPayWithPoints(this);
                if (payWithPoints == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                payWithPoints = obj;
            }
            ResponseApi responseApi = (ResponseApi) payWithPoints;
            if (responseApi.isSuccessful()) {
                i70.b0 b0Var = t2.this._uiState;
                do {
                    value = b0Var.getValue();
                    paymentUiState = (PaymentUiState) value;
                    payWithPointsPaymentMode = (PayWithPointsPaymentMode) responseApi.getBody();
                } while (!b0Var.d(value, PaymentUiState.b(paymentUiState, false, null, null, null, null, null, null, null, null, null, System.currentTimeMillis(), null, payWithPointsPaymentMode != null ? hd0.b.a(payWithPointsPaymentMode) : null, false, false, null, null, null, false, null, false, false, null, null, null, null, 67103743, null)));
            } else {
                lk0.a.INSTANCE.a("Cannot retrieve payWithPointsStatus", new Object[0]);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$getPaymentModes$1", f = "PaymentViewModel.kt", l = {249}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f30147b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f30149d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f30149d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new i(this.f30149d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Exception {
            Object paymentModes;
            int i11;
            Cart cart;
            Price totalPriceWithTax;
            Double value;
            Object value2;
            Object value3;
            PaymentUiState paymentUiState;
            List<PaymentModeUiModel> listA;
            Object objF = q30.b.f();
            int i12 = this.f30147b;
            if (i12 == 0) {
                l30.v.b(obj);
                KVCartUiModel cartUiModel = ((PaymentUiState) t2.this._uiState.getValue()).getCartUiModel();
                int i13 = ((cartUiModel == null || (cart = cartUiModel.getCart()) == null || (totalPriceWithTax = cart.getTotalPriceWithTax()) == null || (value = totalPriceWithTax.getValue()) == null) ? 0.0d : value.doubleValue()) > 0.0d ? 1 : 0;
                CartController cartController = t2.this.cartController;
                FieldsRequested fieldsRequested = FieldsRequested.FULL;
                this.f30146a = i13;
                this.f30147b = 1;
                paymentModes = cartController.getPaymentModes(fieldsRequested, this);
                if (paymentModes == objF) {
                    return objF;
                }
                i11 = i13;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = this.f30146a;
                l30.v.b(obj);
                paymentModes = obj;
            }
            ResponseApi responseApi = (ResponseApi) paymentModes;
            if (responseApi.isSuccessful()) {
                i70.b0 b0Var = t2.this._uiState;
                t2 t2Var = t2.this;
                String str = this.f30149d;
                do {
                    value3 = b0Var.getValue();
                    paymentUiState = (PaymentUiState) value3;
                    PaymentModeList paymentModeList = (PaymentModeList) responseApi.getBody();
                    if (paymentModeList != null) {
                        listA = hd0.c.a(paymentModeList, t2Var.app, i11 != 0, str);
                    } else {
                        listA = null;
                    }
                } while (!b0Var.d(value3, PaymentUiState.b(paymentUiState, false, null, null, null, null, null, null, null, null, null, System.currentTimeMillis(), listA, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 67105791, null)));
            } else {
                i70.b0 b0Var2 = t2.this._uiState;
                do {
                    value2 = b0Var2.getValue();
                } while (!b0Var2.d(value2, PaymentUiState.b((PaymentUiState) value2, false, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, null, null, fa0.e.e(responseApi, null, 1, null), false, null, false, false, null, null, null, null, 66977791, null)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$getProductsOverview$1", f = "PaymentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30150a;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new j(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Cart cart;
            List<DeliveryOrderEntryGroup> deliveryOrderGroups;
            Object value;
            PaymentUiState paymentUiState;
            List listC;
            q30.b.f();
            if (this.f30150a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            KVCartUiModel cartUiModel = ((PaymentUiState) t2.this._uiState.getValue()).getCartUiModel();
            if (cartUiModel == null || (cart = cartUiModel.getCart()) == null || (deliveryOrderGroups = cart.getDeliveryOrderGroups()) == null) {
                return l30.j0.f45804a;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : deliveryOrderGroups) {
                DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) obj2;
                if (!kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getMarketplace(), kotlin.coroutines.jvm.internal.b.a(true)) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getDigital(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add((DeliveryOrderEntryGroup) it.next());
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : deliveryOrderGroups) {
                if (kotlin.jvm.internal.s.e(((DeliveryOrderEntryGroup) obj3).getDigital(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    arrayList4.add(obj3);
                }
            }
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList3.add((DeliveryOrderEntryGroup) it2.next());
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : deliveryOrderGroups) {
                DeliveryOrderEntryGroup deliveryOrderEntryGroup2 = (DeliveryOrderEntryGroup) obj4;
                if (kotlin.jvm.internal.s.e(deliveryOrderEntryGroup2.getMarketplace(), kotlin.coroutines.jvm.internal.b.a(true)) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup2.getDigital(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    arrayList6.add(obj4);
                }
            }
            Iterator it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                arrayList5.add((DeliveryOrderEntryGroup) it3.next());
            }
            i70.b0 b0Var = t2.this._uiState;
            t2 t2Var = t2.this;
            do {
                value = b0Var.getValue();
                paymentUiState = (PaymentUiState) value;
                int size = arrayList5.size() + arrayList.size() + arrayList3.size();
                listC = kotlin.collections.u.c();
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList7 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
                    int i11 = 0;
                    for (Object obj5 : arrayList) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            kotlin.collections.u.x();
                        }
                        String string = t2Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, kotlin.coroutines.jvm.internal.b.d(i12), kotlin.coroutines.jvm.internal.b.d(size));
                        String string2 = t2Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_1p_seller);
                        List<OrderEntry> entries = ((DeliveryOrderEntryGroup) obj5).getEntries();
                        if (entries == null) {
                            entries = kotlin.collections.u.n();
                        }
                        arrayList7.add(new KVOrderEntriesUiModel(string, string2, false, null, null, null, null, null, lb0.g.e(entries), 248, null));
                        i11 = i12;
                    }
                    listC.addAll(arrayList7);
                }
                if (!arrayList3.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(kotlin.collections.u.y(arrayList3, 10));
                    int i13 = 0;
                    for (Object obj6 : arrayList3) {
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            kotlin.collections.u.x();
                        }
                        String string3 = t2Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, kotlin.coroutines.jvm.internal.b.d(i14 + arrayList.size()), kotlin.coroutines.jvm.internal.b.d(size));
                        String string4 = t2Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_digital_seller);
                        List<OrderEntry> entries2 = ((DeliveryOrderEntryGroup) obj6).getEntries();
                        if (entries2 == null) {
                            entries2 = kotlin.collections.u.n();
                        }
                        arrayList8.add(new KVOrderEntriesUiModel(string3, string4, false, null, null, null, null, null, lb0.g.e(entries2), 248, null));
                        i13 = i14;
                    }
                    listC.addAll(arrayList8);
                }
                if (!arrayList5.isEmpty()) {
                    ArrayList arrayList9 = new ArrayList(kotlin.collections.u.y(arrayList5, 10));
                    int i15 = 0;
                    for (Object obj7 : arrayList5) {
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup3 = (DeliveryOrderEntryGroup) obj7;
                        String string5 = t2Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, kotlin.coroutines.jvm.internal.b.d(arrayList.size() + i16 + arrayList3.size()), kotlin.coroutines.jvm.internal.b.d(size));
                        String shopId = deliveryOrderEntryGroup3.getShopId();
                        Application application = t2Var.app;
                        String shopName = deliveryOrderEntryGroup3.getShopName();
                        if (shopName == null) {
                            shopName = "";
                        }
                        String string6 = application.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_3p_seller, shopName);
                        List<OrderEntry> entries3 = deliveryOrderEntryGroup3.getEntries();
                        if (entries3 == null) {
                            entries3 = kotlin.collections.u.n();
                        }
                        arrayList9.add(new KVOrderEntriesUiModel(string5, string6, true, shopId, null, null, null, null, lb0.g.e(entries3), 240, null));
                        i15 = i16;
                    }
                    listC.addAll(arrayList9);
                }
                l30.j0 j0Var = l30.j0.f45804a;
            } while (!b0Var.d(value, PaymentUiState.b(paymentUiState, false, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, null, null, null, false, null, false, false, null, null, null, kotlin.collections.u.a(listC), 33554431, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$getUSPItems$1", f = "PaymentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30152a;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new k(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x0093 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:105:? A[LOOP:3: B:21:0x005e->B:105:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r34) {
            /*
                Method dump skipped, instruction units count: 472
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: fd0.t2.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$handleAdyenResult$1", f = "PaymentViewModel.kt", l = {522, 550, 592}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f30154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f30155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f30156c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f30157d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f30158e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f30159f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f30160g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f30161h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ eg.n f30162i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ t2 f30163j;

        /* JADX INFO: compiled from: PaymentViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$handleAdyenResult$1$1", f = "PaymentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f30164a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ t2 f30165b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t2 t2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f30165b = t2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f30165b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                q30.b.f();
                if (this.f30164a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f30165b.adyenManager.c();
                this.f30165b.Q();
                i70.b0 b0Var = this.f30165b._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, PaymentUiState.b((PaymentUiState) value, false, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 67108862, null)));
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(eg.n nVar, t2 t2Var, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f30162i = nVar;
            this.f30163j = t2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new l(this.f30162i, this.f30163j, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((l) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:128:0x043a, code lost:
        
            if (r0 != r6) goto L130;
         */
        /* JADX WARN: Removed duplicated region for block: B:108:0x036a  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x0393  */
        /* JADX WARN: Removed duplicated region for block: B:137:0x04c3  */
        /* JADX WARN: Removed duplicated region for block: B:149:0x0505  */
        /* JADX WARN: Removed duplicated region for block: B:168:0x0591  */
        /* JADX WARN: Removed duplicated region for block: B:172:0x05f8  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x017b  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x01e4  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x030c  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0310  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r56) {
            /*
                Method dump skipped, instruction units count: 1714
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: fd0.t2.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$removeGiftCardFromCart$1", f = "PaymentViewModel.kt", l = {355, 364}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f30166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f30167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f30168c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ GiftCard f30170e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(GiftCard giftCard, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f30170e = giftCard;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new m(this.f30170e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((m) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0106, code lost:
        
            if (f70.y0.b(3000, r37) == r1) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r38) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 414
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: fd0.t2.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$selectPaymentMode$1", f = "PaymentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class n extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30171a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PaymentModeUiModel f30173c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(PaymentModeUiModel paymentModeUiModel, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f30173c = paymentModeUiModel;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new n(this.f30173c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((n) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            PaymentUiState paymentUiState;
            ArrayList arrayList;
            q30.b.f();
            if (this.f30171a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = t2.this._uiState;
            PaymentModeUiModel paymentModeUiModel = this.f30173c;
            do {
                value = b0Var.getValue();
                paymentUiState = (PaymentUiState) value;
                List<PaymentModeUiModel> listR = paymentUiState.r();
                if (listR == null) {
                    listR = kotlin.collections.u.n();
                }
                arrayList = new ArrayList(kotlin.collections.u.y(listR, 10));
                for (PaymentModeUiModel paymentModeUiModel2 : listR) {
                    arrayList.add(PaymentModeUiModel.b(paymentModeUiModel2, null, null, null, null, null, kotlin.jvm.internal.s.e(paymentModeUiModel2.getCode(), paymentModeUiModel.getCode()), false, 0, 223, null));
                }
            } while (!b0Var.d(value, PaymentUiState.b(paymentUiState, false, null, null, null, null, null, null, null, null, null, System.currentTimeMillis(), arrayList, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 67105791, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$startCollect$1", f = "PaymentViewModel.kt", l = {R.styleable.AppCompatTheme_toolbarStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class o extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30174a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h5 f30176c;

        /* JADX INFO: compiled from: PaymentViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$startCollect$1$2", f = "PaymentViewModel.kt", l = {137}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lib0/f;", "cartUiModel", "Lfa0/d;", "error", "Ll30/j0;", "<anonymous>", "(Lib0/f;Lfa0/d;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.q<KVCartUiModel, UIError, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f30177a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f30178b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f30179c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f30180d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f30181e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f30182f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            Object f30183g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            Object f30184h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            Object f30185i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f30186j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f30187k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f30188l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            /* synthetic */ Object f30189m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f30190n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ t2 f30191o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ h5 f30192p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t2 t2Var, h5 h5Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f30191o = t2Var;
                this.f30192p = h5Var;
            }

            @Override // z30.q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(KVCartUiModel kVCartUiModel, UIError uIError, Continuation<? super l30.j0> continuation) {
                a aVar = new a(this.f30191o, this.f30192p, continuation);
                aVar.f30189m = kVCartUiModel;
                aVar.f30190n = uIError;
                return aVar.invokeSuspend(l30.j0.f45804a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Path cross not found for [B:15:0x0077, B:18:0x0082], limit reached: 82 */
            /* JADX WARN: Path cross not found for [B:23:0x008f, B:28:0x00a1], limit reached: 82 */
            /* JADX WARN: Path cross not found for [B:37:0x00b9, B:43:0x00c9], limit reached: 82 */
            /* JADX WARN: Path cross not found for [B:38:0x00bb, B:31:0x00a6], limit reached: 82 */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0074  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00f6  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0121 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:62:0x0188  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x01bf  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x01d6  */
            /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r10v0 */
            /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r10v2 */
            /* JADX WARN: Type inference failed for: r10v3 */
            /* JADX WARN: Type inference failed for: r10v7 */
            /* JADX WARN: Type inference failed for: r10v8 */
            /* JADX WARN: Type inference failed for: r11v0 */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r11v2 */
            /* JADX WARN: Type inference failed for: r11v3 */
            /* JADX WARN: Type inference failed for: r11v7 */
            /* JADX WARN: Type inference failed for: r11v8 */
            /* JADX WARN: Type inference failed for: r17v1 */
            /* JADX WARN: Type inference failed for: r17v2 */
            /* JADX WARN: Type inference failed for: r17v3, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r21v0, types: [fa0.d] */
            /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r7v0 */
            /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Integer, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r7v2, types: [com.ovolab.asw.consumer2.network.model.cart.Cart] */
            /* JADX WARN: Type inference failed for: r7v4 */
            /* JADX WARN: Type inference failed for: r7v8 */
            /* JADX WARN: Type inference failed for: r8v13 */
            /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r8v2 */
            /* JADX WARN: Type inference failed for: r8v21, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r8v24 */
            /* JADX WARN: Type inference failed for: r8v28 */
            /* JADX WARN: Type inference failed for: r8v29 */
            /* JADX WARN: Type inference failed for: r8v3 */
            /* JADX WARN: Type inference failed for: r8v30 */
            /* JADX WARN: Type inference failed for: r8v31 */
            /* JADX WARN: Type inference failed for: r8v32 */
            /* JADX WARN: Type inference failed for: r8v4, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r8v9 */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x011f -> B:6:0x0043). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r41) {
                /*
                    Method dump skipped, instruction units count: 488
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: fd0.t2.o.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(h5 h5Var, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f30176c = h5Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 m(t2 t2Var, boolean z11) {
            Object value;
            i70.b0 b0Var = t2Var._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, PaymentUiState.b((PaymentUiState) value, z11, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 67108862, null)));
            return l30.j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 n() {
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new o(this.f30176c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((o) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f30174a;
            if (i11 == 0) {
                l30.v.b(obj);
                C1993c6 c1993c6 = t2.this.cartUseCase;
                final t2 t2Var = t2.this;
                z30.l lVar = new z30.l() { // from class: fd0.u2
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return t2.o.m(t2Var, ((Boolean) obj2).booleanValue());
                    }
                };
                a aVar = new a(t2.this, this.f30176c, null);
                z30.a aVar2 = new z30.a() { // from class: fd0.v2
                    @Override // z30.a
                    public final Object invoke() {
                        return t2.o.n();
                    }
                };
                this.f30174a = 1;
                if (C1993c6.x(c1993c6, false, false, false, false, lVar, aVar, aVar2, null, null, this, 398, null) == objF) {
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

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$switchConsentStatus$1", f = "PaymentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class p extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30193a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Boolean f30195c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g0 f30196d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Boolean bool, g0 g0Var, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f30195c = bool;
            this.f30196d = g0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new p(this.f30195c, this.f30196d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((p) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            PaymentUiState paymentUiState;
            List listN1;
            q30.b.f();
            if (this.f30193a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i70.b0 b0Var = t2.this._uiState;
            Boolean bool = this.f30195c;
            g0 g0Var = this.f30196d;
            do {
                value = b0Var.getValue();
                paymentUiState = (PaymentUiState) value;
                List<g0> listE = paymentUiState.e();
                if (listE == null) {
                    listE = kotlin.collections.u.n();
                }
                listN1 = kotlin.collections.u.n1(listE);
                if (bool == null) {
                    if (listN1.contains(g0Var)) {
                        listN1.remove(g0Var);
                    } else {
                        listN1.add(g0Var);
                    }
                } else if (!bool.booleanValue() || listN1.contains(g0Var)) {
                    listN1.remove(g0Var);
                } else {
                    listN1.add(g0Var);
                }
            } while (!b0Var.d(value, PaymentUiState.b(paymentUiState, false, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, listN1, null, null, false, null, false, false, null, null, null, null, 67076095, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.PaymentViewModel$switchPayWithPoints$1", f = "PaymentViewModel.kt", l = {162, 164}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class q extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f30198b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f30200d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(boolean z11, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f30200d = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return t2.this.new q(this.f30200d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((q) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
        
            if (r0 == r6) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
        
            if (r0 == r6) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r40) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 222
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: fd0.t2.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(Application app2, C1993c6 cartUseCase, fd0.c adyenManager, na0.f cartRepository, ub0.a consentsUseCase, na0.k configurationsRepository) {
        PaymentUiState value;
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(cartUseCase, "cartUseCase");
        kotlin.jvm.internal.s.i(adyenManager, "adyenManager");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(consentsUseCase, "consentsUseCase");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        this.app = app2;
        this.cartUseCase = cartUseCase;
        this.adyenManager = adyenManager;
        this.cartRepository = cartRepository;
        this.consentsUseCase = consentsUseCase;
        this.configurationsRepository = configurationsRepository;
        i70.b0<PaymentUiState> b0VarA = i70.r0.a(new PaymentUiState(false, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 67108863, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.cartJob = f70.e2.b(null, 1, null);
        KVApp.Companion companion = KVApp.INSTANCE;
        this.cartController = companion.getApis().getCartController();
        this.giftCardController = companion.getApis().getGiftcardController();
        this.orderController = companion.getApis().getOrderController();
        Credentials credentials = OAuthManagerExtKt.getCredentials(companion.getOauth());
        do {
            value = b0VarA.getValue();
        } while (!b0VarA.d(value, PaymentUiState.b(value, false, null, null, null, null, null, null, null, null, credentials != null ? credentials.getUsername() : null, 0L, null, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 67108351, null)));
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new a(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        PaymentUiState value;
        i70.b0<PaymentUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, PaymentUiState.b(value, false, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 67043327, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q() {
        PaymentUiState value;
        i70.b0<PaymentUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, PaymentUiState.b(value, false, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 66846719, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new e(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DeliveryOrderEntryGroupUiModel> U(List<DeliveryOrderEntryGroup> deliveryOrderGroups, KVCartUiModel cartUiModel) {
        Cart cart;
        Address marketplaceDeliveryAddress;
        List<OrderEntry> entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : deliveryOrderGroups) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) obj;
            Boolean marketplace = deliveryOrderEntryGroup.getMarketplace();
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.s.e(marketplace, bool) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getDigital(), bool)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : deliveryOrderGroups) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup2 = (DeliveryOrderEntryGroup) obj2;
            Boolean marketplace2 = deliveryOrderEntryGroup2.getMarketplace();
            Boolean bool2 = Boolean.TRUE;
            if (kotlin.jvm.internal.s.e(marketplace2, bool2) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup2.getDigital(), bool2) && (entries = deliveryOrderEntryGroup2.getEntries()) != null && !entries.isEmpty()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : deliveryOrderGroups) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup3 = (DeliveryOrderEntryGroup) obj3;
            Boolean marketplace3 = deliveryOrderEntryGroup3.getMarketplace();
            Boolean bool3 = Boolean.TRUE;
            if (!kotlin.jvm.internal.s.e(marketplace3, bool3) && kotlin.jvm.internal.s.e(deliveryOrderEntryGroup3.getDigital(), bool3)) {
                arrayList3.add(obj3);
            }
        }
        int size = arrayList.size() + arrayList2.size() + arrayList3.size();
        List listC = kotlin.collections.u.c();
        ArrayList arrayList4 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            String strC = null;
            if (!it.hasNext()) {
                break;
            }
            DeliveryOrderEntryGroup deliveryOrderEntryGroup4 = (DeliveryOrderEntryGroup) it.next();
            n6 n6Var = n6.FP;
            String string = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, 1, Integer.valueOf(size));
            List<OrderEntry> entries2 = deliveryOrderEntryGroup4.getEntries();
            DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModelB = p6.b(deliveryOrderEntryGroup4, 1, string, this.app.getString(nl.kruidvat.voordeelkaart.R.string.fp_checkout_seller), entries2 != null ? this.app.getString(nl.kruidvat.voordeelkaart.R.string.item_overview_subtitle_products, Integer.valueOf(entries2.size())) : null, n6Var);
            Address deliveryAddress = deliveryOrderEntryGroup4.getDeliveryAddress();
            if (deliveryAddress != null) {
                strC = C1420a.c(deliveryAddress);
            }
            arrayList4.add(DeliveryOrderEntryGroupUiModel.b(deliveryOrderEntryGroupUiModelB, null, 0, null, null, null, null, null, false, null, null, null, null, null, strC, null, null, null, 122879, null));
        }
        listC.addAll(arrayList4);
        ArrayList arrayList5 = new ArrayList(kotlin.collections.u.y(arrayList3, 10));
        int i11 = 0;
        for (Object obj4 : arrayList3) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            arrayList5.add(p6.c((DeliveryOrderEntryGroup) obj4, arrayList.size() + i11 + 1, size > 1 ? this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, Integer.valueOf(i11 + arrayList.size() + 1), Integer.valueOf(size)) : null, this.app.getString(nl.kruidvat.voordeelkaart.R.string.fp_checkout_seller), null, n6.DIGITAL, 8, null));
            i11 = i12;
        }
        listC.addAll(arrayList5);
        ArrayList arrayList6 = new ArrayList(kotlin.collections.u.y(arrayList2, 10));
        int i13 = 0;
        for (Object obj5 : arrayList2) {
            int i14 = i13 + 1;
            if (i13 < 0) {
                kotlin.collections.u.x();
            }
            DeliveryOrderEntryGroup deliveryOrderEntryGroup5 = (DeliveryOrderEntryGroup) obj5;
            n6 n6Var2 = n6.TP;
            int size2 = arrayList.size() + i13 + arrayList3.size() + 1;
            String string2 = size > 1 ? this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, Integer.valueOf(i13 + arrayList.size() + arrayList3.size() + 1), Integer.valueOf(size)) : null;
            Application application = this.app;
            String shopName = deliveryOrderEntryGroup5.getShopName();
            if (shopName == null) {
                shopName = "";
            }
            arrayList6.add(DeliveryOrderEntryGroupUiModel.b(p6.c(deliveryOrderEntryGroup5, size2, string2, application.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_3p_seller, shopName), null, n6Var2, 8, null), null, 0, null, null, null, null, null, false, null, null, null, null, null, (cartUiModel == null || (cart = cartUiModel.getCart()) == null || (marketplaceDeliveryAddress = cart.getMarketplaceDeliveryAddress()) == null) ? null : C1420a.c(marketplaceDeliveryAddress), null, null, null, 122879, null));
            i13 = i14;
        }
        listC.addAll(arrayList6);
        return kotlin.collections.u.a(listC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x018a, code lost:
    
        r3 = r2.getDate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0275, code lost:
    
        r2 = r2.getDeliveryPromiseStart();
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V(sb0.h5 r17, com.ovolab.asw.consumer2.network.model.cart.Cart r18, kotlin.coroutines.Continuation<? super java.lang.String> r19) {
        /*
            Method dump skipped, instruction units count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fd0.t2.V(sb0.h5, com.ovolab.asw.consumer2.network.model.cart.Cart, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new h(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y(String currentPaymentCode) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new i(currentPaymentCode, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new k(null), 2, null);
    }

    public static /* synthetic */ void i0(t2 t2Var, g0 g0Var, Boolean bool, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bool = null;
        }
        t2Var.h0(g0Var, bool);
    }

    public final void N(GiftCard giftCard) {
        kotlin.jvm.internal.s.i(giftCard, "giftCard");
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new c(giftCard, this, null), 2, null);
    }

    public final void P() {
        PaymentUiState value;
        i70.b0<PaymentUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, PaymentUiState.b(value, false, null, null, null, null, null, null, null, null, null, System.currentTimeMillis(), null, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 33553407, null)));
    }

    public final void R() {
        PaymentUiState value;
        i70.b0<PaymentUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, PaymentUiState.b(value, false, null, null, null, null, null, null, null, null, null, 0L, null, null, false, false, null, null, null, false, null, false, false, null, null, null, null, 66977791, null)));
    }

    public final void S() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new d(null), 2, null);
    }

    public final void W(String giftCardNumber) {
        kotlin.jvm.internal.s.i(giftCardNumber, "giftCardNumber");
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new g(giftCardNumber, null), 2, null);
    }

    public final void Z() {
        f70.k.d(androidx.view.e1.a(this), null, null, new j(null), 3, null);
    }

    public final i70.p0<PaymentUiState> b0() {
        return this.uiState;
    }

    public final void c0(eg.n result) {
        f70.k.d(androidx.view.e1.a(this), null, null, new l(result, this, null), 3, null);
    }

    public final void d0(GiftCard giftCard) {
        kotlin.jvm.internal.s.i(giftCard, "giftCard");
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new m(giftCard, null), 2, null);
    }

    public final void e0(PaymentModeUiModel paymentMode) {
        kotlin.jvm.internal.s.i(paymentMode, "paymentMode");
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new n(paymentMode, null), 2, null);
    }

    public final void f0(String selectedCheckoutType) {
        h5 next;
        b2.a.a(this.cartJob, null, 1, null);
        this.cartJob = f70.e2.b(null, 1, null);
        Iterator<h5> it = h5.c().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.s.e(next.getCode(), selectedCheckoutType)) {
                    break;
                }
            }
        }
        h5 h5Var = next;
        if (h5Var == null) {
            return;
        }
        f70.k.d(androidx.view.e1.a(this), f70.e1.b().plus(this.cartJob), null, new o(h5Var, null), 2, null);
    }

    public final void g0() {
        b2.a.a(this.cartJob, null, 1, null);
        this.cartJob = f70.e2.b(null, 1, null);
    }

    public final void h0(g0 consent, Boolean isChecked) {
        kotlin.jvm.internal.s.i(consent, "consent");
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new p(isChecked, consent, null), 2, null);
    }

    public final void j0(boolean isSwitched) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new q(isSwitched, null), 2, null);
    }
}
