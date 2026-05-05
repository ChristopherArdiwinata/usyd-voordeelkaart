package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.address.AddressList;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestion;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestionCitiesResponse;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestionDistrictsResponse;
import com.ovolab.asw.consumer2.network.model.address.AddressSuggestionNeighborhoodsResponse;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.AddressService;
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

/* JADX INFO: compiled from: AddressController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JJ\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000e0\f2\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J4\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\f2\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0015\u0010\u0014J>\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000e0\f2\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J6\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u000e0\f2\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ6\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u000e0\f2\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001d\u0010\u001cJR\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000e0\f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ*\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u000e0\f2\u0006\u0010 \u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\"\u0010#J2\u0010&\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000e0\f2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b&\u0010\u0014J:\u0010)\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u000e0\f2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+¨\u0006,"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/AddressController;", "", "Lcom/ovolab/asw/consumer2/network/services/AddressService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/AddressService;)V", "", "", "fieldsBody", "userId", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fieldsRequested", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "Lgk0/y;", "addAddress", "(Ljava/util/Map;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addressId", "Ll30/j0;", "deleteAddress", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAddress", "address", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestion;", "getAddressSuggestion", "(Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressList;", "getBillingAddresses", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getShippingAddresses", "updateAddress", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "country", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionCitiesResponse;", "getCitiesSuggestion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "city", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionDistrictsResponse;", "getDistrictsSuggestion", "district", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionNeighborhoodsResponse;", "getNeighborhoodsSuggestion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/AddressService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AddressController {
    private final AddressService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.AddressController$addAddress$2, reason: invalid class name */
    /* JADX INFO: compiled from: AddressController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.AddressController$addAddress$2", f = "AddressController.kt", l = {18}, m = "invokeSuspend")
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
            return AddressController.this.new AnonymousClass2(this.$fieldsBody, this.$userId, this.$fieldsRequested, continuation);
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
            AddressService addressService = AddressController.this.service;
            Map<String, Object> map = this.$fieldsBody;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object objAddAddress = addressService.addAddress(map, str, fieldsRequested, this);
            return objAddAddress == objF ? objF : objAddAddress;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Address>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.AddressController$deleteAddress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddressController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.AddressController$deleteAddress$2", f = "AddressController.kt", l = {27}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C14512 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $addressId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14512(String str, String str2, Continuation<? super C14512> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$addressId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return AddressController.this.new C14512(this.$userId, this.$addressId, continuation);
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
            AddressService addressService = AddressController.this.service;
            String str = this.$userId;
            String str2 = this.$addressId;
            this.label = 1;
            Object objDeleteAddress = addressService.deleteAddress(str, str2, this);
            return objDeleteAddress == objF ? objF : objDeleteAddress;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C14512) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.AddressController$getAddress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddressController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.AddressController$getAddress$2", f = "AddressController.kt", l = {36}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C14522 extends m implements l<Continuation<? super y<Address>>, Object> {
        final /* synthetic */ String $addressId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14522(String str, String str2, Continuation<? super C14522> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$addressId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return AddressController.this.new C14522(this.$userId, this.$addressId, continuation);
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
            AddressService addressService = AddressController.this.service;
            String str = this.$userId;
            String str2 = this.$addressId;
            this.label = 1;
            Object address = addressService.getAddress(str, str2, this);
            return address == objF ? objF : address;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Address>> continuation) {
            return ((C14522) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.AddressController$getAddressSuggestion$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddressController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.AddressController$getAddressSuggestion$2", f = "AddressController.kt", l = {46}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestion;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C14532 extends m implements l<Continuation<? super y<AddressSuggestion>>, Object> {
        final /* synthetic */ Address $address;
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14532(Address address, String str, FieldsRequested fieldsRequested, Continuation<? super C14532> continuation) {
            super(1, continuation);
            this.$address = address;
            this.$userId = str;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return AddressController.this.new C14532(this.$address, this.$userId, this.$fieldsRequested, continuation);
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
            AddressService addressService = AddressController.this.service;
            Address address = this.$address;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object addressSuggestion = addressService.getAddressSuggestion(address, str, fieldsRequested, this);
            return addressSuggestion == objF ? objF : addressSuggestion;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<AddressSuggestion>> continuation) {
            return ((C14532) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.AddressController$getBillingAddresses$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddressController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.AddressController$getBillingAddresses$2", f = "AddressController.kt", l = {R.styleable.AppCompatTheme_colorControlNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C14542 extends m implements l<Continuation<? super y<AddressList>>, Object> {
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14542(String str, FieldsRequested fieldsRequested, Continuation<? super C14542> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return AddressController.this.new C14542(this.$userId, this.$fieldsRequested, continuation);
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
            AddressService addressService = AddressController.this.service;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object billingAddresses = addressService.getBillingAddresses(str, fieldsRequested, this);
            return billingAddresses == objF ? objF : billingAddresses;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<AddressList>> continuation) {
            return ((C14542) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.AddressController$getCitiesSuggestion$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddressController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.AddressController$getCitiesSuggestion$2", f = "AddressController.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingRight}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionCitiesResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C14552 extends m implements l<Continuation<? super y<AddressSuggestionCitiesResponse>>, Object> {
        final /* synthetic */ String $country;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14552(String str, Continuation<? super C14552> continuation) {
            super(1, continuation);
            this.$country = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return AddressController.this.new C14552(this.$country, continuation);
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
            AddressService addressService = AddressController.this.service;
            String str = this.$country;
            this.label = 1;
            Object citiesSuggestion = addressService.getCitiesSuggestion(str, this);
            return citiesSuggestion == objF ? objF : citiesSuggestion;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<AddressSuggestionCitiesResponse>> continuation) {
            return ((C14552) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.AddressController$getDistrictsSuggestion$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddressController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.AddressController$getDistrictsSuggestion$2", f = "AddressController.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleIndicator}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionDistrictsResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C14562 extends m implements l<Continuation<? super y<AddressSuggestionDistrictsResponse>>, Object> {
        final /* synthetic */ String $city;
        final /* synthetic */ String $country;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14562(String str, String str2, Continuation<? super C14562> continuation) {
            super(1, continuation);
            this.$city = str;
            this.$country = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return AddressController.this.new C14562(this.$city, this.$country, continuation);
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
            AddressService addressService = AddressController.this.service;
            String str = this.$city;
            String str2 = this.$country;
            this.label = 1;
            Object districtsSuggestion = addressService.getDistrictsSuggestion(str, str2, this);
            return districtsSuggestion == objF ? objF : districtsSuggestion;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<AddressSuggestionDistrictsResponse>> continuation) {
            return ((C14562) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.AddressController$getNeighborhoodsSuggestion$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddressController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.AddressController$getNeighborhoodsSuggestion$2", f = "AddressController.kt", l = {103}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionNeighborhoodsResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C14572 extends m implements l<Continuation<? super y<AddressSuggestionNeighborhoodsResponse>>, Object> {
        final /* synthetic */ String $city;
        final /* synthetic */ String $country;
        final /* synthetic */ String $district;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14572(String str, String str2, String str3, Continuation<? super C14572> continuation) {
            super(1, continuation);
            this.$city = str;
            this.$country = str2;
            this.$district = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return AddressController.this.new C14572(this.$city, this.$country, this.$district, continuation);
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
            AddressService addressService = AddressController.this.service;
            String str = this.$city;
            String str2 = this.$country;
            String str3 = this.$district;
            this.label = 1;
            Object neighborhoodsSuggestion = addressService.getNeighborhoodsSuggestion(str, str2, str3, this);
            return neighborhoodsSuggestion == objF ? objF : neighborhoodsSuggestion;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<AddressSuggestionNeighborhoodsResponse>> continuation) {
            return ((C14572) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.AddressController$getShippingAddresses$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddressController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.AddressController$getShippingAddresses$2", f = "AddressController.kt", l = {R.styleable.AppCompatTheme_dividerVertical}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C14582 extends m implements l<Continuation<? super y<AddressList>>, Object> {
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14582(String str, FieldsRequested fieldsRequested, Continuation<? super C14582> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return AddressController.this.new C14582(this.$userId, this.$fieldsRequested, continuation);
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
            AddressService addressService = AddressController.this.service;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object shippingAddresses = addressService.getShippingAddresses(str, fieldsRequested, this);
            return shippingAddresses == objF ? objF : shippingAddresses;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<AddressList>> continuation) {
            return ((C14582) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.AddressController$updateAddress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddressController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.AddressController$updateAddress$2", f = "AddressController.kt", l = {76}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C14592 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $addressId;
        final /* synthetic */ Map<String, Object> $fieldsBody;
        final /* synthetic */ FieldsRequested $fieldsRequested;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14592(Map<String, ? extends Object> map, String str, String str2, FieldsRequested fieldsRequested, Continuation<? super C14592> continuation) {
            super(1, continuation);
            this.$fieldsBody = map;
            this.$userId = str;
            this.$addressId = str2;
            this.$fieldsRequested = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return AddressController.this.new C14592(this.$fieldsBody, this.$userId, this.$addressId, this.$fieldsRequested, continuation);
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
            AddressService addressService = AddressController.this.service;
            Map<String, Object> map = this.$fieldsBody;
            String str = this.$userId;
            String str2 = this.$addressId;
            FieldsRequested fieldsRequested = this.$fieldsRequested;
            this.label = 1;
            Object objUpdateAddress = addressService.updateAddress(map, str, str2, fieldsRequested, this);
            return objUpdateAddress == objF ? objF : objUpdateAddress;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C14592) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public AddressController(AddressService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object addAddress$default(AddressController addressController, Map map, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return addressController.addAddress(map, str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object deleteAddress$default(AddressController addressController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return addressController.deleteAddress(str, str2, continuation);
    }

    public static /* synthetic */ Object getAddress$default(AddressController addressController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return addressController.getAddress(str, str2, continuation);
    }

    public static /* synthetic */ Object getAddressSuggestion$default(AddressController addressController, Address address, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = User.ANONYMOUS_USER;
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return addressController.getAddressSuggestion(address, str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getBillingAddresses$default(AddressController addressController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return addressController.getBillingAddresses(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getShippingAddresses$default(AddressController addressController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return addressController.getShippingAddresses(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object updateAddress$default(AddressController addressController, Map map, String str, String str2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "current";
        }
        String str3 = str;
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return addressController.updateAddress(map, str3, str2, fieldsRequested, continuation);
    }

    public final Object addAddress(Map<String, ? extends Object> map, String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Address, y<Address>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(map, str, fieldsRequested, null), continuation);
    }

    public final Object deleteAddress(String str, String str2, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C14512(str, str2, null), continuation);
    }

    public final Object getAddress(String str, String str2, Continuation<? super ResponseApi<Address, y<Address>>> continuation) {
        return NetworkCallsKt.callNetwork(new C14522(str, str2, null), continuation);
    }

    public final Object getAddressSuggestion(Address address, String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<AddressSuggestion, y<AddressSuggestion>>> continuation) {
        return NetworkCallsKt.callNetwork(new C14532(address, str, fieldsRequested, null), continuation);
    }

    public final Object getBillingAddresses(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<AddressList, y<AddressList>>> continuation) {
        return NetworkCallsKt.callNetwork(new C14542(str, fieldsRequested, null), continuation);
    }

    public final Object getCitiesSuggestion(String str, Continuation<? super ResponseApi<AddressSuggestionCitiesResponse, y<AddressSuggestionCitiesResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C14552(str, null), continuation);
    }

    public final Object getDistrictsSuggestion(String str, String str2, Continuation<? super ResponseApi<AddressSuggestionDistrictsResponse, y<AddressSuggestionDistrictsResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C14562(str2, str, null), continuation);
    }

    public final Object getNeighborhoodsSuggestion(String str, String str2, String str3, Continuation<? super ResponseApi<AddressSuggestionNeighborhoodsResponse, y<AddressSuggestionNeighborhoodsResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C14572(str, str2, str3, null), continuation);
    }

    public final Object getShippingAddresses(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<AddressList, y<AddressList>>> continuation) {
        return NetworkCallsKt.callNetwork(new C14582(str, fieldsRequested, null), continuation);
    }

    public final Object updateAddress(Map<String, ? extends Object> map, String str, String str2, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C14592(map, str, str2, fieldsRequested, null), continuation);
    }
}
