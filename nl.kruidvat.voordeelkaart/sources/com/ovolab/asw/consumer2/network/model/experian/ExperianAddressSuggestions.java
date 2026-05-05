package com.ovolab.asw.consumer2.network.model.experian;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ExperianAddressSuggestions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestions;", "", "moreResultsAvailable", "", "confidence", "", "suggestions", "", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestion;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;)V", "getMoreResultsAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getConfidence", "()Ljava/lang/String;", "getSuggestions", "()Ljava/util/List;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ExperianAddressSuggestions {

    @SerializedName("confidence")
    private final String confidence;

    @SerializedName("more_results_available")
    private final Boolean moreResultsAvailable;

    @SerializedName("suggestions")
    private final List<ExperianAddressSuggestion> suggestions;

    public ExperianAddressSuggestions() {
        this(null, null, null, 7, null);
    }

    public final String getConfidence() {
        return this.confidence;
    }

    public final Boolean getMoreResultsAvailable() {
        return this.moreResultsAvailable;
    }

    public final List<ExperianAddressSuggestion> getSuggestions() {
        return this.suggestions;
    }

    public ExperianAddressSuggestions(Boolean bool, String str, List<ExperianAddressSuggestion> list) {
        this.moreResultsAvailable = bool;
        this.confidence = str;
        this.suggestions = list;
    }

    public /* synthetic */ ExperianAddressSuggestions(Boolean bool, String str, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : list);
    }
}
