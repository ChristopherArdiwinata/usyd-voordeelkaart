package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.experian.ExperianAddressDetail;
import com.ovolab.asw.consumer2.network.model.experian.ExperianAddressSuggestions;
import com.ovolab.asw.consumer2.network.model.experian.ExperianAddressSuggestionsRequest;
import com.ovolab.asw.consumer2.network.model.experian.ExperianAddressValidation;
import com.ovolab.asw.consumer2.network.model.experian.ExperianResponse;
import jk0.a;
import jk0.f;
import jk0.o;
import jk0.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ExperianService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J0\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\t\u0010\nJ&\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/ExperianService;", "", "", "url", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestionsRequest;", "request", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianResponse;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestions;", "getExperianAddressSuggestion", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressDetail;", "getExperianAddress", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressValidation;", "getExperianAddressValidation", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface ExperianService {
    @f
    Object getExperianAddress(@y String str, Continuation<? super gk0.y<ExperianResponse<ExperianAddressDetail>>> continuation);

    @o
    Object getExperianAddressSuggestion(@y String str, @a ExperianAddressSuggestionsRequest experianAddressSuggestionsRequest, Continuation<? super gk0.y<ExperianResponse<ExperianAddressSuggestions>>> continuation);

    @o
    Object getExperianAddressValidation(@y String str, @a ExperianAddressSuggestionsRequest experianAddressSuggestionsRequest, Continuation<? super gk0.y<ExperianResponse<ExperianAddressValidation>>> continuation);
}
