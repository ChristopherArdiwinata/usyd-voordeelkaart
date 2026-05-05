package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Promotion.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J:\u0010\u001a\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0013J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006)"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/PromotionResult;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionOrderEntryConsumed;", "consumedEntries", "", OTUXParamsKeys.OT_UX_DESCRIPTION, "Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "promotion", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Promotion;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "copy", "(Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Promotion;)Lcom/ovolab/asw/consumer2/network/model/product/PromotionResult;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getConsumedEntries", "Ljava/lang/String;", "getDescription", "Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "getPromotion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PromotionResult implements Parcelable {
    public static final Parcelable.Creator<PromotionResult> CREATOR = new Creator();

    @SerializedName("consumedEntries")
    private final List<PromotionOrderEntryConsumed> consumedEntries;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("promotion")
    private final Promotion promotion;

    /* JADX INFO: compiled from: Promotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PromotionResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PromotionResult createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(PromotionOrderEntryConsumed.CREATOR.createFromParcel(parcel));
                }
            }
            return new PromotionResult(arrayList, parcel.readString(), parcel.readInt() != 0 ? Promotion.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PromotionResult[] newArray(int i11) {
            return new PromotionResult[i11];
        }
    }

    public PromotionResult() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PromotionResult copy$default(PromotionResult promotionResult, List list, String str, Promotion promotion, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = promotionResult.consumedEntries;
        }
        if ((i11 & 2) != 0) {
            str = promotionResult.description;
        }
        if ((i11 & 4) != 0) {
            promotion = promotionResult.promotion;
        }
        return promotionResult.copy(list, str, promotion);
    }

    public final List<PromotionOrderEntryConsumed> component1() {
        return this.consumedEntries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Promotion getPromotion() {
        return this.promotion;
    }

    public final PromotionResult copy(List<PromotionOrderEntryConsumed> consumedEntries, String description, Promotion promotion) {
        return new PromotionResult(consumedEntries, description, promotion);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromotionResult)) {
            return false;
        }
        PromotionResult promotionResult = (PromotionResult) other;
        return s.e(this.consumedEntries, promotionResult.consumedEntries) && s.e(this.description, promotionResult.description) && s.e(this.promotion, promotionResult.promotion);
    }

    public final List<PromotionOrderEntryConsumed> getConsumedEntries() {
        return this.consumedEntries;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Promotion getPromotion() {
        return this.promotion;
    }

    public int hashCode() {
        List<PromotionOrderEntryConsumed> list = this.consumedEntries;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Promotion promotion = this.promotion;
        return iHashCode2 + (promotion != null ? promotion.hashCode() : 0);
    }

    public String toString() {
        return "PromotionResult(consumedEntries=" + this.consumedEntries + ", description=" + this.description + ", promotion=" + this.promotion + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<PromotionOrderEntryConsumed> list = this.consumedEntries;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<PromotionOrderEntryConsumed> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.description);
        Promotion promotion = this.promotion;
        if (promotion == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            promotion.writeToParcel(dest, flags);
        }
    }

    public PromotionResult(List<PromotionOrderEntryConsumed> list, String str, Promotion promotion) {
        this.consumedEntries = list;
        this.description = str;
        this.promotion = promotion;
    }

    public /* synthetic */ PromotionResult(List list, String str, Promotion promotion, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : promotion);
    }
}
