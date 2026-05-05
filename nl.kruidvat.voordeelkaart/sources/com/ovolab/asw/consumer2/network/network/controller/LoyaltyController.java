package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyCardHistory;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyEnrollment;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPointsResponseList;
import com.ovolab.asw.consumer2.network.model.loyalty.UpdateLoyaltyInfo;
import com.ovolab.asw.consumer2.network.model.user.LoyaltyCardFromPhoneNumber;
import com.ovolab.asw.consumer2.network.model.user.LoyaltyPhoneVerification;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.model.voucher.LoyaltyVoucherList;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.LoyaltyService;
import gk0.y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: LoyaltyController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J>\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\t\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\r\u0010\u000eJ@\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n2\b\b\u0002\u0010\t\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f0\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\f0\n2\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ6\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\f0\n2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJX\u0010&\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\f0\n2\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"H\u0086@¢\u0006\u0004\b&\u0010'J2\u0010+\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\f0\n2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b+\u0010,J8\u0010.\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\f0\n2\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0004\b.\u0010,JD\u00102\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n2\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u001dH\u0086@¢\u0006\u0004\b2\u00103J*\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\f0\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b4\u0010\u0014J,\u00106\u001a\u0014\u0012\u0004\u0012\u000205\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\f0\n2\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b6\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107¨\u00068"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/LoyaltyController;", "", "Lcom/ovolab/asw/consumer2/network/services/LoyaltyService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/LoyaltyService;)V", "", "", "fields", "userId", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Ll30/j0;", "Lgk0/y;", "enrollAsDigitalLoyalty", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePhysicalLoyalty", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "getUserFromLoyalty", "(Lcom/ovolab/asw/consumer2/network/model/user/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/LoyaltyPhoneVerification;", "loyaltyPhoneVerification", "Lcom/ovolab/asw/consumer2/network/model/user/LoyaltyCardFromPhoneNumber;", "getLoyaltyCardFromPhoneNumber", "(Lcom/ovolab/asw/consumer2/network/model/user/LoyaltyPhoneVerification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/voucher/LoyaltyVoucherList;", "getLoyaltyVouchers", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "findLoyalty", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dateFrom", "dateTo", "", "pageNumber", "pageSize", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyCardHistory;", "getLoyaltyHistory", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cardNumber", "activationCode", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "getLoyaltyPoints", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "accountId", "getLoyaltyPointsFromUser", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyEnrollment;", "loyaltyEnrollment", "loyaltyInformation", "enrollAsPhysicalLoyalty", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyEnrollment;Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCardPinRequired", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPointsResponseList;", "getAccountsPoints", "Lcom/ovolab/asw/consumer2/network/services/LoyaltyService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class LoyaltyController {
    private final LoyaltyService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$enrollAsDigitalLoyalty$2, reason: invalid class name */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$enrollAsDigitalLoyalty$2", f = "LoyaltyController.kt", l = {19}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Map<String, ? extends Object> map, String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$fields = map;
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new AnonymousClass2(this.$fields, this.$userId, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            Map<String, Object> map = this.$fields;
            String str = this.$userId;
            this.label = 1;
            Object objEnrollAsDigitalLoyalty = loyaltyService.enrollAsDigitalLoyalty(map, str, this);
            return objEnrollAsDigitalLoyalty == objF ? objF : objEnrollAsDigitalLoyalty;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$enrollAsPhysicalLoyalty$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$enrollAsPhysicalLoyalty$2", f = "LoyaltyController.kt", l = {103}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16642 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ LoyaltyEnrollment $loyaltyEnrollment;
        final /* synthetic */ LoyaltyInformation $loyaltyInformation;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16642(LoyaltyEnrollment loyaltyEnrollment, LoyaltyInformation loyaltyInformation, String str, Continuation<? super C16642> continuation) {
            super(1, continuation);
            this.$loyaltyEnrollment = loyaltyEnrollment;
            this.$loyaltyInformation = loyaltyInformation;
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16642(this.$loyaltyEnrollment, this.$loyaltyInformation, this.$userId, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            UpdateLoyaltyInfo updateLoyaltyInfo = new UpdateLoyaltyInfo(this.$loyaltyEnrollment, this.$loyaltyInformation);
            String str = this.$userId;
            this.label = 1;
            Object objEnrollAsPhysicalLoyalty = loyaltyService.enrollAsPhysicalLoyalty(updateLoyaltyInfo, str, this);
            return objEnrollAsPhysicalLoyalty == objF ? objF : objEnrollAsPhysicalLoyalty;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16642) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$findLoyalty$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$findLoyalty$2", f = "LoyaltyController.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16652 extends m implements l<Continuation<? super y<LoyaltyInformation>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16652(Map<String, ? extends Object> map, Continuation<? super C16652> continuation) {
            super(1, continuation);
            this.$fields = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16652(this.$fields, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            Map<String, Object> map = this.$fields;
            this.label = 1;
            Object objFindLoyalty = loyaltyService.findLoyalty(map, this);
            return objFindLoyalty == objF ? objF : objFindLoyalty;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<LoyaltyInformation>> continuation) {
            return ((C16652) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getAccountsPoints$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getAccountsPoints$2", f = "LoyaltyController.kt", l = {128}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPointsResponseList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16662 extends m implements l<Continuation<? super y<LoyaltyPointsResponseList>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16662(String str, Continuation<? super C16662> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16662(this.$userId, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object accountsPoints = loyaltyService.getAccountsPoints(str, this);
            return accountsPoints == objF ? objF : accountsPoints;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<LoyaltyPointsResponseList>> continuation) {
            return ((C16662) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getLoyaltyCardFromPhoneNumber$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getLoyaltyCardFromPhoneNumber$2", f = "LoyaltyController.kt", l = {40}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/LoyaltyCardFromPhoneNumber;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16672 extends m implements l<Continuation<? super y<LoyaltyCardFromPhoneNumber>>, Object> {
        final /* synthetic */ LoyaltyPhoneVerification $loyaltyPhoneVerification;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16672(LoyaltyPhoneVerification loyaltyPhoneVerification, Continuation<? super C16672> continuation) {
            super(1, continuation);
            this.$loyaltyPhoneVerification = loyaltyPhoneVerification;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16672(this.$loyaltyPhoneVerification, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            LoyaltyPhoneVerification loyaltyPhoneVerification = this.$loyaltyPhoneVerification;
            this.label = 1;
            Object loyaltyCardFromPhoneNumber = loyaltyService.getLoyaltyCardFromPhoneNumber(loyaltyPhoneVerification, this);
            return loyaltyCardFromPhoneNumber == objF ? objF : loyaltyCardFromPhoneNumber;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<LoyaltyCardFromPhoneNumber>> continuation) {
            return ((C16672) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getLoyaltyHistory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getLoyaltyHistory$2", f = "LoyaltyController.kt", l = {64}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyCardHistory;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16682 extends m implements l<Continuation<? super y<LoyaltyCardHistory>>, Object> {
        final /* synthetic */ String $dateFrom;
        final /* synthetic */ String $dateTo;
        final /* synthetic */ int $pageNumber;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16682(String str, String str2, String str3, int i11, int i12, Continuation<? super C16682> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$dateFrom = str2;
            this.$dateTo = str3;
            this.$pageNumber = i11;
            this.$pageSize = i12;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16682(this.$userId, this.$dateFrom, this.$dateTo, this.$pageNumber, this.$pageSize, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            String str = this.$userId;
            String str2 = this.$dateFrom;
            String str3 = this.$dateTo;
            int i12 = this.$pageNumber;
            int i13 = this.$pageSize;
            this.label = 1;
            Object loyaltyHistory = loyaltyService.getLoyaltyHistory(str, str2, str3, i12, i13, this);
            return loyaltyHistory == objF ? objF : loyaltyHistory;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<LoyaltyCardHistory>> continuation) {
            return ((C16682) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getLoyaltyPoints$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getLoyaltyPoints$2", f = "LoyaltyController.kt", l = {R.styleable.AppCompatTheme_listChoiceBackgroundIndicator}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16692 extends m implements l<Continuation<? super y<LoyaltyPoints>>, Object> {
        final /* synthetic */ String $activationCode;
        final /* synthetic */ String $cardNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16692(String str, String str2, Continuation<? super C16692> continuation) {
            super(1, continuation);
            this.$activationCode = str;
            this.$cardNumber = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16692(this.$activationCode, this.$cardNumber, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            LoyaltyInformation loyaltyInformation = new LoyaltyInformation(this.$activationCode, this.$cardNumber, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 253692, null);
            this.label = 1;
            Object loyaltyPoints = loyaltyService.getLoyaltyPoints(loyaltyInformation, this);
            return loyaltyPoints == objF ? objF : loyaltyPoints;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<LoyaltyPoints>> continuation) {
            return ((C16692) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getLoyaltyPointsFromUser$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getLoyaltyPointsFromUser$2", f = "LoyaltyController.kt", l = {R.styleable.AppCompatTheme_popupMenuStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16702 extends m implements l<Continuation<? super y<LoyaltyPoints>>, Object> {
        final /* synthetic */ String $accountId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16702(String str, String str2, Continuation<? super C16702> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$accountId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16702(this.$userId, this.$accountId, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            String str = this.$userId;
            String str2 = this.$accountId;
            this.label = 1;
            Object loyaltyPoints = loyaltyService.getLoyaltyPoints(str, str2, this);
            return loyaltyPoints == objF ? objF : loyaltyPoints;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<LoyaltyPoints>> continuation) {
            return ((C16702) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getLoyaltyVouchers$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getLoyaltyVouchers$2", f = "LoyaltyController.kt", l = {46}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/voucher/LoyaltyVoucherList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16712 extends m implements l<Continuation<? super y<LoyaltyVoucherList>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16712(String str, Continuation<? super C16712> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16712(this.$userId, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object loyaltyVouchers = loyaltyService.getLoyaltyVouchers(str, this);
            return loyaltyVouchers == objF ? objF : loyaltyVouchers;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<LoyaltyVoucherList>> continuation) {
            return ((C16712) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getUserFromLoyalty$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$getUserFromLoyalty$2", f = "LoyaltyController.kt", l = {34}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16722 extends m implements l<Continuation<? super y<User>>, Object> {
        final /* synthetic */ User $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16722(User user, Continuation<? super C16722> continuation) {
            super(1, continuation);
            this.$user = user;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16722(this.$user, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            User user = this.$user;
            this.label = 1;
            Object userFromLoyalty = loyaltyService.getUserFromLoyalty(user, this);
            return userFromLoyalty == objF ? objF : userFromLoyalty;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<User>> continuation) {
            return ((C16722) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$isCardPinRequired$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$isCardPinRequired$2", f = "LoyaltyController.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMajor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16732 extends m implements l<Continuation<? super y<LoyaltyInformation>>, Object> {
        final /* synthetic */ User $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16732(User user, Continuation<? super C16732> continuation) {
            super(1, continuation);
            this.$user = user;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16732(this.$user, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            User user = this.$user;
            this.label = 1;
            Object objIsCardPinRequired = loyaltyService.isCardPinRequired(user, this);
            return objIsCardPinRequired == objF ? objF : objIsCardPinRequired;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<LoyaltyInformation>> continuation) {
            return ((C16732) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$updatePhysicalLoyalty$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoyaltyController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.LoyaltyController$updatePhysicalLoyalty$2", f = "LoyaltyController.kt", l = {28}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16742 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16742(Map<String, ? extends Object> map, String str, Continuation<? super C16742> continuation) {
            super(1, continuation);
            this.$fields = map;
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return LoyaltyController.this.new C16742(this.$fields, this.$userId, continuation);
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
            LoyaltyService loyaltyService = LoyaltyController.this.service;
            Map<String, Object> map = this.$fields;
            String str = this.$userId;
            this.label = 1;
            Object objUpdatePhysicalLoyalty = loyaltyService.updatePhysicalLoyalty(map, str, this);
            return objUpdatePhysicalLoyalty == objF ? objF : objUpdatePhysicalLoyalty;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16742) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public LoyaltyController(LoyaltyService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object enrollAsPhysicalLoyalty$default(LoyaltyController loyaltyController, String str, LoyaltyEnrollment loyaltyEnrollment, LoyaltyInformation loyaltyInformation, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            loyaltyEnrollment = null;
        }
        if ((i11 & 4) != 0) {
            loyaltyInformation = null;
        }
        return loyaltyController.enrollAsPhysicalLoyalty(str, loyaltyEnrollment, loyaltyInformation, continuation);
    }

    public static /* synthetic */ Object getAccountsPoints$default(LoyaltyController loyaltyController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return loyaltyController.getAccountsPoints(str, continuation);
    }

    public static /* synthetic */ Object getLoyaltyHistory$default(LoyaltyController loyaltyController, String str, String str2, String str3, int i11, int i12, Continuation continuation, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = "current";
        }
        if ((i13 & 2) != 0) {
            str2 = null;
        }
        if ((i13 & 4) != 0) {
            str3 = null;
        }
        if ((i13 & 8) != 0) {
            i11 = 0;
        }
        if ((i13 & 16) != 0) {
            i12 = 20;
        }
        return loyaltyController.getLoyaltyHistory(str, str2, str3, i11, i12, continuation);
    }

    public static /* synthetic */ Object getLoyaltyPointsFromUser$default(LoyaltyController loyaltyController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return loyaltyController.getLoyaltyPointsFromUser(str, str2, continuation);
    }

    public static /* synthetic */ Object getLoyaltyVouchers$default(LoyaltyController loyaltyController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return loyaltyController.getLoyaltyVouchers(str, continuation);
    }

    public static /* synthetic */ Object updatePhysicalLoyalty$default(LoyaltyController loyaltyController, String str, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return loyaltyController.updatePhysicalLoyalty(str, map, continuation);
    }

    public final Object enrollAsDigitalLoyalty(Map<String, ? extends Object> map, String str, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(map, str, null), continuation);
    }

    public final Object enrollAsPhysicalLoyalty(String str, LoyaltyEnrollment loyaltyEnrollment, LoyaltyInformation loyaltyInformation, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16642(loyaltyEnrollment, loyaltyInformation, str, null), continuation);
    }

    public final Object findLoyalty(Map<String, ? extends Object> map, Continuation<? super ResponseApi<LoyaltyInformation, y<LoyaltyInformation>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16652(map, null), continuation);
    }

    public final Object getAccountsPoints(String str, Continuation<? super ResponseApi<LoyaltyPointsResponseList, y<LoyaltyPointsResponseList>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16662(str, null), continuation);
    }

    public final Object getLoyaltyCardFromPhoneNumber(LoyaltyPhoneVerification loyaltyPhoneVerification, Continuation<? super ResponseApi<LoyaltyCardFromPhoneNumber, y<LoyaltyCardFromPhoneNumber>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16672(loyaltyPhoneVerification, null), continuation);
    }

    public final Object getLoyaltyHistory(String str, String str2, String str3, int i11, int i12, Continuation<? super ResponseApi<LoyaltyCardHistory, y<LoyaltyCardHistory>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16682(str, str2, str3, i11, i12, null), continuation);
    }

    public final Object getLoyaltyPoints(String str, String str2, Continuation<? super ResponseApi<LoyaltyPoints, y<LoyaltyPoints>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16692(str2, str, null), continuation);
    }

    public final Object getLoyaltyPointsFromUser(String str, String str2, Continuation<? super ResponseApi<LoyaltyPoints, y<LoyaltyPoints>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16702(str, str2, null), continuation);
    }

    public final Object getLoyaltyVouchers(String str, Continuation<? super ResponseApi<LoyaltyVoucherList, y<LoyaltyVoucherList>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16712(str, null), continuation);
    }

    public final Object getUserFromLoyalty(User user, Continuation<? super ResponseApi<User, y<User>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16722(user, null), continuation);
    }

    public final Object isCardPinRequired(User user, Continuation<? super ResponseApi<LoyaltyInformation, y<LoyaltyInformation>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16732(user, null), continuation);
    }

    public final Object updatePhysicalLoyalty(String str, Map<String, ? extends Object> map, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16742(map, str, null), continuation);
    }
}
