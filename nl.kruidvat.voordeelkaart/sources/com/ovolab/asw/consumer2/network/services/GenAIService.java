package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.genai.GenAIProductComparisonCheck;
import com.ovolab.asw.consumer2.network.model.genai.GenAIProductComparisonList;
import com.ovolab.asw.consumer2.network.model.genai.GenAIReviewSummary;
import gk0.y;
import jk0.f;
import jk0.s;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: GenAIService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/GenAIService;", "", "", "productCode", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIReviewSummary;", "getReviewSummary", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonCheck;", "checkProductComparison", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonList;", "getProductComparison", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface GenAIService {
    @f("product_comparison/check/{productCode}")
    Object checkProductComparison(@s("productCode") String str, Continuation<? super y<GenAIProductComparisonCheck>> continuation);

    @f("product_comparison/get/{productCode}")
    Object getProductComparison(@s("productCode") String str, Continuation<? super y<GenAIProductComparisonList>> continuation);

    @f("review_summary/{productCode}")
    Object getReviewSummary(@s("productCode") String str, Continuation<? super y<GenAIReviewSummary>> continuation);
}
