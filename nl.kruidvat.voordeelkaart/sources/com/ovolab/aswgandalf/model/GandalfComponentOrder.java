package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfComponentOrder;", "", "uid", "", "order", "", "<init>", "(Ljava/lang/String;I)V", "getUid", "()Ljava/lang/String;", "getOrder", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfComponentOrder {

    @SerializedName("order")
    private final int order;

    @SerializedName("uid")
    private final String uid;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfComponentOrder() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GandalfComponentOrder copy$default(GandalfComponentOrder gandalfComponentOrder, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = gandalfComponentOrder.uid;
        }
        if ((i12 & 2) != 0) {
            i11 = gandalfComponentOrder.order;
        }
        return gandalfComponentOrder.copy(str, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    public final GandalfComponentOrder copy(String uid, int order) {
        return new GandalfComponentOrder(uid, order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfComponentOrder)) {
            return false;
        }
        GandalfComponentOrder gandalfComponentOrder = (GandalfComponentOrder) other;
        return s.e(this.uid, gandalfComponentOrder.uid) && this.order == gandalfComponentOrder.order;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        String str = this.uid;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.order);
    }

    public String toString() {
        return "GandalfComponentOrder(uid=" + this.uid + ", order=" + this.order + ')';
    }

    public GandalfComponentOrder(String str, int i11) {
        this.uid = str;
        this.order = i11;
    }

    public /* synthetic */ GandalfComponentOrder(String str, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? 0 : i11);
    }
}
