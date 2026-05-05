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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressValidationSuggestion;", "", "globalAddressKey", "", "text", "additionalAttributes", "", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressValidationAttribute;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getGlobalAddressKey", "()Ljava/lang/String;", "getText", "getAdditionalAttributes", "()Ljava/util/List;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ExperianAddressValidationSuggestion {

    @SerializedName("additional_attributes")
    private final List<ExperianAddressValidationAttribute> additionalAttributes;

    @SerializedName("global_address_key")
    private final String globalAddressKey;

    @SerializedName("text")
    private final String text;

    public ExperianAddressValidationSuggestion() {
        this(null, null, null, 7, null);
    }

    public final List<ExperianAddressValidationAttribute> getAdditionalAttributes() {
        return this.additionalAttributes;
    }

    public final String getGlobalAddressKey() {
        return this.globalAddressKey;
    }

    public final String getText() {
        return this.text;
    }

    public ExperianAddressValidationSuggestion(String str, String str2, List<ExperianAddressValidationAttribute> list) {
        this.globalAddressKey = str;
        this.text = str2;
        this.additionalAttributes = list;
    }

    public /* synthetic */ ExperianAddressValidationSuggestion(String str, String str2, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : list);
    }
}
