package id0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.criteo.model.CriteoPlacementRendering;
import kd0.CriteoBeacon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: id0.p, reason: from toString */
/* JADX INFO: compiled from: PlpProductUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u001c\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010(\u001a\u0004\b\u0018\u0010)¨\u0006*"}, d2 = {"Lid0/p;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "isSponsored", "Lcom/ovolab/criteo/model/CriteoPlacementRendering;", "rendering", "Lkd0/h;", "criteoBeacon", "Lid0/q;", "renderingType", "", "bannerPage", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;ZLcom/ovolab/criteo/model/CriteoPlacementRendering;Lkd0/h;Lid0/q;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "c", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "b", "Z", "f", "()Z", "Lcom/ovolab/criteo/model/CriteoPlacementRendering;", "d", "()Lcom/ovolab/criteo/model/CriteoPlacementRendering;", "Lkd0/h;", "()Lkd0/h;", "e", "Lid0/q;", "()Lid0/q;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PlpProductUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Product product;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSponsored;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final CriteoPlacementRendering rendering;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final CriteoBeacon criteoBeacon;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final q renderingType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer bannerPage;

    public PlpProductUiModel(Product product, boolean z11, CriteoPlacementRendering criteoPlacementRendering, CriteoBeacon criteoBeacon, q renderingType, Integer num) {
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(renderingType, "renderingType");
        this.product = product;
        this.isSponsored = z11;
        this.rendering = criteoPlacementRendering;
        this.criteoBeacon = criteoBeacon;
        this.renderingType = renderingType;
        this.bannerPage = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getBannerPage() {
        return this.bannerPage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CriteoBeacon getCriteoBeacon() {
        return this.criteoBeacon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final CriteoPlacementRendering getRendering() {
        return this.rendering;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final q getRenderingType() {
        return this.renderingType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlpProductUiModel)) {
            return false;
        }
        PlpProductUiModel plpProductUiModel = (PlpProductUiModel) other;
        return kotlin.jvm.internal.s.e(this.product, plpProductUiModel.product) && this.isSponsored == plpProductUiModel.isSponsored && kotlin.jvm.internal.s.e(this.rendering, plpProductUiModel.rendering) && kotlin.jvm.internal.s.e(this.criteoBeacon, plpProductUiModel.criteoBeacon) && this.renderingType == plpProductUiModel.renderingType && kotlin.jvm.internal.s.e(this.bannerPage, plpProductUiModel.bannerPage);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsSponsored() {
        return this.isSponsored;
    }

    public int hashCode() {
        int iHashCode = ((this.product.hashCode() * 31) + Boolean.hashCode(this.isSponsored)) * 31;
        CriteoPlacementRendering criteoPlacementRendering = this.rendering;
        int iHashCode2 = (iHashCode + (criteoPlacementRendering == null ? 0 : criteoPlacementRendering.hashCode())) * 31;
        CriteoBeacon criteoBeacon = this.criteoBeacon;
        int iHashCode3 = (((iHashCode2 + (criteoBeacon == null ? 0 : criteoBeacon.hashCode())) * 31) + this.renderingType.hashCode()) * 31;
        Integer num = this.bannerPage;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PlpProductUiModel(product=" + this.product + ", isSponsored=" + this.isSponsored + ", rendering=" + this.rendering + ", criteoBeacon=" + this.criteoBeacon + ", renderingType=" + this.renderingType + ", bannerPage=" + this.bannerPage + ")";
    }

    public /* synthetic */ PlpProductUiModel(Product product, boolean z11, CriteoPlacementRendering criteoPlacementRendering, CriteoBeacon criteoBeacon, q qVar, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(product, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? null : criteoPlacementRendering, (i11 & 8) != 0 ? null : criteoBeacon, (i11 & 16) != 0 ? q.PRODUCT : qVar, (i11 & 32) != 0 ? null : num);
    }
}
