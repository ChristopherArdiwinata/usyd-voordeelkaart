package com.ovolab.asw.consumer2.network.model.engraving;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: EngravingConfiguration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019JL\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\u0013J\u001a\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b,\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b-\u0010\u0019¨\u0006."}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/engraving/EngravingConfiguration;", "Landroid/os/Parcelable;", "", "engravingEnabled", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "engravingProduct", "", "maxEngravingCharacterAllowed", "maxEngravingLinesAllowed", "totalEngravedProductsOrderLimitation", "<init>", "(Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "component3", "()Ljava/lang/Integer;", "component4", "component5", "copy", "(Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/engraving/EngravingConfiguration;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getEngravingEnabled", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getEngravingProduct", "Ljava/lang/Integer;", "getMaxEngravingCharacterAllowed", "getMaxEngravingLinesAllowed", "getTotalEngravedProductsOrderLimitation", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class EngravingConfiguration implements Parcelable {
    public static final Parcelable.Creator<EngravingConfiguration> CREATOR = new Creator();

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

    /* JADX INFO: compiled from: EngravingConfiguration.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<EngravingConfiguration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EngravingConfiguration createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new EngravingConfiguration(boolValueOf, parcel.readInt() == 0 ? null : Product.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EngravingConfiguration[] newArray(int i11) {
            return new EngravingConfiguration[i11];
        }
    }

    public EngravingConfiguration() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ EngravingConfiguration copy$default(EngravingConfiguration engravingConfiguration, Boolean bool, Product product, Integer num, Integer num2, Integer num3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = engravingConfiguration.engravingEnabled;
        }
        if ((i11 & 2) != 0) {
            product = engravingConfiguration.engravingProduct;
        }
        if ((i11 & 4) != 0) {
            num = engravingConfiguration.maxEngravingCharacterAllowed;
        }
        if ((i11 & 8) != 0) {
            num2 = engravingConfiguration.maxEngravingLinesAllowed;
        }
        if ((i11 & 16) != 0) {
            num3 = engravingConfiguration.totalEngravedProductsOrderLimitation;
        }
        Integer num4 = num3;
        Integer num5 = num;
        return engravingConfiguration.copy(bool, product, num5, num2, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEngravingEnabled() {
        return this.engravingEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Product getEngravingProduct() {
        return this.engravingProduct;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMaxEngravingCharacterAllowed() {
        return this.maxEngravingCharacterAllowed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMaxEngravingLinesAllowed() {
        return this.maxEngravingLinesAllowed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTotalEngravedProductsOrderLimitation() {
        return this.totalEngravedProductsOrderLimitation;
    }

    public final EngravingConfiguration copy(Boolean engravingEnabled, Product engravingProduct, Integer maxEngravingCharacterAllowed, Integer maxEngravingLinesAllowed, Integer totalEngravedProductsOrderLimitation) {
        return new EngravingConfiguration(engravingEnabled, engravingProduct, maxEngravingCharacterAllowed, maxEngravingLinesAllowed, totalEngravedProductsOrderLimitation);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EngravingConfiguration)) {
            return false;
        }
        EngravingConfiguration engravingConfiguration = (EngravingConfiguration) other;
        return s.e(this.engravingEnabled, engravingConfiguration.engravingEnabled) && s.e(this.engravingProduct, engravingConfiguration.engravingProduct) && s.e(this.maxEngravingCharacterAllowed, engravingConfiguration.maxEngravingCharacterAllowed) && s.e(this.maxEngravingLinesAllowed, engravingConfiguration.maxEngravingLinesAllowed) && s.e(this.totalEngravedProductsOrderLimitation, engravingConfiguration.totalEngravedProductsOrderLimitation);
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
        Product product = this.engravingProduct;
        int iHashCode2 = (iHashCode + (product == null ? 0 : product.hashCode())) * 31;
        Integer num = this.maxEngravingCharacterAllowed;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxEngravingLinesAllowed;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.totalEngravedProductsOrderLimitation;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "EngravingConfiguration(engravingEnabled=" + this.engravingEnabled + ", engravingProduct=" + this.engravingProduct + ", maxEngravingCharacterAllowed=" + this.maxEngravingCharacterAllowed + ", maxEngravingLinesAllowed=" + this.maxEngravingLinesAllowed + ", totalEngravedProductsOrderLimitation=" + this.totalEngravedProductsOrderLimitation + ')';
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
        Product product = this.engravingProduct;
        if (product == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            product.writeToParcel(dest, flags);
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
    }

    public EngravingConfiguration(Boolean bool, Product product, Integer num, Integer num2, Integer num3) {
        this.engravingEnabled = bool;
        this.engravingProduct = product;
        this.maxEngravingCharacterAllowed = num;
        this.maxEngravingLinesAllowed = num2;
        this.totalEngravedProductsOrderLimitation = num3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ EngravingConfiguration(java.lang.Boolean r2, com.ovolab.asw.consumer2.network.model.product.Product r3, java.lang.Integer r4, java.lang.Integer r5, java.lang.Integer r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
        L6:
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto Lc
            r3 = r0
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L11
            r4 = r0
        L11:
            r8 = r7 & 8
            if (r8 == 0) goto L16
            r5 = r0
        L16:
            r7 = r7 & 16
            if (r7 == 0) goto L21
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L27
        L21:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L27:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.model.engraving.EngravingConfiguration.<init>(java.lang.Boolean, com.ovolab.asw.consumer2.network.model.product.Product, java.lang.Integer, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
