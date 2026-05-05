package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.ProductSearch;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.PurchasedProductsService;
import gk0.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: PurchasedProductsController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jb\u0010\u0011\u001a$\u0012\u0006\b\u0001\u0012\u00020\u000e\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u000f0\rj\b\u0012\u0004\u0012\u00020\u000e`\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012Jb\u0010\u0011\u001a$\u0012\u0006\b\u0001\u0012\u00020\u000e\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u000f0\rj\b\u0012\u0004\u0012\u00020\u000e`\u00102\u0006\u0010\u0007\u001a\u00020\u00132\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u0011\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/PurchasedProductsController;", "", "Lcom/ovolab/asw/consumer2/network/services/PurchasedProductsService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/PurchasedProductsService;)V", "", "fields", "query", "sort", "", "currentPage", "pageSize", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "search", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/PurchasedProductsService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PurchasedProductsController {
    private final PurchasedProductsService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PurchasedProductsController$search$2, reason: invalid class name */
    /* JADX INFO: compiled from: PurchasedProductsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PurchasedProductsController$search$2", f = "PurchasedProductsController.kt", l = {21}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<ProductSearch>>, Object> {
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ String $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $query;
        final /* synthetic */ String $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, Integer num, Integer num2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$fields = str;
            this.$query = str2;
            this.$sort = str3;
            this.$currentPage = num;
            this.$pageSize = num2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PurchasedProductsController.this.new AnonymousClass2(this.$fields, this.$query, this.$sort, this.$currentPage, this.$pageSize, continuation);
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
            PurchasedProductsService purchasedProductsService = PurchasedProductsController.this.service;
            String str = this.$fields;
            String str2 = this.$query;
            String str3 = this.$sort;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            this.label = 1;
            Object objSearch$default = PurchasedProductsService.DefaultImpls.search$default(purchasedProductsService, (String) null, str, str2, str3, num, num2, this, 1, (Object) null);
            return objSearch$default == objF ? objF : objSearch$default;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ProductSearch>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PurchasedProductsController$search$4, reason: invalid class name */
    /* JADX INFO: compiled from: PurchasedProductsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PurchasedProductsController$search$4", f = "PurchasedProductsController.kt", l = {39}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass4 extends m implements l<Continuation<? super y<ProductSearch>>, Object> {
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $query;
        final /* synthetic */ String $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(FieldsRequested fieldsRequested, String str, String str2, Integer num, Integer num2, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$fields = fieldsRequested;
            this.$query = str;
            this.$sort = str2;
            this.$currentPage = num;
            this.$pageSize = num2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PurchasedProductsController.this.new AnonymousClass4(this.$fields, this.$query, this.$sort, this.$currentPage, this.$pageSize, continuation);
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
            PurchasedProductsService purchasedProductsService = PurchasedProductsController.this.service;
            FieldsRequested fieldsRequested = this.$fields;
            String str = this.$query;
            String str2 = this.$sort;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            this.label = 1;
            Object objSearch$default = PurchasedProductsService.DefaultImpls.search$default(purchasedProductsService, (String) null, fieldsRequested, str, str2, num, num2, this, 1, (Object) null);
            return objSearch$default == objF ? objF : objSearch$default;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ProductSearch>> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public PurchasedProductsController(PurchasedProductsService service) {
        s.i(service, "service");
        this.service = service;
    }

    public final Object search(String str, String str2, String str3, Integer num, Integer num2, Continuation<? super ResponseApi<? extends ProductSearch, ? extends y<? extends ProductSearch>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, str2, str3, num, num2, null), continuation);
    }

    public final Object search(FieldsRequested fieldsRequested, String str, String str2, Integer num, Integer num2, Continuation<? super ResponseApi<? extends ProductSearch, ? extends y<? extends ProductSearch>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass4(fieldsRequested, str, str2, num, num2, null), continuation);
    }
}
