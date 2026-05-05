package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.product.MasterBrand;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: UserOffer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001f B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011¨\u0006!"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/UserOffer;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Offer;", "offers", "<init>", "(Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/user/UserOffer;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getOffers", "Offer", "Category", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class UserOffer implements Parcelable {
    public static final Parcelable.Creator<UserOffer> CREATOR = new Creator();

    @SerializedName("offers")
    private final List<Offer> offers;

    /* JADX INFO: compiled from: UserOffer.kt */
    @Keep
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010*J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010(J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010(J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010(J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010(J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010(J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010(J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010(J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010(J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010(J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010(J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010(J\u0012\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b7\u0010*J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010(J\u0012\u00109\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010(J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010(J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010(J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010(J\u0012\u0010?\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b?\u0010:J\u0012\u0010@\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b@\u0010AJ¤\u0002\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÆ\u0001¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bD\u0010(J\u0010\u0010E\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bE\u0010&J\u001a\u0010H\u001a\u00020\u00142\b\u0010G\u001a\u0004\u0018\u00010FHÖ\u0003¢\u0006\u0004\bH\u0010IR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010J\u001a\u0004\bK\u0010(R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010L\u001a\u0004\bM\u0010*R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010L\u001a\u0004\bN\u0010*R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010J\u001a\u0004\bO\u0010(R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010J\u001a\u0004\bP\u0010(R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010J\u001a\u0004\bQ\u0010(R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010J\u001a\u0004\bR\u0010(R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010J\u001a\u0004\bS\u0010(R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010J\u001a\u0004\bT\u0010(R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010J\u001a\u0004\bU\u0010(R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010J\u001a\u0004\bV\u0010(R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010J\u001a\u0004\bW\u0010(R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010J\u001a\u0004\bX\u0010(R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010J\u001a\u0004\bY\u0010(R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010L\u001a\u0004\bZ\u0010*R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010J\u001a\u0004\b[\u0010(R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\\\u001a\u0004\b]\u0010:R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010J\u001a\u0004\b^\u0010(R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010J\u001a\u0004\b_\u0010(R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010J\u001a\u0004\b`\u0010(R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010J\u001a\u0004\ba\u0010(R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\\\u001a\u0004\bb\u0010:R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010c\u001a\u0004\bd\u0010A¨\u0006e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Category;", "Landroid/os/Parcelable;", "", "validTo", "", "activationLimit", "activations", "categoryId", "bodyText", "categoryName", "cta", OTUXParamsKeys.OT_UX_DESCRIPTION, "disclaimerText", "expirationDate", "forPrice", "fromPrice", "image", "offerId", "offerWeight", "priceExample", "", "redeemed", "bundleName", "titleText", "state", "number", "activated", "Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "favouriteMasterBrand", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "()Ljava/lang/Boolean;", "component18", "component19", "component20", "component21", "component22", "component23", "()Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;)Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Category;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getValidTo", "Ljava/lang/Integer;", "getActivationLimit", "getActivations", "getCategoryId", "getBodyText", "getCategoryName", "getCta", "getDescription", "getDisclaimerText", "getExpirationDate", "getForPrice", "getFromPrice", "getImage", "getOfferId", "getOfferWeight", "getPriceExample", "Ljava/lang/Boolean;", "getRedeemed", "getBundleName", "getTitleText", "getState", "getNumber", "getActivated", "Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "getFavouriteMasterBrand", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Category implements Parcelable {
        public static final Parcelable.Creator<Category> CREATOR = new Creator();

        @SerializedName("activated")
        private final Boolean activated;

        @SerializedName("activationLimit")
        private final Integer activationLimit;

        @SerializedName("activations")
        private final Integer activations;

        @SerializedName("bodyText")
        private final String bodyText;

        @SerializedName("bundleName")
        private final String bundleName;

        @SerializedName("categoryId")
        private final String categoryId;

        @SerializedName("categoryName")
        private final String categoryName;

        @SerializedName("cta")
        private final String cta;

        @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
        private final String description;

        @SerializedName("disclaimerText")
        private final String disclaimerText;

        @SerializedName("expirationDate")
        private final String expirationDate;

        @SerializedName("favouriteMasterBrand")
        private final MasterBrand favouriteMasterBrand;

        @SerializedName("forPrice")
        private final String forPrice;

        @SerializedName("fromPrice")
        private final String fromPrice;

        @SerializedName("image")
        private final String image;

        @SerializedName("number")
        private final String number;

        @SerializedName("offerId")
        private final String offerId;

        @SerializedName("offerWeight")
        private final Integer offerWeight;

        @SerializedName("priceExample")
        private final String priceExample;

        @SerializedName("redeemed")
        private final Boolean redeemed;

        @SerializedName("state")
        private final String state;

        @SerializedName("titleText")
        private final String titleText;

        @SerializedName("validTo")
        private final String validTo;

        /* JADX INFO: compiled from: UserOffer.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<Category> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Category createFromParcel(Parcel parcel) {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                s.i(parcel, "parcel");
                String string = parcel.readString();
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string13 = parcel.readString();
                if (parcel.readInt() == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                boolean z11 = false;
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                if (parcel.readInt() == 0) {
                    boolValueOf2 = null;
                } else {
                    if (parcel.readInt() != 0) {
                        z11 = true;
                    }
                    boolValueOf2 = Boolean.valueOf(z11);
                }
                return new Category(string, numValueOf, numValueOf2, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, numValueOf3, string13, boolValueOf, string14, string15, string16, string17, boolValueOf2, parcel.readInt() != 0 ? MasterBrand.CREATOR.createFromParcel(parcel) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Category[] newArray(int i11) {
                return new Category[i11];
            }
        }

        public Category() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
        }

        public static /* synthetic */ Category copy$default(Category category, String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Integer num3, String str13, Boolean bool, String str14, String str15, String str16, String str17, Boolean bool2, MasterBrand masterBrand, int i11, Object obj) {
            MasterBrand masterBrand2;
            Boolean bool3;
            String str18 = (i11 & 1) != 0 ? category.validTo : str;
            Integer num4 = (i11 & 2) != 0 ? category.activationLimit : num;
            Integer num5 = (i11 & 4) != 0 ? category.activations : num2;
            String str19 = (i11 & 8) != 0 ? category.categoryId : str2;
            String str20 = (i11 & 16) != 0 ? category.bodyText : str3;
            String str21 = (i11 & 32) != 0 ? category.categoryName : str4;
            String str22 = (i11 & 64) != 0 ? category.cta : str5;
            String str23 = (i11 & 128) != 0 ? category.description : str6;
            String str24 = (i11 & 256) != 0 ? category.disclaimerText : str7;
            String str25 = (i11 & 512) != 0 ? category.expirationDate : str8;
            String str26 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? category.forPrice : str9;
            String str27 = (i11 & 2048) != 0 ? category.fromPrice : str10;
            String str28 = (i11 & 4096) != 0 ? category.image : str11;
            String str29 = (i11 & 8192) != 0 ? category.offerId : str12;
            String str30 = str18;
            Integer num6 = (i11 & 16384) != 0 ? category.offerWeight : num3;
            String str31 = (i11 & 32768) != 0 ? category.priceExample : str13;
            Boolean bool4 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? category.redeemed : bool;
            String str32 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? category.bundleName : str14;
            String str33 = (i11 & 262144) != 0 ? category.titleText : str15;
            String str34 = (i11 & 524288) != 0 ? category.state : str16;
            String str35 = (i11 & 1048576) != 0 ? category.number : str17;
            Boolean bool5 = (i11 & 2097152) != 0 ? category.activated : bool2;
            if ((i11 & 4194304) != 0) {
                bool3 = bool5;
                masterBrand2 = category.favouriteMasterBrand;
            } else {
                masterBrand2 = masterBrand;
                bool3 = bool5;
            }
            return category.copy(str30, num4, num5, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, num6, str31, bool4, str32, str33, str34, str35, bool3, masterBrand2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValidTo() {
            return this.validTo;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getExpirationDate() {
            return this.expirationDate;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getForPrice() {
            return this.forPrice;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getFromPrice() {
            return this.fromPrice;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final Integer getOfferWeight() {
            return this.offerWeight;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getPriceExample() {
            return this.priceExample;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final Boolean getRedeemed() {
            return this.redeemed;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final String getBundleName() {
            return this.bundleName;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getTitleText() {
            return this.titleText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getActivationLimit() {
            return this.activationLimit;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final String getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final String getNumber() {
            return this.number;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final Boolean getActivated() {
            return this.activated;
        }

        /* JADX INFO: renamed from: component23, reason: from getter */
        public final MasterBrand getFavouriteMasterBrand() {
            return this.favouriteMasterBrand;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getActivations() {
            return this.activations;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBodyText() {
            return this.bodyText;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCategoryName() {
            return this.categoryName;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCta() {
            return this.cta;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getDisclaimerText() {
            return this.disclaimerText;
        }

        public final Category copy(String validTo, Integer activationLimit, Integer activations, String categoryId, String bodyText, String categoryName, String cta, String description, String disclaimerText, String expirationDate, String forPrice, String fromPrice, String image, String offerId, Integer offerWeight, String priceExample, Boolean redeemed, String bundleName, String titleText, String state, String number, Boolean activated, MasterBrand favouriteMasterBrand) {
            return new Category(validTo, activationLimit, activations, categoryId, bodyText, categoryName, cta, description, disclaimerText, expirationDate, forPrice, fromPrice, image, offerId, offerWeight, priceExample, redeemed, bundleName, titleText, state, number, activated, favouriteMasterBrand);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Category)) {
                return false;
            }
            Category category = (Category) other;
            return s.e(this.validTo, category.validTo) && s.e(this.activationLimit, category.activationLimit) && s.e(this.activations, category.activations) && s.e(this.categoryId, category.categoryId) && s.e(this.bodyText, category.bodyText) && s.e(this.categoryName, category.categoryName) && s.e(this.cta, category.cta) && s.e(this.description, category.description) && s.e(this.disclaimerText, category.disclaimerText) && s.e(this.expirationDate, category.expirationDate) && s.e(this.forPrice, category.forPrice) && s.e(this.fromPrice, category.fromPrice) && s.e(this.image, category.image) && s.e(this.offerId, category.offerId) && s.e(this.offerWeight, category.offerWeight) && s.e(this.priceExample, category.priceExample) && s.e(this.redeemed, category.redeemed) && s.e(this.bundleName, category.bundleName) && s.e(this.titleText, category.titleText) && s.e(this.state, category.state) && s.e(this.number, category.number) && s.e(this.activated, category.activated) && s.e(this.favouriteMasterBrand, category.favouriteMasterBrand);
        }

        public final Boolean getActivated() {
            return this.activated;
        }

        public final Integer getActivationLimit() {
            return this.activationLimit;
        }

        public final Integer getActivations() {
            return this.activations;
        }

        public final String getBodyText() {
            return this.bodyText;
        }

        public final String getBundleName() {
            return this.bundleName;
        }

        public final String getCategoryId() {
            return this.categoryId;
        }

        public final String getCategoryName() {
            return this.categoryName;
        }

        public final String getCta() {
            return this.cta;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getDisclaimerText() {
            return this.disclaimerText;
        }

        public final String getExpirationDate() {
            return this.expirationDate;
        }

        public final MasterBrand getFavouriteMasterBrand() {
            return this.favouriteMasterBrand;
        }

        public final String getForPrice() {
            return this.forPrice;
        }

        public final String getFromPrice() {
            return this.fromPrice;
        }

        public final String getImage() {
            return this.image;
        }

        public final String getNumber() {
            return this.number;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public final Integer getOfferWeight() {
            return this.offerWeight;
        }

        public final String getPriceExample() {
            return this.priceExample;
        }

        public final Boolean getRedeemed() {
            return this.redeemed;
        }

        public final String getState() {
            return this.state;
        }

        public final String getTitleText() {
            return this.titleText;
        }

        public final String getValidTo() {
            return this.validTo;
        }

        public int hashCode() {
            String str = this.validTo;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.activationLimit;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.activations;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str2 = this.categoryId;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.bodyText;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.categoryName;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.cta;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.description;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.disclaimerText;
            int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.expirationDate;
            int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.forPrice;
            int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.fromPrice;
            int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.image;
            int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.offerId;
            int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
            Integer num3 = this.offerWeight;
            int iHashCode15 = (iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31;
            String str13 = this.priceExample;
            int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
            Boolean bool = this.redeemed;
            int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str14 = this.bundleName;
            int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.titleText;
            int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
            String str16 = this.state;
            int iHashCode20 = (iHashCode19 + (str16 == null ? 0 : str16.hashCode())) * 31;
            String str17 = this.number;
            int iHashCode21 = (iHashCode20 + (str17 == null ? 0 : str17.hashCode())) * 31;
            Boolean bool2 = this.activated;
            int iHashCode22 = (iHashCode21 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            MasterBrand masterBrand = this.favouriteMasterBrand;
            return iHashCode22 + (masterBrand != null ? masterBrand.hashCode() : 0);
        }

        public String toString() {
            return "Category(validTo=" + this.validTo + ", activationLimit=" + this.activationLimit + ", activations=" + this.activations + ", categoryId=" + this.categoryId + ", bodyText=" + this.bodyText + ", categoryName=" + this.categoryName + ", cta=" + this.cta + ", description=" + this.description + ", disclaimerText=" + this.disclaimerText + ", expirationDate=" + this.expirationDate + ", forPrice=" + this.forPrice + ", fromPrice=" + this.fromPrice + ", image=" + this.image + ", offerId=" + this.offerId + ", offerWeight=" + this.offerWeight + ", priceExample=" + this.priceExample + ", redeemed=" + this.redeemed + ", bundleName=" + this.bundleName + ", titleText=" + this.titleText + ", state=" + this.state + ", number=" + this.number + ", activated=" + this.activated + ", favouriteMasterBrand=" + this.favouriteMasterBrand + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            dest.writeString(this.validTo);
            Integer num = this.activationLimit;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            Integer num2 = this.activations;
            if (num2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num2.intValue());
            }
            dest.writeString(this.categoryId);
            dest.writeString(this.bodyText);
            dest.writeString(this.categoryName);
            dest.writeString(this.cta);
            dest.writeString(this.description);
            dest.writeString(this.disclaimerText);
            dest.writeString(this.expirationDate);
            dest.writeString(this.forPrice);
            dest.writeString(this.fromPrice);
            dest.writeString(this.image);
            dest.writeString(this.offerId);
            Integer num3 = this.offerWeight;
            if (num3 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num3.intValue());
            }
            dest.writeString(this.priceExample);
            Boolean bool = this.redeemed;
            if (bool == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(bool.booleanValue() ? 1 : 0);
            }
            dest.writeString(this.bundleName);
            dest.writeString(this.titleText);
            dest.writeString(this.state);
            dest.writeString(this.number);
            Boolean bool2 = this.activated;
            if (bool2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(bool2.booleanValue() ? 1 : 0);
            }
            MasterBrand masterBrand = this.favouriteMasterBrand;
            if (masterBrand == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                masterBrand.writeToParcel(dest, flags);
            }
        }

        public Category(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Integer num3, String str13, Boolean bool, String str14, String str15, String str16, String str17, Boolean bool2, MasterBrand masterBrand) {
            this.validTo = str;
            this.activationLimit = num;
            this.activations = num2;
            this.categoryId = str2;
            this.bodyText = str3;
            this.categoryName = str4;
            this.cta = str5;
            this.description = str6;
            this.disclaimerText = str7;
            this.expirationDate = str8;
            this.forPrice = str9;
            this.fromPrice = str10;
            this.image = str11;
            this.offerId = str12;
            this.offerWeight = num3;
            this.priceExample = str13;
            this.redeemed = bool;
            this.bundleName = str14;
            this.titleText = str15;
            this.state = str16;
            this.number = str17;
            this.activated = bool2;
            this.favouriteMasterBrand = masterBrand;
        }

        public /* synthetic */ Category(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Integer num3, String str13, Boolean bool, String str14, String str15, String str16, String str17, Boolean bool2, MasterBrand masterBrand, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : num2, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7, (i11 & 512) != 0 ? null : str8, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str9, (i11 & 2048) != 0 ? null : str10, (i11 & 4096) != 0 ? null : str11, (i11 & 8192) != 0 ? null : str12, (i11 & 16384) != 0 ? null : num3, (i11 & 32768) != 0 ? null : str13, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : bool, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : str14, (i11 & 262144) != 0 ? null : str15, (i11 & 524288) != 0 ? null : str16, (i11 & 1048576) != 0 ? null : str17, (i11 & 2097152) != 0 ? null : bool2, (i11 & 4194304) != 0 ? null : masterBrand);
        }
    }

    /* JADX INFO: compiled from: UserOffer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<UserOffer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserOffer createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(Offer.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new UserOffer(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserOffer[] newArray(int i11) {
            return new UserOffer[i11];
        }
    }

    /* JADX INFO: compiled from: UserOffer.kt */
    @Keep
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0013R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0015¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Offer;", "Landroid/os/Parcelable;", "", "categoryId", "", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Category;", "categoryOffers", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Offer;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCategoryId", "Ljava/util/List;", "getCategoryOffers", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Offer implements Parcelable {
        public static final Parcelable.Creator<Offer> CREATOR = new Creator();

        @SerializedName("categoryId")
        private final String categoryId;

        @SerializedName("categoryOffers")
        private final List<Category> categoryOffers;

        /* JADX INFO: compiled from: UserOffer.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<Offer> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Offer createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                s.i(parcel, "parcel");
                String string = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i11 = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i11);
                    for (int i12 = 0; i12 != i11; i12++) {
                        arrayList2.add(Category.CREATOR.createFromParcel(parcel));
                    }
                    arrayList = arrayList2;
                }
                return new Offer(string, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Offer[] newArray(int i11) {
                return new Offer[i11];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Offer() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Offer copy$default(Offer offer, String str, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = offer.categoryId;
            }
            if ((i11 & 2) != 0) {
                list = offer.categoryOffers;
            }
            return offer.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        public final List<Category> component2() {
            return this.categoryOffers;
        }

        public final Offer copy(String categoryId, List<Category> categoryOffers) {
            return new Offer(categoryId, categoryOffers);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Offer)) {
                return false;
            }
            Offer offer = (Offer) other;
            return s.e(this.categoryId, offer.categoryId) && s.e(this.categoryOffers, offer.categoryOffers);
        }

        public final String getCategoryId() {
            return this.categoryId;
        }

        public final List<Category> getCategoryOffers() {
            return this.categoryOffers;
        }

        public int hashCode() {
            String str = this.categoryId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<Category> list = this.categoryOffers;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "Offer(categoryId=" + this.categoryId + ", categoryOffers=" + this.categoryOffers + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            dest.writeString(this.categoryId);
            List<Category> list = this.categoryOffers;
            if (list == null) {
                dest.writeInt(0);
                return;
            }
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Category> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }

        public Offer(String str, List<Category> list) {
            this.categoryId = str;
            this.categoryOffers = list;
        }

        public /* synthetic */ Offer(String str, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserOffer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserOffer copy$default(UserOffer userOffer, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = userOffer.offers;
        }
        return userOffer.copy(list);
    }

    public final List<Offer> component1() {
        return this.offers;
    }

    public final UserOffer copy(List<Offer> offers) {
        return new UserOffer(offers);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserOffer) && s.e(this.offers, ((UserOffer) other).offers);
    }

    public final List<Offer> getOffers() {
        return this.offers;
    }

    public int hashCode() {
        List<Offer> list = this.offers;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "UserOffer(offers=" + this.offers + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<Offer> list = this.offers;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<Offer> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public UserOffer(List<Offer> list) {
        this.offers = list;
    }

    public /* synthetic */ UserOffer(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
