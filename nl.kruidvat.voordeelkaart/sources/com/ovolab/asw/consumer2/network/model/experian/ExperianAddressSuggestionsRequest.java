package com.ovolab.asw.consumer2.network.model.experian;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ExperianAddressSuggestionsRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestionsRequest;", "", "components", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestionsComponentsRequest;", "countryISO", "", "maxSuggestions", "", "datasets", "", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestionsComponentsRequest;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "getComponents", "()Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestionsComponentsRequest;", "getCountryISO", "()Ljava/lang/String;", "getMaxSuggestions", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDatasets", "()Ljava/util/List;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ExperianAddressSuggestionsRequest {

    @SerializedName("components")
    private final ExperianAddressSuggestionsComponentsRequest components;

    @SerializedName("country_iso")
    private final String countryISO;

    @SerializedName("datasets")
    private final List<String> datasets;

    @SerializedName("max_suggestions")
    private final Integer maxSuggestions;

    public ExperianAddressSuggestionsRequest() {
        this(null, null, null, null, 15, null);
    }

    public final ExperianAddressSuggestionsComponentsRequest getComponents() {
        return this.components;
    }

    public final String getCountryISO() {
        return this.countryISO;
    }

    public final List<String> getDatasets() {
        return this.datasets;
    }

    public final Integer getMaxSuggestions() {
        return this.maxSuggestions;
    }

    public ExperianAddressSuggestionsRequest(ExperianAddressSuggestionsComponentsRequest experianAddressSuggestionsComponentsRequest, String str, Integer num, List<String> list) {
        this.components = experianAddressSuggestionsComponentsRequest;
        this.countryISO = str;
        this.maxSuggestions = num;
        this.datasets = list;
    }

    public /* synthetic */ ExperianAddressSuggestionsRequest(ExperianAddressSuggestionsComponentsRequest experianAddressSuggestionsComponentsRequest, String str, Integer num, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : experianAddressSuggestionsComponentsRequest, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : list);
    }
}
