package com.ovolab.asw.consumer2.network.model.experian;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ExperianAddress.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressDetail;", "", "globalAddressKey", "", "confidence", "address", "Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddress;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddress;)V", "getGlobalAddressKey", "()Ljava/lang/String;", "getConfidence", "getAddress", "()Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddress;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ExperianAddressDetail {

    @SerializedName("address")
    private final ExperianAddress address;

    @SerializedName("confidence")
    private final String confidence;

    @SerializedName("global_address_key")
    private final String globalAddressKey;

    public ExperianAddressDetail() {
        this(null, null, null, 7, null);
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

    public ExperianAddressDetail(String str, String str2, ExperianAddress experianAddress) {
        this.globalAddressKey = str;
        this.confidence = str2;
        this.address = experianAddress;
    }

    public /* synthetic */ ExperianAddressDetail(String str, String str2, ExperianAddress experianAddress, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : experianAddress);
    }
}
