package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ProductInformation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0013J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/ProductInformation;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/product/ProductInformationEntry;", "entry", "<init>", "(Ljava/util/List;)V", "", "key", "get", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/product/ProductInformation;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getEntry", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductInformation implements Parcelable {
    public static final Parcelable.Creator<ProductInformation> CREATOR = new Creator();

    @SerializedName("entry")
    private final List<ProductInformationEntry> entry;

    /* JADX INFO: compiled from: ProductInformation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ProductInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductInformation createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(ProductInformationEntry.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ProductInformation(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductInformation[] newArray(int i11) {
            return new ProductInformation[i11];
        }
    }

    public ProductInformation(List<ProductInformationEntry> list) {
        this.entry = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductInformation copy$default(ProductInformation productInformation, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = productInformation.entry;
        }
        return productInformation.copy(list);
    }

    public final List<ProductInformationEntry> component1() {
        return this.entry;
    }

    public final ProductInformation copy(List<ProductInformationEntry> entry) {
        return new ProductInformation(entry);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProductInformation) && s.e(this.entry, ((ProductInformation) other).entry);
    }

    public final String get(String key) {
        Object next;
        s.i(key, "key");
        List<ProductInformationEntry> list = this.entry;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ProductInformationEntry) next).getKey(), key)) {
                    break;
                }
            }
            ProductInformationEntry productInformationEntry = (ProductInformationEntry) next;
            if (productInformationEntry != null) {
                return productInformationEntry.getValue();
            }
        }
        return null;
    }

    public final List<ProductInformationEntry> getEntry() {
        return this.entry;
    }

    public int hashCode() {
        List<ProductInformationEntry> list = this.entry;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "ProductInformation(entry=" + this.entry + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<ProductInformationEntry> list = this.entry;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<ProductInformationEntry> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
