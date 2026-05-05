package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.cart.CartModification;
import com.ovolab.asw.consumer2.network.model.order.CartModifications;
import com.ovolab.asw.consumer2.network.model.order.OrderEntries;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentTokenRequest;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.CartService;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import gk0.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import ve0.e0;
import z30.l;

/* JADX INFO: compiled from: SwipeToBuyController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JT\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0010\u0010\u0011JZ\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000f0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u0012\u001a\u00060\u0006j\u0002`\t2\u0006\u0010\u0013\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018Jr\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000f0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u0012\u001a\u00060\u0006j\u0002`\t2\u0006\u0010\u0019\u001a\u00020\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJF\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u000f0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u0012\u001a\u00060\u0006j\u0002`\t2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0086@¢\u0006\u0004\b\"\u0010#JB\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000f0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u0012\u001a\u00060\u0006j\u0002`\t2\u0006\u0010$\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b%\u0010&JP\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u0012\u001a\u00060\u0006j\u0002`\t2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010\f\u001a\u00020)H\u0086@¢\u0006\u0004\b*\u0010+JV\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020)H\u0086@¢\u0006\u0004\b\u0010\u0010,JJ\u0010.\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0016\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u000f0\rj\b\u0012\u0004\u0012\u00020\u0016`-2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u0012\u001a\u00060\u0006j\u0002`\tH\u0086@¢\u0006\u0004\b.\u0010/JB\u00103\u001a\u0014\u0012\u0004\u0012\u000202\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u000f0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u0012\u001a\u00060\u0006j\u0002`\t2\u0006\u00101\u001a\u000200H\u0086@¢\u0006\u0004\b3\u00104JB\u00107\u001a\u0014\u0012\u0004\u0012\u000206\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u000f0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u0012\u001a\u00060\u0006j\u0002`\t2\u0006\u00101\u001a\u000205H\u0086@¢\u0006\u0004\b7\u00108JB\u0010:\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000f0\r2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u0012\u001a\u00060\u0006j\u0002`\t2\u0006\u00109\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b:\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;¨\u0006<"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/SwipeToBuyController;", "", "Lcom/ovolab/asw/consumer2/network/services/CartService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/CartService;)V", "", "Lcom/ovolab/asw/consumer2/network/network/controller/UserId;", "userId", "Lcom/ovolab/asw/consumer2/network/network/controller/CartId;", "oldCartId", "toMergeCartGuid", "fieldsRequested", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "Lgk0/y;", "createCart", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cartId", "addressId", "countryIso", "currency", "Ll30/j0;", "setDeliveryAddress", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deliveryModeCode", "deliverySlot", "storeId", "country", "setDeliveryMode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentTokenRequest;", "paymentTokenRequest", "Lve0/e0;", "getPaymentForm", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentTokenRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paymentModeCode", "setPaymentMode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "stocks", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "getCart", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "deleteCart", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "entry", "Lcom/ovolab/asw/consumer2/network/model/cart/CartModification;", "addToCart", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntries;", "Lcom/ovolab/asw/consumer2/network/model/order/CartModifications;", "addToCartMulti", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntries;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paymentDetailsId", "setPaymentDetails", "Lcom/ovolab/asw/consumer2/network/services/CartService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class SwipeToBuyController {
    private final CartService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$addToCart$2, reason: invalid class name */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$addToCart$2", f = "SwipeToBuyController.kt", l = {152}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/cart/CartModification;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<CartModification>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ OrderEntry $entry;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, OrderEntry orderEntry, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$entry = orderEntry;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new AnonymousClass2(this.$userId, this.$cartId, this.$entry, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            OrderEntry orderEntry = this.$entry;
            this.label = 1;
            Object objAddToCart = cartService.addToCart(str, str2, orderEntry, this);
            return objAddToCart == objF ? objF : objAddToCart;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<CartModification>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$addToCartMulti$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$addToCartMulti$2", f = "SwipeToBuyController.kt", l = {166}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/CartModifications;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17432 extends m implements l<Continuation<? super y<CartModifications>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ OrderEntries $entry;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17432(String str, String str2, OrderEntries orderEntries, Continuation<? super C17432> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$entry = orderEntries;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new C17432(this.$userId, this.$cartId, this.$entry, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            OrderEntries orderEntries = this.$entry;
            this.label = 1;
            Object objAddToCartMulti$default = CartService.DefaultImpls.addToCartMulti$default(cartService, str, str2, false, orderEntries, this, 4, null);
            return objAddToCartMulti$default == objF ? objF : objAddToCartMulti$default;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<CartModifications>> continuation) {
            return ((C17432) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$createCart$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$createCart$2", f = "SwipeToBuyController.kt", l = {109}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17442 extends m implements l<Continuation<? super y<Cart>>, Object> {
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $oldCartId;
        final /* synthetic */ String $toMergeCartGuid;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17442(String str, String str2, String str3, FieldsRequested fieldsRequested, Continuation<? super C17442> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$oldCartId = str2;
            this.$toMergeCartGuid = str3;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new C17442(this.$userId, this.$oldCartId, this.$toMergeCartGuid, this.$fieldsRequested, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$userId;
            String str2 = this.$oldCartId;
            String str3 = this.$toMergeCartGuid;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object objCreateCart = cartService.createCart(str, str2, str3, fieldsRequested, this);
            return objCreateCart == objF ? objF : objCreateCart;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Cart>> continuation) {
            return ((C17442) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$createCart$4, reason: invalid class name */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$createCart$4", f = "SwipeToBuyController.kt", l = {R.styleable.AppCompatTheme_windowMinWidthMinor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass4 extends m implements l<Continuation<? super y<Cart>>, Object> {
        final /* synthetic */ String $fieldsRequested;
        final /* synthetic */ String $oldCartId;
        final /* synthetic */ String $toMergeCartGuid;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, String str2, String str3, String str4, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$oldCartId = str2;
            this.$toMergeCartGuid = str3;
            this.$fieldsRequested = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new AnonymousClass4(this.$userId, this.$oldCartId, this.$toMergeCartGuid, this.$fieldsRequested, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$userId;
            String str2 = this.$oldCartId;
            String str3 = this.$toMergeCartGuid;
            String str4 = this.$fieldsRequested;
            this.label = 1;
            Object objCreateCart = cartService.createCart(str, str2, str3, str4, this);
            return objCreateCart == objF ? objF : objCreateCart;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Cart>> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$deleteCart$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$deleteCart$2", f = "SwipeToBuyController.kt", l = {139}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17452 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17452(String str, String str2, Continuation<? super C17452> continuation) {
            super(1, continuation);
            this.$cartId = str;
            this.$userId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new C17452(this.$cartId, this.$userId, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$cartId;
            String str2 = this.$userId;
            this.label = 1;
            Object objDeleteCart = cartService.deleteCart(str, str2, this);
            return objDeleteCart == objF ? objF : objDeleteCart;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17452) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$getCart$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$getCart$2", f = "SwipeToBuyController.kt", l = {R.styleable.AppCompatTheme_selectableItemBackground}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17462 extends m implements l<Continuation<? super y<Cart>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ Boolean $stocks;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17462(String str, String str2, Boolean bool, FieldsRequested fieldsRequested, Continuation<? super C17462> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$stocks = bool;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new C17462(this.$userId, this.$cartId, this.$stocks, this.$fieldsRequested, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            Boolean bool = this.$stocks;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object cart = cartService.getCart(str, str2, bool, fieldsRequested, this);
            return cart == objF ? objF : cart;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Cart>> continuation) {
            return ((C17462) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$getPaymentForm$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$getPaymentForm$2", f = "SwipeToBuyController.kt", l = {68}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lve0/e0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17472 extends m implements l<Continuation<? super y<e0>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ PaymentTokenRequest $paymentTokenRequest;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17472(String str, String str2, PaymentTokenRequest paymentTokenRequest, Continuation<? super C17472> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$paymentTokenRequest = paymentTokenRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new C17472(this.$userId, this.$cartId, this.$paymentTokenRequest, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            PaymentTokenRequest paymentTokenRequest = this.$paymentTokenRequest;
            this.label = 1;
            Object paymentForm = cartService.getPaymentForm(str, str2, paymentTokenRequest, this);
            return paymentForm == objF ? objF : paymentForm;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<e0>> continuation) {
            return ((C17472) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$setDeliveryAddress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$setDeliveryAddress$2", f = "SwipeToBuyController.kt", l = {29}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17482 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $addressId;
        final /* synthetic */ String $cartId;
        final /* synthetic */ String $countryIso;
        final /* synthetic */ String $currency;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17482(String str, String str2, String str3, String str4, String str5, Continuation<? super C17482> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$addressId = str3;
            this.$countryIso = str4;
            this.$currency = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new C17482(this.$userId, this.$cartId, this.$addressId, this.$countryIso, this.$currency, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            String str3 = this.$addressId;
            String str4 = this.$countryIso;
            String str5 = this.$currency;
            this.label = 1;
            Object deliveryAddress = cartService.setDeliveryAddress(str, str2, str3, str4, str5, this);
            return deliveryAddress == objF ? objF : deliveryAddress;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17482) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$setDeliveryMode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$setDeliveryMode$2", f = "SwipeToBuyController.kt", l = {49}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17492 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ String $country;
        final /* synthetic */ String $currency;
        final /* synthetic */ String $deliveryModeCode;
        final /* synthetic */ String $deliverySlot;
        final /* synthetic */ String $storeId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17492(String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation<? super C17492> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$deliveryModeCode = str3;
            this.$deliverySlot = str4;
            this.$storeId = str5;
            this.$country = str6;
            this.$currency = str7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new C17492(this.$userId, this.$cartId, this.$deliveryModeCode, this.$deliverySlot, this.$storeId, this.$country, this.$currency, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            String str3 = this.$deliveryModeCode;
            String str4 = this.$deliverySlot;
            String str5 = this.$storeId;
            String str6 = this.$country;
            String str7 = this.$currency;
            this.label = 1;
            Object deliveryMode$default = CartService.DefaultImpls.setDeliveryMode$default(cartService, str, str2, str3, str4, str5, str6, str7, null, this, 128, null);
            return deliveryMode$default == objF ? objF : deliveryMode$default;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17492) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$setPaymentDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$setPaymentDetails$2", f = "SwipeToBuyController.kt", l = {182}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17502 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ String $paymentDetailsId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17502(String str, String str2, String str3, Continuation<? super C17502> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$paymentDetailsId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new C17502(this.$userId, this.$cartId, this.$paymentDetailsId, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            String str3 = this.$paymentDetailsId;
            this.label = 1;
            Object paymentDetails = cartService.setPaymentDetails(str, str2, str3, this);
            return paymentDetails == objF ? objF : paymentDetails;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17502) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$setPaymentMode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SwipeToBuyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.SwipeToBuyController$setPaymentMode$2", f = "SwipeToBuyController.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingEnd}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17512 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ String $paymentModeCode;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17512(String str, String str2, String str3, Continuation<? super C17512> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$paymentModeCode = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return SwipeToBuyController.this.new C17512(this.$userId, this.$cartId, this.$paymentModeCode, continuation);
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
            CartService cartService = SwipeToBuyController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            String str3 = this.$paymentModeCode;
            this.label = 1;
            Object paymentMode = cartService.setPaymentMode(str, str2, str3, this);
            return paymentMode == objF ? objF : paymentMode;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17512) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public SwipeToBuyController(CartService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object createCart$default(SwipeToBuyController swipeToBuyController, String str, String str2, String str3, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return swipeToBuyController.createCart(str, str2, str3, fieldsRequested, (Continuation<? super ResponseApi<Cart, y<Cart>>>) continuation);
    }

    public static /* synthetic */ Object getCart$default(SwipeToBuyController swipeToBuyController, String str, String str2, Boolean bool, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            bool = null;
        }
        Boolean bool2 = bool;
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return swipeToBuyController.getCart(str, str2, bool2, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getPaymentForm$default(SwipeToBuyController swipeToBuyController, String str, String str2, PaymentTokenRequest paymentTokenRequest, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            paymentTokenRequest = null;
        }
        return swipeToBuyController.getPaymentForm(str, str2, paymentTokenRequest, continuation);
    }

    public static /* synthetic */ Object setDeliveryAddress$default(SwipeToBuyController swipeToBuyController, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str4 = null;
        }
        if ((i11 & 16) != 0) {
            str5 = null;
        }
        return swipeToBuyController.setDeliveryAddress(str, str2, str3, str4, str5, continuation);
    }

    public static /* synthetic */ Object setDeliveryMode$default(SwipeToBuyController swipeToBuyController, String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation continuation, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str4 = null;
        }
        if ((i11 & 16) != 0) {
            str5 = null;
        }
        if ((i11 & 32) != 0) {
            str6 = null;
        }
        if ((i11 & 64) != 0) {
            str7 = null;
        }
        return swipeToBuyController.setDeliveryMode(str, str2, str3, str4, str5, str6, str7, continuation);
    }

    public final Object addToCart(String str, String str2, OrderEntry orderEntry, Continuation<? super ResponseApi<CartModification, y<CartModification>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, str2, orderEntry, null), continuation);
    }

    public final Object addToCartMulti(String str, String str2, OrderEntries orderEntries, Continuation<? super ResponseApi<CartModifications, y<CartModifications>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17432(str, str2, orderEntries, null), continuation);
    }

    public final Object createCart(String str, String str2, String str3, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Cart, y<Cart>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17442(str, str2, str3, fieldsRequested, null), continuation);
    }

    public final Object deleteCart(String str, String str2, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17452(str2, str, null), continuation);
    }

    public final Object getCart(String str, String str2, Boolean bool, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Cart, y<Cart>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17462(str, str2, bool, fieldsRequested, null), continuation);
    }

    public final Object getPaymentForm(String str, String str2, PaymentTokenRequest paymentTokenRequest, Continuation<? super ResponseApi<e0, y<e0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17472(str, str2, paymentTokenRequest, null), continuation);
    }

    public final Object setDeliveryAddress(String str, String str2, String str3, String str4, String str5, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17482(str, str2, str3, str4, str5, null), continuation);
    }

    public final Object setDeliveryMode(String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17492(str, str2, str3, str4, str5, str6, str7, null), continuation);
    }

    public final Object setPaymentDetails(String str, String str2, String str3, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17502(str, str2, str3, null), continuation);
    }

    public final Object setPaymentMode(String str, String str2, String str3, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17512(str, str2, str3, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createCart(String str, String str2, String str3, String str4, Continuation<? super ResponseApi<Cart, y<Cart>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass4(str, str2, str3, str4, null), continuation);
    }

    static /* synthetic */ Object createCart$default(SwipeToBuyController swipeToBuyController, String str, String str2, String str3, String str4, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        return swipeToBuyController.createCart(str, str2, str3, str4, (Continuation<? super ResponseApi<Cart, y<Cart>>>) continuation);
    }
}
