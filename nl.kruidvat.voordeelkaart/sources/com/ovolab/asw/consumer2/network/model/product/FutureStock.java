package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Stock.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J4\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0016¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/FutureStock;", "Landroid/os/Parcelable;", "", "date", "formattedDate", "Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "stock", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Stock;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Stock;)Lcom/ovolab/asw/consumer2/network/model/product/FutureStock;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDate", "getFormattedDate", "Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "getStock", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FutureStock implements Parcelable {
    public static final Parcelable.Creator<FutureStock> CREATOR = new Creator();

    @SerializedName("date")
    private final String date;

    @SerializedName("formattedDate")
    private final String formattedDate;

    @SerializedName("stock")
    private final Stock stock;

    /* JADX INFO: compiled from: Stock.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<FutureStock> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FutureStock createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new FutureStock(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Stock.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FutureStock[] newArray(int i11) {
            return new FutureStock[i11];
        }
    }

    public FutureStock() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FutureStock copy$default(FutureStock futureStock, String str, String str2, Stock stock, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = futureStock.date;
        }
        if ((i11 & 2) != 0) {
            str2 = futureStock.formattedDate;
        }
        if ((i11 & 4) != 0) {
            stock = futureStock.stock;
        }
        return futureStock.copy(str, str2, stock);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFormattedDate() {
        return this.formattedDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Stock getStock() {
        return this.stock;
    }

    public final FutureStock copy(String date, String formattedDate, Stock stock) {
        return new FutureStock(date, formattedDate, stock);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FutureStock)) {
            return false;
        }
        FutureStock futureStock = (FutureStock) other;
        return s.e(this.date, futureStock.date) && s.e(this.formattedDate, futureStock.formattedDate) && s.e(this.stock, futureStock.stock);
    }

    public final String getDate() {
        return this.date;
    }

    public final String getFormattedDate() {
        return this.formattedDate;
    }

    public final Stock getStock() {
        return this.stock;
    }

    public int hashCode() {
        String str = this.date;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.formattedDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Stock stock = this.stock;
        return iHashCode2 + (stock != null ? stock.hashCode() : 0);
    }

    public String toString() {
        return "FutureStock(date=" + this.date + ", formattedDate=" + this.formattedDate + ", stock=" + this.stock + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.date);
        dest.writeString(this.formattedDate);
        Stock stock = this.stock;
        if (stock == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stock.writeToParcel(dest, flags);
        }
    }

    public FutureStock(String str, String str2, Stock stock) {
        this.date = str;
        this.formattedDate = str2;
        this.stock = stock;
    }

    public /* synthetic */ FutureStock(String str, String str2, Stock stock, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : stock);
    }
}
