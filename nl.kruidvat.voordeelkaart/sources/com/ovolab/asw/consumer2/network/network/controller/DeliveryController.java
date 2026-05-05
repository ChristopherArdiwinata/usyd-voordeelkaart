package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryDateEstimation;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliverySlot;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.DeliveryService;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import gk0.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: DeliveryController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJT\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0096\u0001\u0010\u001f\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\r0\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/DeliveryController;", "", "Lcom/ovolab/asw/consumer2/network/services/DeliveryService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/DeliveryService;)V", "", "deliveryModeCode", "productCode", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryDateEstimation;", "Lgk0/y;", "getEstimatedDelivery", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "latitude", "longitude", "getStoreEstimatedDelivery", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userId", "cartId", "postalCode", "serializedAddress", "storeId", "currency", "houseNumber", "lang", "", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;", "getDeliverySlots", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/DeliveryService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DeliveryController {
    private final DeliveryService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.DeliveryController$getDeliverySlots$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeliveryController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.DeliveryController$getDeliverySlots$2", f = "DeliveryController.kt", l = {R.styleable.AppCompatTheme_colorSwitchThumbNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<List<? extends DeliverySlot>>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ String $currency;
        final /* synthetic */ String $deliveryModeCode;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $houseNumber;
        final /* synthetic */ String $lang;
        final /* synthetic */ String $postalCode;
        final /* synthetic */ String $serializedAddress;
        final /* synthetic */ String $storeId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cartId = str2;
            this.$deliveryModeCode = str3;
            this.$postalCode = str4;
            this.$serializedAddress = str5;
            this.$storeId = str6;
            this.$currency = str7;
            this.$houseNumber = str8;
            this.$lang = str9;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return DeliveryController.this.new AnonymousClass2(this.$userId, this.$cartId, this.$deliveryModeCode, this.$postalCode, this.$serializedAddress, this.$storeId, this.$currency, this.$houseNumber, this.$lang, this.$fields, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends DeliverySlot>>> continuation) {
            return invoke2((Continuation<? super y<List<DeliverySlot>>>) continuation);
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
            DeliveryService deliveryService = DeliveryController.this.service;
            String str = this.$userId;
            String str2 = this.$cartId;
            String str3 = this.$deliveryModeCode;
            String str4 = this.$postalCode;
            String str5 = this.$serializedAddress;
            String str6 = this.$storeId;
            String str7 = this.$currency;
            String str8 = this.$houseNumber;
            String str9 = this.$lang;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object deliverySlots = deliveryService.getDeliverySlots(str, str2, str3, str4, str5, str6, str7, str8, str9, fieldsRequested, this);
            return deliverySlots == objF ? objF : deliverySlots;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<DeliverySlot>>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.DeliveryController$getEstimatedDelivery$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeliveryController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.DeliveryController$getEstimatedDelivery$2", f = "DeliveryController.kt", l = {20}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryDateEstimation;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16432 extends m implements l<Continuation<? super y<DeliveryDateEstimation>>, Object> {
        final /* synthetic */ String $deliveryModeCode;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16432(String str, String str2, FieldsRequested fieldsRequested, Continuation<? super C16432> continuation) {
            super(1, continuation);
            this.$deliveryModeCode = str;
            this.$productCode = str2;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return DeliveryController.this.new C16432(this.$deliveryModeCode, this.$productCode, this.$fields, continuation);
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
            DeliveryService deliveryService = DeliveryController.this.service;
            String str = this.$deliveryModeCode;
            String str2 = this.$productCode;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object estimatedDelivery = deliveryService.getEstimatedDelivery(str, str2, fieldsRequested, this);
            return estimatedDelivery == objF ? objF : estimatedDelivery;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<DeliveryDateEstimation>> continuation) {
            return ((C16432) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.DeliveryController$getStoreEstimatedDelivery$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeliveryController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.DeliveryController$getStoreEstimatedDelivery$2", f = "DeliveryController.kt", l = {36}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryDateEstimation;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16442 extends m implements l<Continuation<? super y<DeliveryDateEstimation>>, Object> {
        final /* synthetic */ String $deliveryModeCode;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Double $latitude;
        final /* synthetic */ Double $longitude;
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16442(String str, String str2, Double d11, Double d12, FieldsRequested fieldsRequested, Continuation<? super C16442> continuation) {
            super(1, continuation);
            this.$deliveryModeCode = str;
            this.$productCode = str2;
            this.$latitude = d11;
            this.$longitude = d12;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return DeliveryController.this.new C16442(this.$deliveryModeCode, this.$productCode, this.$latitude, this.$longitude, this.$fields, continuation);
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
            DeliveryService deliveryService = DeliveryController.this.service;
            String str = this.$deliveryModeCode;
            String str2 = this.$productCode;
            Double d11 = this.$latitude;
            Double d12 = this.$longitude;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object storeEstimatedDelivery = deliveryService.getStoreEstimatedDelivery(str, str2, d11, d12, fieldsRequested, this);
            return storeEstimatedDelivery == objF ? objF : storeEstimatedDelivery;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<DeliveryDateEstimation>> continuation) {
            return ((C16442) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public DeliveryController(DeliveryService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getDeliverySlots$default(DeliveryController deliveryController, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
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
        if ((i11 & 128) != 0) {
            str8 = null;
        }
        if ((i11 & 256) != 0) {
            str9 = null;
        }
        if ((i11 & 512) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        String str10 = str9;
        return deliveryController.getDeliverySlots(str, str2, str3, str4, str5, str6, str7, str8, str10, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getEstimatedDelivery$default(DeliveryController deliveryController, String str, String str2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return deliveryController.getEstimatedDelivery(str, str2, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getStoreEstimatedDelivery$default(DeliveryController deliveryController, String str, String str2, Double d11, Double d12, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            d11 = null;
        }
        if ((i11 & 8) != 0) {
            d12 = null;
        }
        if ((i11 & 16) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return deliveryController.getStoreEstimatedDelivery(str, str2, d11, d12, fieldsRequested, continuation);
    }

    public final Object getDeliverySlots(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<List<DeliverySlot>, y<List<DeliverySlot>>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, str2, str3, str4, str5, str6, str7, str8, str9, fieldsRequested, null), continuation);
    }

    public final Object getEstimatedDelivery(String str, String str2, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<DeliveryDateEstimation, y<DeliveryDateEstimation>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16432(str, str2, fieldsRequested, null), continuation);
    }

    public final Object getStoreEstimatedDelivery(String str, String str2, Double d11, Double d12, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<DeliveryDateEstimation, y<DeliveryDateEstimation>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16442(str, str2, d11, d12, fieldsRequested, null), continuation);
    }
}
