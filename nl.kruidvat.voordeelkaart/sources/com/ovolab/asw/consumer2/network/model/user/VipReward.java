package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.Price;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: VipReward.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001aJ|\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u001aJ\u0010\u0010(\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b(\u0010\u0018J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b2\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b3\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00104\u001a\u0004\b5\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b6\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b7\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b8\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b9\u0010\u001a¨\u0006:"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/VipReward;", "Landroid/os/Parcelable;", "", "brandName", "code", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "vipRewardImage", "name", "Lcom/ovolab/asw/consumer2/network/model/Price;", "price", "rewardCode", "size", "text", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component4", "component5", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/user/VipReward;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBrandName", "getCode", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getVipRewardImage", "getName", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getPrice", "getRewardCode", "getSize", "getText", "getType", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class VipReward implements Parcelable {
    public static final Parcelable.Creator<VipReward> CREATOR = new Creator();
    private final String brandName;
    private final String code;
    private final String name;

    @SerializedName("price")
    private final Price price;
    private final String rewardCode;
    private final String size;
    private final String text;
    private final String type;

    @SerializedName("image")
    private final ImageResource vipRewardImage;

    /* JADX INFO: compiled from: VipReward.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<VipReward> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VipReward createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new VipReward(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VipReward[] newArray(int i11) {
            return new VipReward[i11];
        }
    }

    public VipReward() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ VipReward copy$default(VipReward vipReward, String str, String str2, ImageResource imageResource, String str3, Price price, String str4, String str5, String str6, String str7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = vipReward.brandName;
        }
        if ((i11 & 2) != 0) {
            str2 = vipReward.code;
        }
        if ((i11 & 4) != 0) {
            imageResource = vipReward.vipRewardImage;
        }
        if ((i11 & 8) != 0) {
            str3 = vipReward.name;
        }
        if ((i11 & 16) != 0) {
            price = vipReward.price;
        }
        if ((i11 & 32) != 0) {
            str4 = vipReward.rewardCode;
        }
        if ((i11 & 64) != 0) {
            str5 = vipReward.size;
        }
        if ((i11 & 128) != 0) {
            str6 = vipReward.text;
        }
        if ((i11 & 256) != 0) {
            str7 = vipReward.type;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        Price price2 = price;
        ImageResource imageResource2 = imageResource;
        return vipReward.copy(str, str2, imageResource2, str3, price2, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrandName() {
        return this.brandName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ImageResource getVipRewardImage() {
        return this.vipRewardImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRewardCode() {
        return this.rewardCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final VipReward copy(String brandName, String code, ImageResource vipRewardImage, String name, Price price, String rewardCode, String size, String text, String type) {
        return new VipReward(brandName, code, vipRewardImage, name, price, rewardCode, size, text, type);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipReward)) {
            return false;
        }
        VipReward vipReward = (VipReward) other;
        return s.e(this.brandName, vipReward.brandName) && s.e(this.code, vipReward.code) && s.e(this.vipRewardImage, vipReward.vipRewardImage) && s.e(this.name, vipReward.name) && s.e(this.price, vipReward.price) && s.e(this.rewardCode, vipReward.rewardCode) && s.e(this.size, vipReward.size) && s.e(this.text, vipReward.text) && s.e(this.type, vipReward.type);
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getName() {
        return this.name;
    }

    public final Price getPrice() {
        return this.price;
    }

    public final String getRewardCode() {
        return this.rewardCode;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public final ImageResource getVipRewardImage() {
        return this.vipRewardImage;
    }

    public int hashCode() {
        String str = this.brandName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.code;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageResource imageResource = this.vipRewardImage;
        int iHashCode3 = (iHashCode2 + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Price price = this.price;
        int iHashCode5 = (iHashCode4 + (price == null ? 0 : price.hashCode())) * 31;
        String str4 = this.rewardCode;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.size;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.text;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.type;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "VipReward(brandName=" + this.brandName + ", code=" + this.code + ", vipRewardImage=" + this.vipRewardImage + ", name=" + this.name + ", price=" + this.price + ", rewardCode=" + this.rewardCode + ", size=" + this.size + ", text=" + this.text + ", type=" + this.type + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.brandName);
        dest.writeString(this.code);
        ImageResource imageResource = this.vipRewardImage;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        dest.writeString(this.name);
        Price price = this.price;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        dest.writeString(this.rewardCode);
        dest.writeString(this.size);
        dest.writeString(this.text);
        dest.writeString(this.type);
    }

    public VipReward(String str, String str2, ImageResource imageResource, String str3, Price price, String str4, String str5, String str6, String str7) {
        this.brandName = str;
        this.code = str2;
        this.vipRewardImage = imageResource;
        this.name = str3;
        this.price = price;
        this.rewardCode = str4;
        this.size = str5;
        this.text = str6;
        this.type = str7;
    }

    public /* synthetic */ VipReward(String str, String str2, ImageResource imageResource, String str3, Price price, String str4, String str5, String str6, String str7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : imageResource, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : price, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7);
    }
}
