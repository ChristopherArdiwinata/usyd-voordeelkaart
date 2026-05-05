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
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Feature.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001cJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001cJ\u0082\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u001cJ\u0010\u0010+\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b+\u0010\u001aJ\u001a\u0010.\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b4\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b6\u0010!R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00107\u001a\u0004\b8\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b9\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b:\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b;\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00100\u001a\u0004\b<\u0010\u001c¨\u0006="}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Feature;", "Landroid/os/Parcelable;", "", "code", "", "comparable", OTUXParamsKeys.OT_UX_DESCRIPTION, "Lcom/ovolab/asw/consumer2/network/model/product/FeatureUnit;", "featureUnit", "", "Lcom/ovolab/asw/consumer2/network/model/product/FeatureValue;", "featureValues", "name", "range", "type", "iconUrl", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/FeatureUnit;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/product/FeatureUnit;", "component5", "()Ljava/util/List;", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/FeatureUnit;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/product/Feature;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "Ljava/lang/Boolean;", "getComparable", "getDescription", "Lcom/ovolab/asw/consumer2/network/model/product/FeatureUnit;", "getFeatureUnit", "Ljava/util/List;", "getFeatureValues", "getName", "getRange", "getType", "getIconUrl", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Feature implements Parcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new Creator();

    @SerializedName("code")
    private final String code;

    @SerializedName("comparable")
    private final Boolean comparable;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("featureUnit")
    private final FeatureUnit featureUnit;

    @SerializedName("featureValues")
    private final List<FeatureValue> featureValues;

    @SerializedName("iconUrl")
    private final String iconUrl;

    @SerializedName("name")
    private final String name;

    @SerializedName("range")
    private final Boolean range;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: compiled from: Feature.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Feature> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r8v0, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r8v1 */
        /* JADX WARN: Type inference failed for: r8v3 */
        @Override // android.os.Parcelable.Creator
        public final Feature createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean bool;
            ?? arrayList;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
                bool = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                bool = null;
            }
            String string2 = parcel.readString();
            FeatureUnit featureUnit = (FeatureUnit) (parcel.readInt() == 0 ? bool : FeatureUnit.CREATOR.createFromParcel(parcel));
            if (parcel.readInt() == 0) {
                arrayList = bool;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(FeatureValue.CREATOR.createFromParcel(parcel));
                }
            }
            return new Feature(string, boolValueOf, string2, featureUnit, arrayList, parcel.readString(), parcel.readInt() == 0 ? bool : Boolean.valueOf(parcel.readInt() != 0), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Feature[] newArray(int i11) {
            return new Feature[i11];
        }
    }

    public Feature(String str, Boolean bool, String str2, FeatureUnit featureUnit, List<FeatureValue> list, String str3, Boolean bool2, String str4, String str5) {
        this.code = str;
        this.comparable = bool;
        this.description = str2;
        this.featureUnit = featureUnit;
        this.featureValues = list;
        this.name = str3;
        this.range = bool2;
        this.type = str4;
        this.iconUrl = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Feature copy$default(Feature feature, String str, Boolean bool, String str2, FeatureUnit featureUnit, List list, String str3, Boolean bool2, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = feature.code;
        }
        if ((i11 & 2) != 0) {
            bool = feature.comparable;
        }
        if ((i11 & 4) != 0) {
            str2 = feature.description;
        }
        if ((i11 & 8) != 0) {
            featureUnit = feature.featureUnit;
        }
        if ((i11 & 16) != 0) {
            list = feature.featureValues;
        }
        if ((i11 & 32) != 0) {
            str3 = feature.name;
        }
        if ((i11 & 64) != 0) {
            bool2 = feature.range;
        }
        if ((i11 & 128) != 0) {
            str4 = feature.type;
        }
        if ((i11 & 256) != 0) {
            str5 = feature.iconUrl;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        Boolean bool3 = bool2;
        List list2 = list;
        String str9 = str2;
        return feature.copy(str, bool, str9, featureUnit, list2, str8, bool3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getComparable() {
        return this.comparable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FeatureUnit getFeatureUnit() {
        return this.featureUnit;
    }

    public final List<FeatureValue> component5() {
        return this.featureValues;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getRange() {
        return this.range;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Feature copy(String code, Boolean comparable, String description, FeatureUnit featureUnit, List<FeatureValue> featureValues, String name, Boolean range, String type, String iconUrl) {
        return new Feature(code, comparable, description, featureUnit, featureValues, name, range, type, iconUrl);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Feature)) {
            return false;
        }
        Feature feature = (Feature) other;
        return s.e(this.code, feature.code) && s.e(this.comparable, feature.comparable) && s.e(this.description, feature.description) && s.e(this.featureUnit, feature.featureUnit) && s.e(this.featureValues, feature.featureValues) && s.e(this.name, feature.name) && s.e(this.range, feature.range) && s.e(this.type, feature.type) && s.e(this.iconUrl, feature.iconUrl);
    }

    public final String getCode() {
        return this.code;
    }

    public final Boolean getComparable() {
        return this.comparable;
    }

    public final String getDescription() {
        return this.description;
    }

    public final FeatureUnit getFeatureUnit() {
        return this.featureUnit;
    }

    public final List<FeatureValue> getFeatureValues() {
        return this.featureValues;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getRange() {
        return this.range;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.comparable;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FeatureUnit featureUnit = this.featureUnit;
        int iHashCode4 = (iHashCode3 + (featureUnit == null ? 0 : featureUnit.hashCode())) * 31;
        List<FeatureValue> list = this.featureValues;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.range;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.iconUrl;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "Feature(code=" + this.code + ", comparable=" + this.comparable + ", description=" + this.description + ", featureUnit=" + this.featureUnit + ", featureValues=" + this.featureValues + ", name=" + this.name + ", range=" + this.range + ", type=" + this.type + ", iconUrl=" + this.iconUrl + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        Boolean bool = this.comparable;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.description);
        FeatureUnit featureUnit = this.featureUnit;
        if (featureUnit == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            featureUnit.writeToParcel(dest, flags);
        }
        List<FeatureValue> list = this.featureValues;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<FeatureValue> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.name);
        Boolean bool2 = this.range;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.type);
        dest.writeString(this.iconUrl);
    }
}
