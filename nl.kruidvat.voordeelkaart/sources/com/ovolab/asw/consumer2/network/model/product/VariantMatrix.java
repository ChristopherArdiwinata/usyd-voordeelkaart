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

/* JADX INFO: compiled from: Product.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010 JR\u0010!\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b&\u0010\u0016J\u001a\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b\u0005\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010 ¨\u00064"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/VariantMatrix;", "Landroid/os/Parcelable;", "", "elements", "", "isLeaf", "Lcom/ovolab/asw/consumer2/network/model/product/VariantCategory;", "parentVariantCategory", "Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;", "variantOption", "Lcom/ovolab/asw/consumer2/network/model/product/VariantValueCategory;", "variantValueCategory", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/VariantCategory;Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;Lcom/ovolab/asw/consumer2/network/model/product/VariantValueCategory;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/Boolean;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/VariantCategory;", "component4", "()Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;", "component5", "()Lcom/ovolab/asw/consumer2/network/model/product/VariantValueCategory;", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/VariantCategory;Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;Lcom/ovolab/asw/consumer2/network/model/product/VariantValueCategory;)Lcom/ovolab/asw/consumer2/network/model/product/VariantMatrix;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getElements", "Ljava/lang/Boolean;", "Lcom/ovolab/asw/consumer2/network/model/product/VariantCategory;", "getParentVariantCategory", "Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;", "getVariantOption", "Lcom/ovolab/asw/consumer2/network/model/product/VariantValueCategory;", "getVariantValueCategory", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class VariantMatrix implements Parcelable {
    public static final Parcelable.Creator<VariantMatrix> CREATOR = new Creator();

    @SerializedName("elements")
    private final List<VariantMatrix> elements;

    @SerializedName("isLeaf")
    private final Boolean isLeaf;

    @SerializedName("parentVariantCategory")
    private final VariantCategory parentVariantCategory;

    @SerializedName("variantOption")
    private final VariantOption variantOption;

    @SerializedName("variantValueCategory")
    private final VariantValueCategory variantValueCategory;

    /* JADX INFO: compiled from: Product.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<VariantMatrix> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VariantMatrix createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(VariantMatrix.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new VariantMatrix(arrayList, parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : VariantCategory.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : VariantOption.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? VariantValueCategory.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VariantMatrix[] newArray(int i11) {
            return new VariantMatrix[i11];
        }
    }

    public VariantMatrix(List<VariantMatrix> list, Boolean bool, VariantCategory variantCategory, VariantOption variantOption, VariantValueCategory variantValueCategory) {
        this.elements = list;
        this.isLeaf = bool;
        this.parentVariantCategory = variantCategory;
        this.variantOption = variantOption;
        this.variantValueCategory = variantValueCategory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VariantMatrix copy$default(VariantMatrix variantMatrix, List list, Boolean bool, VariantCategory variantCategory, VariantOption variantOption, VariantValueCategory variantValueCategory, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = variantMatrix.elements;
        }
        if ((i11 & 2) != 0) {
            bool = variantMatrix.isLeaf;
        }
        if ((i11 & 4) != 0) {
            variantCategory = variantMatrix.parentVariantCategory;
        }
        if ((i11 & 8) != 0) {
            variantOption = variantMatrix.variantOption;
        }
        if ((i11 & 16) != 0) {
            variantValueCategory = variantMatrix.variantValueCategory;
        }
        VariantValueCategory variantValueCategory2 = variantValueCategory;
        VariantCategory variantCategory2 = variantCategory;
        return variantMatrix.copy(list, bool, variantCategory2, variantOption, variantValueCategory2);
    }

    public final List<VariantMatrix> component1() {
        return this.elements;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsLeaf() {
        return this.isLeaf;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VariantCategory getParentVariantCategory() {
        return this.parentVariantCategory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VariantOption getVariantOption() {
        return this.variantOption;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VariantValueCategory getVariantValueCategory() {
        return this.variantValueCategory;
    }

    public final VariantMatrix copy(List<VariantMatrix> elements, Boolean isLeaf, VariantCategory parentVariantCategory, VariantOption variantOption, VariantValueCategory variantValueCategory) {
        return new VariantMatrix(elements, isLeaf, parentVariantCategory, variantOption, variantValueCategory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VariantMatrix)) {
            return false;
        }
        VariantMatrix variantMatrix = (VariantMatrix) other;
        return s.e(this.elements, variantMatrix.elements) && s.e(this.isLeaf, variantMatrix.isLeaf) && s.e(this.parentVariantCategory, variantMatrix.parentVariantCategory) && s.e(this.variantOption, variantMatrix.variantOption) && s.e(this.variantValueCategory, variantMatrix.variantValueCategory);
    }

    public final List<VariantMatrix> getElements() {
        return this.elements;
    }

    public final VariantCategory getParentVariantCategory() {
        return this.parentVariantCategory;
    }

    public final VariantOption getVariantOption() {
        return this.variantOption;
    }

    public final VariantValueCategory getVariantValueCategory() {
        return this.variantValueCategory;
    }

    public int hashCode() {
        List<VariantMatrix> list = this.elements;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.isLeaf;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        VariantCategory variantCategory = this.parentVariantCategory;
        int iHashCode3 = (iHashCode2 + (variantCategory == null ? 0 : variantCategory.hashCode())) * 31;
        VariantOption variantOption = this.variantOption;
        int iHashCode4 = (iHashCode3 + (variantOption == null ? 0 : variantOption.hashCode())) * 31;
        VariantValueCategory variantValueCategory = this.variantValueCategory;
        return iHashCode4 + (variantValueCategory != null ? variantValueCategory.hashCode() : 0);
    }

    public final Boolean isLeaf() {
        return this.isLeaf;
    }

    public String toString() {
        return "VariantMatrix(elements=" + this.elements + ", isLeaf=" + this.isLeaf + ", parentVariantCategory=" + this.parentVariantCategory + ", variantOption=" + this.variantOption + ", variantValueCategory=" + this.variantValueCategory + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<VariantMatrix> list = this.elements;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<VariantMatrix> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Boolean bool = this.isLeaf;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        VariantCategory variantCategory = this.parentVariantCategory;
        if (variantCategory == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            variantCategory.writeToParcel(dest, flags);
        }
        VariantOption variantOption = this.variantOption;
        if (variantOption == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            variantOption.writeToParcel(dest, flags);
        }
        VariantValueCategory variantValueCategory = this.variantValueCategory;
        if (variantValueCategory == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            variantValueCategory.writeToParcel(dest, flags);
        }
    }
}
