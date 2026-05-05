package jg;

import android.content.ComponentName;
import androidx.view.s0;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.PaymentMethodsApiResponse;
import com.adyen.threeds2.R;
import kg.OrderModel;
import kotlin.Metadata;
import wk.SessionDetails;
import xg.GiftCardComponentState;

/* JADX INFO: compiled from: DropInSavedStateHandleContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR/\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R/\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R/\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u000b\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR/\u0010&\u001a\u0004\u0018\u00010 2\b\u0010\u000b\u001a\u0004\u0018\u00010 8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R/\u0010+\u001a\u0004\u0018\u00010'2\b\u0010\u000b\u001a\u0004\u0018\u00010'8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b!\u0010(\"\u0004\b)\u0010*R/\u0010.\u001a\u0004\u0018\u00010 2\b\u0010\u000b\u001a\u0004\u0018\u00010 8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\r\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R/\u00103\u001a\u0004\u0018\u00010/2\b\u0010\u000b\u001a\u0004\u0018\u00010/8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\r\u001a\u0004\b\u0006\u00100\"\u0004\b1\u00102R/\u00108\u001a\u0004\u0018\u0001042\b\u0010\u000b\u001a\u0004\u0018\u0001048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\r\u001a\u0004\b\f\u00105\"\u0004\b6\u00107R/\u0010=\u001a\u0004\u0018\u0001092\b\u0010\u000b\u001a\u0004\u0018\u0001098F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010\r\u001a\u0004\b\u001a\u0010:\"\u0004\b;\u0010<¨\u0006>"}, d2 = {"Ljg/r;", "Lef/x;", "Landroidx/lifecycle/s0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/s0;)V", "a", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "Ldf/i;", "<set-?>", "b", "Lef/y;", "c", "()Ldf/i;", "setCheckoutConfiguration", "(Ldf/i;)V", "checkoutConfiguration", "Landroid/content/ComponentName;", "f", "()Landroid/content/ComponentName;", "setServiceComponentName", "(Landroid/content/ComponentName;)V", "serviceComponentName", "Lwk/a;", "d", "g", "()Lwk/a;", "n", "(Lwk/a;)V", "sessionDetails", "", "e", "h", "()Ljava/lang/Boolean;", "o", "(Ljava/lang/Boolean;)V", "isSessionsFlowTakenOver", "Lcom/adyen/checkout/components/core/PaymentMethodsApiResponse;", "()Lcom/adyen/checkout/components/core/PaymentMethodsApiResponse;", "m", "(Lcom/adyen/checkout/components/core/PaymentMethodsApiResponse;)V", "paymentMethodsApiResponse", "i", "p", "isWaitingResult", "Lxg/d;", "()Lxg/d;", "j", "(Lxg/d;)V", "cachedGiftCardComponentState", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "k", "(Lcom/adyen/checkout/components/core/Amount;)V", "cachedPartialPaymentAmount", "Lkg/k;", "()Lkg/k;", "l", "(Lkg/k;)V", "currentOrder", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r implements ef.x {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f42139k = {kotlin.jvm.internal.o0.f(new kotlin.jvm.internal.z(r.class, "checkoutConfiguration", "getCheckoutConfiguration()Lcom/adyen/checkout/components/core/CheckoutConfiguration;", 0)), kotlin.jvm.internal.o0.f(new kotlin.jvm.internal.z(r.class, "serviceComponentName", "getServiceComponentName()Landroid/content/ComponentName;", 0)), kotlin.jvm.internal.o0.f(new kotlin.jvm.internal.z(r.class, "sessionDetails", "getSessionDetails()Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDetails;", 0)), kotlin.jvm.internal.o0.f(new kotlin.jvm.internal.z(r.class, "isSessionsFlowTakenOver", "isSessionsFlowTakenOver()Ljava/lang/Boolean;", 0)), kotlin.jvm.internal.o0.f(new kotlin.jvm.internal.z(r.class, "paymentMethodsApiResponse", "getPaymentMethodsApiResponse()Lcom/adyen/checkout/components/core/PaymentMethodsApiResponse;", 0)), kotlin.jvm.internal.o0.f(new kotlin.jvm.internal.z(r.class, "isWaitingResult", "isWaitingResult()Ljava/lang/Boolean;", 0)), kotlin.jvm.internal.o0.f(new kotlin.jvm.internal.z(r.class, "cachedGiftCardComponentState", "getCachedGiftCardComponentState()Lcom/adyen/checkout/giftcard/GiftCardComponentState;", 0)), kotlin.jvm.internal.o0.f(new kotlin.jvm.internal.z(r.class, "cachedPartialPaymentAmount", "getCachedPartialPaymentAmount()Lcom/adyen/checkout/components/core/Amount;", 0)), kotlin.jvm.internal.o0.f(new kotlin.jvm.internal.z(r.class, "currentOrder", "getCurrentOrder()Lcom/adyen/checkout/dropin/internal/ui/model/OrderModel;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ef.y checkoutConfiguration;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ef.y serviceComponentName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ef.y sessionDetails;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ef.y isSessionsFlowTakenOver;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ef.y paymentMethodsApiResponse;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ef.y isWaitingResult;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ef.y cachedGiftCardComponentState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ef.y cachedPartialPaymentAmount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final ef.y currentOrder;

    public r(s0 savedStateHandle) {
        kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.checkoutConfiguration = new ef.y("CHECKOUT_CONFIGURATION_KEY");
        this.serviceComponentName = new ef.y("DROP_IN_SERVICE_KEY");
        this.sessionDetails = new ef.y("SESSION_KEY");
        this.isSessionsFlowTakenOver = new ef.y("IS_SESSIONS_FLOW_TAKEN_OVER_KEY");
        this.paymentMethodsApiResponse = new ef.y("PAYMENT_METHODS_RESPONSE_KEY");
        this.isWaitingResult = new ef.y("IS_WAITING_FOR_RESULT_KEY");
        this.cachedGiftCardComponentState = new ef.y("CACHED_GIFT_CARD");
        this.cachedPartialPaymentAmount = new ef.y("PARTIAL_PAYMENT_AMOUNT");
        this.currentOrder = new ef.y("CURRENT_ORDER");
    }

    public final GiftCardComponentState a() {
        return (GiftCardComponentState) this.cachedGiftCardComponentState.getValue(this, f42139k[6]);
    }

    public final Amount b() {
        return (Amount) this.cachedPartialPaymentAmount.getValue(this, f42139k[7]);
    }

    public final df.i c() {
        return (df.i) this.checkoutConfiguration.getValue(this, f42139k[0]);
    }

    public final OrderModel d() {
        return (OrderModel) this.currentOrder.getValue(this, f42139k[8]);
    }

    public final PaymentMethodsApiResponse e() {
        return (PaymentMethodsApiResponse) this.paymentMethodsApiResponse.getValue(this, f42139k[4]);
    }

    public final ComponentName f() {
        return (ComponentName) this.serviceComponentName.getValue(this, f42139k[1]);
    }

    public final SessionDetails g() {
        return (SessionDetails) this.sessionDetails.getValue(this, f42139k[2]);
    }

    public final Boolean h() {
        return (Boolean) this.isSessionsFlowTakenOver.getValue(this, f42139k[3]);
    }

    public final Boolean i() {
        return (Boolean) this.isWaitingResult.getValue(this, f42139k[5]);
    }

    public final void j(GiftCardComponentState giftCardComponentState) {
        this.cachedGiftCardComponentState.a(this, f42139k[6], giftCardComponentState);
    }

    public final void k(Amount amount) {
        this.cachedPartialPaymentAmount.a(this, f42139k[7], amount);
    }

    public final void l(OrderModel orderModel) {
        this.currentOrder.a(this, f42139k[8], orderModel);
    }

    public final void m(PaymentMethodsApiResponse paymentMethodsApiResponse) {
        this.paymentMethodsApiResponse.a(this, f42139k[4], paymentMethodsApiResponse);
    }

    public final void n(SessionDetails sessionDetails) {
        this.sessionDetails.a(this, f42139k[2], sessionDetails);
    }

    public final void o(Boolean bool) {
        this.isSessionsFlowTakenOver.a(this, f42139k[3], bool);
    }

    public final void p(Boolean bool) {
        this.isWaitingResult.a(this, f42139k[5], bool);
    }

    @Override // ef.x
    /* JADX INFO: renamed from: x, reason: from getter */
    public s0 getSavedStateHandle() {
        return this.savedStateHandle;
    }
}
