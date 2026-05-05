package com.ovolab.asw.consumer2.network.model.genai;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GenAIProductComparison.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonList;", "", "products", "", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparison;", "<init>", "(Ljava/util/List;)V", "getProducts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GenAIProductComparisonList {

    @SerializedName("products")
    private final List<GenAIProductComparison> products;

    /* JADX WARN: Multi-variable type inference failed */
    public GenAIProductComparisonList() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenAIProductComparisonList copy$default(GenAIProductComparisonList genAIProductComparisonList, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = genAIProductComparisonList.products;
        }
        return genAIProductComparisonList.copy(list);
    }

    public final List<GenAIProductComparison> component1() {
        return this.products;
    }

    public final GenAIProductComparisonList copy(List<GenAIProductComparison> products) {
        return new GenAIProductComparisonList(products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GenAIProductComparisonList) && s.e(this.products, ((GenAIProductComparisonList) other).products);
    }

    public final List<GenAIProductComparison> getProducts() {
        return this.products;
    }

    public int hashCode() {
        List<GenAIProductComparison> list = this.products;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "GenAIProductComparisonList(products=" + this.products + ')';
    }

    public GenAIProductComparisonList(List<GenAIProductComparison> list) {
        this.products = list;
    }

    public /* synthetic */ GenAIProductComparisonList(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
