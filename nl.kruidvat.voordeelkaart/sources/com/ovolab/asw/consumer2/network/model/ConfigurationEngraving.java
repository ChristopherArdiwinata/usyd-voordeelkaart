package com.ovolab.asw.consumer2.network.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ConfigurationEngraving.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJL\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0013J\u001a\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b*\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b+\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u001b¨\u0006."}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/ConfigurationEngraving;", "Landroid/os/Parcelable;", "", "engravingEnabled", "", "maxEngravingCharacterAllowed", "maxEngravingLinesAllowed", "totalEngravedProductsOrderLimitation", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "engravingProduct", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lcom/ovolab/asw/consumer2/network/model/ConfigurationEngraving;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getEngravingEnabled", "Ljava/lang/Integer;", "getMaxEngravingCharacterAllowed", "getMaxEngravingLinesAllowed", "getTotalEngravedProductsOrderLimitation", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getEngravingProduct", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ConfigurationEngraving implements Parcelable {
    public static final Parcelable.Creator<ConfigurationEngraving> CREATOR = new Creator();

    @SerializedName("engravingEnabled")
    private final Boolean engravingEnabled;

    @SerializedName("engravingProduct")
    private final Product engravingProduct;

    @SerializedName("maxEngravingCharacterAllowed")
    private final Integer maxEngravingCharacterAllowed;

    @SerializedName("maxEngravingLinesAllowed")
    private final Integer maxEngravingLinesAllowed;

    @SerializedName("totalEngravedProductsOrderLimitation")
    private final Integer totalEngravedProductsOrderLimitation;

    /* JADX INFO: compiled from: ConfigurationEngraving.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ConfigurationEngraving> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConfigurationEngraving createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ConfigurationEngraving(boolValueOf, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Product.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConfigurationEngraving[] newArray(int i11) {
            return new ConfigurationEngraving[i11];
        }
    }

    public ConfigurationEngraving() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ConfigurationEngraving copy$default(ConfigurationEngraving configurationEngraving, Boolean bool, Integer num, Integer num2, Integer num3, Product product, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = configurationEngraving.engravingEnabled;
        }
        if ((i11 & 2) != 0) {
            num = configurationEngraving.maxEngravingCharacterAllowed;
        }
        if ((i11 & 4) != 0) {
            num2 = configurationEngraving.maxEngravingLinesAllowed;
        }
        if ((i11 & 8) != 0) {
            num3 = configurationEngraving.totalEngravedProductsOrderLimitation;
        }
        if ((i11 & 16) != 0) {
            product = configurationEngraving.engravingProduct;
        }
        Product product2 = product;
        Integer num4 = num2;
        return configurationEngraving.copy(bool, num, num4, num3, product2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEngravingEnabled() {
        return this.engravingEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMaxEngravingCharacterAllowed() {
        return this.maxEngravingCharacterAllowed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMaxEngravingLinesAllowed() {
        return this.maxEngravingLinesAllowed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTotalEngravedProductsOrderLimitation() {
        return this.totalEngravedProductsOrderLimitation;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Product getEngravingProduct() {
        return this.engravingProduct;
    }

    public final ConfigurationEngraving copy(Boolean engravingEnabled, Integer maxEngravingCharacterAllowed, Integer maxEngravingLinesAllowed, Integer totalEngravedProductsOrderLimitation, Product engravingProduct) {
        return new ConfigurationEngraving(engravingEnabled, maxEngravingCharacterAllowed, maxEngravingLinesAllowed, totalEngravedProductsOrderLimitation, engravingProduct);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigurationEngraving)) {
            return false;
        }
        ConfigurationEngraving configurationEngraving = (ConfigurationEngraving) other;
        return s.e(this.engravingEnabled, configurationEngraving.engravingEnabled) && s.e(this.maxEngravingCharacterAllowed, configurationEngraving.maxEngravingCharacterAllowed) && s.e(this.maxEngravingLinesAllowed, configurationEngraving.maxEngravingLinesAllowed) && s.e(this.totalEngravedProductsOrderLimitation, configurationEngraving.totalEngravedProductsOrderLimitation) && s.e(this.engravingProduct, configurationEngraving.engravingProduct);
    }

    public final Boolean getEngravingEnabled() {
        return this.engravingEnabled;
    }

    public final Product getEngravingProduct() {
        return this.engravingProduct;
    }

    public final Integer getMaxEngravingCharacterAllowed() {
        return this.maxEngravingCharacterAllowed;
    }

    public final Integer getMaxEngravingLinesAllowed() {
        return this.maxEngravingLinesAllowed;
    }

    public final Integer getTotalEngravedProductsOrderLimitation() {
        return this.totalEngravedProductsOrderLimitation;
    }

    public int hashCode() {
        Boolean bool = this.engravingEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.maxEngravingCharacterAllowed;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxEngravingLinesAllowed;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.totalEngravedProductsOrderLimitation;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Product product = this.engravingProduct;
        return iHashCode4 + (product != null ? product.hashCode() : 0);
    }

    public String toString() {
        return "ConfigurationEngraving(engravingEnabled=" + this.engravingEnabled + ", maxEngravingCharacterAllowed=" + this.maxEngravingCharacterAllowed + ", maxEngravingLinesAllowed=" + this.maxEngravingLinesAllowed + ", totalEngravedProductsOrderLimitation=" + this.totalEngravedProductsOrderLimitation + ", engravingProduct=" + this.engravingProduct + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.engravingEnabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num = this.maxEngravingCharacterAllowed;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.maxEngravingLinesAllowed;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.totalEngravedProductsOrderLimitation;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Product product = this.engravingProduct;
        if (product == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            product.writeToParcel(dest, flags);
        }
    }

    public ConfigurationEngraving(Boolean bool, Integer num, Integer num2, Integer num3, Product product) {
        this.engravingEnabled = bool;
        this.maxEngravingCharacterAllowed = num;
        this.maxEngravingLinesAllowed = num2;
        this.totalEngravedProductsOrderLimitation = num3;
        this.engravingProduct = product;
    }

    public /* synthetic */ ConfigurationEngraving(Boolean bool, Integer num, Integer num2, Integer num3, Product product, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : num2, (i11 & 8) != 0 ? null : num3, (i11 & 16) != 0 ? null : product);
    }
}
