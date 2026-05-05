package kd0;

import com.adyen.threeds2.R;
import com.ovolab.criteo.model.CriteoPlacementDetail;
import com.ovolab.criteo.model.CriteoProduct;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: kd0.h, reason: from toString */
/* JADX INFO: compiled from: CriteoBeacon.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b \u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010(¨\u0006)"}, d2 = {"Lkd0/h;", "", "", "onLoadBeacon", "onViewBeacon", "onClickBeacon", "onFileClickBeacon", "onBundleBasketChangeBeacon", "onBasketChangeBeacon", "onWishlistBeacon", "Lcom/ovolab/criteo/model/CriteoPlacementDetail;", "placementDetail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/criteo/model/CriteoPlacementDetail;)V", "Lcom/ovolab/criteo/model/CriteoProduct;", "criteoProduct", "(Lcom/ovolab/criteo/model/CriteoProduct;Lcom/ovolab/criteo/model/CriteoPlacementDetail;)V", "(Lcom/ovolab/criteo/model/CriteoPlacementDetail;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getOnLoadBeacon", "b", "c", "d", "getOnFileClickBeacon", "e", "getOnBundleBasketChangeBeacon", "f", "g", "h", "Lcom/ovolab/criteo/model/CriteoPlacementDetail;", "()Lcom/ovolab/criteo/model/CriteoPlacementDetail;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoBeacon {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String onLoadBeacon;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String onViewBeacon;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String onClickBeacon;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String onFileClickBeacon;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String onBundleBasketChangeBeacon;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String onBasketChangeBeacon;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String onWishlistBeacon;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final CriteoPlacementDetail placementDetail;

    public CriteoBeacon(String str, String str2, String str3, String str4, String str5, String str6, String str7, CriteoPlacementDetail criteoPlacementDetail) {
        this.onLoadBeacon = str;
        this.onViewBeacon = str2;
        this.onClickBeacon = str3;
        this.onFileClickBeacon = str4;
        this.onBundleBasketChangeBeacon = str5;
        this.onBasketChangeBeacon = str6;
        this.onWishlistBeacon = str7;
        this.placementDetail = criteoPlacementDetail;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getOnBasketChangeBeacon() {
        return this.onBasketChangeBeacon;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOnClickBeacon() {
        return this.onClickBeacon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOnViewBeacon() {
        return this.onViewBeacon;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOnWishlistBeacon() {
        return this.onWishlistBeacon;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CriteoPlacementDetail getPlacementDetail() {
        return this.placementDetail;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoBeacon)) {
            return false;
        }
        CriteoBeacon criteoBeacon = (CriteoBeacon) other;
        return s.e(this.onLoadBeacon, criteoBeacon.onLoadBeacon) && s.e(this.onViewBeacon, criteoBeacon.onViewBeacon) && s.e(this.onClickBeacon, criteoBeacon.onClickBeacon) && s.e(this.onFileClickBeacon, criteoBeacon.onFileClickBeacon) && s.e(this.onBundleBasketChangeBeacon, criteoBeacon.onBundleBasketChangeBeacon) && s.e(this.onBasketChangeBeacon, criteoBeacon.onBasketChangeBeacon) && s.e(this.onWishlistBeacon, criteoBeacon.onWishlistBeacon) && s.e(this.placementDetail, criteoBeacon.placementDetail);
    }

    public int hashCode() {
        String str = this.onLoadBeacon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.onViewBeacon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.onClickBeacon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.onFileClickBeacon;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.onBundleBasketChangeBeacon;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.onBasketChangeBeacon;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.onWishlistBeacon;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        CriteoPlacementDetail criteoPlacementDetail = this.placementDetail;
        return iHashCode7 + (criteoPlacementDetail != null ? criteoPlacementDetail.hashCode() : 0);
    }

    public String toString() {
        return "CriteoBeacon(onLoadBeacon=" + this.onLoadBeacon + ", onViewBeacon=" + this.onViewBeacon + ", onClickBeacon=" + this.onClickBeacon + ", onFileClickBeacon=" + this.onFileClickBeacon + ", onBundleBasketChangeBeacon=" + this.onBundleBasketChangeBeacon + ", onBasketChangeBeacon=" + this.onBasketChangeBeacon + ", onWishlistBeacon=" + this.onWishlistBeacon + ", placementDetail=" + this.placementDetail + ")";
    }

    public /* synthetic */ CriteoBeacon(String str, String str2, String str3, String str4, String str5, String str6, String str7, CriteoPlacementDetail criteoPlacementDetail, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? null : criteoPlacementDetail);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CriteoBeacon(CriteoProduct criteoProduct, CriteoPlacementDetail placementDetail) {
        s.i(criteoProduct, "criteoProduct");
        s.i(placementDetail, "placementDetail");
        String strA = u00.d.a(criteoProduct.getOnLoadBeacon());
        String onViewBeacon = criteoProduct.getOnViewBeacon();
        String strA2 = onViewBeacon != null ? u00.d.a(onViewBeacon) : null;
        String onClickBeacon = criteoProduct.getOnClickBeacon();
        String strA3 = onClickBeacon != null ? u00.d.a(onClickBeacon) : null;
        String onBasketChangeBeacon = criteoProduct.getOnBasketChangeBeacon();
        String strA4 = onBasketChangeBeacon != null ? u00.d.a(onBasketChangeBeacon) : null;
        String onWishlistBeacon = criteoProduct.getOnWishlistBeacon();
        this(strA, strA2, strA3, null, null, strA4, onWishlistBeacon != null ? u00.d.a(onWishlistBeacon) : null, placementDetail, 24, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CriteoBeacon(CriteoPlacementDetail placementDetail) {
        s.i(placementDetail, "placementDetail");
        String onLoadBeacon = placementDetail.getOnLoadBeacon();
        String strA = onLoadBeacon != null ? u00.d.a(onLoadBeacon) : null;
        String onViewBeacon = placementDetail.getOnViewBeacon();
        String strA2 = onViewBeacon != null ? u00.d.a(onViewBeacon) : null;
        String onClickBeacon = placementDetail.getOnClickBeacon();
        String strA3 = onClickBeacon != null ? u00.d.a(onClickBeacon) : null;
        String onFileClickBeacon = placementDetail.getOnFileClickBeacon();
        String strA4 = onFileClickBeacon != null ? u00.d.a(onFileClickBeacon) : null;
        String onFileClickBeacon2 = placementDetail.getOnFileClickBeacon();
        String strA5 = onFileClickBeacon2 != null ? u00.d.a(onFileClickBeacon2) : null;
        String onBundleBasketChangeBeacon = placementDetail.getOnBundleBasketChangeBeacon();
        this(strA, strA2, strA3, strA5, onBundleBasketChangeBeacon != null ? u00.d.a(onBundleBasketChangeBeacon) : null, strA4, null, placementDetail, 64, null);
    }
}
