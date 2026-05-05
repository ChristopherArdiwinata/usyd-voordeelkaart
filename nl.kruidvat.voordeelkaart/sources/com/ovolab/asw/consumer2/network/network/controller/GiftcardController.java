package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.EGiftCardConfigurationDetails;
import com.ovolab.asw.consumer2.network.model.order.GiftCard;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.GiftcardService;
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

/* JADX INFO: compiled from: GiftcardController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ8\u0010\u0011\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\f0\n2\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/GiftcardController;", "", "Lcom/ovolab/asw/consumer2/network/services/GiftcardService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/GiftcardService;)V", "", "giftcardNumber", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fieldsRequested", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "Lgk0/y;", "checkBalance", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/ovolab/asw/consumer2/network/model/order/EGiftCardConfigurationDetails;", "getGiftCardsConfigurations", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/GiftcardService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GiftcardController {
    private final GiftcardService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GiftcardController$checkBalance$2, reason: invalid class name */
    /* JADX INFO: compiled from: GiftcardController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GiftcardController$checkBalance$2", f = "GiftcardController.kt", l = {16}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCard;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<GiftCard>>, Object> {
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $giftcardNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$giftcardNumber = str;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GiftcardController.this.new AnonymousClass2(this.$giftcardNumber, this.$fieldsRequested, continuation);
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
            GiftcardService giftcardService = GiftcardController.this.service;
            GiftCard giftCard = new GiftCard(null, null, this.$giftcardNumber, null, null, null, null, null, 251, null);
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object objCheckBalance = giftcardService.checkBalance(giftCard, fieldsRequested, this);
            return objCheckBalance == objF ? objF : objCheckBalance;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<GiftCard>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GiftcardController$getGiftCardsConfigurations$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GiftcardController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GiftcardController$getGiftCardsConfigurations$2", f = "GiftcardController.kt", l = {27}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/order/EGiftCardConfigurationDetails;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16632 extends m implements l<Continuation<? super y<List<? extends EGiftCardConfigurationDetails>>>, Object> {
        final /* synthetic */ FieldsRequested $fieldsRequested;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16632(FieldsRequested fieldsRequested, Continuation<? super C16632> continuation) {
            super(1, continuation);
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GiftcardController.this.new C16632(this.$fieldsRequested, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends EGiftCardConfigurationDetails>>> continuation) {
            return invoke2((Continuation<? super y<List<EGiftCardConfigurationDetails>>>) continuation);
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
            GiftcardService giftcardService = GiftcardController.this.service;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object giftCardsConfigurations = giftcardService.getGiftCardsConfigurations(fieldsRequested, this);
            return giftCardsConfigurations == objF ? objF : giftCardsConfigurations;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<EGiftCardConfigurationDetails>>> continuation) {
            return ((C16632) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public GiftcardController(GiftcardService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object checkBalance$default(GiftcardController giftcardController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return giftcardController.checkBalance(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getGiftCardsConfigurations$default(GiftcardController giftcardController, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return giftcardController.getGiftCardsConfigurations(fieldsRequested, continuation);
    }

    public final Object checkBalance(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<GiftCard, y<GiftCard>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, fieldsRequested, null), continuation);
    }

    public final Object getGiftCardsConfigurations(FieldsRequested fieldsRequested, Continuation<? super ResponseApi<List<EGiftCardConfigurationDetails>, y<List<EGiftCardConfigurationDetails>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16632(fieldsRequested, null), continuation);
    }
}
