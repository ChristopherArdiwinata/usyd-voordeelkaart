package com.ovolab.asw.consumer2.network.model.consent;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.ExcludeSerialize;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ConsentTemplate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0018\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010!J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b*\u0010'J\u0012\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b-\u0010.J²\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b1\u0010!J\u0010\u00102\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b2\u0010\u001dJ\u001a\u00105\u001a\u00020\u00122\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b5\u00106R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010\u001f\"\u0004\b9\u0010:R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b<\u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010;\u001a\u0004\b=\u0010!R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b>\u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010;\u001a\u0004\b?\u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\b@\u0010!R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bB\u0010'R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010A\u001a\u0004\bC\u0010'R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\bD\u0010!R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bE\u0010'R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bG\u0010,R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010H\u001a\u0004\bI\u0010.¨\u0006J"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/consent/Consent;", "currentConsent", "", "defaultValue", OTUXParamsKeys.OT_UX_DESCRIPTION, "groupId", "id", "name", "", "switchOff", "switchOn", "tooltip", "Lcom/ovolab/asw/consumer2/network/model/consent/FieldValue;", "values", "", "version", "", "blockedForChange", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/consent/Consent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/consent/Consent;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "component9", "component10", "component11", "()Ljava/lang/Integer;", "component12", "()Ljava/lang/Boolean;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/consent/Consent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/consent/Consent;", "getCurrentConsent", "setCurrentConsent", "(Lcom/ovolab/asw/consumer2/network/model/consent/Consent;)V", "Ljava/lang/String;", "getDefaultValue", "getDescription", "getGroupId", "getId", "getName", "Ljava/util/List;", "getSwitchOff", "getSwitchOn", "getTooltip", "getValues", "Ljava/lang/Integer;", "getVersion", "Ljava/lang/Boolean;", "getBlockedForChange", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ConsentTemplate implements Parcelable {
    public static final Parcelable.Creator<ConsentTemplate> CREATOR = new Creator();

    @SerializedName("blockedForChange")
    private final Boolean blockedForChange;

    @SerializedName("currentConsent")
    private Consent currentConsent;

    @SerializedName("defaultValue")
    @ExcludeSerialize
    private final String defaultValue;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    @ExcludeSerialize
    private final String description;

    @SerializedName("groupId")
    @ExcludeSerialize
    private final String groupId;

    @SerializedName("id")
    private final String id;

    @SerializedName("name")
    @ExcludeSerialize
    private final String name;

    @SerializedName("switchOff")
    @ExcludeSerialize
    private final List<String> switchOff;

    @SerializedName("switchOn")
    @ExcludeSerialize
    private final List<String> switchOn;

    @SerializedName("tooltip")
    @ExcludeSerialize
    private final String tooltip;

    @SerializedName("values")
    @ExcludeSerialize
    private final List<FieldValue> values;

    @SerializedName("version")
    private final Integer version;

    /* JADX INFO: compiled from: ConsentTemplate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ConsentTemplate> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConsentTemplate createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            Consent consentCreateFromParcel = parcel.readInt() == 0 ? null : Consent.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string6 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(FieldValue.CREATOR.createFromParcel(parcel));
                }
            }
            return new ConsentTemplate(consentCreateFromParcel, string, string2, string3, string4, string5, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, string6, arrayList, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConsentTemplate[] newArray(int i11) {
            return new ConsentTemplate[i11];
        }
    }

    public ConsentTemplate(Consent consent, String str, String str2, String str3, String str4, String str5, List<String> list, List<String> list2, String str6, List<FieldValue> list3, Integer num, Boolean bool) {
        this.currentConsent = consent;
        this.defaultValue = str;
        this.description = str2;
        this.groupId = str3;
        this.id = str4;
        this.name = str5;
        this.switchOff = list;
        this.switchOn = list2;
        this.tooltip = str6;
        this.values = list3;
        this.version = num;
        this.blockedForChange = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConsentTemplate copy$default(ConsentTemplate consentTemplate, Consent consent, String str, String str2, String str3, String str4, String str5, List list, List list2, String str6, List list3, Integer num, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            consent = consentTemplate.currentConsent;
        }
        if ((i11 & 2) != 0) {
            str = consentTemplate.defaultValue;
        }
        if ((i11 & 4) != 0) {
            str2 = consentTemplate.description;
        }
        if ((i11 & 8) != 0) {
            str3 = consentTemplate.groupId;
        }
        if ((i11 & 16) != 0) {
            str4 = consentTemplate.id;
        }
        if ((i11 & 32) != 0) {
            str5 = consentTemplate.name;
        }
        if ((i11 & 64) != 0) {
            list = consentTemplate.switchOff;
        }
        if ((i11 & 128) != 0) {
            list2 = consentTemplate.switchOn;
        }
        if ((i11 & 256) != 0) {
            str6 = consentTemplate.tooltip;
        }
        if ((i11 & 512) != 0) {
            list3 = consentTemplate.values;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            num = consentTemplate.version;
        }
        if ((i11 & 2048) != 0) {
            bool = consentTemplate.blockedForChange;
        }
        Integer num2 = num;
        Boolean bool2 = bool;
        String str7 = str6;
        List list4 = list3;
        List list5 = list;
        List list6 = list2;
        String str8 = str4;
        String str9 = str5;
        return consentTemplate.copy(consent, str, str2, str3, str8, str9, list5, list6, str7, list4, num2, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Consent getCurrentConsent() {
        return this.currentConsent;
    }

    public final List<FieldValue> component10() {
        return this.values;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getBlockedForChange() {
        return this.blockedForChange;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDefaultValue() {
        return this.defaultValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<String> component7() {
        return this.switchOff;
    }

    public final List<String> component8() {
        return this.switchOn;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTooltip() {
        return this.tooltip;
    }

    public final ConsentTemplate copy(Consent currentConsent, String defaultValue, String description, String groupId, String id2, String name, List<String> switchOff, List<String> switchOn, String tooltip, List<FieldValue> values, Integer version, Boolean blockedForChange) {
        return new ConsentTemplate(currentConsent, defaultValue, description, groupId, id2, name, switchOff, switchOn, tooltip, values, version, blockedForChange);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentTemplate)) {
            return false;
        }
        ConsentTemplate consentTemplate = (ConsentTemplate) other;
        return s.e(this.currentConsent, consentTemplate.currentConsent) && s.e(this.defaultValue, consentTemplate.defaultValue) && s.e(this.description, consentTemplate.description) && s.e(this.groupId, consentTemplate.groupId) && s.e(this.id, consentTemplate.id) && s.e(this.name, consentTemplate.name) && s.e(this.switchOff, consentTemplate.switchOff) && s.e(this.switchOn, consentTemplate.switchOn) && s.e(this.tooltip, consentTemplate.tooltip) && s.e(this.values, consentTemplate.values) && s.e(this.version, consentTemplate.version) && s.e(this.blockedForChange, consentTemplate.blockedForChange);
    }

    public final Boolean getBlockedForChange() {
        return this.blockedForChange;
    }

    public final Consent getCurrentConsent() {
        return this.currentConsent;
    }

    public final String getDefaultValue() {
        return this.defaultValue;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getSwitchOff() {
        return this.switchOff;
    }

    public final List<String> getSwitchOn() {
        return this.switchOn;
    }

    public final String getTooltip() {
        return this.tooltip;
    }

    public final List<FieldValue> getValues() {
        return this.values;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public int hashCode() {
        Consent consent = this.currentConsent;
        int iHashCode = (consent == null ? 0 : consent.hashCode()) * 31;
        String str = this.defaultValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.groupId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.id;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.switchOff;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.switchOn;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str6 = this.tooltip;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<FieldValue> list3 = this.values;
        int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.version;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.blockedForChange;
        return iHashCode11 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setCurrentConsent(Consent consent) {
        this.currentConsent = consent;
    }

    public String toString() {
        return "ConsentTemplate(currentConsent=" + this.currentConsent + ", defaultValue=" + this.defaultValue + ", description=" + this.description + ", groupId=" + this.groupId + ", id=" + this.id + ", name=" + this.name + ", switchOff=" + this.switchOff + ", switchOn=" + this.switchOn + ", tooltip=" + this.tooltip + ", values=" + this.values + ", version=" + this.version + ", blockedForChange=" + this.blockedForChange + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Consent consent = this.currentConsent;
        if (consent == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            consent.writeToParcel(dest, flags);
        }
        dest.writeString(this.defaultValue);
        dest.writeString(this.description);
        dest.writeString(this.groupId);
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeStringList(this.switchOff);
        dest.writeStringList(this.switchOn);
        dest.writeString(this.tooltip);
        List<FieldValue> list = this.values;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<FieldValue> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Integer num = this.version;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.blockedForChange;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public /* synthetic */ ConsentTemplate(Consent consent, String str, String str2, String str3, String str4, String str5, List list, List list2, String str6, List list3, Integer num, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(consent, str, str2, str3, str4, str5, list, list2, str6, list3, num, (i11 & 2048) != 0 ? Boolean.FALSE : bool);
    }
}
