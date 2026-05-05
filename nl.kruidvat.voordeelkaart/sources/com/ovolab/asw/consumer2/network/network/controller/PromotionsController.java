package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Promotion;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.PromotionsService;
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

/* JADX INFO: compiled from: PromotionsController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JD\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0012\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\r0\u000b2\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J@\u0010\u0016\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00100\r0\u000b2\u0006\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017JD\u0010\u001a\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0015\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00150\r0\u000bj\b\u0012\u0004\u0012\u00020\u0015`\u00192\u0006\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u001a\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/PromotionsController;", "", "Lcom/ovolab/asw/consumer2/network/services/PromotionsService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/PromotionsService;)V", "", "tabComponentContainerUid", "tabLink", "categoryContainerUid", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsResponse;", "Lgk0/y;", "getCategoriesPromotions", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "getGWPPromotions", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "brandCode", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "getBrandGWPPromotions", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "promoCategoryId", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "getPromotionDetails", "Lcom/ovolab/asw/consumer2/network/services/PromotionsService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PromotionsController {
    private final PromotionsService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PromotionsController$getBrandGWPPromotions$2, reason: invalid class name */
    /* JADX INFO: compiled from: PromotionsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PromotionsController$getBrandGWPPromotions$2", f = "PromotionsController.kt", l = {R.styleable.AppCompatTheme_checkboxStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<List<? extends TopPromotion>>>, Object> {
        final /* synthetic */ String $brandCode;
        final /* synthetic */ String $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$brandCode = str;
            this.$fields = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PromotionsController.this.new AnonymousClass2(this.$brandCode, this.$fields, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends TopPromotion>>> continuation) {
            return invoke2((Continuation<? super y<List<TopPromotion>>>) continuation);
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
            PromotionsService promotionsService = PromotionsController.this.service;
            String str = this.$brandCode;
            String str2 = this.$fields;
            this.label = 1;
            Object brandGWPPromotions = promotionsService.getBrandGWPPromotions(str, str2, this);
            return brandGWPPromotions == objF ? objF : brandGWPPromotions;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<TopPromotion>>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PromotionsController$getCategoriesPromotions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PromotionsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PromotionsController$getCategoriesPromotions$2", f = "PromotionsController.kt", l = {24}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17342 extends m implements l<Continuation<? super y<CategoriesPromotionsResponse>>, Object> {
        final /* synthetic */ String $categoryContainerUid;
        final /* synthetic */ String $fields;
        final /* synthetic */ String $tabComponentContainerUid;
        final /* synthetic */ String $tabLink;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17342(String str, String str2, String str3, String str4, Continuation<? super C17342> continuation) {
            super(1, continuation);
            this.$tabComponentContainerUid = str;
            this.$tabLink = str2;
            this.$categoryContainerUid = str3;
            this.$fields = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PromotionsController.this.new C17342(this.$tabComponentContainerUid, this.$tabLink, this.$categoryContainerUid, this.$fields, continuation);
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
            PromotionsService promotionsService = PromotionsController.this.service;
            String str = this.$tabComponentContainerUid;
            String str2 = this.$tabLink;
            String str3 = this.$categoryContainerUid;
            String str4 = this.$fields;
            this.label = 1;
            Object categoriesPromotions = promotionsService.getCategoriesPromotions(str, str2, str3, str4, this);
            return categoriesPromotions == objF ? objF : categoriesPromotions;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<CategoriesPromotionsResponse>> continuation) {
            return ((C17342) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PromotionsController$getGWPPromotions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PromotionsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PromotionsController$getGWPPromotions$2", f = "PromotionsController.kt", l = {37}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17352 extends m implements l<Continuation<? super y<List<? extends Promotion>>>, Object> {
        final /* synthetic */ String $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17352(String str, Continuation<? super C17352> continuation) {
            super(1, continuation);
            this.$fields = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PromotionsController.this.new C17352(this.$fields, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends Promotion>>> continuation) {
            return invoke2((Continuation<? super y<List<Promotion>>>) continuation);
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
            PromotionsService promotionsService = PromotionsController.this.service;
            String str = this.$fields;
            this.label = 1;
            Object gWPPromotions = promotionsService.getGWPPromotions(str, this);
            return gWPPromotions == objF ? objF : gWPPromotions;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<Promotion>>> continuation) {
            return ((C17352) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.PromotionsController$getPromotionDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PromotionsController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.PromotionsController$getPromotionDetails$2", f = "PromotionsController.kt", l = {R.styleable.AppCompatTheme_controlBackground}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17362 extends m implements l<Continuation<? super y<TopPromotion>>, Object> {
        final /* synthetic */ String $fields;
        final /* synthetic */ String $promoCategoryId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17362(String str, String str2, Continuation<? super C17362> continuation) {
            super(1, continuation);
            this.$promoCategoryId = str;
            this.$fields = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return PromotionsController.this.new C17362(this.$promoCategoryId, this.$fields, continuation);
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
            PromotionsService promotionsService = PromotionsController.this.service;
            String str = this.$promoCategoryId;
            String str2 = this.$fields;
            this.label = 1;
            Object promotionDetails = promotionsService.getPromotionDetails(str, str2, this);
            return promotionDetails == objF ? objF : promotionDetails;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<TopPromotion>> continuation) {
            return ((C17362) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public PromotionsController(PromotionsService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object getBrandGWPPromotions$default(PromotionsController promotionsController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "DEFAULT";
        }
        return promotionsController.getBrandGWPPromotions(str, str2, continuation);
    }

    public static /* synthetic */ Object getCategoriesPromotions$default(PromotionsController promotionsController, String str, String str2, String str3, String str4, Continuation continuation, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str4 = "DEFAULT";
        }
        return promotionsController.getCategoriesPromotions(str, str2, str3, str4, continuation);
    }

    public static /* synthetic */ Object getGWPPromotions$default(PromotionsController promotionsController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "DEFAULT";
        }
        return promotionsController.getGWPPromotions(str, continuation);
    }

    public static /* synthetic */ Object getPromotionDetails$default(PromotionsController promotionsController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "DEFAULT";
        }
        return promotionsController.getPromotionDetails(str, str2, continuation);
    }

    public final Object getBrandGWPPromotions(String str, String str2, Continuation<? super ResponseApi<List<TopPromotion>, y<List<TopPromotion>>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, str2, null), continuation);
    }

    public final Object getCategoriesPromotions(String str, String str2, String str3, String str4, Continuation<? super ResponseApi<CategoriesPromotionsResponse, y<CategoriesPromotionsResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17342(str, str2, str3, str4, null), continuation);
    }

    public final Object getGWPPromotions(String str, Continuation<? super ResponseApi<List<Promotion>, y<List<Promotion>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17352(str, null), continuation);
    }

    public final Object getPromotionDetails(String str, String str2, Continuation<? super ResponseApi<? extends TopPromotion, ? extends y<? extends TopPromotion>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17362(str, str2, null), continuation);
    }
}
