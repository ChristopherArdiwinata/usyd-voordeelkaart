package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: StockLevelStatus.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/StockLevelStatus;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "IN_STOCK", "IN_STORE_ONLY", "LOW_STOCK", "NO_INFO", "OUT_OF_STOCK", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class StockLevelStatus implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ StockLevelStatus[] $VALUES;
    public static final Parcelable.Creator<StockLevelStatus> CREATOR;

    @SerializedName("inStock")
    public static final StockLevelStatus IN_STOCK = new StockLevelStatus("IN_STOCK", 0);

    @SerializedName("instoreOnly")
    public static final StockLevelStatus IN_STORE_ONLY = new StockLevelStatus("IN_STORE_ONLY", 1);

    @SerializedName("lowStock")
    public static final StockLevelStatus LOW_STOCK = new StockLevelStatus("LOW_STOCK", 2);

    @SerializedName("noInfo")
    public static final StockLevelStatus NO_INFO = new StockLevelStatus("NO_INFO", 3);

    @SerializedName("outOfStock")
    public static final StockLevelStatus OUT_OF_STOCK = new StockLevelStatus("OUT_OF_STOCK", 4);

    private static final /* synthetic */ StockLevelStatus[] $values() {
        return new StockLevelStatus[]{IN_STOCK, IN_STORE_ONLY, LOW_STOCK, NO_INFO, OUT_OF_STOCK};
    }

    static {
        StockLevelStatus[] stockLevelStatusArr$values = $values();
        $VALUES = stockLevelStatusArr$values;
        $ENTRIES = b.a(stockLevelStatusArr$values);
        CREATOR = new Parcelable.Creator<StockLevelStatus>() { // from class: com.ovolab.asw.consumer2.network.model.product.StockLevelStatus.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StockLevelStatus createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return StockLevelStatus.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final StockLevelStatus[] newArray(int i11) {
                return new StockLevelStatus[i11];
            }
        };
    }

    private StockLevelStatus(String str, int i11) {
    }

    public static a<StockLevelStatus> getEntries() {
        return $ENTRIES;
    }

    public static StockLevelStatus valueOf(String str) {
        return (StockLevelStatus) Enum.valueOf(StockLevelStatus.class, str);
    }

    public static StockLevelStatus[] values() {
        return (StockLevelStatus[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(name());
    }
}
