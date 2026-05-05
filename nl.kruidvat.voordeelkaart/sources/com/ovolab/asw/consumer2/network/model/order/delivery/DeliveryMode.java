package com.ovolab.asw.consumer2.network.model.order.delivery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.FeatureType;
import com.ovolab.asw.consumer2.network.model.Price;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DeliveryMode.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b@\b\u0087\b\u0018\u00002\u00020\u0001BÛ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010)J\u0012\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010)J\u0018\u00107\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b;\u0010:J\u0012\u0010<\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b<\u0010:J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010)J\u0018\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b>\u00108J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010)J\u0012\u0010@\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\b@\u0010AJæ\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00112\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bD\u0010)J\u0010\u0010E\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\bE\u0010'J\u001a\u0010G\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\bG\u0010HR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010I\u001a\u0004\bJ\u0010)R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010I\u001a\u0004\bK\u0010)R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010L\u001a\u0004\bM\u0010,R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010N\u001a\u0004\bO\u0010.R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010P\u001a\u0004\bQ\u00100R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010R\u001a\u0004\bS\u00102R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010I\u001a\u0004\bT\u0010)R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010U\u001a\u0004\bV\u00105R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010I\u001a\u0004\bW\u0010)R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010X\u001a\u0004\bY\u00108R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010Z\u001a\u0004\b[\u0010:R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010Z\u001a\u0004\b\\\u0010:R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010Z\u001a\u0004\b]\u0010:R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010I\u001a\u0004\b^\u0010)R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010X\u001a\u0004\b_\u00108R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010I\u001a\u0004\b`\u0010)R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010a\u001a\u0004\bb\u0010A¨\u0006c"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "Landroid/os/Parcelable;", "", "code", "defaultLocation", "Lcom/ovolab/asw/consumer2/network/model/Price;", "deliveryCost", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryModeGroup;", "deliveryModeGroup", "", "deliverySlotsEnabled", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;", "deliveryInfo", OTUXParamsKeys.OT_UX_DESCRIPTION, "Lcom/ovolab/asw/consumer2/network/model/order/delivery/MediaWs;", "icon", "name", "", "Lcom/ovolab/asw/consumer2/network/model/FeatureType;", "supportedFeatures", "", "maxDeliveryDays", "minDeliveryDays", "maxAllowedProductQuantity", "type", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/AvailableSlot;", "availableSlots", "position", "", "posTypes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryModeGroup;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/MediaWs;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Object;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component4", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryModeGroup;", "component5", "()Ljava/lang/Boolean;", "component6", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;", "component7", "component8", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/MediaWs;", "component9", "component10", "()Ljava/util/List;", "component11", "()Ljava/lang/Integer;", "component12", "component13", "component14", "component15", "component16", "component17", "()Ljava/lang/Object;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryModeGroup;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/MediaWs;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Object;)Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getDefaultLocation", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getDeliveryCost", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryModeGroup;", "getDeliveryModeGroup", "Ljava/lang/Boolean;", "getDeliverySlotsEnabled", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;", "getDeliveryInfo", "getDescription", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/MediaWs;", "getIcon", "getName", "Ljava/util/List;", "getSupportedFeatures", "Ljava/lang/Integer;", "getMaxDeliveryDays", "getMinDeliveryDays", "getMaxAllowedProductQuantity", "getType", "getAvailableSlots", "getPosition", "Ljava/lang/Object;", "getPosTypes", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryMode implements Parcelable {
    public static final Parcelable.Creator<DeliveryMode> CREATOR = new Creator();

    @SerializedName("availableSlots")
    private final List<AvailableSlot> availableSlots;

    @SerializedName("code")
    private final String code;

    @SerializedName("defaultLocation")
    private final String defaultLocation;

    @SerializedName("deliveryCost")
    private final Price deliveryCost;

    @SerializedName("deliveryInfo")
    private final DeliveryInfo deliveryInfo;

    @SerializedName("deliveryModeGroup")
    private final DeliveryModeGroup deliveryModeGroup;

    @SerializedName("deliverySlotsEnabled")
    private final Boolean deliverySlotsEnabled;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("icon")
    private final MediaWs icon;

    @SerializedName("maxAllowedProductQuantity")
    private final Integer maxAllowedProductQuantity;

    @SerializedName("maxDeliveryDays")
    private final Integer maxDeliveryDays;

    @SerializedName("minDeliveryDays")
    private final Integer minDeliveryDays;

    @SerializedName("name")
    private final String name;
    private final Object posTypes;

    @SerializedName("position")
    private final String position;

    @SerializedName("supportedFeatures")
    private final List<FeatureType> supportedFeatures;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: compiled from: DeliveryMode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeliveryMode> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryMode createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Boolean bool;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Price priceCreateFromParcel = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            DeliveryModeGroup deliveryModeGroupCreateFromParcel = parcel.readInt() == 0 ? null : DeliveryModeGroup.CREATOR.createFromParcel(parcel);
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            DeliveryInfo deliveryInfoCreateFromParcel = parcel.readInt() == 0 ? null : DeliveryInfo.CREATOR.createFromParcel(parcel);
            String string3 = parcel.readString();
            MediaWs mediaWsCreateFromParcel = parcel.readInt() == 0 ? null : MediaWs.CREATOR.createFromParcel(parcel);
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList3.add(FeatureType.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList3;
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = boolValueOf;
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i13);
                Boolean bool2 = boolValueOf;
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList4.add(AvailableSlot.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList4;
                bool = bool2;
            }
            return new DeliveryMode(string, string2, priceCreateFromParcel, deliveryModeGroupCreateFromParcel, bool, deliveryInfoCreateFromParcel, string3, mediaWsCreateFromParcel, string4, arrayList, numValueOf, numValueOf2, numValueOf3, string5, arrayList2, parcel.readString(), parcel.readValue(DeliveryMode.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryMode[] newArray(int i11) {
            return new DeliveryMode[i11];
        }
    }

    public DeliveryMode(String code, String str, Price price, DeliveryModeGroup deliveryModeGroup, Boolean bool, DeliveryInfo deliveryInfo, String str2, MediaWs mediaWs, String str3, List<FeatureType> list, Integer num, Integer num2, Integer num3, String str4, List<AvailableSlot> list2, String str5, Object obj) {
        s.i(code, "code");
        this.code = code;
        this.defaultLocation = str;
        this.deliveryCost = price;
        this.deliveryModeGroup = deliveryModeGroup;
        this.deliverySlotsEnabled = bool;
        this.deliveryInfo = deliveryInfo;
        this.description = str2;
        this.icon = mediaWs;
        this.name = str3;
        this.supportedFeatures = list;
        this.maxDeliveryDays = num;
        this.minDeliveryDays = num2;
        this.maxAllowedProductQuantity = num3;
        this.type = str4;
        this.availableSlots = list2;
        this.position = str5;
        this.posTypes = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeliveryMode copy$default(DeliveryMode deliveryMode, String str, String str2, Price price, DeliveryModeGroup deliveryModeGroup, Boolean bool, DeliveryInfo deliveryInfo, String str3, MediaWs mediaWs, String str4, List list, Integer num, Integer num2, Integer num3, String str5, List list2, String str6, Object obj, int i11, Object obj2) {
        Object obj3;
        String str7;
        String str8;
        DeliveryMode deliveryMode2;
        List list3;
        String str9;
        Price price2;
        DeliveryModeGroup deliveryModeGroup2;
        Boolean bool2;
        DeliveryInfo deliveryInfo2;
        String str10;
        MediaWs mediaWs2;
        String str11;
        List list4;
        Integer num4;
        Integer num5;
        Integer num6;
        String str12;
        String str13 = (i11 & 1) != 0 ? deliveryMode.code : str;
        String str14 = (i11 & 2) != 0 ? deliveryMode.defaultLocation : str2;
        Price price3 = (i11 & 4) != 0 ? deliveryMode.deliveryCost : price;
        DeliveryModeGroup deliveryModeGroup3 = (i11 & 8) != 0 ? deliveryMode.deliveryModeGroup : deliveryModeGroup;
        Boolean bool3 = (i11 & 16) != 0 ? deliveryMode.deliverySlotsEnabled : bool;
        DeliveryInfo deliveryInfo3 = (i11 & 32) != 0 ? deliveryMode.deliveryInfo : deliveryInfo;
        String str15 = (i11 & 64) != 0 ? deliveryMode.description : str3;
        MediaWs mediaWs3 = (i11 & 128) != 0 ? deliveryMode.icon : mediaWs;
        String str16 = (i11 & 256) != 0 ? deliveryMode.name : str4;
        List list5 = (i11 & 512) != 0 ? deliveryMode.supportedFeatures : list;
        Integer num7 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? deliveryMode.maxDeliveryDays : num;
        Integer num8 = (i11 & 2048) != 0 ? deliveryMode.minDeliveryDays : num2;
        Integer num9 = (i11 & 4096) != 0 ? deliveryMode.maxAllowedProductQuantity : num3;
        String str17 = (i11 & 8192) != 0 ? deliveryMode.type : str5;
        String str18 = str13;
        List list6 = (i11 & 16384) != 0 ? deliveryMode.availableSlots : list2;
        String str19 = (i11 & 32768) != 0 ? deliveryMode.position : str6;
        if ((i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0) {
            str7 = str19;
            obj3 = deliveryMode.posTypes;
            list3 = list6;
            str9 = str14;
            price2 = price3;
            deliveryModeGroup2 = deliveryModeGroup3;
            bool2 = bool3;
            deliveryInfo2 = deliveryInfo3;
            str10 = str15;
            mediaWs2 = mediaWs3;
            str11 = str16;
            list4 = list5;
            num4 = num7;
            num5 = num8;
            num6 = num9;
            str12 = str17;
            str8 = str18;
            deliveryMode2 = deliveryMode;
        } else {
            obj3 = obj;
            str7 = str19;
            str8 = str18;
            deliveryMode2 = deliveryMode;
            list3 = list6;
            str9 = str14;
            price2 = price3;
            deliveryModeGroup2 = deliveryModeGroup3;
            bool2 = bool3;
            deliveryInfo2 = deliveryInfo3;
            str10 = str15;
            mediaWs2 = mediaWs3;
            str11 = str16;
            list4 = list5;
            num4 = num7;
            num5 = num8;
            num6 = num9;
            str12 = str17;
        }
        return deliveryMode2.copy(str8, str9, price2, deliveryModeGroup2, bool2, deliveryInfo2, str10, mediaWs2, str11, list4, num4, num5, num6, str12, list3, str7, obj3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final List<FeatureType> component10() {
        return this.supportedFeatures;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getMaxDeliveryDays() {
        return this.maxDeliveryDays;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getMinDeliveryDays() {
        return this.minDeliveryDays;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getMaxAllowedProductQuantity() {
        return this.maxAllowedProductQuantity;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<AvailableSlot> component15() {
        return this.availableSlots;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Object getPosTypes() {
        return this.posTypes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDefaultLocation() {
        return this.defaultLocation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Price getDeliveryCost() {
        return this.deliveryCost;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DeliveryModeGroup getDeliveryModeGroup() {
        return this.deliveryModeGroup;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getDeliverySlotsEnabled() {
        return this.deliverySlotsEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DeliveryInfo getDeliveryInfo() {
        return this.deliveryInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MediaWs getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final DeliveryMode copy(String code, String defaultLocation, Price deliveryCost, DeliveryModeGroup deliveryModeGroup, Boolean deliverySlotsEnabled, DeliveryInfo deliveryInfo, String description, MediaWs icon, String name, List<FeatureType> supportedFeatures, Integer maxDeliveryDays, Integer minDeliveryDays, Integer maxAllowedProductQuantity, String type, List<AvailableSlot> availableSlots, String position, Object posTypes) {
        s.i(code, "code");
        return new DeliveryMode(code, defaultLocation, deliveryCost, deliveryModeGroup, deliverySlotsEnabled, deliveryInfo, description, icon, name, supportedFeatures, maxDeliveryDays, minDeliveryDays, maxAllowedProductQuantity, type, availableSlots, position, posTypes);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryMode)) {
            return false;
        }
        DeliveryMode deliveryMode = (DeliveryMode) other;
        return s.e(this.code, deliveryMode.code) && s.e(this.defaultLocation, deliveryMode.defaultLocation) && s.e(this.deliveryCost, deliveryMode.deliveryCost) && s.e(this.deliveryModeGroup, deliveryMode.deliveryModeGroup) && s.e(this.deliverySlotsEnabled, deliveryMode.deliverySlotsEnabled) && s.e(this.deliveryInfo, deliveryMode.deliveryInfo) && s.e(this.description, deliveryMode.description) && s.e(this.icon, deliveryMode.icon) && s.e(this.name, deliveryMode.name) && s.e(this.supportedFeatures, deliveryMode.supportedFeatures) && s.e(this.maxDeliveryDays, deliveryMode.maxDeliveryDays) && s.e(this.minDeliveryDays, deliveryMode.minDeliveryDays) && s.e(this.maxAllowedProductQuantity, deliveryMode.maxAllowedProductQuantity) && s.e(this.type, deliveryMode.type) && s.e(this.availableSlots, deliveryMode.availableSlots) && s.e(this.position, deliveryMode.position) && s.e(this.posTypes, deliveryMode.posTypes);
    }

    public final List<AvailableSlot> getAvailableSlots() {
        return this.availableSlots;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDefaultLocation() {
        return this.defaultLocation;
    }

    public final Price getDeliveryCost() {
        return this.deliveryCost;
    }

    public final DeliveryInfo getDeliveryInfo() {
        return this.deliveryInfo;
    }

    public final DeliveryModeGroup getDeliveryModeGroup() {
        return this.deliveryModeGroup;
    }

    public final Boolean getDeliverySlotsEnabled() {
        return this.deliverySlotsEnabled;
    }

    public final String getDescription() {
        return this.description;
    }

    public final MediaWs getIcon() {
        return this.icon;
    }

    public final Integer getMaxAllowedProductQuantity() {
        return this.maxAllowedProductQuantity;
    }

    public final Integer getMaxDeliveryDays() {
        return this.maxDeliveryDays;
    }

    public final Integer getMinDeliveryDays() {
        return this.minDeliveryDays;
    }

    public final String getName() {
        return this.name;
    }

    public final Object getPosTypes() {
        return this.posTypes;
    }

    public final String getPosition() {
        return this.position;
    }

    public final List<FeatureType> getSupportedFeatures() {
        return this.supportedFeatures;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        String str = this.defaultLocation;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Price price = this.deliveryCost;
        int iHashCode3 = (iHashCode2 + (price == null ? 0 : price.hashCode())) * 31;
        DeliveryModeGroup deliveryModeGroup = this.deliveryModeGroup;
        int iHashCode4 = (iHashCode3 + (deliveryModeGroup == null ? 0 : deliveryModeGroup.hashCode())) * 31;
        Boolean bool = this.deliverySlotsEnabled;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        DeliveryInfo deliveryInfo = this.deliveryInfo;
        int iHashCode6 = (iHashCode5 + (deliveryInfo == null ? 0 : deliveryInfo.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MediaWs mediaWs = this.icon;
        int iHashCode8 = (iHashCode7 + (mediaWs == null ? 0 : mediaWs.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<FeatureType> list = this.supportedFeatures;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.maxDeliveryDays;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.minDeliveryDays;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.maxAllowedProductQuantity;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<AvailableSlot> list2 = this.availableSlots;
        int iHashCode15 = (iHashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str5 = this.position;
        int iHashCode16 = (iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Object obj = this.posTypes;
        return iHashCode16 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "DeliveryMode(code=" + this.code + ", defaultLocation=" + this.defaultLocation + ", deliveryCost=" + this.deliveryCost + ", deliveryModeGroup=" + this.deliveryModeGroup + ", deliverySlotsEnabled=" + this.deliverySlotsEnabled + ", deliveryInfo=" + this.deliveryInfo + ", description=" + this.description + ", icon=" + this.icon + ", name=" + this.name + ", supportedFeatures=" + this.supportedFeatures + ", maxDeliveryDays=" + this.maxDeliveryDays + ", minDeliveryDays=" + this.minDeliveryDays + ", maxAllowedProductQuantity=" + this.maxAllowedProductQuantity + ", type=" + this.type + ", availableSlots=" + this.availableSlots + ", position=" + this.position + ", posTypes=" + this.posTypes + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.defaultLocation);
        Price price = this.deliveryCost;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        DeliveryModeGroup deliveryModeGroup = this.deliveryModeGroup;
        if (deliveryModeGroup == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            deliveryModeGroup.writeToParcel(dest, flags);
        }
        Boolean bool = this.deliverySlotsEnabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        DeliveryInfo deliveryInfo = this.deliveryInfo;
        if (deliveryInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            deliveryInfo.writeToParcel(dest, flags);
        }
        dest.writeString(this.description);
        MediaWs mediaWs = this.icon;
        if (mediaWs == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mediaWs.writeToParcel(dest, flags);
        }
        dest.writeString(this.name);
        List<FeatureType> list = this.supportedFeatures;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<FeatureType> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Integer num = this.maxDeliveryDays;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.minDeliveryDays;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.maxAllowedProductQuantity;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.type);
        List<AvailableSlot> list2 = this.availableSlots;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<AvailableSlot> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.position);
        dest.writeValue(this.posTypes);
    }

    public /* synthetic */ DeliveryMode(String str, String str2, Price price, DeliveryModeGroup deliveryModeGroup, Boolean bool, DeliveryInfo deliveryInfo, String str3, MediaWs mediaWs, String str4, List list, Integer num, Integer num2, Integer num3, String str5, List list2, String str6, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : price, (i11 & 8) != 0 ? null : deliveryModeGroup, (i11 & 16) != 0 ? null : bool, (i11 & 32) != 0 ? null : deliveryInfo, (i11 & 64) != 0 ? null : str3, (i11 & 128) != 0 ? null : mediaWs, (i11 & 256) != 0 ? null : str4, (i11 & 512) != 0 ? null : list, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : num, (i11 & 2048) != 0 ? null : num2, (i11 & 4096) != 0 ? null : num3, (i11 & 8192) != 0 ? null : str5, (i11 & 16384) != 0 ? null : list2, (i11 & 32768) != 0 ? null : str6, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : obj);
    }
}
