package com.ovolab.criteo.model;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J=\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\rR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/ovolab/criteo/model/CriteoPlacementOrder;", "", "buttonName", "", "desktopMultibackground", "products", "", "isMandatory", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getButtonName", "()Ljava/lang/String;", "getDesktopMultibackground", "()Z", "getProducts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoPlacementOrder {

    @SerializedName("button_name")
    private final String buttonName;

    @SerializedName("desktop_multibackground")
    private final String desktopMultibackground;

    @SerializedName("isMandatory")
    private final boolean isMandatory;

    @SerializedName("products")
    private final List<String> products;

    public CriteoPlacementOrder() {
        this(null, null, null, false, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CriteoPlacementOrder copy$default(CriteoPlacementOrder criteoPlacementOrder, String str, String str2, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = criteoPlacementOrder.buttonName;
        }
        if ((i11 & 2) != 0) {
            str2 = criteoPlacementOrder.desktopMultibackground;
        }
        if ((i11 & 4) != 0) {
            list = criteoPlacementOrder.products;
        }
        if ((i11 & 8) != 0) {
            z11 = criteoPlacementOrder.isMandatory;
        }
        return criteoPlacementOrder.copy(str, str2, list, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getButtonName() {
        return this.buttonName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDesktopMultibackground() {
        return this.desktopMultibackground;
    }

    public final List<String> component3() {
        return this.products;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsMandatory() {
        return this.isMandatory;
    }

    public final CriteoPlacementOrder copy(String buttonName, String desktopMultibackground, List<String> products, boolean isMandatory) {
        return new CriteoPlacementOrder(buttonName, desktopMultibackground, products, isMandatory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoPlacementOrder)) {
            return false;
        }
        CriteoPlacementOrder criteoPlacementOrder = (CriteoPlacementOrder) other;
        return s.e(this.buttonName, criteoPlacementOrder.buttonName) && s.e(this.desktopMultibackground, criteoPlacementOrder.desktopMultibackground) && s.e(this.products, criteoPlacementOrder.products) && this.isMandatory == criteoPlacementOrder.isMandatory;
    }

    public final String getButtonName() {
        return this.buttonName;
    }

    public final String getDesktopMultibackground() {
        return this.desktopMultibackground;
    }

    public final List<String> getProducts() {
        return this.products;
    }

    public int hashCode() {
        String str = this.buttonName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desktopMultibackground;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.products;
        return Boolean.hashCode(this.isMandatory) + ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final boolean isMandatory() {
        return this.isMandatory;
    }

    public String toString() {
        return "CriteoPlacementOrder(buttonName=" + this.buttonName + ", desktopMultibackground=" + this.desktopMultibackground + ", products=" + this.products + ", isMandatory=" + this.isMandatory + ')';
    }

    public CriteoPlacementOrder(String str, String str2, List<String> list, boolean z11) {
        this.buttonName = str;
        this.desktopMultibackground = str2;
        this.products = list;
        this.isMandatory = z11;
    }

    public /* synthetic */ CriteoPlacementOrder(String str, String str2, List list, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : list, (i11 & 8) != 0 ? false : z11);
    }
}
