package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.CustomerInterestsSearchPage;
import com.ovolab.asw.consumer2.network.model.product.InterestType;
import com.ovolab.asw.consumer2.network.model.product.ProductInterestRelation;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.ProductInterestsService;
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

/* JADX INFO: compiled from: ProductInterestsController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jb\u0010\u0010\u001a6\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00060\r\u0012\u0014\b\u0001\u0012\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\u000e0\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r`\u000f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011Jz\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJH\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJH\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b \u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/ProductInterestsController;", "", "Lcom/ovolab/asw/consumer2/network/services/ProductInterestsService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/ProductInterestsService;)V", "", "userId", "Lcom/ovolab/asw/consumer2/network/model/product/InterestType;", "notificationType", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "getAllProductInterests", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/InterestType;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCode", "", "needsTotal", "", "currentPage", "pageSize", "sort", "Lcom/ovolab/asw/consumer2/network/model/product/CustomerInterestsSearchPage;", "getProductInterests", "(Ljava/lang/String;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/product/InterestType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductInterestRelation;", "setProductInterests", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/InterestType;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "deleteProductInterests", "Lcom/ovolab/asw/consumer2/network/services/ProductInterestsService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ProductInterestsController {
    private final ProductInterestsService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController$deleteProductInterests$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProductInterestsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController$deleteProductInterests$2", f = "ProductInterestsController.kt", l = {R.styleable.AppCompatTheme_listPreferredItemHeight}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ InterestType $notificationType;
        final /* synthetic */ String $productCode;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, InterestType interestType, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$productCode = str2;
            this.$notificationType = interestType;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductInterestsController.this.new AnonymousClass2(this.$userId, this.$productCode, this.$notificationType, this.$fields, continuation);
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
            ProductInterestsService productInterestsService = ProductInterestsController.this.service;
            String str = this.$userId;
            String str2 = this.$productCode;
            InterestType interestType = this.$notificationType;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object objDeleteProductInterests = productInterestsService.deleteProductInterests(str, str2, interestType, fieldsRequested, this);
            return objDeleteProductInterests == objF ? objF : objDeleteProductInterests;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController$getAllProductInterests$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductInterestsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController$getAllProductInterests$2", f = "ProductInterestsController.kt", l = {24}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17312 extends m implements l<Continuation<? super y<List<? extends String>>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ InterestType $notificationType;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17312(String str, InterestType interestType, FieldsRequested fieldsRequested, Continuation<? super C17312> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$notificationType = interestType;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductInterestsController.this.new C17312(this.$userId, this.$notificationType, this.$fields, continuation);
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
            ProductInterestsService productInterestsService = ProductInterestsController.this.service;
            String str = this.$userId;
            InterestType interestType = this.$notificationType;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object allProductInterests = productInterestsService.getAllProductInterests(str, interestType, fieldsRequested, this);
            return allProductInterests == objF ? objF : allProductInterests;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<String>>> continuation) {
            return ((C17312) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController$getProductInterests$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductInterestsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController$getProductInterests$2", f = "ProductInterestsController.kt", l = {R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/CustomerInterestsSearchPage;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17322 extends m implements l<Continuation<? super y<CustomerInterestsSearchPage>>, Object> {
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ boolean $needsTotal;
        final /* synthetic */ InterestType $notificationType;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $productCode;
        final /* synthetic */ String $sort;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17322(String str, String str2, boolean z11, InterestType interestType, Integer num, Integer num2, String str3, FieldsRequested fieldsRequested, Continuation<? super C17322> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$productCode = str2;
            this.$needsTotal = z11;
            this.$notificationType = interestType;
            this.$currentPage = num;
            this.$pageSize = num2;
            this.$sort = str3;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductInterestsController.this.new C17322(this.$userId, this.$productCode, this.$needsTotal, this.$notificationType, this.$currentPage, this.$pageSize, this.$sort, this.$fields, continuation);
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
            ProductInterestsService productInterestsService = ProductInterestsController.this.service;
            String str = this.$userId;
            String str2 = this.$productCode;
            boolean z11 = this.$needsTotal;
            InterestType interestType = this.$notificationType;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            String str3 = this.$sort;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object productInterests = productInterestsService.getProductInterests(str, str2, z11, interestType, num, num2, str3, fieldsRequested, this);
            return productInterests == objF ? objF : productInterests;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<CustomerInterestsSearchPage>> continuation) {
            return ((C17322) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController$setProductInterests$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProductInterestsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController$setProductInterests$2", f = "ProductInterestsController.kt", l = {R.styleable.AppCompatTheme_dialogTheme}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductInterestRelation;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17332 extends m implements l<Continuation<? super y<ProductInterestRelation>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ InterestType $notificationType;
        final /* synthetic */ String $productCode;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17332(String str, String str2, InterestType interestType, FieldsRequested fieldsRequested, Continuation<? super C17332> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$productCode = str2;
            this.$notificationType = interestType;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ProductInterestsController.this.new C17332(this.$userId, this.$productCode, this.$notificationType, this.$fields, continuation);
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
            ProductInterestsService productInterestsService = ProductInterestsController.this.service;
            String str = this.$userId;
            String str2 = this.$productCode;
            InterestType interestType = this.$notificationType;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object productInterests = productInterestsService.setProductInterests(str, str2, interestType, fieldsRequested, this);
            return productInterests == objF ? objF : productInterests;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ProductInterestRelation>> continuation) {
            return ((C17332) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public ProductInterestsController(ProductInterestsService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object deleteProductInterests$default(ProductInterestsController productInterestsController, String str, String str2, InterestType interestType, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            interestType = InterestType.BACK_IN_STOCK;
        }
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        InterestType interestType2 = interestType;
        return productInterestsController.deleteProductInterests(str, str2, interestType2, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getAllProductInterests$default(ProductInterestsController productInterestsController, String str, InterestType interestType, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            interestType = InterestType.BACK_IN_STOCK;
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return productInterestsController.getAllProductInterests(str, interestType, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getProductInterests$default(ProductInterestsController productInterestsController, String str, String str2, boolean z11, InterestType interestType, Integer num, Integer num2, String str3, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            interestType = InterestType.BACK_IN_STOCK;
        }
        if ((i11 & 16) != 0) {
            num = 0;
        }
        if ((i11 & 32) != 0) {
            num2 = 10;
        }
        if ((i11 & 64) != 0) {
            str3 = null;
        }
        if ((i11 & 128) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        FieldsRequested fieldsRequested2 = fieldsRequested;
        String str4 = str3;
        Integer num3 = num;
        return productInterestsController.getProductInterests(str, str2, z11, interestType, num3, num2, str4, fieldsRequested2, continuation);
    }

    public static /* synthetic */ Object setProductInterests$default(ProductInterestsController productInterestsController, String str, String str2, InterestType interestType, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            interestType = InterestType.BACK_IN_STOCK;
        }
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        InterestType interestType2 = interestType;
        return productInterestsController.setProductInterests(str, str2, interestType2, fieldsRequested, continuation);
    }

    public final Object deleteProductInterests(String str, String str2, InterestType interestType, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, str2, interestType, fieldsRequested, null), continuation);
    }

    public final Object getAllProductInterests(String str, InterestType interestType, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<? extends List<String>, ? extends y<? extends List<String>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17312(str, interestType, fieldsRequested, null), continuation);
    }

    public final Object getProductInterests(String str, String str2, boolean z11, InterestType interestType, Integer num, Integer num2, String str3, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<CustomerInterestsSearchPage, y<CustomerInterestsSearchPage>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17322(str, str2, z11, interestType, num, num2, str3, fieldsRequested, null), continuation);
    }

    public final Object setProductInterests(String str, String str2, InterestType interestType, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<ProductInterestRelation, y<ProductInterestRelation>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17332(str, str2, interestType, fieldsRequested, null), continuation);
    }
}
