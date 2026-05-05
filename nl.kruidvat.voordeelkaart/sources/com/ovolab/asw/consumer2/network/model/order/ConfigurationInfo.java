package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ConfigurationInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ^\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\u0014J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0016R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b-\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u001d¨\u00060"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/ConfigurationInfo;", "Landroid/os/Parcelable;", "", "configurationLabel", "configurationValue", "", "configurationValues", "configuratorType", "status", "", "position", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "component6", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/order/ConfigurationInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getConfigurationLabel", "getConfigurationValue", "Ljava/util/List;", "getConfigurationValues", "getConfiguratorType", "getStatus", "Ljava/lang/Integer;", "getPosition", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ConfigurationInfo implements Parcelable {
    public static final Parcelable.Creator<ConfigurationInfo> CREATOR = new Creator();

    @SerializedName("configurationLabel")
    private final String configurationLabel;

    @SerializedName("configurationValue")
    private final String configurationValue;

    @SerializedName("configurationValues")
    private final List<String> configurationValues;

    @SerializedName("configuratorType")
    private final String configuratorType;

    @SerializedName("position")
    private final Integer position;

    @SerializedName("status")
    private final String status;

    /* JADX INFO: compiled from: ConfigurationInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ConfigurationInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConfigurationInfo createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ConfigurationInfo(parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConfigurationInfo[] newArray(int i11) {
            return new ConfigurationInfo[i11];
        }
    }

    public ConfigurationInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConfigurationInfo copy$default(ConfigurationInfo configurationInfo, String str, String str2, List list, String str3, String str4, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = configurationInfo.configurationLabel;
        }
        if ((i11 & 2) != 0) {
            str2 = configurationInfo.configurationValue;
        }
        if ((i11 & 4) != 0) {
            list = configurationInfo.configurationValues;
        }
        if ((i11 & 8) != 0) {
            str3 = configurationInfo.configuratorType;
        }
        if ((i11 & 16) != 0) {
            str4 = configurationInfo.status;
        }
        if ((i11 & 32) != 0) {
            num = configurationInfo.position;
        }
        String str5 = str4;
        Integer num2 = num;
        return configurationInfo.copy(str, str2, list, str3, str5, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfigurationLabel() {
        return this.configurationLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfigurationValue() {
        return this.configurationValue;
    }

    public final List<String> component3() {
        return this.configurationValues;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConfiguratorType() {
        return this.configuratorType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getPosition() {
        return this.position;
    }

    public final ConfigurationInfo copy(String configurationLabel, String configurationValue, List<String> configurationValues, String configuratorType, String status, Integer position) {
        return new ConfigurationInfo(configurationLabel, configurationValue, configurationValues, configuratorType, status, position);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigurationInfo)) {
            return false;
        }
        ConfigurationInfo configurationInfo = (ConfigurationInfo) other;
        return s.e(this.configurationLabel, configurationInfo.configurationLabel) && s.e(this.configurationValue, configurationInfo.configurationValue) && s.e(this.configurationValues, configurationInfo.configurationValues) && s.e(this.configuratorType, configurationInfo.configuratorType) && s.e(this.status, configurationInfo.status) && s.e(this.position, configurationInfo.position);
    }

    public final String getConfigurationLabel() {
        return this.configurationLabel;
    }

    public final String getConfigurationValue() {
        return this.configurationValue;
    }

    public final List<String> getConfigurationValues() {
        return this.configurationValues;
    }

    public final String getConfiguratorType() {
        return this.configuratorType;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.configurationLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.configurationValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.configurationValues;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.configuratorType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.position;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "ConfigurationInfo(configurationLabel=" + this.configurationLabel + ", configurationValue=" + this.configurationValue + ", configurationValues=" + this.configurationValues + ", configuratorType=" + this.configuratorType + ", status=" + this.status + ", position=" + this.position + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.configurationLabel);
        dest.writeString(this.configurationValue);
        dest.writeStringList(this.configurationValues);
        dest.writeString(this.configuratorType);
        dest.writeString(this.status);
        Integer num = this.position;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public ConfigurationInfo(String str, String str2, List<String> list, String str3, String str4, Integer num) {
        this.configurationLabel = str;
        this.configurationValue = str2;
        this.configurationValues = list;
        this.configuratorType = str3;
        this.status = str4;
        this.position = num;
    }

    public /* synthetic */ ConfigurationInfo(String str, String str2, List list, String str3, String str4, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : list, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : num);
    }
}
