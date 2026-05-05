package com.ovolab.asw.consumer2.network.model.beautyProfile.osa;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CustomData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J8\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/CustomData;", "", "Exclusive", "", "", "Top50", "", "original_price", "", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Double;)V", "getExclusive", "()Ljava/util/List;", "getTop50", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOriginal_price", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Double;)Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/CustomData;", "equals", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CustomData {
    private final List<String> Exclusive;
    private final Boolean Top50;
    private final Double original_price;

    public CustomData(List<String> list, Boolean bool, Double d11) {
        this.Exclusive = list;
        this.Top50 = bool;
        this.original_price = d11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomData copy$default(CustomData customData, List list, Boolean bool, Double d11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = customData.Exclusive;
        }
        if ((i11 & 2) != 0) {
            bool = customData.Top50;
        }
        if ((i11 & 4) != 0) {
            d11 = customData.original_price;
        }
        return customData.copy(list, bool, d11);
    }

    public final List<String> component1() {
        return this.Exclusive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getTop50() {
        return this.Top50;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getOriginal_price() {
        return this.original_price;
    }

    public final CustomData copy(List<String> Exclusive, Boolean Top50, Double original_price) {
        return new CustomData(Exclusive, Top50, original_price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomData)) {
            return false;
        }
        CustomData customData = (CustomData) other;
        return s.e(this.Exclusive, customData.Exclusive) && s.e(this.Top50, customData.Top50) && s.e(this.original_price, customData.original_price);
    }

    public final List<String> getExclusive() {
        return this.Exclusive;
    }

    public final Double getOriginal_price() {
        return this.original_price;
    }

    public final Boolean getTop50() {
        return this.Top50;
    }

    public int hashCode() {
        List<String> list = this.Exclusive;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.Top50;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d11 = this.original_price;
        return iHashCode2 + (d11 != null ? d11.hashCode() : 0);
    }

    public String toString() {
        return "CustomData(Exclusive=" + this.Exclusive + ", Top50=" + this.Top50 + ", original_price=" + this.original_price + ')';
    }
}
