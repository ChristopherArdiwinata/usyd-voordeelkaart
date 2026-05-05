package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.genai.GenAIProductComparisonCheck;
import com.ovolab.asw.consumer2.network.model.genai.GenAIProductComparisonList;
import com.ovolab.asw.consumer2.network.model.genai.GenAIReviewSummary;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.GenAIService;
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

/* JADX INFO: compiled from: GenAIController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000e\u0010\fJ*\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/GenAIController;", "", "Lcom/ovolab/asw/consumer2/network/services/GenAIService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/GenAIService;)V", "", "productCode", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIReviewSummary;", "Lgk0/y;", "getReviewSummary", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonCheck;", "checkProductComparison", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonList;", "getProductComparison", "Lcom/ovolab/asw/consumer2/network/services/GenAIService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GenAIController {
    private final GenAIService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenAIController$checkProductComparison$2, reason: invalid class name */
    /* JADX INFO: compiled from: GenAIController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenAIController$checkProductComparison$2", f = "GenAIController.kt", l = {24}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonCheck;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<GenAIProductComparisonCheck>>, Object> {
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$productCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenAIController.this.new AnonymousClass2(this.$productCode, continuation);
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
            GenAIService genAIService = GenAIController.this.service;
            String str = this.$productCode;
            this.label = 1;
            Object objCheckProductComparison = genAIService.checkProductComparison(str, this);
            return objCheckProductComparison == objF ? objF : objCheckProductComparison;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<GenAIProductComparisonCheck>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenAIController$getProductComparison$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenAIController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenAIController$getProductComparison$2", f = "GenAIController.kt", l = {32}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16492 extends m implements l<Continuation<? super y<GenAIProductComparisonList>>, Object> {
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16492(String str, Continuation<? super C16492> continuation) {
            super(1, continuation);
            this.$productCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenAIController.this.new C16492(this.$productCode, continuation);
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
            GenAIService genAIService = GenAIController.this.service;
            String str = this.$productCode;
            this.label = 1;
            Object productComparison = genAIService.getProductComparison(str, this);
            return productComparison == objF ? objF : productComparison;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<GenAIProductComparisonList>> continuation) {
            return ((C16492) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.GenAIController$getReviewSummary$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GenAIController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.GenAIController$getReviewSummary$2", f = "GenAIController.kt", l = {16}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIReviewSummary;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16502 extends m implements l<Continuation<? super y<GenAIReviewSummary>>, Object> {
        final /* synthetic */ String $productCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16502(String str, Continuation<? super C16502> continuation) {
            super(1, continuation);
            this.$productCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return GenAIController.this.new C16502(this.$productCode, continuation);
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
            GenAIService genAIService = GenAIController.this.service;
            String str = this.$productCode;
            this.label = 1;
            Object reviewSummary = genAIService.getReviewSummary(str, this);
            return reviewSummary == objF ? objF : reviewSummary;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<GenAIReviewSummary>> continuation) {
            return ((C16502) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public GenAIController(GenAIService service) {
        s.i(service, "service");
        this.service = service;
    }

    public final Object checkProductComparison(String str, Continuation<? super ResponseApi<GenAIProductComparisonCheck, y<GenAIProductComparisonCheck>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, null), continuation);
    }

    public final Object getProductComparison(String str, Continuation<? super ResponseApi<GenAIProductComparisonList, y<GenAIProductComparisonList>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16492(str, null), continuation);
    }

    public final Object getReviewSummary(String str, Continuation<? super ResponseApi<GenAIReviewSummary, y<GenAIReviewSummary>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16502(str, null), continuation);
    }
}
