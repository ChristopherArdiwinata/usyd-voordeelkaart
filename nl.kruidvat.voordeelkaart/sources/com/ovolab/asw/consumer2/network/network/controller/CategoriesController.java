package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.catalog.Category;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.CategoriesService;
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

/* JADX INFO: compiled from: CategoriesController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J@\u0010\u000e\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\r0\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/CategoriesController;", "", "Lcom/ovolab/asw/consumer2/network/services/CategoriesService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/CategoriesService;)V", "", "categoryCode", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Lgk0/y;", "getProductsForCategoryCode", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "getCategoryDetails", "Lcom/ovolab/asw/consumer2/network/services/CategoriesService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CategoriesController {
    private final CategoriesService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CategoriesController$getCategoryDetails$2, reason: invalid class name */
    /* JADX INFO: compiled from: CategoriesController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CategoriesController$getCategoryDetails$2", f = "CategoriesController.kt", l = {29}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/catalog/Category;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<Category>>, Object> {
        final /* synthetic */ String $categoryCode;
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$categoryCode = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CategoriesController.this.new AnonymousClass2(this.$categoryCode, this.$fields, continuation);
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
            CategoriesService categoriesService = CategoriesController.this.service;
            String str = this.$categoryCode;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object categoryDetails = categoriesService.getCategoryDetails(str, fieldsRequested, this);
            return categoryDetails == objF ? objF : categoryDetails;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Category>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CategoriesController$getProductsForCategoryCode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CategoriesController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CategoriesController$getProductsForCategoryCode$2", f = "CategoriesController.kt", l = {17}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16292 extends m implements l<Continuation<? super y<List<? extends Product>>>, Object> {
        final /* synthetic */ String $categoryCode;
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16292(String str, FieldsRequested fieldsRequested, Continuation<? super C16292> continuation) {
            super(1, continuation);
            this.$categoryCode = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CategoriesController.this.new C16292(this.$categoryCode, this.$fields, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends Product>>> continuation) {
            return invoke2((Continuation<? super y<List<Product>>>) continuation);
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
            CategoriesService categoriesService = CategoriesController.this.service;
            String str = this.$categoryCode;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object productsForCategoryCode = categoriesService.getProductsForCategoryCode(str, fieldsRequested, this);
            return productsForCategoryCode == objF ? objF : productsForCategoryCode;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<Product>>> continuation) {
            return ((C16292) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public CategoriesController(CategoriesService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getCategoryDetails$default(CategoriesController categoriesController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return categoriesController.getCategoryDetails(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getProductsForCategoryCode$default(CategoriesController categoriesController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return categoriesController.getProductsForCategoryCode(str, fieldsRequested, continuation);
    }

    public final Object getCategoryDetails(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Category, y<Category>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, fieldsRequested, null), continuation);
    }

    public final Object getProductsForCategoryCode(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<List<Product>, y<List<Product>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16292(str, fieldsRequested, null), continuation);
    }
}
