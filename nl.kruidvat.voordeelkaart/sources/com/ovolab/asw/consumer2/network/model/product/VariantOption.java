package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.Price;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Product.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0002\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020#¢\u0006\u0004\b(\u0010)J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b.\u0010-J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b/\u0010-J\u0012\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b0\u0010-J\u0012\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b3\u00102J\u0018\u00104\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010+J\u0012\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b7\u00106J\u0012\u00108\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b8\u00106J\u0012\u00109\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b;\u00106J\u0012\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b>\u0010-J\u0012\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b?\u0010-J\u0012\u0010@\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0018\u0010B\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bB\u0010+J\u0012\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bC\u0010-J\u0018\u0010D\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010+J\u0098\u0002\u0010E\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\bG\u0010-J\u0010\u0010H\u001a\u00020#HÖ\u0001¢\u0006\u0004\bH\u0010)J\u001a\u0010K\u001a\u00020\u000f2\b\u0010J\u001a\u0004\u0018\u00010IHÖ\u0003¢\u0006\u0004\bK\u0010LR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010M\u001a\u0004\bN\u0010+R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010O\u001a\u0004\bP\u0010-R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010O\u001a\u0004\bQ\u0010-R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010O\u001a\u0004\bR\u0010-R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010O\u001a\u0004\bS\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010T\u001a\u0004\bU\u00102R\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010T\u001a\u0004\bV\u00102R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010M\u001a\u0004\bW\u0010+R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010X\u001a\u0004\bY\u00106R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010X\u001a\u0004\bZ\u00106R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010X\u001a\u0004\b[\u00106R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\\\u001a\u0004\b]\u0010:R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010X\u001a\u0004\b^\u00106R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010_\u001a\u0004\b`\u0010=R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010O\u001a\u0004\ba\u0010-R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010O\u001a\u0004\bb\u0010-R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010c\u001a\u0004\bd\u0010AR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010M\u001a\u0004\be\u0010+R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010O\u001a\u0004\bf\u0010-R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010M\u001a\u0004\bg\u0010+¨\u0006h"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Classification;", "classifications", "", "code", "contentUnitPrice", "displayUnit", "ean", "Lcom/ovolab/asw/consumer2/network/model/Price;", "priceData", "pricePerUnit", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "promotions", "", "purchasable", "rrpEnabled", "showPricePerUnit", "Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "stock", "superstockEnabled", "topPromotion", "url", "mdPromotionRoundelValue", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "thumbnailImage", "Lcom/ovolab/asw/consumer2/network/model/product/VariantOptionQualifier;", "variantOptionQualifiers", "memberPercentageDiscountValue", "otherPrices", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/Stock;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component7", "component8", "component9", "()Ljava/lang/Boolean;", "component10", "component11", "component12", "()Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "component13", "component14", "()Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "component15", "component16", "component17", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component18", "component19", "component20", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/Stock;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getClassifications", "Ljava/lang/String;", "getCode", "getContentUnitPrice", "getDisplayUnit", "getEan", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getPriceData", "getPricePerUnit", "getPromotions", "Ljava/lang/Boolean;", "getPurchasable", "getRrpEnabled", "getShowPricePerUnit", "Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "getStock", "getSuperstockEnabled", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "getTopPromotion", "getUrl", "getMdPromotionRoundelValue", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getThumbnailImage", "getVariantOptionQualifiers", "getMemberPercentageDiscountValue", "getOtherPrices", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class VariantOption implements Parcelable {
    public static final Parcelable.Creator<VariantOption> CREATOR = new Creator();

    @SerializedName("classifications")
    private final List<Classification> classifications;

    @SerializedName("code")
    private final String code;

    @SerializedName("contentUnitPrice")
    private final String contentUnitPrice;

    @SerializedName("displayUnit")
    private final String displayUnit;

    @SerializedName("ean")
    private final String ean;

    @SerializedName("mdPromotionRoundelValue")
    private final String mdPromotionRoundelValue;

    @SerializedName("memberPercentageDiscountValue")
    private final String memberPercentageDiscountValue;

    @SerializedName("otherPrices")
    private final List<Price> otherPrices;

    @SerializedName("priceData")
    private final Price priceData;

    @SerializedName("pricePerUnit")
    private final Price pricePerUnit;

    @SerializedName("promotions")
    private final List<TopPromotion> promotions;

    @SerializedName("purchasable")
    private final Boolean purchasable;

    @SerializedName("rrpEnabled")
    private final Boolean rrpEnabled;

    @SerializedName("showPricePerUnit")
    private final Boolean showPricePerUnit;

    @SerializedName("stock")
    private final Stock stock;

    @SerializedName("superstockEnabled")
    private final Boolean superstockEnabled;

    @SerializedName("thumbnailImage")
    private final ImageResource thumbnailImage;

    @SerializedName("topPromotion")
    private final TopPromotion topPromotion;

    @SerializedName("url")
    private final String url;

    @SerializedName("variantOptionQualifiers")
    private final List<VariantOptionQualifier> variantOptionQualifiers;

    /* JADX INFO: compiled from: Product.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<VariantOption> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VariantOption createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            s.i(parcel, "parcel");
            ArrayList arrayList4 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList5.add(Classification.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList5;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Price priceCreateFromParcel = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            Price priceCreateFromParcel2 = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList6.add(TopPromotion.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList6;
            }
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf3 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Stock stockCreateFromParcel = parcel.readInt() == 0 ? null : Stock.CREATOR.createFromParcel(parcel);
            Boolean boolValueOf4 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            TopPromotion topPromotionCreateFromParcel = parcel.readInt() == 0 ? null : TopPromotion.CREATOR.createFromParcel(parcel);
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            ImageResource imageResourceCreateFromParcel = parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i15 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList7.add(VariantOptionQualifier.CREATOR.createFromParcel(parcel));
                }
                arrayList3 = arrayList7;
            }
            String string7 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i17 = parcel.readInt();
                arrayList4 = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList4.add(Price.CREATOR.createFromParcel(parcel));
                }
            }
            return new VariantOption(arrayList, string, string2, string3, string4, priceCreateFromParcel, priceCreateFromParcel2, arrayList2, boolValueOf, boolValueOf2, boolValueOf3, stockCreateFromParcel, boolValueOf4, topPromotionCreateFromParcel, string5, string6, imageResourceCreateFromParcel, arrayList3, string7, arrayList4);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VariantOption[] newArray(int i11) {
            return new VariantOption[i11];
        }
    }

    public VariantOption() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VariantOption copy$default(VariantOption variantOption, List list, String str, String str2, String str3, String str4, Price price, Price price2, List list2, Boolean bool, Boolean bool2, Boolean bool3, Stock stock, Boolean bool4, TopPromotion topPromotion, String str5, String str6, ImageResource imageResource, List list3, String str7, List list4, int i11, Object obj) {
        List list5;
        String str8;
        List list6 = (i11 & 1) != 0 ? variantOption.classifications : list;
        String str9 = (i11 & 2) != 0 ? variantOption.code : str;
        String str10 = (i11 & 4) != 0 ? variantOption.contentUnitPrice : str2;
        String str11 = (i11 & 8) != 0 ? variantOption.displayUnit : str3;
        String str12 = (i11 & 16) != 0 ? variantOption.ean : str4;
        Price price3 = (i11 & 32) != 0 ? variantOption.priceData : price;
        Price price4 = (i11 & 64) != 0 ? variantOption.pricePerUnit : price2;
        List list7 = (i11 & 128) != 0 ? variantOption.promotions : list2;
        Boolean bool5 = (i11 & 256) != 0 ? variantOption.purchasable : bool;
        Boolean bool6 = (i11 & 512) != 0 ? variantOption.rrpEnabled : bool2;
        Boolean bool7 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? variantOption.showPricePerUnit : bool3;
        Stock stock2 = (i11 & 2048) != 0 ? variantOption.stock : stock;
        Boolean bool8 = (i11 & 4096) != 0 ? variantOption.superstockEnabled : bool4;
        TopPromotion topPromotion2 = (i11 & 8192) != 0 ? variantOption.topPromotion : topPromotion;
        List list8 = list6;
        String str13 = (i11 & 16384) != 0 ? variantOption.url : str5;
        String str14 = (i11 & 32768) != 0 ? variantOption.mdPromotionRoundelValue : str6;
        ImageResource imageResource2 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? variantOption.thumbnailImage : imageResource;
        List list9 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? variantOption.variantOptionQualifiers : list3;
        String str15 = (i11 & 262144) != 0 ? variantOption.memberPercentageDiscountValue : str7;
        if ((i11 & 524288) != 0) {
            str8 = str15;
            list5 = variantOption.otherPrices;
        } else {
            list5 = list4;
            str8 = str15;
        }
        return variantOption.copy(list8, str9, str10, str11, str12, price3, price4, list7, bool5, bool6, bool7, stock2, bool8, topPromotion2, str13, str14, imageResource2, list9, str8, list5);
    }

    public final List<Classification> component1() {
        return this.classifications;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getRrpEnabled() {
        return this.rrpEnabled;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getShowPricePerUnit() {
        return this.showPricePerUnit;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Stock getStock() {
        return this.stock;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getSuperstockEnabled() {
        return this.superstockEnabled;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TopPromotion getTopPromotion() {
        return this.topPromotion;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMdPromotionRoundelValue() {
        return this.mdPromotionRoundelValue;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ImageResource getThumbnailImage() {
        return this.thumbnailImage;
    }

    public final List<VariantOptionQualifier> component18() {
        return this.variantOptionQualifiers;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getMemberPercentageDiscountValue() {
        return this.memberPercentageDiscountValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final List<Price> component20() {
        return this.otherPrices;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentUnitPrice() {
        return this.contentUnitPrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayUnit() {
        return this.displayUnit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEan() {
        return this.ean;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Price getPriceData() {
        return this.priceData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Price getPricePerUnit() {
        return this.pricePerUnit;
    }

    public final List<TopPromotion> component8() {
        return this.promotions;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getPurchasable() {
        return this.purchasable;
    }

    public final VariantOption copy(List<Classification> classifications, String code, String contentUnitPrice, String displayUnit, String ean, Price priceData, Price pricePerUnit, List<TopPromotion> promotions, Boolean purchasable, Boolean rrpEnabled, Boolean showPricePerUnit, Stock stock, Boolean superstockEnabled, TopPromotion topPromotion, String url, String mdPromotionRoundelValue, ImageResource thumbnailImage, List<VariantOptionQualifier> variantOptionQualifiers, String memberPercentageDiscountValue, List<Price> otherPrices) {
        return new VariantOption(classifications, code, contentUnitPrice, displayUnit, ean, priceData, pricePerUnit, promotions, purchasable, rrpEnabled, showPricePerUnit, stock, superstockEnabled, topPromotion, url, mdPromotionRoundelValue, thumbnailImage, variantOptionQualifiers, memberPercentageDiscountValue, otherPrices);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VariantOption)) {
            return false;
        }
        VariantOption variantOption = (VariantOption) other;
        return s.e(this.classifications, variantOption.classifications) && s.e(this.code, variantOption.code) && s.e(this.contentUnitPrice, variantOption.contentUnitPrice) && s.e(this.displayUnit, variantOption.displayUnit) && s.e(this.ean, variantOption.ean) && s.e(this.priceData, variantOption.priceData) && s.e(this.pricePerUnit, variantOption.pricePerUnit) && s.e(this.promotions, variantOption.promotions) && s.e(this.purchasable, variantOption.purchasable) && s.e(this.rrpEnabled, variantOption.rrpEnabled) && s.e(this.showPricePerUnit, variantOption.showPricePerUnit) && s.e(this.stock, variantOption.stock) && s.e(this.superstockEnabled, variantOption.superstockEnabled) && s.e(this.topPromotion, variantOption.topPromotion) && s.e(this.url, variantOption.url) && s.e(this.mdPromotionRoundelValue, variantOption.mdPromotionRoundelValue) && s.e(this.thumbnailImage, variantOption.thumbnailImage) && s.e(this.variantOptionQualifiers, variantOption.variantOptionQualifiers) && s.e(this.memberPercentageDiscountValue, variantOption.memberPercentageDiscountValue) && s.e(this.otherPrices, variantOption.otherPrices);
    }

    public final List<Classification> getClassifications() {
        return this.classifications;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getContentUnitPrice() {
        return this.contentUnitPrice;
    }

    public final String getDisplayUnit() {
        return this.displayUnit;
    }

    public final String getEan() {
        return this.ean;
    }

    public final String getMdPromotionRoundelValue() {
        return this.mdPromotionRoundelValue;
    }

    public final String getMemberPercentageDiscountValue() {
        return this.memberPercentageDiscountValue;
    }

    public final List<Price> getOtherPrices() {
        return this.otherPrices;
    }

    public final Price getPriceData() {
        return this.priceData;
    }

    public final Price getPricePerUnit() {
        return this.pricePerUnit;
    }

    public final List<TopPromotion> getPromotions() {
        return this.promotions;
    }

    public final Boolean getPurchasable() {
        return this.purchasable;
    }

    public final Boolean getRrpEnabled() {
        return this.rrpEnabled;
    }

    public final Boolean getShowPricePerUnit() {
        return this.showPricePerUnit;
    }

    public final Stock getStock() {
        return this.stock;
    }

    public final Boolean getSuperstockEnabled() {
        return this.superstockEnabled;
    }

    public final ImageResource getThumbnailImage() {
        return this.thumbnailImage;
    }

    public final TopPromotion getTopPromotion() {
        return this.topPromotion;
    }

    public final String getUrl() {
        return this.url;
    }

    public final List<VariantOptionQualifier> getVariantOptionQualifiers() {
        return this.variantOptionQualifiers;
    }

    public int hashCode() {
        List<Classification> list = this.classifications;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentUnitPrice;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayUnit;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ean;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Price price = this.priceData;
        int iHashCode6 = (iHashCode5 + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.pricePerUnit;
        int iHashCode7 = (iHashCode6 + (price2 == null ? 0 : price2.hashCode())) * 31;
        List<TopPromotion> list2 = this.promotions;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.purchasable;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.rrpEnabled;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.showPricePerUnit;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Stock stock = this.stock;
        int iHashCode12 = (iHashCode11 + (stock == null ? 0 : stock.hashCode())) * 31;
        Boolean bool4 = this.superstockEnabled;
        int iHashCode13 = (iHashCode12 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        TopPromotion topPromotion = this.topPromotion;
        int iHashCode14 = (iHashCode13 + (topPromotion == null ? 0 : topPromotion.hashCode())) * 31;
        String str5 = this.url;
        int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mdPromotionRoundelValue;
        int iHashCode16 = (iHashCode15 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ImageResource imageResource = this.thumbnailImage;
        int iHashCode17 = (iHashCode16 + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        List<VariantOptionQualifier> list3 = this.variantOptionQualifiers;
        int iHashCode18 = (iHashCode17 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str7 = this.memberPercentageDiscountValue;
        int iHashCode19 = (iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<Price> list4 = this.otherPrices;
        return iHashCode19 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        return "VariantOption(classifications=" + this.classifications + ", code=" + this.code + ", contentUnitPrice=" + this.contentUnitPrice + ", displayUnit=" + this.displayUnit + ", ean=" + this.ean + ", priceData=" + this.priceData + ", pricePerUnit=" + this.pricePerUnit + ", promotions=" + this.promotions + ", purchasable=" + this.purchasable + ", rrpEnabled=" + this.rrpEnabled + ", showPricePerUnit=" + this.showPricePerUnit + ", stock=" + this.stock + ", superstockEnabled=" + this.superstockEnabled + ", topPromotion=" + this.topPromotion + ", url=" + this.url + ", mdPromotionRoundelValue=" + this.mdPromotionRoundelValue + ", thumbnailImage=" + this.thumbnailImage + ", variantOptionQualifiers=" + this.variantOptionQualifiers + ", memberPercentageDiscountValue=" + this.memberPercentageDiscountValue + ", otherPrices=" + this.otherPrices + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<Classification> list = this.classifications;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Classification> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.code);
        dest.writeString(this.contentUnitPrice);
        dest.writeString(this.displayUnit);
        dest.writeString(this.ean);
        Price price = this.priceData;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Price price2 = this.pricePerUnit;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
        List<TopPromotion> list2 = this.promotions;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<TopPromotion> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        Boolean bool = this.purchasable;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.rrpEnabled;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.showPricePerUnit;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Stock stock = this.stock;
        if (stock == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stock.writeToParcel(dest, flags);
        }
        Boolean bool4 = this.superstockEnabled;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        TopPromotion topPromotion = this.topPromotion;
        if (topPromotion == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            topPromotion.writeToParcel(dest, flags);
        }
        dest.writeString(this.url);
        dest.writeString(this.mdPromotionRoundelValue);
        ImageResource imageResource = this.thumbnailImage;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        List<VariantOptionQualifier> list3 = this.variantOptionQualifiers;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<VariantOptionQualifier> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.memberPercentageDiscountValue);
        List<Price> list4 = this.otherPrices;
        if (list4 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list4.size());
        Iterator<Price> it4 = list4.iterator();
        while (it4.hasNext()) {
            it4.next().writeToParcel(dest, flags);
        }
    }

    public VariantOption(List<Classification> list, String str, String str2, String str3, String str4, Price price, Price price2, List<TopPromotion> list2, Boolean bool, Boolean bool2, Boolean bool3, Stock stock, Boolean bool4, TopPromotion topPromotion, String str5, String str6, ImageResource imageResource, List<VariantOptionQualifier> list3, String str7, List<Price> list4) {
        this.classifications = list;
        this.code = str;
        this.contentUnitPrice = str2;
        this.displayUnit = str3;
        this.ean = str4;
        this.priceData = price;
        this.pricePerUnit = price2;
        this.promotions = list2;
        this.purchasable = bool;
        this.rrpEnabled = bool2;
        this.showPricePerUnit = bool3;
        this.stock = stock;
        this.superstockEnabled = bool4;
        this.topPromotion = topPromotion;
        this.url = str5;
        this.mdPromotionRoundelValue = str6;
        this.thumbnailImage = imageResource;
        this.variantOptionQualifiers = list3;
        this.memberPercentageDiscountValue = str7;
        this.otherPrices = list4;
    }

    public /* synthetic */ VariantOption(List list, String str, String str2, String str3, String str4, Price price, Price price2, List list2, Boolean bool, Boolean bool2, Boolean bool3, Stock stock, Boolean bool4, TopPromotion topPromotion, String str5, String str6, ImageResource imageResource, List list3, String str7, List list4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : price, (i11 & 64) != 0 ? null : price2, (i11 & 128) != 0 ? null : list2, (i11 & 256) != 0 ? null : bool, (i11 & 512) != 0 ? null : bool2, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : bool3, (i11 & 2048) != 0 ? null : stock, (i11 & 4096) != 0 ? null : bool4, (i11 & 8192) != 0 ? null : topPromotion, (i11 & 16384) != 0 ? null : str5, (i11 & 32768) != 0 ? null : str6, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : imageResource, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : list3, (i11 & 262144) != 0 ? null : str7, (i11 & 524288) != 0 ? null : list4);
    }
}
