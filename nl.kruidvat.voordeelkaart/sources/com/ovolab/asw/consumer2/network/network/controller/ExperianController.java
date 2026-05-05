package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.experian.ExperianAddressDetail;
import com.ovolab.asw.consumer2.network.model.experian.ExperianAddressSuggestions;
import com.ovolab.asw.consumer2.network.model.experian.ExperianAddressSuggestionsComponentsRequest;
import com.ovolab.asw.consumer2.network.model.experian.ExperianAddressSuggestionsRequest;
import com.ovolab.asw.consumer2.network.model.experian.ExperianAddressValidation;
import com.ovolab.asw.consumer2.network.model.experian.ExperianResponse;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.ExperianService;
import gk0.y;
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

/* JADX INFO: compiled from: ExperianController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\\\u0010\u0012\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00110\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013JP\u0010\u0016\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000f0\u00110\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J6\u0010\u001a\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000f0\u00110\u000e2\u0006\u0010\u0018\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/ExperianController;", "", "Lcom/ovolab/asw/consumer2/network/services/ExperianService;", "service", "", "baseUrl", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/ExperianService;Ljava/lang/String;)V", "text", "", "maxSuggestions", "countryISO", "", "datasets", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianResponse;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestions;", "Lgk0/y;", "getExperianAddressSuggestion", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "address", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressValidation;", "getExperianAddressValidation", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addressKey", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressDetail;", "getExperianAddress", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/ExperianService;", "Ljava/lang/String;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ExperianController {
    private final String baseUrl;
    private final ExperianService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ExperianController$getExperianAddress$2, reason: invalid class name */
    /* JADX INFO: compiled from: ExperianController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ExperianController$getExperianAddress$2", f = "ExperianController.kt", l = {64}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianResponse;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressDetail;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<ExperianResponse<ExperianAddressDetail>>>, Object> {
        final /* synthetic */ String $addressKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$addressKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ExperianController.this.new AnonymousClass2(this.$addressKey, continuation);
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
            ExperianService experianService = ExperianController.this.service;
            String str = ExperianController.this.baseUrl + "experian/address/format/v1/" + this.$addressKey;
            this.label = 1;
            Object experianAddress = experianService.getExperianAddress(str, this);
            return experianAddress == objF ? objF : experianAddress;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ExperianResponse<ExperianAddressDetail>>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ExperianController$getExperianAddressSuggestion$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExperianController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ExperianController$getExperianAddressSuggestion$2", f = "ExperianController.kt", l = {26}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianResponse;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestions;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16452 extends m implements l<Continuation<? super y<ExperianResponse<ExperianAddressSuggestions>>>, Object> {
        final /* synthetic */ String $countryISO;
        final /* synthetic */ List<String> $datasets;
        final /* synthetic */ Integer $maxSuggestions;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16452(String str, String str2, Integer num, List<String> list, Continuation<? super C16452> continuation) {
            super(1, continuation);
            this.$text = str;
            this.$countryISO = str2;
            this.$maxSuggestions = num;
            this.$datasets = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ExperianController.this.new C16452(this.$text, this.$countryISO, this.$maxSuggestions, this.$datasets, continuation);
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
            ExperianService experianService = ExperianController.this.service;
            String str = ExperianController.this.baseUrl + "experian/address/search/v1";
            String str2 = this.$text;
            ExperianAddressSuggestionsRequest experianAddressSuggestionsRequest = new ExperianAddressSuggestionsRequest(new ExperianAddressSuggestionsComponentsRequest(str2 != null ? u.e(str2) : null), this.$countryISO, this.$maxSuggestions, this.$datasets);
            this.label = 1;
            Object experianAddressSuggestion = experianService.getExperianAddressSuggestion(str, experianAddressSuggestionsRequest, this);
            return experianAddressSuggestion == objF ? objF : experianAddressSuggestion;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ExperianResponse<ExperianAddressSuggestions>>> continuation) {
            return ((C16452) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.ExperianController$getExperianAddressValidation$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExperianController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.ExperianController$getExperianAddressValidation$2", f = "ExperianController.kt", l = {R.styleable.AppCompatTheme_buttonStyleSmall}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianResponse;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressValidation;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C16462 extends m implements l<Continuation<? super y<ExperianResponse<ExperianAddressValidation>>>, Object> {
        final /* synthetic */ String $address;
        final /* synthetic */ String $countryISO;
        final /* synthetic */ List<String> $datasets;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16462(String str, String str2, List<String> list, Continuation<? super C16462> continuation) {
            super(1, continuation);
            this.$address = str;
            this.$countryISO = str2;
            this.$datasets = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return ExperianController.this.new C16462(this.$address, this.$countryISO, this.$datasets, continuation);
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
            ExperianService experianService = ExperianController.this.service;
            String str = ExperianController.this.baseUrl + "experian/address/validate/v1";
            ExperianAddressSuggestionsRequest experianAddressSuggestionsRequest = new ExperianAddressSuggestionsRequest(new ExperianAddressSuggestionsComponentsRequest(u.e(this.$address)), this.$countryISO, null, this.$datasets);
            this.label = 1;
            Object experianAddressValidation = experianService.getExperianAddressValidation(str, experianAddressSuggestionsRequest, this);
            return experianAddressValidation == objF ? objF : experianAddressValidation;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ExperianResponse<ExperianAddressValidation>>> continuation) {
            return ((C16462) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public ExperianController(ExperianService service, String baseUrl) {
        s.i(service, "service");
        s.i(baseUrl, "baseUrl");
        this.service = service;
        this.baseUrl = baseUrl;
    }

    public final Object getExperianAddress(String str, Continuation<? super ResponseApi<ExperianResponse<ExperianAddressDetail>, y<ExperianResponse<ExperianAddressDetail>>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, null), continuation);
    }

    public final Object getExperianAddressSuggestion(String str, Integer num, String str2, List<String> list, Continuation<? super ResponseApi<ExperianResponse<ExperianAddressSuggestions>, y<ExperianResponse<ExperianAddressSuggestions>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16452(str, str2, num, list, null), continuation);
    }

    public final Object getExperianAddressValidation(String str, String str2, List<String> list, Continuation<? super ResponseApi<ExperianResponse<ExperianAddressValidation>, y<ExperianResponse<ExperianAddressValidation>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C16462(str, str2, list, null), continuation);
    }
}
