package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.catalog.BrandData;
import com.ovolab.asw.consumer2.network.model.catalog.Brands;
import com.ovolab.asw.consumer2.network.model.catalog.CategoryHierarchy;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationTab;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.CatalogService;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.Mode;
import gk0.y;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: CatalogController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JL\u0010\r\u001a6\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\b\u0001\u0012\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u000b0\bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t`\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u000eJN\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0\b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J>\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000b0\b2\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJÍ\u0001\u0010\u001f\u001a´\u0001\u00126\b\u0001\u00122\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t0\u001cj\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t`\u001e\u0012>\b\u0001\u0012:\u00126\b\u0001\u00122\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t0\u001cj\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t`\u001e0\u000b0\bj8\u00124\u00122\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t0\u001cj\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t`\u001e`\f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u001f\u0010 JÕ\u0001\u0010\"\u001a´\u0001\u00126\b\u0001\u00122\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t0\u001cj\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t`\u001e\u0012>\b\u0001\u0012:\u00126\b\u0001\u00122\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t0\u001cj\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t`\u001e0\u000b0\bj8\u00124\u00122\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t0\u001cj\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\t`\u001e`\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\"\u0010#J4\u0010&\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000b0\b2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\tH\u0086@¢\u0006\u0004\b&\u0010'JN\u0010&\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000b0\b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\tH\u0086@¢\u0006\u0004\b&\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)¨\u0006*"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/CatalogController;", "", "Lcom/ovolab/asw/consumer2/network/services/CatalogService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/CatalogService;)V", "", "url", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTab;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "getCategories", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "catalogId", "catalogVersion", "rootCatalogCategoryId", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/services/Mode;", "mode", "Lcom/ovolab/asw/consumer2/network/model/catalog/CategoryHierarchy;", "getCatalogs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/services/Mode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "getCatalogCategory", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/services/Mode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/LinkedHashMap;", "Lcom/ovolab/asw/consumer2/network/model/catalog/BrandData;", "Lkotlin/collections/LinkedHashMap;", "getBrandsList", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "categoryId", "getBrandListFromCategoryId", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "brandCodes", "Lcom/ovolab/asw/consumer2/network/model/catalog/Brands;", "getBrands", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/CatalogService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CatalogController {
    private final CatalogService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CatalogController$getBrandListFromCategoryId$2, reason: invalid class name */
    /* JADX INFO: compiled from: CatalogController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CatalogController$getBrandListFromCategoryId$2", f = "CatalogController.kt", l = {68}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a8\u00124\u00122\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0001j\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003`\u00050\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lgk0/y;", "Ljava/util/LinkedHashMap;", "", "", "Lcom/ovolab/asw/consumer2/network/model/catalog/BrandData;", "Lkotlin/collections/LinkedHashMap;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<LinkedHashMap<String, List<? extends BrandData>>>>, Object> {
        final /* synthetic */ String $categoryId;
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$categoryId = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CatalogController.this.new AnonymousClass2(this.$categoryId, this.$fields, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<LinkedHashMap<String, List<? extends BrandData>>>> continuation) {
            return invoke2((Continuation<? super y<LinkedHashMap<String, List<BrandData>>>>) continuation);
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
            CatalogService catalogService = CatalogController.this.service;
            String str = this.$categoryId;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object brandListFromCategoryId = catalogService.getBrandListFromCategoryId(str, fieldsRequested, this);
            return brandListFromCategoryId == objF ? objF : brandListFromCategoryId;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<LinkedHashMap<String, List<BrandData>>>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CatalogController$getBrands$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CatalogController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CatalogController$getBrands$2", f = "CatalogController.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/catalog/Brands;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16242 extends m implements l<Continuation<? super y<Brands>>, Object> {
        final /* synthetic */ List<String> $brandCodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16242(List<String> list, Continuation<? super C16242> continuation) {
            super(1, continuation);
            this.$brandCodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CatalogController.this.new C16242(this.$brandCodes, continuation);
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
            CatalogService catalogService = CatalogController.this.service;
            List<String> list = this.$brandCodes;
            String strC0 = list != null ? u.C0(list, ",", null, null, 0, null, null, 62, null) : null;
            this.label = 1;
            Object brands = catalogService.getBrands(strC0, this);
            return brands == objF ? objF : brands;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Brands>> continuation) {
            return ((C16242) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CatalogController$getBrands$4, reason: invalid class name */
    /* JADX INFO: compiled from: CatalogController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CatalogController$getBrands$4", f = "CatalogController.kt", l = {R.styleable.AppCompatTheme_panelMenuListTheme}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/catalog/Brands;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass4 extends m implements l<Continuation<? super y<Brands>>, Object> {
        final /* synthetic */ List<String> $brandCodes;
        final /* synthetic */ String $catalogId;
        final /* synthetic */ String $catalogVersion;
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, String str2, FieldsRequested fieldsRequested, List<String> list, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$catalogId = str;
            this.$catalogVersion = str2;
            this.$fields = fieldsRequested;
            this.$brandCodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CatalogController.this.new AnonymousClass4(this.$catalogId, this.$catalogVersion, this.$fields, this.$brandCodes, continuation);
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
            CatalogService catalogService = CatalogController.this.service;
            String str = this.$catalogId;
            String str2 = this.$catalogVersion;
            FieldsRequested fieldsRequested = this.$fields;
            List<String> list = this.$brandCodes;
            String strC0 = list != null ? u.C0(list, ",", null, null, 0, null, null, 62, null) : null;
            this.label = 1;
            Object brands = catalogService.getBrands(str, str2, fieldsRequested, strC0, this);
            return brands == objF ? objF : brands;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Brands>> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CatalogController$getBrandsList$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CatalogController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CatalogController$getBrandsList$2", f = "CatalogController.kt", l = {R.styleable.AppCompatTheme_colorSwitchThumbNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a8\u00124\u00122\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0001j\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003`\u00050\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lgk0/y;", "Ljava/util/LinkedHashMap;", "", "", "Lcom/ovolab/asw/consumer2/network/model/catalog/BrandData;", "Lkotlin/collections/LinkedHashMap;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16252 extends m implements l<Continuation<? super y<LinkedHashMap<String, List<? extends BrandData>>>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16252(FieldsRequested fieldsRequested, Continuation<? super C16252> continuation) {
            super(1, continuation);
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CatalogController.this.new C16252(this.$fields, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<LinkedHashMap<String, List<? extends BrandData>>>> continuation) {
            return invoke2((Continuation<? super y<LinkedHashMap<String, List<BrandData>>>>) continuation);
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
            CatalogService catalogService = CatalogController.this.service;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object brandsList = catalogService.getBrandsList(fieldsRequested, this);
            return brandsList == objF ? objF : brandsList;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<LinkedHashMap<String, List<BrandData>>>> continuation) {
            return ((C16252) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CatalogController$getCatalogCategory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CatalogController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CatalogController$getCatalogCategory$2", f = "CatalogController.kt", l = {49}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16262 extends m implements l<Continuation<? super y<NavigationCategoryHierarchy>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Mode $mode;
        final /* synthetic */ String $rootCatalogCategoryId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16262(String str, FieldsRequested fieldsRequested, Mode mode, Continuation<? super C16262> continuation) {
            super(1, continuation);
            this.$rootCatalogCategoryId = str;
            this.$fields = fieldsRequested;
            this.$mode = mode;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CatalogController.this.new C16262(this.$rootCatalogCategoryId, this.$fields, this.$mode, continuation);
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
            CatalogService catalogService = CatalogController.this.service;
            String str = this.$rootCatalogCategoryId;
            FieldsRequested fieldsRequested = this.$fields;
            Mode mode = this.$mode;
            this.label = 1;
            Object catalogCategory = catalogService.getCatalogCategory(str, fieldsRequested, mode, this);
            return catalogCategory == objF ? objF : catalogCategory;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<NavigationCategoryHierarchy>> continuation) {
            return ((C16262) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CatalogController$getCatalogs$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CatalogController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CatalogController$getCatalogs$2", f = "CatalogController.kt", l = {33}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/catalog/CategoryHierarchy;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16272 extends m implements l<Continuation<? super y<CategoryHierarchy>>, Object> {
        final /* synthetic */ String $catalogId;
        final /* synthetic */ String $catalogVersion;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Mode $mode;
        final /* synthetic */ String $rootCatalogCategoryId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16272(String str, String str2, String str3, FieldsRequested fieldsRequested, Mode mode, Continuation<? super C16272> continuation) {
            super(1, continuation);
            this.$catalogId = str;
            this.$catalogVersion = str2;
            this.$rootCatalogCategoryId = str3;
            this.$fields = fieldsRequested;
            this.$mode = mode;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CatalogController.this.new C16272(this.$catalogId, this.$catalogVersion, this.$rootCatalogCategoryId, this.$fields, this.$mode, continuation);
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
            CatalogService catalogService = CatalogController.this.service;
            String str = this.$catalogId;
            String str2 = this.$catalogVersion;
            String str3 = this.$rootCatalogCategoryId;
            FieldsRequested fieldsRequested = this.$fields;
            Mode mode = this.$mode;
            this.label = 1;
            Object catalogs = catalogService.getCatalogs(str, str2, str3, fieldsRequested, mode, this);
            return catalogs == objF ? objF : catalogs;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<CategoryHierarchy>> continuation) {
            return ((C16272) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.CatalogController$getCategories$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CatalogController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.CatalogController$getCategories$2", f = "CatalogController.kt", l = {21}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTab;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16282 extends m implements l<Continuation<? super y<List<? extends NavigationTab>>>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16282(String str, Continuation<? super C16282> continuation) {
            super(1, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return CatalogController.this.new C16282(this.$url, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends NavigationTab>>> continuation) {
            return invoke2((Continuation<? super y<List<NavigationTab>>>) continuation);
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
            CatalogService catalogService = CatalogController.this.service;
            String str = this.$url;
            this.label = 1;
            Object categoriesFromUrl = catalogService.getCategoriesFromUrl(str, this);
            return categoriesFromUrl == objF ? objF : categoriesFromUrl;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<NavigationTab>>> continuation) {
            return ((C16282) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public CatalogController(CatalogService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getBrandListFromCategoryId$default(CatalogController catalogController, FieldsRequested fieldsRequested, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return catalogController.getBrandListFromCategoryId(fieldsRequested, str, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getBrands$default(CatalogController catalogController, List list, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = null;
        }
        return catalogController.getBrands(list, continuation);
    }

    public static /* synthetic */ Object getBrandsList$default(CatalogController catalogController, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return catalogController.getBrandsList(fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getCatalogCategory$default(CatalogController catalogController, String str, FieldsRequested fieldsRequested, Mode mode, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i11 & 4) != 0) {
            mode = Mode.MENU;
        }
        return catalogController.getCatalogCategory(str, fieldsRequested, mode, continuation);
    }

    public static /* synthetic */ Object getCatalogs$default(CatalogController catalogController, String str, String str2, String str3, FieldsRequested fieldsRequested, Mode mode, Continuation continuation, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        FieldsRequested fieldsRequested2 = fieldsRequested;
        if ((i11 & 16) != 0) {
            mode = Mode.MENU;
        }
        return catalogController.getCatalogs(str, str2, str3, fieldsRequested2, mode, continuation);
    }

    public final Object getBrandListFromCategoryId(FieldsRequested fieldsRequested, String str, Continuation<? super ResponseApi<? extends LinkedHashMap<String, List<BrandData>>, ? extends y<? extends LinkedHashMap<String, List<BrandData>>>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, fieldsRequested, null), continuation);
    }

    public final Object getBrands(List<String> list, Continuation<? super ResponseApi<Brands, y<Brands>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16242(list, null), continuation);
    }

    public final Object getBrandsList(FieldsRequested fieldsRequested, Continuation<? super ResponseApi<? extends LinkedHashMap<String, List<BrandData>>, ? extends y<? extends LinkedHashMap<String, List<BrandData>>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16252(fieldsRequested, null), continuation);
    }

    public final Object getCatalogCategory(String str, FieldsRequested fieldsRequested, Mode mode, Continuation<? super ResponseApi<NavigationCategoryHierarchy, y<NavigationCategoryHierarchy>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16262(str, fieldsRequested, mode, null), continuation);
    }

    public final Object getCatalogs(String str, String str2, String str3, FieldsRequested fieldsRequested, Mode mode, Continuation<? super ResponseApi<CategoryHierarchy, y<CategoryHierarchy>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16272(str, str2, str3, fieldsRequested, mode, null), continuation);
    }

    public final Object getCategories(String str, Continuation<? super ResponseApi<? extends List<NavigationTab>, ? extends y<? extends List<NavigationTab>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16282(str, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getBrands$default(CatalogController catalogController, String str, String str2, FieldsRequested fieldsRequested, List list, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        FieldsRequested fieldsRequested2 = fieldsRequested;
        if ((i11 & 8) != 0) {
            list = null;
        }
        return catalogController.getBrands(str, str2, fieldsRequested2, list, continuation);
    }

    public final Object getBrands(String str, String str2, FieldsRequested fieldsRequested, List<String> list, Continuation<? super ResponseApi<Brands, y<Brands>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass4(str, str2, fieldsRequested, list, null), continuation);
    }
}
