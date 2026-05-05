package com.ovolab.asw.consumer2.network.model.page;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ComponentsBanner.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0015¨\u0006+"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/BannerComponent;", "Landroid/os/Parcelable;", "", "uid", "name", "slideTitle", "Lcom/ovolab/asw/consumer2/network/model/page/Banner;", "banner", "urlLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/page/Banner;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/page/Banner;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/page/Banner;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/BannerComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUid", "getName", "getSlideTitle", "Lcom/ovolab/asw/consumer2/network/model/page/Banner;", "getBanner", "getUrlLink", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BannerComponent implements Parcelable {
    public static final Parcelable.Creator<BannerComponent> CREATOR = new Creator();

    @SerializedName("banner")
    private final Banner banner;

    @SerializedName("name")
    private final String name;

    @SerializedName("slideTitle")
    private final String slideTitle;

    @SerializedName("uid")
    private final String uid;

    @SerializedName("urlLink")
    private final String urlLink;

    /* JADX INFO: compiled from: ComponentsBanner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<BannerComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BannerComponent createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new BannerComponent(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Banner.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BannerComponent[] newArray(int i11) {
            return new BannerComponent[i11];
        }
    }

    public BannerComponent(String str, String name, String str2, Banner banner, String str3) {
        s.i(name, "name");
        this.uid = str;
        this.name = name;
        this.slideTitle = str2;
        this.banner = banner;
        this.urlLink = str3;
    }

    public static /* synthetic */ BannerComponent copy$default(BannerComponent bannerComponent, String str, String str2, String str3, Banner banner, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bannerComponent.uid;
        }
        if ((i11 & 2) != 0) {
            str2 = bannerComponent.name;
        }
        if ((i11 & 4) != 0) {
            str3 = bannerComponent.slideTitle;
        }
        if ((i11 & 8) != 0) {
            banner = bannerComponent.banner;
        }
        if ((i11 & 16) != 0) {
            str4 = bannerComponent.urlLink;
        }
        String str5 = str4;
        String str6 = str3;
        return bannerComponent.copy(str, str2, str6, banner, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSlideTitle() {
        return this.slideTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Banner getBanner() {
        return this.banner;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    public final BannerComponent copy(String uid, String name, String slideTitle, Banner banner, String urlLink) {
        s.i(name, "name");
        return new BannerComponent(uid, name, slideTitle, banner, urlLink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerComponent)) {
            return false;
        }
        BannerComponent bannerComponent = (BannerComponent) other;
        return s.e(this.uid, bannerComponent.uid) && s.e(this.name, bannerComponent.name) && s.e(this.slideTitle, bannerComponent.slideTitle) && s.e(this.banner, bannerComponent.banner) && s.e(this.urlLink, bannerComponent.urlLink);
    }

    public final Banner getBanner() {
        return this.banner;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSlideTitle() {
        return this.slideTitle;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUrlLink() {
        return this.urlLink;
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.name.hashCode()) * 31;
        String str2 = this.slideTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Banner banner = this.banner;
        int iHashCode3 = (iHashCode2 + (banner == null ? 0 : banner.hashCode())) * 31;
        String str3 = this.urlLink;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "BannerComponent(uid=" + this.uid + ", name=" + this.name + ", slideTitle=" + this.slideTitle + ", banner=" + this.banner + ", urlLink=" + this.urlLink + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.uid);
        dest.writeString(this.name);
        dest.writeString(this.slideTitle);
        Banner banner = this.banner;
        if (banner == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            banner.writeToParcel(dest, flags);
        }
        dest.writeString(this.urlLink);
    }
}
