package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.address.AddressList;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestion;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.CheckoutService;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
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

/* JADX INFO: compiled from: CheckoutController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JJ\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000e0\f2\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J>\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000e0\f2\u0006\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J6\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000e0\f2\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ6\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000e0\f2\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001c\u0010\u001bJR\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000e0\f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001f¨\u0006 "}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/CheckoutController;", "", "Lcom/ovolab/asw/consumer2/network/services/CheckoutService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/CheckoutService;)V", "", "", "fieldsBody", "userId", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fieldsRequested", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "Lgk0/y;", "addAddress", "(Ljava/util/Map;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addressId", "Ll30/j0;", "deleteAddress", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "address", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestion;", "getAddressSuggestion", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressList;", "getBillingAddresses", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getShippingAddresses", "updateAddress", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/CheckoutService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CheckoutController {
    private final CheckoutService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CheckoutController$addAddress$2, reason: invalid class name */
    /* JADX INFO: compiled from: CheckoutController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CheckoutController$addAddress$2", f = "CheckoutController.kt", l = {20}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<Address>>, Object> {
        final /* synthetic */ Map<String, Object> $fieldsBody;
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Map<String, ? extends Object> map, String str, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$fieldsBody = map;
            this.$userId = str;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CheckoutController.this.new AnonymousClass2(this.$fieldsBody, this.$userId, this.$fieldsRequested, continuation);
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
            CheckoutService checkoutService = CheckoutController.this.service;
            Map<String, Object> map = this.$fieldsBody;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object objAddAddress = checkoutService.addAddress(map, str, fieldsRequested, this);
            return objAddAddress == objF ? objF : objAddAddress;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Address>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CheckoutController$deleteAddress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CheckoutController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CheckoutController$deleteAddress$2", f = "CheckoutController.kt", l = {29}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16302 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $addressId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16302(String str, String str2, Continuation<? super C16302> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$addressId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CheckoutController.this.new C16302(this.$userId, this.$addressId, continuation);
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
            CheckoutService checkoutService = CheckoutController.this.service;
            String str = this.$userId;
            String str2 = this.$addressId;
            this.label = 1;
            Object objDeleteAddress = checkoutService.deleteAddress(str, str2, this);
            return objDeleteAddress == objF ? objF : objDeleteAddress;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16302) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CheckoutController$getAddressSuggestion$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CheckoutController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CheckoutController$getAddressSuggestion$2", f = "CheckoutController.kt", l = {39}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestion;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16312 extends m implements l<Continuation<? super y<AddressSuggestion>>, Object> {
        final /* synthetic */ Address $address;
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16312(Address address, String str, FieldsRequested fieldsRequested, Continuation<? super C16312> continuation) {
            super(1, continuation);
            this.$address = address;
            this.$userId = str;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CheckoutController.this.new C16312(this.$address, this.$userId, this.$fieldsRequested, continuation);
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
            CheckoutService checkoutService = CheckoutController.this.service;
            Address address = this.$address;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object addressSuggestion = checkoutService.getAddressSuggestion(address, str, fieldsRequested, this);
            return addressSuggestion == objF ? objF : addressSuggestion;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<AddressSuggestion>> continuation) {
            return ((C16312) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CheckoutController$getBillingAddresses$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CheckoutController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CheckoutController$getBillingAddresses$2", f = "CheckoutController.kt", l = {R.styleable.AppCompatTheme_checkboxStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16322 extends m implements l<Continuation<? super y<AddressList>>, Object> {
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16322(String str, FieldsRequested fieldsRequested, Continuation<? super C16322> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CheckoutController.this.new C16322(this.$userId, this.$fieldsRequested, continuation);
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
            CheckoutService checkoutService = CheckoutController.this.service;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object billingAddresses = checkoutService.getBillingAddresses(str, fieldsRequested, this);
            return billingAddresses == objF ? objF : billingAddresses;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<AddressList>> continuation) {
            return ((C16322) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CheckoutController$getShippingAddresses$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CheckoutController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CheckoutController$getShippingAddresses$2", f = "CheckoutController.kt", l = {R.styleable.AppCompatTheme_colorPrimaryDark}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16332 extends m implements l<Continuation<? super y<AddressList>>, Object> {
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16332(String str, FieldsRequested fieldsRequested, Continuation<? super C16332> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CheckoutController.this.new C16332(this.$userId, this.$fieldsRequested, continuation);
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
            CheckoutService checkoutService = CheckoutController.this.service;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object shippingAddresses = checkoutService.getShippingAddresses(str, fieldsRequested, this);
            return shippingAddresses == objF ? objF : shippingAddresses;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<AddressList>> continuation) {
            return ((C16332) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CheckoutController$updateAddress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CheckoutController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CheckoutController$updateAddress$2", f = "CheckoutController.kt", l = {70}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16342 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $addressId;
        final /* synthetic */ Map<String, Object> $fieldsBody;
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16342(Map<String, ? extends Object> map, String str, String str2, FieldsRequested fieldsRequested, Continuation<? super C16342> continuation) {
            super(1, continuation);
            this.$fieldsBody = map;
            this.$userId = str;
            this.$addressId = str2;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CheckoutController.this.new C16342(this.$fieldsBody, this.$userId, this.$addressId, this.$fieldsRequested, continuation);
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
            CheckoutService checkoutService = CheckoutController.this.service;
            Map<String, Object> map = this.$fieldsBody;
            String str = this.$userId;
            String str2 = this.$addressId;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object objUpdateAddress = checkoutService.updateAddress(map, str, str2, fieldsRequested, this);
            return objUpdateAddress == objF ? objF : objUpdateAddress;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C16342) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public CheckoutController(CheckoutService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object addAddress$default(CheckoutController checkoutController, Map map, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return checkoutController.addAddress(map, str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object deleteAddress$default(CheckoutController checkoutController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return checkoutController.deleteAddress(str, str2, continuation);
    }

    public static /* synthetic */ Object getAddressSuggestion$default(CheckoutController checkoutController, Address address, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = User.ANONYMOUS_USER;
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return checkoutController.getAddressSuggestion(address, str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getBillingAddresses$default(CheckoutController checkoutController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return checkoutController.getBillingAddresses(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getShippingAddresses$default(CheckoutController checkoutController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return checkoutController.getShippingAddresses(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object updateAddress$default(CheckoutController checkoutController, Map map, String str, String str2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "current";
        }
        String str3 = str;
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return checkoutController.updateAddress(map, str3, str2, fieldsRequested, continuation);
    }

    public final Object addAddress(Map<String, ? extends Object> map, String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Address, y<Address>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(map, str, fieldsRequested, null), continuation);
    }

    public final Object deleteAddress(String str, String str2, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16302(str, str2, null), continuation);
    }

    public final Object getAddressSuggestion(Address address, String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<AddressSuggestion, y<AddressSuggestion>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16312(address, str, fieldsRequested, null), continuation);
    }

    public final Object getBillingAddresses(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<AddressList, y<AddressList>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16322(str, fieldsRequested, null), continuation);
    }

    public final Object getShippingAddresses(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<AddressList, y<AddressList>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16332(str, fieldsRequested, null), continuation);
    }

    public final Object updateAddress(Map<String, ? extends Object> map, String str, String str2, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16342(map, str, str2, fieldsRequested, null), continuation);
    }
}
