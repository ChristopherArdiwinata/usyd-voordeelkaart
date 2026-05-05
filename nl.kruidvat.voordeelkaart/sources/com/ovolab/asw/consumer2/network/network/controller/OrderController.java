package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.SortType;
import com.ovolab.asw.consumer2.network.model.cart.RepeatOrder;
import com.ovolab.asw.consumer2.network.model.order.EGiftCard;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderHistory;
import com.ovolab.asw.consumer2.network.model.order.OrderProceed;
import com.ovolab.asw.consumer2.network.model.order.PaymentReturn;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.OrderService;
import gk0.y;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.e;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: OrderController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JF\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013Jb\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ`\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u001b\u0010\u001dJb\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u001e\u0010\u001cJ>\u0010!\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u000e0\f2\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b!\u0010\"J<\u0010!\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u000e0\f2\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b!\u0010#Jb\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b$\u0010\u001cJ>\u0010%\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u000e0\f2\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b%\u0010\"J>\u0010&\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u000e0\f2\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0087@¢\u0006\u0004\b&\u0010\"J4\u0010(\u001a\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u000e0\f2\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b(\u0010\u0013JF\u0010+\u001a\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u000e0\f2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010)H\u0086@¢\u0006\u0004\b+\u0010,Jb\u00102\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010-2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0087@¢\u0006\u0004\b2\u00103Jr\u00105\u001a$\u0012\u0006\b\u0001\u0012\u00020 \u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020 0\u000e0\fj\b\u0012\u0004\u0012\u00020 `42\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010-2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b5\u00103JR\u00102\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010)H\u0086@¢\u0006\u0004\b2\u00107Jj\u00102\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u00109\u001a\u0002082\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010-H\u0086@¢\u0006\u0004\b2\u0010:Jz\u00105\u001a$\u0012\u0006\b\u0001\u0012\u00020 \u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020 0\u000e0\fj\b\u0012\u0004\u0012\u00020 `42\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u00109\u001a\u0002082\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010-H\u0086@¢\u0006\u0004\b5\u0010:Jv\u0010=\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u00109\u001a\u0002082\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010-H\u0086@¢\u0006\u0004\b=\u0010>JT\u0010B\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0011\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u000e0\fj\b\u0012\u0004\u0012\u00020\u0011`42\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u00142\u0006\u0010A\u001a\u00020@H\u0086@¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010D¨\u0006E"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "", "Lcom/ovolab/asw/consumer2/network/services/OrderService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/OrderService;)V", "", "userId", "orderCode", "cartId", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/cart/RepeatOrder;", "Lgk0/y;", "buyAgain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "cancelOrder", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "currentPage", "pageSize", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "sort", "statuses", "Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;", "getUserOrderHistory", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;IILcom/ovolab/asw/consumer2/network/model/SortType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;IILcom/ovolab/asw/consumer2/network/model/SortType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInStoreUserOrderHistory", "code", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "getUserOrderDetail", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserOfflineOrderHistory", "getUserOfflineOrderDetail", "getInStoreUserOrderDetail", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentReturn;", "getPaymentStatus", "", "data", "requestPaymentStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParametersEntry;", "paymentParameters", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$LegalInfo;", "legalInfo", "placeOrder", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "placeOrderDetail", "jsonBody", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "gdprInfo", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newsletterSubscriber", "placeOrderV2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entryNumber", "Lcom/ovolab/asw/consumer2/network/model/order/EGiftCard;", "eGiftCard", "updateEGiftCard", "(Ljava/lang/String;Ljava/lang/String;ILcom/ovolab/asw/consumer2/network/model/order/EGiftCard;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/OrderService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class OrderController {
    private final OrderService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$buyAgain$2, reason: invalid class name */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$buyAgain$2", f = "OrderController.kt", l = {26}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/cart/RepeatOrder;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<RepeatOrder>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $orderCode;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$orderCode = str2;
            this.$cartId = str3;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new AnonymousClass2(this.$userId, this.$orderCode, this.$cartId, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$orderCode;
            String str3 = this.$cartId;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object objBuyAgain = orderService.buyAgain(str, str2, str3, fieldsRequested, this);
            return objBuyAgain == objF ? objF : objBuyAgain;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<RepeatOrder>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$cancelOrder$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$cancelOrder$2", f = "OrderController.kt", l = {40}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16772 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $orderCode;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16772(String str, String str2, Continuation<? super C16772> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$orderCode = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16772(this.$userId, this.$orderCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$orderCode;
            this.label = 1;
            Object objCancelOrder = orderService.cancelOrder(str, str2, this);
            return objCancelOrder == objF ? objF : objCancelOrder;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16772) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$getInStoreUserOrderDetail$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$getInStoreUserOrderDetail$2", f = "OrderController.kt", l = {164}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16782 extends m implements l<Continuation<? super y<Order>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16782(String str, String str2, FieldsRequested fieldsRequested, Continuation<? super C16782> continuation) {
            super(1, continuation);
            this.$code = str;
            this.$userId = str2;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16782(this.$code, this.$userId, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$code;
            String str2 = this.$userId;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object inStoreOrderDetail = orderService.getInStoreOrderDetail(str, str2, fieldsRequested, this);
            return inStoreOrderDetail == objF ? objF : inStoreOrderDetail;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Order>> continuation) {
            return ((C16782) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$getInStoreUserOrderHistory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$getInStoreUserOrderHistory$2", f = "OrderController.kt", l = {R.styleable.AppCompatTheme_seekBarStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16792 extends m implements l<Continuation<? super y<OrderHistory>>, Object> {
        final /* synthetic */ int $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ SortType $sort;
        final /* synthetic */ String $statuses;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16792(String str, FieldsRequested fieldsRequested, int i11, int i12, SortType sortType, String str2, Continuation<? super C16792> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = fieldsRequested;
            this.$currentPage = i11;
            this.$pageSize = i12;
            this.$sort = sortType;
            this.$statuses = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16792(this.$userId, this.$fields, this.$currentPage, this.$pageSize, this.$sort, this.$statuses, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fields;
            Integer numD = kotlin.coroutines.jvm.internal.b.d(this.$currentPage);
            Integer numD2 = kotlin.coroutines.jvm.internal.b.d(this.$pageSize);
            SortType sortType = this.$sort;
            String code = sortType != null ? sortType.getCode() : null;
            String str2 = this.$statuses;
            this.label = 1;
            Object inStoreUserOrderHistory = orderService.getInStoreUserOrderHistory(str, fieldsRequested, numD, numD2, code, str2, this);
            return inStoreUserOrderHistory == objF ? objF : inStoreUserOrderHistory;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<OrderHistory>> continuation) {
            return ((C16792) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$getPaymentStatus$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$getPaymentStatus$2", f = "OrderController.kt", l = {173}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentReturn;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16802 extends m implements l<Continuation<? super y<PaymentReturn>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16802(String str, String str2, Continuation<? super C16802> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$code = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16802(this.$userId, this.$code, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$code;
            this.label = 1;
            Object paymentStatus = orderService.getPaymentStatus(str, str2, this);
            return paymentStatus == objF ? objF : paymentStatus;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<PaymentReturn>> continuation) {
            return ((C16802) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOfflineOrderDetail$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOfflineOrderDetail$2", f = "OrderController.kt", l = {153}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16812 extends m implements l<Continuation<? super y<Order>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16812(String str, String str2, FieldsRequested fieldsRequested, Continuation<? super C16812> continuation) {
            super(1, continuation);
            this.$code = str;
            this.$userId = str2;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16812(this.$code, this.$userId, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$code;
            String str2 = this.$userId;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object offlineOrderDetail = orderService.getOfflineOrderDetail(str, str2, fieldsRequested, this);
            return offlineOrderDetail == objF ? objF : offlineOrderDetail;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Order>> continuation) {
            return ((C16812) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOfflineOrderHistory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOfflineOrderHistory$2", f = "OrderController.kt", l = {136}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16822 extends m implements l<Continuation<? super y<OrderHistory>>, Object> {
        final /* synthetic */ int $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ SortType $sort;
        final /* synthetic */ String $statuses;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16822(String str, FieldsRequested fieldsRequested, int i11, int i12, SortType sortType, String str2, Continuation<? super C16822> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = fieldsRequested;
            this.$currentPage = i11;
            this.$pageSize = i12;
            this.$sort = sortType;
            this.$statuses = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16822(this.$userId, this.$fields, this.$currentPage, this.$pageSize, this.$sort, this.$statuses, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fields;
            Integer numD = kotlin.coroutines.jvm.internal.b.d(this.$currentPage);
            Integer numD2 = kotlin.coroutines.jvm.internal.b.d(this.$pageSize);
            SortType sortType = this.$sort;
            String code = sortType != null ? sortType.getCode() : null;
            String str2 = this.$statuses;
            this.label = 1;
            Object userOfflineOrderHistory = orderService.getUserOfflineOrderHistory(str, fieldsRequested, numD, numD2, code, str2, this);
            return userOfflineOrderHistory == objF ? objF : userOfflineOrderHistory;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<OrderHistory>> continuation) {
            return ((C16822) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOrderDetail$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOrderDetail$2", f = "OrderController.kt", l = {R.styleable.AppCompatTheme_toolbarStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16832 extends m implements l<Continuation<? super y<Order>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16832(String str, String str2, FieldsRequested fieldsRequested, Continuation<? super C16832> continuation) {
            super(1, continuation);
            this.$code = str;
            this.$userId = str2;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16832(this.$code, this.$userId, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$code;
            String str2 = this.$userId;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object orderDetail = orderService.getOrderDetail(str, str2, fieldsRequested, this);
            return orderDetail == objF ? objF : orderDetail;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Order>> continuation) {
            return ((C16832) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOrderDetail$4, reason: invalid class name */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOrderDetail$4", f = "OrderController.kt", l = {R.styleable.AppCompatTheme_windowFixedWidthMinor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass4 extends m implements l<Continuation<? super y<Order>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ String $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, String str2, String str3, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$code = str;
            this.$userId = str2;
            this.$fields = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new AnonymousClass4(this.$code, this.$userId, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$code;
            String str2 = this.$userId;
            String str3 = this.$fields;
            this.label = 1;
            Object orderDetail = orderService.getOrderDetail(str, str2, str3, this);
            return orderDetail == objF ? objF : orderDetail;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Order>> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOrderHistory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOrderHistory$2", f = "OrderController.kt", l = {R.styleable.AppCompatTheme_colorError}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16842 extends m implements l<Continuation<? super y<OrderHistory>>, Object> {
        final /* synthetic */ int $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ SortType $sort;
        final /* synthetic */ String $statuses;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16842(String str, FieldsRequested fieldsRequested, int i11, int i12, SortType sortType, String str2, Continuation<? super C16842> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = fieldsRequested;
            this.$currentPage = i11;
            this.$pageSize = i12;
            this.$sort = sortType;
            this.$statuses = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16842(this.$userId, this.$fields, this.$currentPage, this.$pageSize, this.$sort, this.$statuses, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fields;
            Integer numD = kotlin.coroutines.jvm.internal.b.d(this.$currentPage);
            Integer numD2 = kotlin.coroutines.jvm.internal.b.d(this.$pageSize);
            SortType sortType = this.$sort;
            String code = sortType != null ? sortType.getCode() : null;
            String str2 = this.$statuses;
            this.label = 1;
            Object userOrderHistory = orderService.getUserOrderHistory(str, fieldsRequested, numD, numD2, code, str2, this);
            return userOrderHistory == objF ? objF : userOrderHistory;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<OrderHistory>> continuation) {
            return ((C16842) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOrderHistory$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$getUserOrderHistory$4", f = "OrderController.kt", l = {76}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16854 extends m implements l<Continuation<? super y<OrderHistory>>, Object> {
        final /* synthetic */ int $currentPage;
        final /* synthetic */ String $fields;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ SortType $sort;
        final /* synthetic */ String $statuses;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16854(String str, String str2, int i11, int i12, SortType sortType, String str3, Continuation<? super C16854> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = str2;
            this.$currentPage = i11;
            this.$pageSize = i12;
            this.$sort = sortType;
            this.$statuses = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16854(this.$userId, this.$fields, this.$currentPage, this.$pageSize, this.$sort, this.$statuses, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$fields;
            Integer numD = kotlin.coroutines.jvm.internal.b.d(this.$currentPage);
            Integer numD2 = kotlin.coroutines.jvm.internal.b.d(this.$pageSize);
            SortType sortType = this.$sort;
            String code = sortType != null ? sortType.getCode() : null;
            String str3 = this.$statuses;
            this.label = 1;
            Object userOrderHistory = orderService.getUserOrderHistory(str, str2, numD, numD2, code, str3, this);
            return userOrderHistory == objF ? objF : userOrderHistory;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<OrderHistory>> continuation) {
            return ((C16854) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrder$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrder$2", f = "OrderController.kt", l = {196}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16862 extends m implements l<Continuation<? super y<Order>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ List<OrderProceed.LegalInfo> $legalInfo;
        final /* synthetic */ List<OrderProceed.AdditionalPaymentParametersEntry> $paymentParameters;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16862(String str, String str2, FieldsRequested fieldsRequested, List<OrderProceed.AdditionalPaymentParametersEntry> list, List<OrderProceed.LegalInfo> list2, Continuation<? super C16862> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$fields = fieldsRequested;
            this.$paymentParameters = list;
            this.$legalInfo = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16862(this.$userId, this.$cartId, this.$fields, this.$paymentParameters, this.$legalInfo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            FieldsRequested fieldsRequested = this.$fields;
            OrderProceed orderProceed = new OrderProceed(null, new OrderProceed.AdditionalPaymentParameters(null, this.$paymentParameters, 1, null), this.$legalInfo, 1, null);
            this.label = 1;
            Object objPlaceOrder = orderService.placeOrder(str, str2, fieldsRequested, orderProceed, this);
            return objPlaceOrder == objF ? objF : objPlaceOrder;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Order>> continuation) {
            return ((C16862) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrder$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrder$4", f = "OrderController.kt", l = {235}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16874 extends m implements l<Continuation<? super y<Order>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Map<String, Object> $jsonBody;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16874(String str, String str2, FieldsRequested fieldsRequested, Map<String, Object> map, Continuation<? super C16874> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$fields = fieldsRequested;
            this.$jsonBody = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16874(this.$userId, this.$cartId, this.$fields, this.$jsonBody, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            FieldsRequested fieldsRequested = this.$fields;
            Map<String, Object> map = this.$jsonBody;
            this.label = 1;
            Object objPlaceOrder = orderService.placeOrder(str, str2, fieldsRequested, map, this);
            return objPlaceOrder == objF ? objF : objPlaceOrder;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Order>> continuation) {
            return ((C16874) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrder$6, reason: invalid class name */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrder$6", f = "OrderController.kt", l = {253}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass6 extends m implements l<Continuation<? super y<Order>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ OrderProceed.GDPRInfo $gdprInfo;
        final /* synthetic */ List<OrderProceed.LegalInfo> $legalInfo;
        final /* synthetic */ List<OrderProceed.AdditionalPaymentParametersEntry> $paymentParameters;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(String str, String str2, FieldsRequested fieldsRequested, OrderProceed.GDPRInfo gDPRInfo, List<OrderProceed.AdditionalPaymentParametersEntry> list, List<OrderProceed.LegalInfo> list2, Continuation<? super AnonymousClass6> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$fields = fieldsRequested;
            this.$gdprInfo = gDPRInfo;
            this.$paymentParameters = list;
            this.$legalInfo = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new AnonymousClass6(this.$userId, this.$cartId, this.$fields, this.$gdprInfo, this.$paymentParameters, this.$legalInfo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            FieldsRequested fieldsRequested = this.$fields;
            OrderProceed orderProceed = new OrderProceed(this.$gdprInfo, new OrderProceed.AdditionalPaymentParameters(null, this.$paymentParameters, 1, null), this.$legalInfo);
            this.label = 1;
            Object objPlaceOrder = orderService.placeOrder(str, str2, fieldsRequested, orderProceed, this);
            return objPlaceOrder == objF ? objF : objPlaceOrder;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Order>> continuation) {
            return ((AnonymousClass6) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrderDetail$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrderDetail$2", f = "OrderController.kt", l = {216}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16882 extends m implements l<Continuation<? super y<Order>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ List<OrderProceed.LegalInfo> $legalInfo;
        final /* synthetic */ List<OrderProceed.AdditionalPaymentParametersEntry> $paymentParameters;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16882(String str, String str2, FieldsRequested fieldsRequested, List<OrderProceed.AdditionalPaymentParametersEntry> list, List<OrderProceed.LegalInfo> list2, Continuation<? super C16882> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$fields = fieldsRequested;
            this.$paymentParameters = list;
            this.$legalInfo = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16882(this.$userId, this.$cartId, this.$fields, this.$paymentParameters, this.$legalInfo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            FieldsRequested fieldsRequested = this.$fields;
            OrderProceed orderProceed = new OrderProceed(null, new OrderProceed.AdditionalPaymentParameters(null, this.$paymentParameters, 1, null), this.$legalInfo, 1, null);
            this.label = 1;
            Object objPlaceOrderDetail = orderService.placeOrderDetail(str, str2, fieldsRequested, orderProceed, this);
            return objPlaceOrderDetail == objF ? objF : objPlaceOrderDetail;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Order>> continuation) {
            return ((C16882) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrderDetail$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrderDetail$4", f = "OrderController.kt", l = {277}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16894 extends m implements l<Continuation<? super y<Order>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ OrderProceed.GDPRInfo $gdprInfo;
        final /* synthetic */ List<OrderProceed.LegalInfo> $legalInfo;
        final /* synthetic */ List<OrderProceed.AdditionalPaymentParametersEntry> $paymentParameters;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16894(String str, String str2, FieldsRequested fieldsRequested, OrderProceed.GDPRInfo gDPRInfo, List<OrderProceed.AdditionalPaymentParametersEntry> list, List<OrderProceed.LegalInfo> list2, Continuation<? super C16894> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$fields = fieldsRequested;
            this.$gdprInfo = gDPRInfo;
            this.$paymentParameters = list;
            this.$legalInfo = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16894(this.$userId, this.$cartId, this.$fields, this.$gdprInfo, this.$paymentParameters, this.$legalInfo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            FieldsRequested fieldsRequested = this.$fields;
            OrderProceed orderProceed = new OrderProceed(this.$gdprInfo, new OrderProceed.AdditionalPaymentParameters(null, this.$paymentParameters, 1, null), this.$legalInfo);
            this.label = 1;
            Object objPlaceOrderDetail = orderService.placeOrderDetail(str, str2, fieldsRequested, orderProceed, this);
            return objPlaceOrderDetail == objF ? objF : objPlaceOrderDetail;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Order>> continuation) {
            return ((C16894) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrderV2$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$placeOrderV2$2", f = "OrderController.kt", l = {302}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16902 extends m implements l<Continuation<? super y<Order>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ OrderProceed.GDPRInfo $gdprInfo;
        final /* synthetic */ List<OrderProceed.LegalInfo> $legalInfo;
        final /* synthetic */ Boolean $newsletterSubscriber;
        final /* synthetic */ List<OrderProceed.AdditionalPaymentParametersEntry> $paymentParameters;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16902(String str, String str2, Boolean bool, FieldsRequested fieldsRequested, OrderProceed.GDPRInfo gDPRInfo, List<OrderProceed.AdditionalPaymentParametersEntry> list, List<OrderProceed.LegalInfo> list2, Continuation<? super C16902> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$newsletterSubscriber = bool;
            this.$fields = fieldsRequested;
            this.$gdprInfo = gDPRInfo;
            this.$paymentParameters = list;
            this.$legalInfo = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16902(this.$userId, this.$cartId, this.$newsletterSubscriber, this.$fields, this.$gdprInfo, this.$paymentParameters, this.$legalInfo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            Boolean bool = this.$newsletterSubscriber;
            FieldsRequested fieldsRequested = this.$fields;
            OrderProceed orderProceed = new OrderProceed(this.$gdprInfo, new OrderProceed.AdditionalPaymentParameters(null, this.$paymentParameters, 1, null), this.$legalInfo);
            this.label = 1;
            Object objPlaceOrderV2 = orderService.placeOrderV2(str, str2, bool, fieldsRequested, orderProceed, this);
            return objPlaceOrderV2 == objF ? objF : objPlaceOrderV2;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Order>> continuation) {
            return ((C16902) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$requestPaymentStatus$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$requestPaymentStatus$2", f = "OrderController.kt", l = {183}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentReturn;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16912 extends m implements l<Continuation<? super y<PaymentReturn>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ Map<String, Object> $data;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16912(String str, String str2, Map<String, ? extends Object> map, Continuation<? super C16912> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$code = str2;
            this.$data = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16912(this.$userId, this.$code, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$code;
            Map<String, Object> map = this.$data;
            this.label = 1;
            Object objRequestPaymentStatus = orderService.requestPaymentStatus(str, str2, map, this);
            return objRequestPaymentStatus == objF ? objF : objRequestPaymentStatus;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<PaymentReturn>> continuation) {
            return ((C16912) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.OrderController$updateEGiftCard$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OrderController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.OrderController$updateEGiftCard$2", f = "OrderController.kt", l = {325}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16922 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ EGiftCard $eGiftCard;
        final /* synthetic */ int $entryNumber;
        final /* synthetic */ String $orderCode;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16922(String str, String str2, int i11, EGiftCard eGiftCard, Continuation<? super C16922> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$orderCode = str2;
            this.$entryNumber = i11;
            this.$eGiftCard = eGiftCard;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return OrderController.this.new C16922(this.$userId, this.$orderCode, this.$entryNumber, this.$eGiftCard, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            OrderService orderService = OrderController.this.service;
            String str = this.$userId;
            String str2 = this.$orderCode;
            int i12 = this.$entryNumber;
            EGiftCard eGiftCard = this.$eGiftCard;
            this.label = 1;
            Object objUpdateEGiftCard = orderService.updateEGiftCard(str, str2, i12, eGiftCard, this);
            return objUpdateEGiftCard == objF ? objF : objUpdateEGiftCard;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16922) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public OrderController(OrderService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object buyAgain$default(OrderController orderController, String str, String str2, String str3, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return orderController.buyAgain(str, str2, str3, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object cancelOrder$default(OrderController orderController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return orderController.cancelOrder(str, str2, continuation);
    }

    public static /* synthetic */ Object getInStoreUserOrderDetail$default(OrderController orderController, String str, String str2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "current";
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return orderController.getInStoreUserOrderDetail(str, str2, fieldsRequested, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getInStoreUserOrderHistory$default(OrderController orderController, String str, FieldsRequested fieldsRequested, int i11, int i12, SortType sortType, String str2, Continuation continuation, int i13, Object obj) {
        String str3;
        Continuation continuation2;
        int i14;
        SortType sortType2;
        FieldsRequested fieldsRequested2;
        int i15;
        OrderController orderController2;
        if ((i13 & 1) != 0) {
            str = "current";
        }
        if ((i13 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = 20;
        }
        if ((i13 & 16) != 0) {
            sortType = null;
        }
        if ((i13 & 32) != 0) {
            str3 = null;
            i14 = i12;
            continuation2 = continuation;
            fieldsRequested2 = fieldsRequested;
            sortType2 = sortType;
            orderController2 = orderController;
            i15 = i11;
        } else {
            str3 = str2;
            continuation2 = continuation;
            i14 = i12;
            sortType2 = sortType;
            fieldsRequested2 = fieldsRequested;
            i15 = i11;
            orderController2 = orderController;
        }
        return orderController2.getInStoreUserOrderHistory(str, fieldsRequested2, i15, i14, sortType2, str3, continuation2);
    }

    public static /* synthetic */ Object getPaymentStatus$default(OrderController orderController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "current";
        }
        return orderController.getPaymentStatus(str, str2, continuation);
    }

    public static /* synthetic */ Object getUserOfflineOrderDetail$default(OrderController orderController, String str, String str2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "current";
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return orderController.getUserOfflineOrderDetail(str, str2, fieldsRequested, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getUserOfflineOrderHistory$default(OrderController orderController, String str, FieldsRequested fieldsRequested, int i11, int i12, SortType sortType, String str2, Continuation continuation, int i13, Object obj) {
        String str3;
        Continuation continuation2;
        int i14;
        SortType sortType2;
        FieldsRequested fieldsRequested2;
        int i15;
        OrderController orderController2;
        if ((i13 & 1) != 0) {
            str = "current";
        }
        if ((i13 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = 20;
        }
        if ((i13 & 16) != 0) {
            sortType = null;
        }
        if ((i13 & 32) != 0) {
            str3 = null;
            i14 = i12;
            continuation2 = continuation;
            fieldsRequested2 = fieldsRequested;
            sortType2 = sortType;
            orderController2 = orderController;
            i15 = i11;
        } else {
            str3 = str2;
            continuation2 = continuation;
            i14 = i12;
            sortType2 = sortType;
            fieldsRequested2 = fieldsRequested;
            i15 = i11;
            orderController2 = orderController;
        }
        return orderController2.getUserOfflineOrderHistory(str, fieldsRequested2, i15, i14, sortType2, str3, continuation2);
    }

    public static /* synthetic */ Object getUserOrderDetail$default(OrderController orderController, String str, String str2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "current";
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return orderController.getUserOrderDetail(str, str2, fieldsRequested, (Continuation<? super ResponseApi<Order, y<Order>>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getUserOrderHistory$default(OrderController orderController, String str, FieldsRequested fieldsRequested, int i11, int i12, SortType sortType, String str2, Continuation continuation, int i13, Object obj) {
        String str3;
        Continuation continuation2;
        int i14;
        SortType sortType2;
        FieldsRequested fieldsRequested2;
        int i15;
        OrderController orderController2;
        if ((i13 & 1) != 0) {
            str = "current";
        }
        if ((i13 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = 20;
        }
        if ((i13 & 16) != 0) {
            sortType = null;
        }
        if ((i13 & 32) != 0) {
            str3 = null;
            i14 = i12;
            continuation2 = continuation;
            fieldsRequested2 = fieldsRequested;
            sortType2 = sortType;
            orderController2 = orderController;
            i15 = i11;
        } else {
            str3 = str2;
            continuation2 = continuation;
            i14 = i12;
            sortType2 = sortType;
            fieldsRequested2 = fieldsRequested;
            i15 = i11;
            orderController2 = orderController;
        }
        return orderController2.getUserOrderHistory(str, fieldsRequested2, i15, i14, sortType2, str3, (Continuation<? super ResponseApi<OrderHistory, y<OrderHistory>>>) continuation2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object placeOrder$default(OrderController orderController, String str, String str2, List list, List list2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            list = null;
        }
        if ((i11 & 8) != 0) {
            list2 = null;
        }
        if ((i11 & 16) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return orderController.placeOrder(str, str2, list, list2, fieldsRequested, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object placeOrderDetail$default(OrderController orderController, String str, String str2, List list, List list2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            list = null;
        }
        if ((i11 & 8) != 0) {
            list2 = null;
        }
        if ((i11 & 16) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return orderController.placeOrderDetail(str, str2, list, list2, fieldsRequested, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object placeOrderV2$default(OrderController orderController, String str, String str2, Boolean bool, FieldsRequested fieldsRequested, OrderProceed.GDPRInfo gDPRInfo, List list, List list2, Continuation continuation, int i11, Object obj) {
        List list3;
        Continuation continuation2;
        OrderProceed.GDPRInfo gDPRInfo2;
        List list4;
        Boolean bool2;
        FieldsRequested fieldsRequested2;
        String str3;
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            bool = null;
        }
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        if ((i11 & 32) != 0) {
            list = null;
        }
        if ((i11 & 64) != 0) {
            list3 = null;
            gDPRInfo2 = gDPRInfo;
            continuation2 = continuation;
            bool2 = bool;
            list4 = list;
            str3 = str;
            fieldsRequested2 = fieldsRequested;
        } else {
            list3 = list2;
            continuation2 = continuation;
            gDPRInfo2 = gDPRInfo;
            list4 = list;
            bool2 = bool;
            fieldsRequested2 = fieldsRequested;
            str3 = str;
        }
        return orderController.placeOrderV2(str3, str2, bool2, fieldsRequested2, gDPRInfo2, list4, list3, continuation2);
    }

    public static /* synthetic */ Object updateEGiftCard$default(OrderController orderController, String str, String str2, int i11, EGiftCard eGiftCard, Continuation continuation, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = "current";
        }
        return orderController.updateEGiftCard(str, str2, i11, eGiftCard, continuation);
    }

    public final Object buyAgain(String str, String str2, String str3, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<RepeatOrder, y<RepeatOrder>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, str2, str3, fieldsRequested, null), continuation);
    }

    public final Object cancelOrder(String str, String str2, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16772(str, str2, null), continuation);
    }

    @e
    public final Object getInStoreUserOrderDetail(String str, String str2, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Order, y<Order>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16782(str, str2, fieldsRequested, null), continuation);
    }

    public final Object getInStoreUserOrderHistory(String str, FieldsRequested fieldsRequested, int i11, int i12, SortType sortType, String str2, Continuation<? super ResponseApi<OrderHistory, y<OrderHistory>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16792(str, fieldsRequested, i11, i12, sortType, str2, null), continuation);
    }

    public final Object getPaymentStatus(String str, String str2, Continuation<? super ResponseApi<PaymentReturn, y<PaymentReturn>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16802(str2, str, null), continuation);
    }

    public final Object getUserOfflineOrderDetail(String str, String str2, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Order, y<Order>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16812(str, str2, fieldsRequested, null), continuation);
    }

    public final Object getUserOfflineOrderHistory(String str, FieldsRequested fieldsRequested, int i11, int i12, SortType sortType, String str2, Continuation<? super ResponseApi<OrderHistory, y<OrderHistory>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16822(str, fieldsRequested, i11, i12, sortType, str2, null), continuation);
    }

    public final Object getUserOrderDetail(String str, String str2, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Order, y<Order>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16832(str, str2, fieldsRequested, null), continuation);
    }

    public final Object getUserOrderHistory(String str, FieldsRequested fieldsRequested, int i11, int i12, SortType sortType, String str2, Continuation<? super ResponseApi<OrderHistory, y<OrderHistory>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16842(str, fieldsRequested, i11, i12, sortType, str2, null), continuation);
    }

    @e
    public final Object placeOrder(String str, String str2, List<OrderProceed.AdditionalPaymentParametersEntry> list, List<OrderProceed.LegalInfo> list2, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Order, y<Order>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16862(str, str2, fieldsRequested, list, list2, null), continuation);
    }

    public final Object placeOrderDetail(String str, String str2, List<OrderProceed.AdditionalPaymentParametersEntry> list, List<OrderProceed.LegalInfo> list2, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<? extends Order, ? extends y<? extends Order>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16882(str, str2, fieldsRequested, list, list2, null), continuation);
    }

    public final Object placeOrderV2(String str, String str2, Boolean bool, FieldsRequested fieldsRequested, OrderProceed.GDPRInfo gDPRInfo, List<OrderProceed.AdditionalPaymentParametersEntry> list, List<OrderProceed.LegalInfo> list2, Continuation<? super ResponseApi<Order, y<Order>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16902(str, str2, bool, fieldsRequested, gDPRInfo, list, list2, null), continuation);
    }

    public final Object requestPaymentStatus(String str, String str2, Map<String, ? extends Object> map, Continuation<? super ResponseApi<PaymentReturn, y<PaymentReturn>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16912(str2, str, map, null), continuation);
    }

    public final Object updateEGiftCard(String str, String str2, int i11, EGiftCard eGiftCard, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16922(str, str2, i11, eGiftCard, null), continuation);
    }

    public final Object getUserOrderDetail(String str, String str2, String str3, Continuation<? super ResponseApi<Order, y<Order>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass4(str, str2, str3, null), continuation);
    }

    public final Object getUserOrderHistory(String str, String str2, int i11, int i12, SortType sortType, String str3, Continuation<? super ResponseApi<OrderHistory, y<OrderHistory>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16854(str, str2, i11, i12, sortType, str3, null), continuation);
    }

    public final Object placeOrder(String str, String str2, FieldsRequested fieldsRequested, Map<String, Object> map, Continuation<? super ResponseApi<Order, y<Order>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16874(str, str2, fieldsRequested, map, null), continuation);
    }

    public final Object placeOrderDetail(String str, String str2, FieldsRequested fieldsRequested, OrderProceed.GDPRInfo gDPRInfo, List<OrderProceed.AdditionalPaymentParametersEntry> list, List<OrderProceed.LegalInfo> list2, Continuation<? super ResponseApi<? extends Order, ? extends y<? extends Order>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16894(str, str2, fieldsRequested, gDPRInfo, list, list2, null), continuation);
    }

    public final Object placeOrder(String str, String str2, FieldsRequested fieldsRequested, OrderProceed.GDPRInfo gDPRInfo, List<OrderProceed.AdditionalPaymentParametersEntry> list, List<OrderProceed.LegalInfo> list2, Continuation<? super ResponseApi<Order, y<Order>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass6(str, str2, fieldsRequested, gDPRInfo, list, list2, null), continuation);
    }

    public static /* synthetic */ Object getUserOrderDetail$default(OrderController orderController, String str, String str2, String str3, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "current";
        }
        return orderController.getUserOrderDetail(str, str2, str3, (Continuation<? super ResponseApi<Order, y<Order>>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getUserOrderHistory$default(OrderController orderController, String str, String str2, int i11, int i12, SortType sortType, String str3, Continuation continuation, int i13, Object obj) {
        String str4;
        Continuation continuation2;
        int i14;
        SortType sortType2;
        String str5;
        int i15;
        OrderController orderController2;
        if ((i13 & 1) != 0) {
            str = "current";
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = 20;
        }
        if ((i13 & 16) != 0) {
            sortType = null;
        }
        if ((i13 & 32) != 0) {
            str4 = null;
            i14 = i12;
            continuation2 = continuation;
            str5 = str2;
            sortType2 = sortType;
            orderController2 = orderController;
            i15 = i11;
        } else {
            str4 = str3;
            continuation2 = continuation;
            i14 = i12;
            sortType2 = sortType;
            str5 = str2;
            i15 = i11;
            orderController2 = orderController;
        }
        return orderController2.getUserOrderHistory(str, str5, i15, i14, sortType2, str4, (Continuation<? super ResponseApi<OrderHistory, y<OrderHistory>>>) continuation2);
    }

    public static /* synthetic */ Object placeOrder$default(OrderController orderController, String str, String str2, FieldsRequested fieldsRequested, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return orderController.placeOrder(str, str2, fieldsRequested, map, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object placeOrderDetail$default(OrderController orderController, String str, String str2, FieldsRequested fieldsRequested, OrderProceed.GDPRInfo gDPRInfo, List list, List list2, Continuation continuation, int i11, Object obj) {
        List list3;
        Continuation continuation2;
        OrderProceed.GDPRInfo gDPRInfo2;
        List list4;
        String str3;
        FieldsRequested fieldsRequested2;
        OrderController orderController2;
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        if ((i11 & 16) != 0) {
            list = null;
        }
        if ((i11 & 32) != 0) {
            list3 = null;
            gDPRInfo2 = gDPRInfo;
            continuation2 = continuation;
            str3 = str2;
            list4 = list;
            orderController2 = orderController;
            fieldsRequested2 = fieldsRequested;
        } else {
            list3 = list2;
            continuation2 = continuation;
            gDPRInfo2 = gDPRInfo;
            list4 = list;
            str3 = str2;
            fieldsRequested2 = fieldsRequested;
            orderController2 = orderController;
        }
        return orderController2.placeOrderDetail(str, str3, fieldsRequested2, gDPRInfo2, list4, list3, continuation2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object placeOrder$default(OrderController orderController, String str, String str2, FieldsRequested fieldsRequested, OrderProceed.GDPRInfo gDPRInfo, List list, List list2, Continuation continuation, int i11, Object obj) {
        List list3;
        Continuation continuation2;
        OrderProceed.GDPRInfo gDPRInfo2;
        List list4;
        String str3;
        FieldsRequested fieldsRequested2;
        OrderController orderController2;
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        if ((i11 & 16) != 0) {
            list = null;
        }
        if ((i11 & 32) != 0) {
            list3 = null;
            gDPRInfo2 = gDPRInfo;
            continuation2 = continuation;
            str3 = str2;
            list4 = list;
            orderController2 = orderController;
            fieldsRequested2 = fieldsRequested;
        } else {
            list3 = list2;
            continuation2 = continuation;
            gDPRInfo2 = gDPRInfo;
            list4 = list;
            str3 = str2;
            fieldsRequested2 = fieldsRequested;
            orderController2 = orderController;
        }
        return orderController2.placeOrder(str, str3, fieldsRequested2, gDPRInfo2, list4, list3, continuation2);
    }
}
