package com.ovolab.criteo.model;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\"\b\u0002\u0010\u0004\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J#\u0010\u000e\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u0006\u0018\u00010\u0005HÆ\u0003J9\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\"\b\u0002\u0010\u0004\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R0\u0010\u0004\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/ovolab/criteo/model/CriteoDeliveryResponse;", "", "status", "", "placements", "", "", "Lcom/ovolab/criteo/model/CriteoPlacementDetail;", "(Ljava/lang/String;Ljava/util/List;)V", "getPlacements", "()Ljava/util/List;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoDeliveryResponse {

    @SerializedName("placements")
    private final List<Map<String, List<CriteoPlacementDetail>>> placements;

    @SerializedName("status")
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public CriteoDeliveryResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CriteoDeliveryResponse copy$default(CriteoDeliveryResponse criteoDeliveryResponse, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = criteoDeliveryResponse.status;
        }
        if ((i11 & 2) != 0) {
            list = criteoDeliveryResponse.placements;
        }
        return criteoDeliveryResponse.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final List<Map<String, List<CriteoPlacementDetail>>> component2() {
        return this.placements;
    }

    public final CriteoDeliveryResponse copy(String status, List<? extends Map<String, ? extends List<CriteoPlacementDetail>>> placements) {
        return new CriteoDeliveryResponse(status, placements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoDeliveryResponse)) {
            return false;
        }
        CriteoDeliveryResponse criteoDeliveryResponse = (CriteoDeliveryResponse) other;
        return s.e(this.status, criteoDeliveryResponse.status) && s.e(this.placements, criteoDeliveryResponse.placements);
    }

    public final List<Map<String, List<CriteoPlacementDetail>>> getPlacements() {
        return this.placements;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Map<String, List<CriteoPlacementDetail>>> list = this.placements;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "CriteoDeliveryResponse(status=" + this.status + ", placements=" + this.placements + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CriteoDeliveryResponse(String str, List<? extends Map<String, ? extends List<CriteoPlacementDetail>>> list) {
        this.status = str;
        this.placements = list;
    }

    public /* synthetic */ CriteoDeliveryResponse(String str, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : list);
    }
}
