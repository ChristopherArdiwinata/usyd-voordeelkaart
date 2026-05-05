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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Product.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J:\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/BaseOption;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;", "options", "selected", "", "variantType", "<init>", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;", "component3", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/product/BaseOption;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getOptions", "Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;", "getSelected", "Ljava/lang/String;", "getVariantType", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BaseOption implements Parcelable {
    public static final Parcelable.Creator<BaseOption> CREATOR = new Creator();

    @SerializedName("options")
    private final List<VariantOption> options;

    @SerializedName("selected")
    private final VariantOption selected;

    @SerializedName("variantType")
    private final String variantType;

    /* JADX INFO: compiled from: Product.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<BaseOption> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BaseOption createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(VariantOption.CREATOR.createFromParcel(parcel));
                }
            }
            return new BaseOption(arrayList, parcel.readInt() != 0 ? VariantOption.CREATOR.createFromParcel(parcel) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BaseOption[] newArray(int i11) {
            return new BaseOption[i11];
        }
    }

    public BaseOption() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BaseOption copy$default(BaseOption baseOption, List list, VariantOption variantOption, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = baseOption.options;
        }
        if ((i11 & 2) != 0) {
            variantOption = baseOption.selected;
        }
        if ((i11 & 4) != 0) {
            str = baseOption.variantType;
        }
        return baseOption.copy(list, variantOption, str);
    }

    public final List<VariantOption> component1() {
        return this.options;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VariantOption getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVariantType() {
        return this.variantType;
    }

    public final BaseOption copy(List<VariantOption> options, VariantOption selected, String variantType) {
        return new BaseOption(options, selected, variantType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseOption)) {
            return false;
        }
        BaseOption baseOption = (BaseOption) other;
        return s.e(this.options, baseOption.options) && s.e(this.selected, baseOption.selected) && s.e(this.variantType, baseOption.variantType);
    }

    public final List<VariantOption> getOptions() {
        return this.options;
    }

    public final VariantOption getSelected() {
        return this.selected;
    }

    public final String getVariantType() {
        return this.variantType;
    }

    public int hashCode() {
        List<VariantOption> list = this.options;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        VariantOption variantOption = this.selected;
        int iHashCode2 = (iHashCode + (variantOption == null ? 0 : variantOption.hashCode())) * 31;
        String str = this.variantType;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "BaseOption(options=" + this.options + ", selected=" + this.selected + ", variantType=" + this.variantType + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<VariantOption> list = this.options;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<VariantOption> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        VariantOption variantOption = this.selected;
        if (variantOption == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            variantOption.writeToParcel(dest, flags);
        }
        dest.writeString(this.variantType);
    }

    public BaseOption(List<VariantOption> list, VariantOption variantOption, String str) {
        this.options = list;
        this.selected = variantOption;
        this.variantType = str;
    }

    public /* synthetic */ BaseOption(List list, VariantOption variantOption, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : variantOption, (i11 & 4) != 0 ? null : str);
    }
}
