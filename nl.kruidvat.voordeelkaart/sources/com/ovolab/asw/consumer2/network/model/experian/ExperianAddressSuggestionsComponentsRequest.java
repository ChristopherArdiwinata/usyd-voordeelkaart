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
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/experian/ExperianAddressSuggestionsComponentsRequest;", "", "unspecified", "", "", "<init>", "(Ljava/util/List;)V", "getUnspecified", "()Ljava/util/List;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ExperianAddressSuggestionsComponentsRequest {

    @SerializedName("unspecified")
    private final List<String> unspecified;

    /* JADX WARN: Multi-variable type inference failed */
    public ExperianAddressSuggestionsComponentsRequest() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final List<String> getUnspecified() {
        return this.unspecified;
    }

    public ExperianAddressSuggestionsComponentsRequest(List<String> list) {
        this.unspecified = list;
    }

    public /* synthetic */ ExperianAddressSuggestionsComponentsRequest(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
