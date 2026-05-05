package zm;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: zm.f, reason: from toString */
/* JADX INFO: compiled from: PixelObject.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b$\b\u0080\b\u0018\u00002\u00020\u0001B\u008b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010#R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b6\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b9\u00103\u001a\u0004\b:\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b;\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b<\u00103\u001a\u0004\b=\u0010#R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b>\u00103\u001a\u0004\b?\u0010#R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b9\u0010BR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bC\u00103\u001a\u0004\b>\u0010#R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b@\u0010#R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b?\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b:\u00103\u001a\u0004\b.\u0010#R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b;\u00103\u001a\u0004\bC\u0010#R\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b=\u0010A\u001a\u0004\b*\u0010BR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b6\u0010G\u001a\u0004\b<\u0010HR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bI\u00103\u001a\u0004\bI\u0010#R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\bJ\u0010#R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u00103\u001a\u0004\b7\u0010#R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bJ\u00103\u001a\u0004\b5\u0010#R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bE\u00103\u001a\u0004\b2\u0010#¨\u0006K"}, d2 = {"Lzm/f;", "", "Lzm/h;", "type", "Lzm/d;", "pType", "", OTUXParamsKeys.OT_UX_TITLE, "ref", "eType", "prodId", "prodName", "prodSku", "prodCollectionId", "", "Lzm/b;", "catalogs", "itemId", "itemName", "", "isConversion", "basketValue", "orderId", "Lzm/e;", "basket", "Lzm/c;", "group", "searchTerm", "typedTerm", "catId", "cat", "brPSuggQ", "<init>", "(Lzm/h;Lzm/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lzm/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lzm/h;", "t", "()Lzm/h;", "b", "Lzm/d;", "l", "()Lzm/d;", "c", "Ljava/lang/String;", "s", "d", "q", "e", "g", "f", "n", "o", "h", "p", "i", "m", "j", "Ljava/util/List;", "()Ljava/util/List;", "k", "Ljava/lang/Integer;", "v", "()Ljava/lang/Integer;", "Lzm/c;", "()Lzm/c;", "r", "u", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PixelObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final h type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final d pType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String ref;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String eType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String prodId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String prodName;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String prodSku;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String prodCollectionId;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<CatalogItem> catalogs;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final String itemId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final String itemName;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer isConversion;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final String basketValue;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final String orderId;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<PixelBasketItem> basket;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final c group;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final String searchTerm;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final String typedTerm;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final String catId;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final String cat;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final String brPSuggQ;

    public PixelObject(h type, d pType, String title, String ref, String str, String str2, String str3, String str4, String str5, List<CatalogItem> list, String str6, String str7, Integer num, String str8, String str9, List<PixelBasketItem> list2, c cVar, String str10, String str11, String str12, String str13, String str14) {
        s.i(type, "type");
        s.i(pType, "pType");
        s.i(title, "title");
        s.i(ref, "ref");
        this.type = type;
        this.pType = pType;
        this.title = title;
        this.ref = ref;
        this.eType = str;
        this.prodId = str2;
        this.prodName = str3;
        this.prodSku = str4;
        this.prodCollectionId = str5;
        this.catalogs = list;
        this.itemId = str6;
        this.itemName = str7;
        this.isConversion = num;
        this.basketValue = str8;
        this.orderId = str9;
        this.basket = list2;
        this.group = cVar;
        this.searchTerm = str10;
        this.typedTerm = str11;
        this.catId = str12;
        this.cat = str13;
        this.brPSuggQ = str14;
    }

    public final List<PixelBasketItem> a() {
        return this.basket;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBasketValue() {
        return this.basketValue;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBrPSuggQ() {
        return this.brPSuggQ;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCat() {
        return this.cat;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getCatId() {
        return this.catId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixelObject)) {
            return false;
        }
        PixelObject pixelObject = (PixelObject) other;
        return this.type == pixelObject.type && this.pType == pixelObject.pType && s.e(this.title, pixelObject.title) && s.e(this.ref, pixelObject.ref) && s.e(this.eType, pixelObject.eType) && s.e(this.prodId, pixelObject.prodId) && s.e(this.prodName, pixelObject.prodName) && s.e(this.prodSku, pixelObject.prodSku) && s.e(this.prodCollectionId, pixelObject.prodCollectionId) && s.e(this.catalogs, pixelObject.catalogs) && s.e(this.itemId, pixelObject.itemId) && s.e(this.itemName, pixelObject.itemName) && s.e(this.isConversion, pixelObject.isConversion) && s.e(this.basketValue, pixelObject.basketValue) && s.e(this.orderId, pixelObject.orderId) && s.e(this.basket, pixelObject.basket) && this.group == pixelObject.group && s.e(this.searchTerm, pixelObject.searchTerm) && s.e(this.typedTerm, pixelObject.typedTerm) && s.e(this.catId, pixelObject.catId) && s.e(this.cat, pixelObject.cat) && s.e(this.brPSuggQ, pixelObject.brPSuggQ);
    }

    public final List<CatalogItem> f() {
        return this.catalogs;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getEType() {
        return this.eType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final c getGroup() {
        return this.group;
    }

    public int hashCode() {
        int iHashCode = ((((((this.type.hashCode() * 31) + this.pType.hashCode()) * 31) + this.title.hashCode()) * 31) + this.ref.hashCode()) * 31;
        String str = this.eType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.prodId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.prodName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.prodSku;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.prodCollectionId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<CatalogItem> list = this.catalogs;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.itemId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.itemName;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.isConversion;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str8 = this.basketValue;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.orderId;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<PixelBasketItem> list2 = this.basket;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        c cVar = this.group;
        int iHashCode14 = (iHashCode13 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        String str10 = this.searchTerm;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.typedTerm;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.catId;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.cat;
        int iHashCode18 = (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.brPSuggQ;
        return iHashCode18 + (str14 != null ? str14.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final d getPType() {
        return this.pType;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getProdCollectionId() {
        return this.prodCollectionId;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getProdId() {
        return this.prodId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getProdName() {
        return this.prodName;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getProdSku() {
        return this.prodSku;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getRef() {
        return this.ref;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final h getType() {
        return this.type;
    }

    public String toString() {
        return "PixelObject(type=" + this.type + ", pType=" + this.pType + ", title=" + this.title + ", ref=" + this.ref + ", eType=" + this.eType + ", prodId=" + this.prodId + ", prodName=" + this.prodName + ", prodSku=" + this.prodSku + ", prodCollectionId=" + this.prodCollectionId + ", catalogs=" + this.catalogs + ", itemId=" + this.itemId + ", itemName=" + this.itemName + ", isConversion=" + this.isConversion + ", basketValue=" + this.basketValue + ", orderId=" + this.orderId + ", basket=" + this.basket + ", group=" + this.group + ", searchTerm=" + this.searchTerm + ", typedTerm=" + this.typedTerm + ", catId=" + this.catId + ", cat=" + this.cat + ", brPSuggQ=" + this.brPSuggQ + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getTypedTerm() {
        return this.typedTerm;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final Integer getIsConversion() {
        return this.isConversion;
    }

    public /* synthetic */ PixelObject(h hVar, d dVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, String str8, String str9, Integer num, String str10, String str11, List list2, c cVar, String str12, String str13, String str14, String str15, String str16, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, dVar, str, str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7, (i11 & 512) != 0 ? null : list, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str8, (i11 & 2048) != 0 ? null : str9, (i11 & 4096) != 0 ? null : num, (i11 & 8192) != 0 ? null : str10, (i11 & 16384) != 0 ? null : str11, (32768 & i11) != 0 ? null : list2, (65536 & i11) != 0 ? null : cVar, (131072 & i11) != 0 ? null : str12, (262144 & i11) != 0 ? null : str13, (524288 & i11) != 0 ? null : str14, (1048576 & i11) != 0 ? null : str15, (i11 & 2097152) != 0 ? null : str16);
    }
}
