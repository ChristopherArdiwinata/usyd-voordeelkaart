package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.order.delivery.MediaWs;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ReviewTrait.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J0\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u0013¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/ReviewTraitValue;", "Landroid/os/Parcelable;", "", "code", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/MediaWs;", "media", "name", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/MediaWs;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/MediaWs;", "component3", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/MediaWs;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/product/ReviewTraitValue;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/MediaWs;", "getMedia", "getName", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ReviewTraitValue implements Parcelable {
    public static final Parcelable.Creator<ReviewTraitValue> CREATOR = new Creator();

    @SerializedName("code")
    private final String code;

    @SerializedName("media")
    private final MediaWs media;

    @SerializedName("name")
    private final String name;

    /* JADX INFO: compiled from: ReviewTrait.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ReviewTraitValue> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ReviewTraitValue createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ReviewTraitValue(parcel.readString(), parcel.readInt() == 0 ? null : MediaWs.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ReviewTraitValue[] newArray(int i11) {
            return new ReviewTraitValue[i11];
        }
    }

    public ReviewTraitValue(String code, MediaWs mediaWs, String name) {
        s.i(code, "code");
        s.i(name, "name");
        this.code = code;
        this.media = mediaWs;
        this.name = name;
    }

    public static /* synthetic */ ReviewTraitValue copy$default(ReviewTraitValue reviewTraitValue, String str, MediaWs mediaWs, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = reviewTraitValue.code;
        }
        if ((i11 & 2) != 0) {
            mediaWs = reviewTraitValue.media;
        }
        if ((i11 & 4) != 0) {
            str2 = reviewTraitValue.name;
        }
        return reviewTraitValue.copy(str, mediaWs, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediaWs getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final ReviewTraitValue copy(String code, MediaWs media, String name) {
        s.i(code, "code");
        s.i(name, "name");
        return new ReviewTraitValue(code, media, name);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewTraitValue)) {
            return false;
        }
        ReviewTraitValue reviewTraitValue = (ReviewTraitValue) other;
        return s.e(this.code, reviewTraitValue.code) && s.e(this.media, reviewTraitValue.media) && s.e(this.name, reviewTraitValue.name);
    }

    public final String getCode() {
        return this.code;
    }

    public final MediaWs getMedia() {
        return this.media;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        MediaWs mediaWs = this.media;
        return ((iHashCode + (mediaWs == null ? 0 : mediaWs.hashCode())) * 31) + this.name.hashCode();
    }

    public String toString() {
        return "ReviewTraitValue(code=" + this.code + ", media=" + this.media + ", name=" + this.name + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        MediaWs mediaWs = this.media;
        if (mediaWs == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mediaWs.writeToParcel(dest, flags);
        }
        dest.writeString(this.name);
    }
}
