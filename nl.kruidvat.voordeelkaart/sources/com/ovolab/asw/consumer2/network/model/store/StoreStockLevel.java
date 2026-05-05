package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: StoreStockLevel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0013¨\u0006!"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/StoreStockLevel;", "Landroid/os/Parcelable;", "", "stockLevel", "", "stockLevelStatus", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/store/StoreStockLevel;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getStockLevel", "Ljava/lang/String;", "getStockLevelStatus", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreStockLevel implements Parcelable {
    public static final Parcelable.Creator<StoreStockLevel> CREATOR = new Creator();

    @SerializedName("stockLevel")
    private final Integer stockLevel;

    @SerializedName("stockLevelStatus")
    private final String stockLevelStatus;

    /* JADX INFO: compiled from: StoreStockLevel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<StoreStockLevel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStockLevel createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new StoreStockLevel(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStockLevel[] newArray(int i11) {
            return new StoreStockLevel[i11];
        }
    }

    public StoreStockLevel(Integer num, String str) {
        this.stockLevel = num;
        this.stockLevelStatus = str;
    }

    public static /* synthetic */ StoreStockLevel copy$default(StoreStockLevel storeStockLevel, Integer num, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = storeStockLevel.stockLevel;
        }
        if ((i11 & 2) != 0) {
            str = storeStockLevel.stockLevelStatus;
        }
        return storeStockLevel.copy(num, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStockLevel() {
        return this.stockLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStockLevelStatus() {
        return this.stockLevelStatus;
    }

    public final StoreStockLevel copy(Integer stockLevel, String stockLevelStatus) {
        return new StoreStockLevel(stockLevel, stockLevelStatus);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreStockLevel)) {
            return false;
        }
        StoreStockLevel storeStockLevel = (StoreStockLevel) other;
        return s.e(this.stockLevel, storeStockLevel.stockLevel) && s.e(this.stockLevelStatus, storeStockLevel.stockLevelStatus);
    }

    public final Integer getStockLevel() {
        return this.stockLevel;
    }

    public final String getStockLevelStatus() {
        return this.stockLevelStatus;
    }

    public int hashCode() {
        Integer num = this.stockLevel;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.stockLevelStatus;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "StoreStockLevel(stockLevel=" + this.stockLevel + ", stockLevelStatus=" + this.stockLevelStatus + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        s.i(dest, "dest");
        Integer num = this.stockLevel;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.stockLevelStatus);
    }
}
