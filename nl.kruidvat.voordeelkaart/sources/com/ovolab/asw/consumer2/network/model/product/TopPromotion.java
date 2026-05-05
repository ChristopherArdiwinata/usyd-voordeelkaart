package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.Price;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Promotion.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u0000\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001BÑ\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010&¢\u0006\u0004\b)\u0010*J\u001d\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0004¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0004¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b9\u00108J\u0012\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b:\u00108J\u0012\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b;\u00108J\u0012\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b<\u00108J\u0012\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b=\u00108J\u0012\u0010>\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b>\u00108J\u0012\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b?\u00108J\u0018\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bB\u00108J\u0012\u0010C\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bC\u00108J\u0012\u0010D\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bF\u00108J\u0012\u0010G\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0012\u0010I\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bM\u0010NJ\u0012\u0010O\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bO\u00108J\u0012\u0010P\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\bP\u0010QJ\u0012\u0010R\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\bR\u0010QJ\u0012\u0010S\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\bS\u0010TJ\u0012\u0010U\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bU\u00108J\u0012\u0010V\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bV\u00108J\u0012\u0010W\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\bW\u0010XJ\u0012\u0010Y\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\bY\u0010XJÚ\u0002\u0010Z\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010&HÆ\u0001¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\\\u00108J\u0010\u0010]\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b]\u00102J\u001a\u0010`\u001a\u00020\u001c2\b\u0010_\u001a\u0004\u0018\u00010^HÖ\u0003¢\u0006\u0004\b`\u0010aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010b\u001a\u0004\bc\u00104R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010d\u001a\u0004\be\u00106R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010f\u001a\u0004\bg\u00108R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010f\u001a\u0004\bh\u00108R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010f\u001a\u0004\bi\u00108R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010f\u001a\u0004\bj\u00108R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010f\u001a\u0004\bk\u00108R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010f\u001a\u0004\bl\u00108R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010f\u001a\u0004\bm\u00108R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010f\u001a\u0004\bn\u00108R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010o\u001a\u0004\bp\u0010AR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010f\u001a\u0004\bq\u00108R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010f\u001a\u0004\br\u00108R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010s\u001a\u0004\bt\u0010ER\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010f\u001a\u0004\bu\u00108R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010v\u001a\u0004\bw\u0010HR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010x\u001a\u0004\by\u0010JR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010z\u001a\u0004\b{\u0010LR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010|\u001a\u0004\b}\u0010NR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010f\u001a\u0004\b~\u00108R\u001d\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b \u0010\u007f\u001a\u0005\b\u0080\u0001\u0010QR\u001d\u0010!\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b!\u0010\u007f\u001a\u0005\b\u0081\u0001\u0010QR\u001e\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b#\u0010\u0082\u0001\u001a\u0005\b\u0083\u0001\u0010TR\u001d\u0010$\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\r\n\u0004\b$\u0010f\u001a\u0005\b\u0084\u0001\u00108R\u001d\u0010%\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\r\n\u0004\b%\u0010f\u001a\u0005\b\u0085\u0001\u00108R\u001e\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b'\u0010\u0086\u0001\u001a\u0005\b\u0087\u0001\u0010XR\u001e\u0010(\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b(\u0010\u0086\u0001\u001a\u0005\b\u0088\u0001\u0010X¨\u0006\u0089\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;", "badge", "", "code", "", "bannerContent", OTUXParamsKeys.OT_UX_DESCRIPTION, "endDate", "legalCaveatText", "longDescription", "name", "promoCode", "proGroupId", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "promotedProducts", "promotionCategoryId", "promotionDetailsDescription", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;", "promotionType", "promotionUrl", "", "pointsForRedemption", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;", "reward", "rewardProduct", "", "shop4Nop", "startDate", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;", "tag", "simplifiedTag", "Lcom/ovolab/asw/consumer2/network/model/product/TargetPopulationType;", "targetPopulationType", "targetUrl", OTUXParamsKeys.OT_UX_TITLE, "Lcom/ovolab/asw/consumer2/network/model/Price;", "minimumPurchaseAmount", "multiRewardValue", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;Ljava/lang/String;Ljava/lang/Double;Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;Lcom/ovolab/asw/consumer2/network/model/product/TargetPopulationType;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;", "component2", "()Ljava/lang/Integer;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Ljava/util/List;", "component12", "component13", "component14", "()Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;", "component15", "component16", "()Ljava/lang/Double;", "component17", "()Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;", "component18", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "component19", "()Ljava/lang/Boolean;", "component20", "component21", "()Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;", "component22", "component23", "()Lcom/ovolab/asw/consumer2/network/model/product/TargetPopulationType;", "component24", "component25", "component26", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component27", "copy", "(Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;Ljava/lang/String;Ljava/lang/Double;Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;Lcom/ovolab/asw/consumer2/network/model/product/TargetPopulationType;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;", "getBadge", "Ljava/lang/Integer;", "getCode", "Ljava/lang/String;", "getBannerContent", "getDescription", "getEndDate", "getLegalCaveatText", "getLongDescription", "getName", "getPromoCode", "getProGroupId", "Ljava/util/List;", "getPromotedProducts", "getPromotionCategoryId", "getPromotionDetailsDescription", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;", "getPromotionType", "getPromotionUrl", "Ljava/lang/Double;", "getPointsForRedemption", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;", "getReward", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getRewardProduct", "Ljava/lang/Boolean;", "getShop4Nop", "getStartDate", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;", "getTag", "getSimplifiedTag", "Lcom/ovolab/asw/consumer2/network/model/product/TargetPopulationType;", "getTargetPopulationType", "getTargetUrl", "getTitle", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getMinimumPurchaseAmount", "getMultiRewardValue", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class TopPromotion implements Parcelable {
    public static final Parcelable.Creator<TopPromotion> CREATOR = new Creator();

    @SerializedName("badge")
    private final ProductBadge badge;

    @SerializedName("bannerContent")
    private final String bannerContent;

    @SerializedName("code")
    private final Integer code;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("endDate")
    private final String endDate;

    @SerializedName("legalCaveatText")
    private final String legalCaveatText;

    @SerializedName("longDescription")
    private final String longDescription;

    @SerializedName("minimumPurchaseAmount")
    private final Price minimumPurchaseAmount;

    @SerializedName("multiRewardValue")
    private final Price multiRewardValue;

    @SerializedName("name")
    private final String name;

    @SerializedName("pointsForRedemption")
    private final Double pointsForRedemption;

    @SerializedName("proGroupId")
    private final String proGroupId;

    @SerializedName("promoCode")
    private final String promoCode;

    @SerializedName("promotedProducts")
    private final List<Product> promotedProducts;

    @SerializedName("promotionCategoryId")
    private final String promotionCategoryId;

    @SerializedName("promotionDetailsDescription")
    private final String promotionDetailsDescription;

    @SerializedName("promotionType")
    private final PromotionType promotionType;

    @SerializedName("promotionUrl")
    private final String promotionUrl;

    @SerializedName("reward")
    private final PromotionReward reward;

    @SerializedName("rewardProduct")
    private final Product rewardProduct;

    @SerializedName("shop4Nop")
    private final Boolean shop4Nop;

    @SerializedName("simplifiedTag")
    private final PromotionTag simplifiedTag;

    @SerializedName("startDate")
    private final String startDate;

    @SerializedName("tag")
    private final PromotionTag tag;

    @SerializedName("targetPopulationType")
    private final TargetPopulationType targetPopulationType;

    @SerializedName("targetUrl")
    private final String targetUrl;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    /* JADX INFO: compiled from: Promotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<TopPromotion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TopPromotion createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            ProductBadge productBadgeCreateFromParcel = parcel.readInt() == 0 ? null : ProductBadge.CREATOR.createFromParcel(parcel);
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(Product.CREATOR.createFromParcel(parcel));
                }
            }
            return new TopPromotion(productBadgeCreateFromParcel, numValueOf, string, string2, string3, string4, string5, string6, string7, string8, arrayList, parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : PromotionType.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : PromotionReward.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Product.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readString(), parcel.readInt() == 0 ? null : PromotionTag.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : PromotionTag.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : TargetPopulationType.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TopPromotion[] newArray(int i11) {
            return new TopPromotion[i11];
        }
    }

    public TopPromotion() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217727, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TopPromotion copy$default(TopPromotion topPromotion, ProductBadge productBadge, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, String str9, String str10, PromotionType promotionType, String str11, Double d11, PromotionReward promotionReward, Product product, Boolean bool, String str12, PromotionTag promotionTag, PromotionTag promotionTag2, TargetPopulationType targetPopulationType, String str13, String str14, Price price, Price price2, int i11, Object obj) {
        Price price3;
        Price price4;
        ProductBadge productBadge2 = (i11 & 1) != 0 ? topPromotion.badge : productBadge;
        Integer num2 = (i11 & 2) != 0 ? topPromotion.code : num;
        String str15 = (i11 & 4) != 0 ? topPromotion.bannerContent : str;
        String str16 = (i11 & 8) != 0 ? topPromotion.description : str2;
        String str17 = (i11 & 16) != 0 ? topPromotion.endDate : str3;
        String str18 = (i11 & 32) != 0 ? topPromotion.legalCaveatText : str4;
        String str19 = (i11 & 64) != 0 ? topPromotion.longDescription : str5;
        String str20 = (i11 & 128) != 0 ? topPromotion.name : str6;
        String str21 = (i11 & 256) != 0 ? topPromotion.promoCode : str7;
        String str22 = (i11 & 512) != 0 ? topPromotion.proGroupId : str8;
        List list2 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? topPromotion.promotedProducts : list;
        String str23 = (i11 & 2048) != 0 ? topPromotion.promotionCategoryId : str9;
        String str24 = (i11 & 4096) != 0 ? topPromotion.promotionDetailsDescription : str10;
        PromotionType promotionType2 = (i11 & 8192) != 0 ? topPromotion.promotionType : promotionType;
        ProductBadge productBadge3 = productBadge2;
        String str25 = (i11 & 16384) != 0 ? topPromotion.promotionUrl : str11;
        Double d12 = (i11 & 32768) != 0 ? topPromotion.pointsForRedemption : d11;
        PromotionReward promotionReward2 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? topPromotion.reward : promotionReward;
        Product product2 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? topPromotion.rewardProduct : product;
        Boolean bool2 = (i11 & 262144) != 0 ? topPromotion.shop4Nop : bool;
        String str26 = (i11 & 524288) != 0 ? topPromotion.startDate : str12;
        PromotionTag promotionTag3 = (i11 & 1048576) != 0 ? topPromotion.tag : promotionTag;
        PromotionTag promotionTag4 = (i11 & 2097152) != 0 ? topPromotion.simplifiedTag : promotionTag2;
        TargetPopulationType targetPopulationType2 = (i11 & 4194304) != 0 ? topPromotion.targetPopulationType : targetPopulationType;
        String str27 = (i11 & 8388608) != 0 ? topPromotion.targetUrl : str13;
        String str28 = (i11 & 16777216) != 0 ? topPromotion.title : str14;
        Price price5 = (i11 & 33554432) != 0 ? topPromotion.minimumPurchaseAmount : price;
        if ((i11 & 67108864) != 0) {
            price4 = price5;
            price3 = topPromotion.multiRewardValue;
        } else {
            price3 = price2;
            price4 = price5;
        }
        return topPromotion.copy(productBadge3, num2, str15, str16, str17, str18, str19, str20, str21, str22, list2, str23, str24, promotionType2, str25, d12, promotionReward2, product2, bool2, str26, promotionTag3, promotionTag4, targetPopulationType2, str27, str28, price4, price3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProductBadge getBadge() {
        return this.badge;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getProGroupId() {
        return this.proGroupId;
    }

    public final List<Product> component11() {
        return this.promotedProducts;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPromotionCategoryId() {
        return this.promotionCategoryId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPromotionDetailsDescription() {
        return this.promotionDetailsDescription;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final PromotionType getPromotionType() {
        return this.promotionType;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPromotionUrl() {
        return this.promotionUrl;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Double getPointsForRedemption() {
        return this.pointsForRedemption;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final PromotionReward getReward() {
        return this.reward;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Product getRewardProduct() {
        return this.rewardProduct;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getShop4Nop() {
        return this.shop4Nop;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final PromotionTag getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final PromotionTag getSimplifiedTag() {
        return this.simplifiedTag;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final TargetPopulationType getTargetPopulationType() {
        return this.targetPopulationType;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Price getMinimumPurchaseAmount() {
        return this.minimumPurchaseAmount;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Price getMultiRewardValue() {
        return this.multiRewardValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBannerContent() {
        return this.bannerContent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLegalCaveatText() {
        return this.legalCaveatText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLongDescription() {
        return this.longDescription;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPromoCode() {
        return this.promoCode;
    }

    public final TopPromotion copy(ProductBadge badge, Integer code, String bannerContent, String description, String endDate, String legalCaveatText, String longDescription, String name, String promoCode, String proGroupId, List<Product> promotedProducts, String promotionCategoryId, String promotionDetailsDescription, PromotionType promotionType, String promotionUrl, Double pointsForRedemption, PromotionReward reward, Product rewardProduct, Boolean shop4Nop, String startDate, PromotionTag tag, PromotionTag simplifiedTag, TargetPopulationType targetPopulationType, String targetUrl, String title, Price minimumPurchaseAmount, Price multiRewardValue) {
        return new TopPromotion(badge, code, bannerContent, description, endDate, legalCaveatText, longDescription, name, promoCode, proGroupId, promotedProducts, promotionCategoryId, promotionDetailsDescription, promotionType, promotionUrl, pointsForRedemption, reward, rewardProduct, shop4Nop, startDate, tag, simplifiedTag, targetPopulationType, targetUrl, title, minimumPurchaseAmount, multiRewardValue);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TopPromotion)) {
            return false;
        }
        TopPromotion topPromotion = (TopPromotion) other;
        return s.e(this.badge, topPromotion.badge) && s.e(this.code, topPromotion.code) && s.e(this.bannerContent, topPromotion.bannerContent) && s.e(this.description, topPromotion.description) && s.e(this.endDate, topPromotion.endDate) && s.e(this.legalCaveatText, topPromotion.legalCaveatText) && s.e(this.longDescription, topPromotion.longDescription) && s.e(this.name, topPromotion.name) && s.e(this.promoCode, topPromotion.promoCode) && s.e(this.proGroupId, topPromotion.proGroupId) && s.e(this.promotedProducts, topPromotion.promotedProducts) && s.e(this.promotionCategoryId, topPromotion.promotionCategoryId) && s.e(this.promotionDetailsDescription, topPromotion.promotionDetailsDescription) && this.promotionType == topPromotion.promotionType && s.e(this.promotionUrl, topPromotion.promotionUrl) && s.e(this.pointsForRedemption, topPromotion.pointsForRedemption) && s.e(this.reward, topPromotion.reward) && s.e(this.rewardProduct, topPromotion.rewardProduct) && s.e(this.shop4Nop, topPromotion.shop4Nop) && s.e(this.startDate, topPromotion.startDate) && s.e(this.tag, topPromotion.tag) && s.e(this.simplifiedTag, topPromotion.simplifiedTag) && this.targetPopulationType == topPromotion.targetPopulationType && s.e(this.targetUrl, topPromotion.targetUrl) && s.e(this.title, topPromotion.title) && s.e(this.minimumPurchaseAmount, topPromotion.minimumPurchaseAmount) && s.e(this.multiRewardValue, topPromotion.multiRewardValue);
    }

    public final ProductBadge getBadge() {
        return this.badge;
    }

    public final String getBannerContent() {
        return this.bannerContent;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getLegalCaveatText() {
        return this.legalCaveatText;
    }

    public final String getLongDescription() {
        return this.longDescription;
    }

    public final Price getMinimumPurchaseAmount() {
        return this.minimumPurchaseAmount;
    }

    public final Price getMultiRewardValue() {
        return this.multiRewardValue;
    }

    public final String getName() {
        return this.name;
    }

    public final Double getPointsForRedemption() {
        return this.pointsForRedemption;
    }

    public final String getProGroupId() {
        return this.proGroupId;
    }

    public final String getPromoCode() {
        return this.promoCode;
    }

    public final List<Product> getPromotedProducts() {
        return this.promotedProducts;
    }

    public final String getPromotionCategoryId() {
        return this.promotionCategoryId;
    }

    public final String getPromotionDetailsDescription() {
        return this.promotionDetailsDescription;
    }

    public final PromotionType getPromotionType() {
        return this.promotionType;
    }

    public final String getPromotionUrl() {
        return this.promotionUrl;
    }

    public final PromotionReward getReward() {
        return this.reward;
    }

    public final Product getRewardProduct() {
        return this.rewardProduct;
    }

    public final Boolean getShop4Nop() {
        return this.shop4Nop;
    }

    public final PromotionTag getSimplifiedTag() {
        return this.simplifiedTag;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final PromotionTag getTag() {
        return this.tag;
    }

    public final TargetPopulationType getTargetPopulationType() {
        return this.targetPopulationType;
    }

    public final String getTargetUrl() {
        return this.targetUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        ProductBadge productBadge = this.badge;
        int iHashCode = (productBadge == null ? 0 : productBadge.hashCode()) * 31;
        Integer num = this.code;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.bannerContent;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endDate;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.legalCaveatText;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.longDescription;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.name;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.promoCode;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.proGroupId;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<Product> list = this.promotedProducts;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        String str9 = this.promotionCategoryId;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.promotionDetailsDescription;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        PromotionType promotionType = this.promotionType;
        int iHashCode14 = (iHashCode13 + (promotionType == null ? 0 : promotionType.hashCode())) * 31;
        String str11 = this.promotionUrl;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Double d11 = this.pointsForRedemption;
        int iHashCode16 = (iHashCode15 + (d11 == null ? 0 : d11.hashCode())) * 31;
        PromotionReward promotionReward = this.reward;
        int iHashCode17 = (iHashCode16 + (promotionReward == null ? 0 : promotionReward.hashCode())) * 31;
        Product product = this.rewardProduct;
        int iHashCode18 = (iHashCode17 + (product == null ? 0 : product.hashCode())) * 31;
        Boolean bool = this.shop4Nop;
        int iHashCode19 = (iHashCode18 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str12 = this.startDate;
        int iHashCode20 = (iHashCode19 + (str12 == null ? 0 : str12.hashCode())) * 31;
        PromotionTag promotionTag = this.tag;
        int iHashCode21 = (iHashCode20 + (promotionTag == null ? 0 : promotionTag.hashCode())) * 31;
        PromotionTag promotionTag2 = this.simplifiedTag;
        int iHashCode22 = (iHashCode21 + (promotionTag2 == null ? 0 : promotionTag2.hashCode())) * 31;
        TargetPopulationType targetPopulationType = this.targetPopulationType;
        int iHashCode23 = (iHashCode22 + (targetPopulationType == null ? 0 : targetPopulationType.hashCode())) * 31;
        String str13 = this.targetUrl;
        int iHashCode24 = (iHashCode23 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.title;
        int iHashCode25 = (iHashCode24 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Price price = this.minimumPurchaseAmount;
        int iHashCode26 = (iHashCode25 + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.multiRewardValue;
        return iHashCode26 + (price2 != null ? price2.hashCode() : 0);
    }

    public String toString() {
        return "TopPromotion(badge=" + this.badge + ", code=" + this.code + ", bannerContent=" + this.bannerContent + ", description=" + this.description + ", endDate=" + this.endDate + ", legalCaveatText=" + this.legalCaveatText + ", longDescription=" + this.longDescription + ", name=" + this.name + ", promoCode=" + this.promoCode + ", proGroupId=" + this.proGroupId + ", promotedProducts=" + this.promotedProducts + ", promotionCategoryId=" + this.promotionCategoryId + ", promotionDetailsDescription=" + this.promotionDetailsDescription + ", promotionType=" + this.promotionType + ", promotionUrl=" + this.promotionUrl + ", pointsForRedemption=" + this.pointsForRedemption + ", reward=" + this.reward + ", rewardProduct=" + this.rewardProduct + ", shop4Nop=" + this.shop4Nop + ", startDate=" + this.startDate + ", tag=" + this.tag + ", simplifiedTag=" + this.simplifiedTag + ", targetPopulationType=" + this.targetPopulationType + ", targetUrl=" + this.targetUrl + ", title=" + this.title + ", minimumPurchaseAmount=" + this.minimumPurchaseAmount + ", multiRewardValue=" + this.multiRewardValue + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        ProductBadge productBadge = this.badge;
        if (productBadge == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            productBadge.writeToParcel(dest, flags);
        }
        Integer num = this.code;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.bannerContent);
        dest.writeString(this.description);
        dest.writeString(this.endDate);
        dest.writeString(this.legalCaveatText);
        dest.writeString(this.longDescription);
        dest.writeString(this.name);
        dest.writeString(this.promoCode);
        dest.writeString(this.proGroupId);
        List<Product> list = this.promotedProducts;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Product> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.promotionCategoryId);
        dest.writeString(this.promotionDetailsDescription);
        PromotionType promotionType = this.promotionType;
        if (promotionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            promotionType.writeToParcel(dest, flags);
        }
        dest.writeString(this.promotionUrl);
        Double d11 = this.pointsForRedemption;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        PromotionReward promotionReward = this.reward;
        if (promotionReward == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            promotionReward.writeToParcel(dest, flags);
        }
        Product product = this.rewardProduct;
        if (product == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            product.writeToParcel(dest, flags);
        }
        Boolean bool = this.shop4Nop;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.startDate);
        PromotionTag promotionTag = this.tag;
        if (promotionTag == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            promotionTag.writeToParcel(dest, flags);
        }
        PromotionTag promotionTag2 = this.simplifiedTag;
        if (promotionTag2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            promotionTag2.writeToParcel(dest, flags);
        }
        TargetPopulationType targetPopulationType = this.targetPopulationType;
        if (targetPopulationType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            targetPopulationType.writeToParcel(dest, flags);
        }
        dest.writeString(this.targetUrl);
        dest.writeString(this.title);
        Price price = this.minimumPurchaseAmount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Price price2 = this.multiRewardValue;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
    }

    public TopPromotion(ProductBadge productBadge, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<Product> list, String str9, String str10, PromotionType promotionType, String str11, Double d11, PromotionReward promotionReward, Product product, Boolean bool, String str12, PromotionTag promotionTag, PromotionTag promotionTag2, TargetPopulationType targetPopulationType, String str13, String str14, Price price, Price price2) {
        this.badge = productBadge;
        this.code = num;
        this.bannerContent = str;
        this.description = str2;
        this.endDate = str3;
        this.legalCaveatText = str4;
        this.longDescription = str5;
        this.name = str6;
        this.promoCode = str7;
        this.proGroupId = str8;
        this.promotedProducts = list;
        this.promotionCategoryId = str9;
        this.promotionDetailsDescription = str10;
        this.promotionType = promotionType;
        this.promotionUrl = str11;
        this.pointsForRedemption = d11;
        this.reward = promotionReward;
        this.rewardProduct = product;
        this.shop4Nop = bool;
        this.startDate = str12;
        this.tag = promotionTag;
        this.simplifiedTag = promotionTag2;
        this.targetPopulationType = targetPopulationType;
        this.targetUrl = str13;
        this.title = str14;
        this.minimumPurchaseAmount = price;
        this.multiRewardValue = price2;
    }

    public /* synthetic */ TopPromotion(ProductBadge productBadge, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, String str9, String str10, PromotionType promotionType, String str11, Double d11, PromotionReward promotionReward, Product product, Boolean bool, String str12, PromotionTag promotionTag, PromotionTag promotionTag2, TargetPopulationType targetPopulationType, String str13, String str14, Price price, Price price2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : productBadge, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7, (i11 & 512) != 0 ? null : str8, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : list, (i11 & 2048) != 0 ? null : str9, (i11 & 4096) != 0 ? null : str10, (i11 & 8192) != 0 ? null : promotionType, (i11 & 16384) != 0 ? null : str11, (i11 & 32768) != 0 ? null : d11, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : promotionReward, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : product, (i11 & 262144) != 0 ? null : bool, (i11 & 524288) != 0 ? null : str12, (i11 & 1048576) != 0 ? null : promotionTag, (i11 & 2097152) != 0 ? null : promotionTag2, (i11 & 4194304) != 0 ? null : targetPopulationType, (i11 & 8388608) != 0 ? null : str13, (i11 & 16777216) != 0 ? null : str14, (i11 & 33554432) != 0 ? null : price, (i11 & 67108864) != 0 ? null : price2);
    }
}
