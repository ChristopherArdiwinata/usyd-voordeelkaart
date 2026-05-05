package sb0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.order.Package;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: sb0.o6, reason: from toString */
/* JADX INFO: compiled from: DeliveryOrderEntryGroupUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b0\b\u0087\b\u0018\u00002\u00020\u0001BË\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eJÚ\u0001\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b2\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010/\u001a\u0004\b3\u0010\"R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b?\u0010/\u001a\u0004\b@\u0010\"R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b6\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bB\u0010/\u001a\u0004\bD\u0010\"R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b@\u0010/\u001a\u0004\b4\u0010\"R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b8\u0010GR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\bE\u0010\"R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b.\u0010\"R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b0\u0010H\u001a\u0004\b1\u0010IR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b:\u0010/\u001a\u0004\b?\u0010\"¨\u0006J"}, d2 = {"Lsb0/o6;", "", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "deliveryOrderEntryGroup", "", "entryGroupNumber", "", OTUXParamsKeys.OT_UX_TITLE, "seller", "subtitle", "", "Lcom/ovolab/asw/consumer2/network/model/order/Package;", "packages", "Lsb0/n6;", "type", "", "isPickup", "pickupText", "Lv4/r1;", "pickupColor", "deliveryName", "deliveryText", "Lx5/e;", "digitalText", "recipient", "address", "Led0/i;", "consignmentStatus", "marketplaceAddress", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lsb0/n6;ZLjava/lang/String;Lv4/r1;Ljava/lang/String;Ljava/lang/String;Lx5/e;Ljava/lang/String;Ljava/lang/String;Led0/i;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lsb0/n6;ZLjava/lang/String;Lv4/r1;Ljava/lang/String;Ljava/lang/String;Lx5/e;Ljava/lang/String;Ljava/lang/String;Led0/i;Ljava/lang/String;)Lsb0/o6;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "e", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "b", "I", "h", "c", "Ljava/lang/String;", "p", "d", "n", "o", "f", "Ljava/util/List;", "j", "()Ljava/util/List;", "g", "Lsb0/n6;", "q", "()Lsb0/n6;", "Z", "r", "()Z", "i", "l", "Lv4/r1;", "k", "()Lv4/r1;", "getDeliveryName", "m", "Lx5/e;", "()Lx5/e;", "Led0/i;", "()Led0/i;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryOrderEntryGroupUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeliveryOrderEntryGroup deliveryOrderEntryGroup;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int entryGroupNumber;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String seller;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String subtitle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Package> packages;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final n6 type;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isPickup;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String pickupText;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final v4.r1 pickupColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final String deliveryName;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final String deliveryText;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final x5.e digitalText;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final String recipient;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final String address;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final ed0.i consignmentStatus;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final String marketplaceAddress;

    public /* synthetic */ DeliveryOrderEntryGroupUiModel(DeliveryOrderEntryGroup deliveryOrderEntryGroup, int i11, String str, String str2, String str3, List list, n6 n6Var, boolean z11, String str4, v4.r1 r1Var, String str5, String str6, x5.e eVar, String str7, String str8, ed0.i iVar, String str9, DefaultConstructorMarker defaultConstructorMarker) {
        this(deliveryOrderEntryGroup, i11, str, str2, str3, list, n6Var, z11, str4, r1Var, str5, str6, eVar, str7, str8, iVar, str9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeliveryOrderEntryGroupUiModel b(DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel, DeliveryOrderEntryGroup deliveryOrderEntryGroup, int i11, String str, String str2, String str3, List list, n6 n6Var, boolean z11, String str4, v4.r1 r1Var, String str5, String str6, x5.e eVar, String str7, String str8, ed0.i iVar, String str9, int i12, Object obj) {
        String str10;
        ed0.i iVar2;
        DeliveryOrderEntryGroup deliveryOrderEntryGroup2;
        DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel2;
        String str11;
        int i13;
        String str12;
        String str13;
        String str14;
        List list2;
        n6 n6Var2;
        boolean z12;
        String str15;
        v4.r1 r1Var2;
        String str16;
        String str17;
        x5.e eVar2;
        String str18;
        DeliveryOrderEntryGroup deliveryOrderEntryGroup3 = (i12 & 1) != 0 ? deliveryOrderEntryGroupUiModel.deliveryOrderEntryGroup : deliveryOrderEntryGroup;
        int i14 = (i12 & 2) != 0 ? deliveryOrderEntryGroupUiModel.entryGroupNumber : i11;
        String str19 = (i12 & 4) != 0 ? deliveryOrderEntryGroupUiModel.title : str;
        String str20 = (i12 & 8) != 0 ? deliveryOrderEntryGroupUiModel.seller : str2;
        String str21 = (i12 & 16) != 0 ? deliveryOrderEntryGroupUiModel.subtitle : str3;
        List list3 = (i12 & 32) != 0 ? deliveryOrderEntryGroupUiModel.packages : list;
        n6 n6Var3 = (i12 & 64) != 0 ? deliveryOrderEntryGroupUiModel.type : n6Var;
        boolean z13 = (i12 & 128) != 0 ? deliveryOrderEntryGroupUiModel.isPickup : z11;
        String str22 = (i12 & 256) != 0 ? deliveryOrderEntryGroupUiModel.pickupText : str4;
        v4.r1 r1Var3 = (i12 & 512) != 0 ? deliveryOrderEntryGroupUiModel.pickupColor : r1Var;
        String str23 = (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? deliveryOrderEntryGroupUiModel.deliveryName : str5;
        String str24 = (i12 & 2048) != 0 ? deliveryOrderEntryGroupUiModel.deliveryText : str6;
        x5.e eVar3 = (i12 & 4096) != 0 ? deliveryOrderEntryGroupUiModel.digitalText : eVar;
        String str25 = (i12 & 8192) != 0 ? deliveryOrderEntryGroupUiModel.recipient : str7;
        DeliveryOrderEntryGroup deliveryOrderEntryGroup4 = deliveryOrderEntryGroup3;
        String str26 = (i12 & 16384) != 0 ? deliveryOrderEntryGroupUiModel.address : str8;
        ed0.i iVar3 = (i12 & 32768) != 0 ? deliveryOrderEntryGroupUiModel.consignmentStatus : iVar;
        if ((i12 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0) {
            iVar2 = iVar3;
            str10 = deliveryOrderEntryGroupUiModel.marketplaceAddress;
            str11 = str26;
            i13 = i14;
            str12 = str19;
            str13 = str20;
            str14 = str21;
            list2 = list3;
            n6Var2 = n6Var3;
            z12 = z13;
            str15 = str22;
            r1Var2 = r1Var3;
            str16 = str23;
            str17 = str24;
            eVar2 = eVar3;
            str18 = str25;
            deliveryOrderEntryGroup2 = deliveryOrderEntryGroup4;
            deliveryOrderEntryGroupUiModel2 = deliveryOrderEntryGroupUiModel;
        } else {
            str10 = str9;
            iVar2 = iVar3;
            deliveryOrderEntryGroup2 = deliveryOrderEntryGroup4;
            deliveryOrderEntryGroupUiModel2 = deliveryOrderEntryGroupUiModel;
            str11 = str26;
            i13 = i14;
            str12 = str19;
            str13 = str20;
            str14 = str21;
            list2 = list3;
            n6Var2 = n6Var3;
            z12 = z13;
            str15 = str22;
            r1Var2 = r1Var3;
            str16 = str23;
            str17 = str24;
            eVar2 = eVar3;
            str18 = str25;
        }
        return deliveryOrderEntryGroupUiModel2.a(deliveryOrderEntryGroup2, i13, str12, str13, str14, list2, n6Var2, z12, str15, r1Var2, str16, str17, eVar2, str18, str11, iVar2, str10);
    }

    public final DeliveryOrderEntryGroupUiModel a(DeliveryOrderEntryGroup deliveryOrderEntryGroup, int entryGroupNumber, String title, String seller, String subtitle, List<Package> packages, n6 type, boolean isPickup, String pickupText, v4.r1 pickupColor, String deliveryName, String deliveryText, x5.e digitalText, String recipient, String address, ed0.i consignmentStatus, String marketplaceAddress) {
        kotlin.jvm.internal.s.i(deliveryOrderEntryGroup, "deliveryOrderEntryGroup");
        kotlin.jvm.internal.s.i(type, "type");
        return new DeliveryOrderEntryGroupUiModel(deliveryOrderEntryGroup, entryGroupNumber, title, seller, subtitle, packages, type, isPickup, pickupText, pickupColor, deliveryName, deliveryText, digitalText, recipient, address, consignmentStatus, marketplaceAddress, null);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ed0.i getConsignmentStatus() {
        return this.consignmentStatus;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final DeliveryOrderEntryGroup getDeliveryOrderEntryGroup() {
        return this.deliveryOrderEntryGroup;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryOrderEntryGroupUiModel)) {
            return false;
        }
        DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel = (DeliveryOrderEntryGroupUiModel) other;
        return kotlin.jvm.internal.s.e(this.deliveryOrderEntryGroup, deliveryOrderEntryGroupUiModel.deliveryOrderEntryGroup) && this.entryGroupNumber == deliveryOrderEntryGroupUiModel.entryGroupNumber && kotlin.jvm.internal.s.e(this.title, deliveryOrderEntryGroupUiModel.title) && kotlin.jvm.internal.s.e(this.seller, deliveryOrderEntryGroupUiModel.seller) && kotlin.jvm.internal.s.e(this.subtitle, deliveryOrderEntryGroupUiModel.subtitle) && kotlin.jvm.internal.s.e(this.packages, deliveryOrderEntryGroupUiModel.packages) && this.type == deliveryOrderEntryGroupUiModel.type && this.isPickup == deliveryOrderEntryGroupUiModel.isPickup && kotlin.jvm.internal.s.e(this.pickupText, deliveryOrderEntryGroupUiModel.pickupText) && kotlin.jvm.internal.s.e(this.pickupColor, deliveryOrderEntryGroupUiModel.pickupColor) && kotlin.jvm.internal.s.e(this.deliveryName, deliveryOrderEntryGroupUiModel.deliveryName) && kotlin.jvm.internal.s.e(this.deliveryText, deliveryOrderEntryGroupUiModel.deliveryText) && kotlin.jvm.internal.s.e(this.digitalText, deliveryOrderEntryGroupUiModel.digitalText) && kotlin.jvm.internal.s.e(this.recipient, deliveryOrderEntryGroupUiModel.recipient) && kotlin.jvm.internal.s.e(this.address, deliveryOrderEntryGroupUiModel.address) && this.consignmentStatus == deliveryOrderEntryGroupUiModel.consignmentStatus && kotlin.jvm.internal.s.e(this.marketplaceAddress, deliveryOrderEntryGroupUiModel.marketplaceAddress);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDeliveryText() {
        return this.deliveryText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final x5.e getDigitalText() {
        return this.digitalText;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getEntryGroupNumber() {
        return this.entryGroupNumber;
    }

    public int hashCode() {
        int iHashCode = ((this.deliveryOrderEntryGroup.hashCode() * 31) + Integer.hashCode(this.entryGroupNumber)) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.seller;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Package> list = this.packages;
        int iHashCode5 = (((((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.isPickup)) * 31;
        String str4 = this.pickupText;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        v4.r1 r1Var = this.pickupColor;
        int iV = (iHashCode6 + (r1Var == null ? 0 : v4.r1.v(r1Var.getValue()))) * 31;
        String str5 = this.deliveryName;
        int iHashCode7 = (iV + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deliveryText;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        x5.e eVar = this.digitalText;
        int iHashCode9 = (iHashCode8 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str7 = this.recipient;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.address;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        ed0.i iVar = this.consignmentStatus;
        int iHashCode12 = (iHashCode11 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        String str9 = this.marketplaceAddress;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getMarketplaceAddress() {
        return this.marketplaceAddress;
    }

    public final List<Package> j() {
        return this.packages;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final v4.r1 getPickupColor() {
        return this.pickupColor;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getPickupText() {
        return this.pickupText;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getRecipient() {
        return this.recipient;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getSeller() {
        return this.seller;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final n6 getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getIsPickup() {
        return this.isPickup;
    }

    public String toString() {
        DeliveryOrderEntryGroup deliveryOrderEntryGroup = this.deliveryOrderEntryGroup;
        int i11 = this.entryGroupNumber;
        String str = this.title;
        String str2 = this.seller;
        String str3 = this.subtitle;
        List<Package> list = this.packages;
        n6 n6Var = this.type;
        boolean z11 = this.isPickup;
        String str4 = this.pickupText;
        v4.r1 r1Var = this.pickupColor;
        String str5 = this.deliveryName;
        String str6 = this.deliveryText;
        x5.e eVar = this.digitalText;
        return "DeliveryOrderEntryGroupUiModel(deliveryOrderEntryGroup=" + deliveryOrderEntryGroup + ", entryGroupNumber=" + i11 + ", title=" + str + ", seller=" + str2 + ", subtitle=" + str3 + ", packages=" + list + ", type=" + n6Var + ", isPickup=" + z11 + ", pickupText=" + str4 + ", pickupColor=" + r1Var + ", deliveryName=" + str5 + ", deliveryText=" + str6 + ", digitalText=" + ((Object) eVar) + ", recipient=" + this.recipient + ", address=" + this.address + ", consignmentStatus=" + this.consignmentStatus + ", marketplaceAddress=" + this.marketplaceAddress + ")";
    }

    private DeliveryOrderEntryGroupUiModel(DeliveryOrderEntryGroup deliveryOrderEntryGroup, int i11, String str, String str2, String str3, List<Package> list, n6 type, boolean z11, String str4, v4.r1 r1Var, String str5, String str6, x5.e eVar, String str7, String str8, ed0.i iVar, String str9) {
        kotlin.jvm.internal.s.i(deliveryOrderEntryGroup, "deliveryOrderEntryGroup");
        kotlin.jvm.internal.s.i(type, "type");
        this.deliveryOrderEntryGroup = deliveryOrderEntryGroup;
        this.entryGroupNumber = i11;
        this.title = str;
        this.seller = str2;
        this.subtitle = str3;
        this.packages = list;
        this.type = type;
        this.isPickup = z11;
        this.pickupText = str4;
        this.pickupColor = r1Var;
        this.deliveryName = str5;
        this.deliveryText = str6;
        this.digitalText = eVar;
        this.recipient = str7;
        this.address = str8;
        this.consignmentStatus = iVar;
        this.marketplaceAddress = str9;
    }

    public /* synthetic */ DeliveryOrderEntryGroupUiModel(DeliveryOrderEntryGroup deliveryOrderEntryGroup, int i11, String str, String str2, String str3, List list, n6 n6Var, boolean z11, String str4, v4.r1 r1Var, String str5, String str6, x5.e eVar, String str7, String str8, ed0.i iVar, String str9, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(deliveryOrderEntryGroup, i11, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : str3, (i12 & 32) != 0 ? null : list, n6Var, (i12 & 128) != 0 ? false : z11, (i12 & 256) != 0 ? null : str4, (i12 & 512) != 0 ? null : r1Var, (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str5, (i12 & 2048) != 0 ? null : str6, (i12 & 4096) != 0 ? null : eVar, (i12 & 8192) != 0 ? null : str7, (i12 & 16384) != 0 ? null : str8, (32768 & i12) != 0 ? null : iVar, (i12 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : str9, null);
    }
}
