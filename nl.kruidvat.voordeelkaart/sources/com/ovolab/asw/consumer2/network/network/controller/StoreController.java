package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.store.StoreStockFinder;
import com.ovolab.asw.consumer2.network.model.store.StoreStockList;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.StoreService;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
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

/* JADX INFO: compiled from: StoreController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0087@¢\u0006\u0004\b\r\u0010\u000eJ¦\u0001\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\f0\n2\u0006\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0018H\u0087@¢\u0006\u0004\b\u001e\u0010\u001fJ¸\u0001\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\f0\n2\b\b\u0002\u0010 \u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\b\u001e\u0010#J4\u0010&\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\f0\n2\u0006\u0010$\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b&\u0010\u000eJ8\u0010(\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060'\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060'0\f0\n2\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b(\u0010)J4\u0010+\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\f0\n2\u0006\u0010*\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b+\u0010\u000eJ@\u0010-\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060'\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060'0\f0\n2\u0006\u0010,\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b-\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.¨\u0006/"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "", "Lcom/ovolab/asw/consumer2/network/services/StoreService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/StoreService;)V", "", "storeId", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "Lgk0/y;", "getStoreDetail", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "query", "", "radius", "", "currentPage", "pageSize", "sort", "features", "country", "", "pickupAvailable", "pickup24Available", "posType", "onlyOpen", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "getStores", "(Ljava/lang/String;DLcom/ovolab/asw/consumer2/network/services/FieldsRequested;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "accuracy", "latitude", "longitude", "(DDDDLcom/ovolab/asw/consumer2/network/services/FieldsRequested;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countryIso", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockList;", "getStoresByCountry", "", "getProvinces", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "townName", "getStoresByTown", "provinceName", "getTownsByProvince", "Lcom/ovolab/asw/consumer2/network/services/StoreService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class StoreController {
    private final StoreService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.StoreController$getProvinces$2, reason: invalid class name */
    /* JADX INFO: compiled from: StoreController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.StoreController$getProvinces$2", f = "StoreController.kt", l = {R.styleable.AppCompatTheme_toolbarStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<List<? extends String>>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return StoreController.this.new AnonymousClass2(this.$fields, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends String>>> continuation) {
            return invoke2((Continuation<? super y<List<String>>>) continuation);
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
            StoreService storeService = StoreController.this.service;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object provinces = storeService.getProvinces(fieldsRequested, this);
            return provinces == objF ? objF : provinces;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<String>>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.StoreController$getStoreDetail$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StoreController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.StoreController$getStoreDetail$2", f = "StoreController.kt", l = {23}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17382 extends m implements l<Continuation<? super y<StoreStock>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $storeId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17382(String str, FieldsRequested fieldsRequested, Continuation<? super C17382> continuation) {
            super(1, continuation);
            this.$storeId = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return StoreController.this.new C17382(this.$storeId, this.$fields, continuation);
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
            StoreService storeService = StoreController.this.service;
            String str = this.$storeId;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object storeDetail = storeService.getStoreDetail(str, fieldsRequested, this);
            return storeDetail == objF ? objF : storeDetail;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<StoreStock>> continuation) {
            return ((C17382) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.StoreController$getStores$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StoreController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.StoreController$getStores$2", f = "StoreController.kt", l = {45}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17392 extends m implements l<Continuation<? super y<StoreStockFinder>>, Object> {
        final /* synthetic */ String $country;
        final /* synthetic */ int $currentPage;
        final /* synthetic */ String $features;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Boolean $onlyOpen;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ Boolean $pickup24Available;
        final /* synthetic */ Boolean $pickupAvailable;
        final /* synthetic */ String $posType;
        final /* synthetic */ String $query;
        final /* synthetic */ double $radius;
        final /* synthetic */ String $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17392(String str, double d11, FieldsRequested fieldsRequested, int i11, int i12, String str2, String str3, String str4, Boolean bool, Boolean bool2, String str5, Boolean bool3, Continuation<? super C17392> continuation) {
            super(1, continuation);
            this.$query = str;
            this.$radius = d11;
            this.$fields = fieldsRequested;
            this.$currentPage = i11;
            this.$pageSize = i12;
            this.$sort = str2;
            this.$features = str3;
            this.$country = str4;
            this.$pickupAvailable = bool;
            this.$pickup24Available = bool2;
            this.$posType = str5;
            this.$onlyOpen = bool3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return StoreController.this.new C17392(this.$query, this.$radius, this.$fields, this.$currentPage, this.$pageSize, this.$sort, this.$features, this.$country, this.$pickupAvailable, this.$pickup24Available, this.$posType, this.$onlyOpen, continuation);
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
            StoreService storeService = StoreController.this.service;
            String str = this.$query;
            Double dB = kotlin.coroutines.jvm.internal.b.b(this.$radius);
            FieldsRequested fieldsRequested = this.$fields;
            Integer numD = kotlin.coroutines.jvm.internal.b.d(this.$currentPage);
            Integer numD2 = kotlin.coroutines.jvm.internal.b.d(this.$pageSize);
            String str2 = this.$sort;
            String str3 = this.$features;
            String str4 = this.$country;
            Boolean bool = this.$pickupAvailable;
            Boolean bool2 = this.$pickup24Available;
            String str5 = this.$posType;
            Boolean bool3 = this.$onlyOpen;
            this.label = 1;
            Object stores = storeService.getStores(str, dB, fieldsRequested, numD, numD2, str2, str3, str4, bool, bool2, str5, bool3, this);
            return stores == objF ? objF : stores;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<StoreStockFinder>> continuation) {
            return ((C17392) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.StoreController$getStores$4, reason: invalid class name */
    /* JADX INFO: compiled from: StoreController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.StoreController$getStores$4", f = "StoreController.kt", l = {R.styleable.AppCompatTheme_listPreferredItemHeight}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass4 extends m implements l<Continuation<? super y<StoreStockFinder>>, Object> {
        final /* synthetic */ double $accuracy;
        final /* synthetic */ String $country;
        final /* synthetic */ int $currentPage;
        final /* synthetic */ String $features;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ double $latitude;
        final /* synthetic */ double $longitude;
        final /* synthetic */ Boolean $onlyOpen;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ Boolean $pickup24Available;
        final /* synthetic */ Boolean $pickupAvailable;
        final /* synthetic */ String $posType;
        final /* synthetic */ double $radius;
        final /* synthetic */ String $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(double d11, double d12, double d13, double d14, FieldsRequested fieldsRequested, int i11, int i12, String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Boolean bool3, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$accuracy = d11;
            this.$radius = d12;
            this.$latitude = d13;
            this.$longitude = d14;
            this.$fields = fieldsRequested;
            this.$currentPage = i11;
            this.$pageSize = i12;
            this.$sort = str;
            this.$features = str2;
            this.$country = str3;
            this.$pickupAvailable = bool;
            this.$pickup24Available = bool2;
            this.$posType = str4;
            this.$onlyOpen = bool3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return StoreController.this.new AnonymousClass4(this.$accuracy, this.$radius, this.$latitude, this.$longitude, this.$fields, this.$currentPage, this.$pageSize, this.$sort, this.$features, this.$country, this.$pickupAvailable, this.$pickup24Available, this.$posType, this.$onlyOpen, continuation);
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
            StoreService storeService = StoreController.this.service;
            Double dB = kotlin.coroutines.jvm.internal.b.b(this.$accuracy);
            Double dB2 = kotlin.coroutines.jvm.internal.b.b(this.$radius);
            double d11 = this.$latitude;
            double d12 = this.$longitude;
            FieldsRequested fieldsRequested = this.$fields;
            Integer numD = kotlin.coroutines.jvm.internal.b.d(this.$currentPage);
            Integer numD2 = kotlin.coroutines.jvm.internal.b.d(this.$pageSize);
            String str = this.$sort;
            String str2 = this.$features;
            String str3 = this.$country;
            Boolean bool = this.$pickupAvailable;
            Boolean bool2 = this.$pickup24Available;
            String str4 = this.$posType;
            Boolean bool3 = this.$onlyOpen;
            this.label = 1;
            Object stores = storeService.getStores(dB, dB2, d11, d12, fieldsRequested, numD, numD2, str, str2, str3, bool, bool2, str4, bool3, this);
            return stores == objF ? objF : stores;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<StoreStockFinder>> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.StoreController$getStoresByCountry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StoreController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.StoreController$getStoresByCountry$2", f = "StoreController.kt", l = {103}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17402 extends m implements l<Continuation<? super y<StoreStockList>>, Object> {
        final /* synthetic */ String $countryIso;
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17402(String str, FieldsRequested fieldsRequested, Continuation<? super C17402> continuation) {
            super(1, continuation);
            this.$countryIso = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return StoreController.this.new C17402(this.$countryIso, this.$fields, continuation);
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
            StoreService storeService = StoreController.this.service;
            String str = this.$countryIso;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object storesByCountry = storeService.getStoresByCountry(str, fieldsRequested, this);
            return storesByCountry == objF ? objF : storesByCountry;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<StoreStockList>> continuation) {
            return ((C17402) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.StoreController$getStoresByTown$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StoreController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.StoreController$getStoresByTown$2", f = "StoreController.kt", l = {R.styleable.AppCompatTheme_windowMinWidthMajor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17412 extends m implements l<Continuation<? super y<StoreStockList>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $townName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17412(String str, FieldsRequested fieldsRequested, Continuation<? super C17412> continuation) {
            super(1, continuation);
            this.$townName = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return StoreController.this.new C17412(this.$townName, this.$fields, continuation);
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
            StoreService storeService = StoreController.this.service;
            String str = this.$townName;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object storesByTown = storeService.getStoresByTown(str, fieldsRequested, this);
            return storesByTown == objF ? objF : storesByTown;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<StoreStockList>> continuation) {
            return ((C17412) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.StoreController$getTownsByProvince$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StoreController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.StoreController$getTownsByProvince$2", f = "StoreController.kt", l = {136}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17422 extends m implements l<Continuation<? super y<List<? extends String>>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $provinceName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17422(String str, FieldsRequested fieldsRequested, Continuation<? super C17422> continuation) {
            super(1, continuation);
            this.$provinceName = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return StoreController.this.new C17422(this.$provinceName, this.$fields, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends String>>> continuation) {
            return invoke2((Continuation<? super y<List<String>>>) continuation);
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
            StoreService storeService = StoreController.this.service;
            String str = this.$provinceName;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object townsByProvince = storeService.getTownsByProvince(str, fieldsRequested, this);
            return townsByProvince == objF ? objF : townsByProvince;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<String>>> continuation) {
            return ((C17422) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public StoreController(StoreService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getProvinces$default(StoreController storeController, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return storeController.getProvinces(fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getStoreDetail$default(StoreController storeController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return storeController.getStoreDetail(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getStores$default(StoreController storeController, String str, double d11, FieldsRequested fieldsRequested, int i11, int i12, String str2, String str3, String str4, Boolean bool, Boolean bool2, String str5, Boolean bool3, Continuation continuation, int i13, Object obj) {
        return storeController.getStores(str, (i13 & 2) != 0 ? 100000.0d : d11, (i13 & 4) != 0 ? FieldsRequested.FULL : fieldsRequested, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? 20 : i12, (i13 & 32) != 0 ? null : str2, (i13 & 64) != 0 ? null : str3, (i13 & 128) != 0 ? null : str4, (i13 & 256) != 0 ? null : bool, (i13 & 512) != 0 ? null : bool2, (i13 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str5, (i13 & 2048) != 0 ? null : bool3, continuation);
    }

    public static /* synthetic */ Object getStoresByCountry$default(StoreController storeController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return storeController.getStoresByCountry(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getStoresByTown$default(StoreController storeController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return storeController.getStoresByTown(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getTownsByProvince$default(StoreController storeController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return storeController.getTownsByProvince(str, fieldsRequested, continuation);
    }

    public final Object getProvinces(FieldsRequested fieldsRequested, Continuation<? super ResponseApi<List<String>, y<List<String>>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(fieldsRequested, null), continuation);
    }

    public final Object getStoreDetail(String str, Continuation<? super ResponseApi<StoreStock, y<StoreStock>>> continuation) {
        return getStoreDetail$default(this, str, null, continuation, 2, null);
    }

    public final Object getStores(String str, double d11, FieldsRequested fieldsRequested, int i11, int i12, String str2, String str3, String str4, Boolean bool, Boolean bool2, String str5, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, d11, fieldsRequested, i11, i12, str2, str3, str4, bool, bool2, str5, null, continuation, 2048, null);
    }

    public final Object getStoresByCountry(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<StoreStockList, y<StoreStockList>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17402(str, fieldsRequested, null), continuation);
    }

    public final Object getStoresByTown(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<StoreStockList, y<StoreStockList>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17412(str, fieldsRequested, null), continuation);
    }

    public final Object getTownsByProvince(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<List<String>, y<List<String>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17422(str, fieldsRequested, null), continuation);
    }

    public final Object getStoreDetail(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<StoreStock, y<StoreStock>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17382(str, fieldsRequested, null), continuation);
    }

    public final Object getStores(String str, double d11, FieldsRequested fieldsRequested, int i11, int i12, String str2, String str3, String str4, Boolean bool, Boolean bool2, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, d11, fieldsRequested, i11, i12, str2, str3, str4, bool, bool2, null, null, continuation, 3072, null);
    }

    public final Object getStores(String str, double d11, FieldsRequested fieldsRequested, int i11, int i12, String str2, String str3, String str4, Boolean bool, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, d11, fieldsRequested, i11, i12, str2, str3, str4, bool, null, null, null, continuation, 3584, null);
    }

    public final Object getStores(String str, double d11, FieldsRequested fieldsRequested, int i11, int i12, String str2, String str3, String str4, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, d11, fieldsRequested, i11, i12, str2, str3, str4, null, null, null, null, continuation, 3840, null);
    }

    public final Object getStores(String str, double d11, FieldsRequested fieldsRequested, int i11, int i12, String str2, String str3, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, d11, fieldsRequested, i11, i12, str2, str3, null, null, null, null, null, continuation, 3968, null);
    }

    public final Object getStores(String str, double d11, FieldsRequested fieldsRequested, int i11, int i12, String str2, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, d11, fieldsRequested, i11, i12, str2, null, null, null, null, null, null, continuation, 4032, null);
    }

    public final Object getStores(String str, double d11, FieldsRequested fieldsRequested, int i11, int i12, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, d11, fieldsRequested, i11, i12, null, null, null, null, null, null, null, continuation, 4064, null);
    }

    public final Object getStores(String str, double d11, FieldsRequested fieldsRequested, int i11, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, d11, fieldsRequested, i11, 0, null, null, null, null, null, null, null, continuation, 4080, null);
    }

    public final Object getStores(String str, double d11, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, d11, fieldsRequested, 0, 0, null, null, null, null, null, null, null, continuation, 4088, null);
    }

    public final Object getStores(String str, double d11, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, d11, null, 0, 0, null, null, null, null, null, null, null, continuation, 4092, null);
    }

    public final Object getStores(String str, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return getStores$default(this, str, 0.0d, null, 0, 0, null, null, null, null, null, null, null, continuation, 4094, null);
    }

    public final Object getStores(String str, double d11, FieldsRequested fieldsRequested, int i11, int i12, String str2, String str3, String str4, Boolean bool, Boolean bool2, String str5, Boolean bool3, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17392(str, d11, fieldsRequested, i11, i12, str2, str3, str4, bool, bool2, str5, bool3, null), continuation);
    }

    public final Object getStores(double d11, double d12, double d13, double d14, FieldsRequested fieldsRequested, int i11, int i12, String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Boolean bool3, Continuation<? super ResponseApi<StoreStockFinder, y<StoreStockFinder>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass4(d11, d12, d13, d14, fieldsRequested, i11, i12, str, str2, str3, bool, bool2, str4, bool3, null), continuation);
    }
}
