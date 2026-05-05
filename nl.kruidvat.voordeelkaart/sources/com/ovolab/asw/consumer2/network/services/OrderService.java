package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.RepeatOrder;
import com.ovolab.asw.consumer2.network.model.order.EGiftCard;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderHistory;
import com.ovolab.asw.consumer2.network.model.order.OrderProceed;
import com.ovolab.asw.consumer2.network.model.order.PaymentReturn;
import gk0.y;
import java.util.Map;
import jk0.a;
import jk0.f;
import jk0.n;
import jk0.o;
import jk0.p;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.e;
import l30.j0;

/* JADX INFO: compiled from: OrderService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JZ\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\r\u0010\u000eJZ\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\r\u0010\u000fJZ\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0010\u0010\u000eJ4\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0013\u0010\u0014J4\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0015J4\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0016\u0010\u0014J4\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0017\u0010\u0014J>\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u001b\u0010\u001cJ>\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u001e\u001a\u00020\u001dH§@¢\u0006\u0004\b\u001f\u0010 J*\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u0002H§@¢\u0006\u0004\b\"\u0010#J>\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u001e\u001a\u00020\u001dH§@¢\u0006\u0004\b$\u0010 JJ\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0014\b\u0001\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010%H§@¢\u0006\u0004\b\u001f\u0010'JJ\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\n\b\u0003\u0010)\u001a\u0004\u0018\u00010(2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u001e\u001a\u00020\u001dH§@¢\u0006\u0004\b*\u0010+J*\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u0002H§@¢\u0006\u0004\b-\u0010#J@\u0010/\u001a\b\u0012\u0004\u0012\u00020,0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00022\u0014\b\u0001\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010%H§@¢\u0006\u0004\b/\u00100JZ\u00101\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b1\u0010\u000eJ>\u00105\u001a\b\u0012\u0004\u0012\u00020!0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u00102\u001a\u00020\u00062\b\b\u0001\u00104\u001a\u000203H§@¢\u0006\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/OrderService;", "", "", "userId", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "", "currentPage", "pageSize", "sort", "statuses", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;", "getUserOrderHistory", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInStoreUserOrderHistory", "code", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "getOrderDetail", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInStoreOrderDetail", "getOfflineOrderDetail", "orderCode", "cartId", "Lcom/ovolab/asw/consumer2/network/model/cart/RepeatOrder;", "buyAgain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed;", "body", "placeOrder", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "cancelOrder", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "placeOrderDetail", "", "jsonBody", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newsletterSubscription", "placeOrderV2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentReturn;", "getPaymentStatus", "requestBody", "requestPaymentStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserOfflineOrderHistory", "entryNumber", "Lcom/ovolab/asw/consumer2/network/model/order/EGiftCard;", "eGiftCard", "updateEGiftCard", "(Ljava/lang/String;Ljava/lang/String;ILcom/ovolab/asw/consumer2/network/model/order/EGiftCard;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface OrderService {

    /* JADX INFO: compiled from: OrderService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object placeOrderV2$default(OrderService orderService, String str, String str2, Boolean bool, FieldsRequested fieldsRequested, OrderProceed orderProceed, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeOrderV2");
            }
            if ((i11 & 4) != 0) {
                bool = null;
            }
            return orderService.placeOrderV2(str, str2, bool, fieldsRequested, orderProceed, continuation);
        }
    }

    @o("users/{userId}/orders/{orderCode}/replicate")
    Object buyAgain(@s("userId") String str, @s("orderCode") String str2, @t("cartId") String str3, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<RepeatOrder>> continuation);

    @p("users/{userId}/orders/{orderCode}/cancel")
    Object cancelOrder(@s("userId") String str, @s("orderCode") String str2, Continuation<? super y<j0>> continuation);

    @f("users/{userId}/orders/offline/{code}")
    Object getInStoreOrderDetail(@s("code") String str, @s("userId") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Order>> continuation);

    @f("users/{userId}/orders/offline")
    Object getInStoreUserOrderHistory(@s("userId") String str, @t("fields") FieldsRequested fieldsRequested, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str2, @t("statuses") String str3, Continuation<? super y<OrderHistory>> continuation);

    @f("users/{userId}/orders/offline/{code}")
    Object getOfflineOrderDetail(@s("code") String str, @s("userId") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Order>> continuation);

    @f("users/{userId}/orders/{code}")
    Object getOrderDetail(@s("code") String str, @s("userId") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Order>> continuation);

    @f("users/{userId}/orders/{code}")
    Object getOrderDetail(@s("code") String str, @s("userId") String str2, @t("fields") String str3, Continuation<? super y<Order>> continuation);

    @o("users/{userId}/orders/{orderCode}/paymentstatus")
    Object getPaymentStatus(@s("userId") String str, @s("orderCode") String str2, Continuation<? super y<PaymentReturn>> continuation);

    @f("users/{userId}/orders/offline")
    Object getUserOfflineOrderHistory(@s("userId") String str, @t("fields") FieldsRequested fieldsRequested, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str2, @t("statuses") String str3, Continuation<? super y<OrderHistory>> continuation);

    @f("users/{userId}/orders")
    Object getUserOrderHistory(@s("userId") String str, @t("fields") FieldsRequested fieldsRequested, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str2, @t("statuses") String str3, Continuation<? super y<OrderHistory>> continuation);

    @f("users/{userId}/orders")
    Object getUserOrderHistory(@s("userId") String str, @t("fields") String str2, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("sort") String str3, @t("statuses") String str4, Continuation<? super y<OrderHistory>> continuation);

    @o("common/users/{userId}/orders")
    @e
    Object placeOrder(@s("userId") String str, @t("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, @a OrderProceed orderProceed, Continuation<? super y<Order>> continuation);

    @o("users/{userId}/orders")
    Object placeOrder(@s("userId") String str, @t("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, @a Map<String, Object> map, Continuation<? super y<Order>> continuation);

    @o("common/users/{userId}/orders")
    Object placeOrderDetail(@s("userId") String str, @t("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, @a OrderProceed orderProceed, Continuation<? super y<Order>> continuation);

    @o("common/users/{userId}/orders")
    Object placeOrderV2(@s("userId") String str, @t("cartId") String str2, @t("newsletterSubscription") Boolean bool, @t("fields") FieldsRequested fieldsRequested, @a OrderProceed orderProceed, Continuation<? super y<Order>> continuation);

    @o("users/{userId}/orders/{orderCode}/paymentstatus")
    Object requestPaymentStatus(@s("userId") String str, @s("orderCode") String str2, @a Map<String, Object> map, Continuation<? super y<PaymentReturn>> continuation);

    @n("users/{userId}/orders/{orderCode}/egiftcards/{entryNumber}")
    Object updateEGiftCard(@s("userId") String str, @s("orderCode") String str2, @s("entryNumber") int i11, @a EGiftCard eGiftCard, Continuation<? super y<j0>> continuation);
}
