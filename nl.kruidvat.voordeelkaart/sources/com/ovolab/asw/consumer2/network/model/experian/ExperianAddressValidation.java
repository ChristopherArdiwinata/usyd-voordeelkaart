package com.ovolab.asw.consumer2.network.model.experian;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ExperianAddressValidation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressValidation;", "", "globalAddressKey", "", "confidence", "address", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddress;", "suggestions", "", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressValidationSuggestion;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddress;Ljava/util/List;)V", "getGlobalAddressKey", "()Ljava/lang/String;", "getConfidence", "getAddress", "()Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddress;", "getSuggestions", "()Ljava/util/List;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ExperianAddressValidation {

    @SerializedName("address")
    private final ExperianAddress address;

    @SerializedName("confidence")
    private final String confidence;

    @SerializedName("global_address_key")
    private final String globalAddressKey;

    @SerializedName("suggestions")
    private final List<ExperianAddressValidationSuggestion> suggestions;

    public ExperianAddressValidation() {
        this(null, null, null, null, 15, null);
    }

    public final ExperianAddress getAddress() {
        return this.address;
    }

    public final String getConfidence() {
        return this.confidence;
    }

    public final String getGlobalAddressKey() {
        return this.globalAddressKey;
    }

    public final List<ExperianAddressValidationSuggestion> getSuggestions() {
        return this.suggestions;
    }

    public ExperianAddressValidation(String str, String str2, ExperianAddress experianAddress, List<ExperianAddressValidationSuggestion> list) {
        this.globalAddressKey = str;
        this.confidence = str2;
        this.address = experianAddress;
        this.suggestions = list;
    }

    public /* synthetic */ ExperianAddressValidation(String str, String str2, ExperianAddress experianAddress, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : experianAddress, (i11 & 8) != 0 ? null : list);
    }
}
