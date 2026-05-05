package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ActivatedOffersResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001b¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010#J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010#J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010#J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010#J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010#J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010#J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010#J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010#J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010#J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010#J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010#J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010#J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010#J\u0080\u0002\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b9\u0010#J\u0010\u0010:\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b:\u0010!J\u001a\u0010>\u001a\u00020=2\b\u0010<\u001a\u0004\u0018\u00010;HÖ\u0003¢\u0006\u0004\b>\u0010?R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010@\u001a\u0004\bB\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010@\u001a\u0004\bC\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010@\u001a\u0004\bD\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010@\u001a\u0004\bE\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010@\u001a\u0004\bF\u0010#R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010@\u001a\u0004\bG\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010@\u001a\u0004\bH\u0010#R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010@\u001a\u0004\bI\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010@\u001a\u0004\bJ\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010@\u001a\u0004\bK\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010@\u001a\u0004\bL\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bM\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010@\u001a\u0004\bN\u0010#R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010@\u001a\u0004\bO\u0010#R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010@\u001a\u0004\bP\u0010#R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010@\u001a\u0004\bQ\u0010#R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010@\u001a\u0004\bR\u0010#R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010@\u001a\u0004\bS\u0010#R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010@\u001a\u0004\bT\u0010#¨\u0006U"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/ActivatedOffer;", "Landroid/os/Parcelable;", "", "id", "type", "url", OTUXParamsKeys.OT_UX_TITLE, "productID", "promotionID", "priceExampleText", OTUXParamsKeys.OT_UX_DESCRIPTION, "descButtonUrl", "buttonText", "actieVoorwaarden", "oldPrice", "newPrice", "leafletPrice", "priceType", "activateUntil", "validUntil", "status", "image", "thumbnail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/user/ActivatedOffer;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getType", "getUrl", "getTitle", "getProductID", "getPromotionID", "getPriceExampleText", "getDescription", "getDescButtonUrl", "getButtonText", "getActieVoorwaarden", "getOldPrice", "getNewPrice", "getLeafletPrice", "getPriceType", "getActivateUntil", "getValidUntil", "getStatus", "getImage", "getThumbnail", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ActivatedOffer implements Parcelable {
    public static final Parcelable.Creator<ActivatedOffer> CREATOR = new Creator();

    @SerializedName("actieVoorwaarden")
    private final String actieVoorwaarden;

    @SerializedName("activateUntil")
    private final String activateUntil;

    @SerializedName("buttonText")
    private final String buttonText;

    @SerializedName("descButtonUrl")
    private final String descButtonUrl;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("id")
    private final String id;

    @SerializedName("image")
    private final String image;

    @SerializedName("leafletPrice")
    private final String leafletPrice;

    @SerializedName("newPrice")
    private final String newPrice;

    @SerializedName("oldPrice")
    private final String oldPrice;

    @SerializedName("priceExampleText")
    private final String priceExampleText;

    @SerializedName("priceType")
    private final String priceType;

    @SerializedName("productID")
    private final String productID;

    @SerializedName("promotionID")
    private final String promotionID;

    @SerializedName("status")
    private final String status;

    @SerializedName("thumbnail")
    private final String thumbnail;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    @SerializedName("type")
    private final String type;

    @SerializedName("url")
    private final String url;

    @SerializedName("validUntil")
    private final String validUntil;

    /* JADX INFO: compiled from: ActivatedOffersResponse.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ActivatedOffer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ActivatedOffer createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ActivatedOffer(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ActivatedOffer[] newArray(int i11) {
            return new ActivatedOffer[i11];
        }
    }

    public ActivatedOffer() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public static /* synthetic */ ActivatedOffer copy$default(ActivatedOffer activatedOffer, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, int i11, Object obj) {
        String str21;
        String str22;
        String str23 = (i11 & 1) != 0 ? activatedOffer.id : str;
        String str24 = (i11 & 2) != 0 ? activatedOffer.type : str2;
        String str25 = (i11 & 4) != 0 ? activatedOffer.url : str3;
        String str26 = (i11 & 8) != 0 ? activatedOffer.title : str4;
        String str27 = (i11 & 16) != 0 ? activatedOffer.productID : str5;
        String str28 = (i11 & 32) != 0 ? activatedOffer.promotionID : str6;
        String str29 = (i11 & 64) != 0 ? activatedOffer.priceExampleText : str7;
        String str30 = (i11 & 128) != 0 ? activatedOffer.description : str8;
        String str31 = (i11 & 256) != 0 ? activatedOffer.descButtonUrl : str9;
        String str32 = (i11 & 512) != 0 ? activatedOffer.buttonText : str10;
        String str33 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? activatedOffer.actieVoorwaarden : str11;
        String str34 = (i11 & 2048) != 0 ? activatedOffer.oldPrice : str12;
        String str35 = (i11 & 4096) != 0 ? activatedOffer.newPrice : str13;
        String str36 = (i11 & 8192) != 0 ? activatedOffer.leafletPrice : str14;
        String str37 = str23;
        String str38 = (i11 & 16384) != 0 ? activatedOffer.priceType : str15;
        String str39 = (i11 & 32768) != 0 ? activatedOffer.activateUntil : str16;
        String str40 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? activatedOffer.validUntil : str17;
        String str41 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? activatedOffer.status : str18;
        String str42 = (i11 & 262144) != 0 ? activatedOffer.image : str19;
        if ((i11 & 524288) != 0) {
            str22 = str42;
            str21 = activatedOffer.thumbnail;
        } else {
            str21 = str20;
            str22 = str42;
        }
        return activatedOffer.copy(str37, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str38, str39, str40, str41, str22, str21);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getActieVoorwaarden() {
        return this.actieVoorwaarden;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOldPrice() {
        return this.oldPrice;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNewPrice() {
        return this.newPrice;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLeafletPrice() {
        return this.leafletPrice;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPriceType() {
        return this.priceType;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getActivateUntil() {
        return this.activateUntil;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getValidUntil() {
        return this.validUntil;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductID() {
        return this.productID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPromotionID() {
        return this.promotionID;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPriceExampleText() {
        return this.priceExampleText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDescButtonUrl() {
        return this.descButtonUrl;
    }

    public final ActivatedOffer copy(String id2, String type, String url, String title, String productID, String promotionID, String priceExampleText, String description, String descButtonUrl, String buttonText, String actieVoorwaarden, String oldPrice, String newPrice, String leafletPrice, String priceType, String activateUntil, String validUntil, String status, String image, String thumbnail) {
        return new ActivatedOffer(id2, type, url, title, productID, promotionID, priceExampleText, description, descButtonUrl, buttonText, actieVoorwaarden, oldPrice, newPrice, leafletPrice, priceType, activateUntil, validUntil, status, image, thumbnail);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivatedOffer)) {
            return false;
        }
        ActivatedOffer activatedOffer = (ActivatedOffer) other;
        return s.e(this.id, activatedOffer.id) && s.e(this.type, activatedOffer.type) && s.e(this.url, activatedOffer.url) && s.e(this.title, activatedOffer.title) && s.e(this.productID, activatedOffer.productID) && s.e(this.promotionID, activatedOffer.promotionID) && s.e(this.priceExampleText, activatedOffer.priceExampleText) && s.e(this.description, activatedOffer.description) && s.e(this.descButtonUrl, activatedOffer.descButtonUrl) && s.e(this.buttonText, activatedOffer.buttonText) && s.e(this.actieVoorwaarden, activatedOffer.actieVoorwaarden) && s.e(this.oldPrice, activatedOffer.oldPrice) && s.e(this.newPrice, activatedOffer.newPrice) && s.e(this.leafletPrice, activatedOffer.leafletPrice) && s.e(this.priceType, activatedOffer.priceType) && s.e(this.activateUntil, activatedOffer.activateUntil) && s.e(this.validUntil, activatedOffer.validUntil) && s.e(this.status, activatedOffer.status) && s.e(this.image, activatedOffer.image) && s.e(this.thumbnail, activatedOffer.thumbnail);
    }

    public final String getActieVoorwaarden() {
        return this.actieVoorwaarden;
    }

    public final String getActivateUntil() {
        return this.activateUntil;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDescButtonUrl() {
        return this.descButtonUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getLeafletPrice() {
        return this.leafletPrice;
    }

    public final String getNewPrice() {
        return this.newPrice;
    }

    public final String getOldPrice() {
        return this.oldPrice;
    }

    public final String getPriceExampleText() {
        return this.priceExampleText;
    }

    public final String getPriceType() {
        return this.priceType;
    }

    public final String getProductID() {
        return this.productID;
    }

    public final String getPromotionID() {
        return this.promotionID;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getValidUntil() {
        return this.validUntil;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.productID;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.promotionID;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.priceExampleText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.description;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.descButtonUrl;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.buttonText;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.actieVoorwaarden;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.oldPrice;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.newPrice;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.leafletPrice;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.priceType;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.activateUntil;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.validUntil;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.status;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.image;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.thumbnail;
        return iHashCode19 + (str20 != null ? str20.hashCode() : 0);
    }

    public String toString() {
        return "ActivatedOffer(id=" + this.id + ", type=" + this.type + ", url=" + this.url + ", title=" + this.title + ", productID=" + this.productID + ", promotionID=" + this.promotionID + ", priceExampleText=" + this.priceExampleText + ", description=" + this.description + ", descButtonUrl=" + this.descButtonUrl + ", buttonText=" + this.buttonText + ", actieVoorwaarden=" + this.actieVoorwaarden + ", oldPrice=" + this.oldPrice + ", newPrice=" + this.newPrice + ", leafletPrice=" + this.leafletPrice + ", priceType=" + this.priceType + ", activateUntil=" + this.activateUntil + ", validUntil=" + this.validUntil + ", status=" + this.status + ", image=" + this.image + ", thumbnail=" + this.thumbnail + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.type);
        dest.writeString(this.url);
        dest.writeString(this.title);
        dest.writeString(this.productID);
        dest.writeString(this.promotionID);
        dest.writeString(this.priceExampleText);
        dest.writeString(this.description);
        dest.writeString(this.descButtonUrl);
        dest.writeString(this.buttonText);
        dest.writeString(this.actieVoorwaarden);
        dest.writeString(this.oldPrice);
        dest.writeString(this.newPrice);
        dest.writeString(this.leafletPrice);
        dest.writeString(this.priceType);
        dest.writeString(this.activateUntil);
        dest.writeString(this.validUntil);
        dest.writeString(this.status);
        dest.writeString(this.image);
        dest.writeString(this.thumbnail);
    }

    public ActivatedOffer(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20) {
        this.id = str;
        this.type = str2;
        this.url = str3;
        this.title = str4;
        this.productID = str5;
        this.promotionID = str6;
        this.priceExampleText = str7;
        this.description = str8;
        this.descButtonUrl = str9;
        this.buttonText = str10;
        this.actieVoorwaarden = str11;
        this.oldPrice = str12;
        this.newPrice = str13;
        this.leafletPrice = str14;
        this.priceType = str15;
        this.activateUntil = str16;
        this.validUntil = str17;
        this.status = str18;
        this.image = str19;
        this.thumbnail = str20;
    }

    public /* synthetic */ ActivatedOffer(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? null : str8, (i11 & 256) != 0 ? null : str9, (i11 & 512) != 0 ? null : str10, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str11, (i11 & 2048) != 0 ? null : str12, (i11 & 4096) != 0 ? null : str13, (i11 & 8192) != 0 ? null : str14, (i11 & 16384) != 0 ? null : str15, (i11 & 32768) != 0 ? null : str16, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : str17, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : str18, (i11 & 262144) != 0 ? null : str19, (i11 & 524288) != 0 ? null : str20);
    }
}
