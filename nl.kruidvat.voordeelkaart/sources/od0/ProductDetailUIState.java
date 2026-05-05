package od0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.aswgandalf.model.GandalfNestedBannerComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ib0.MarketplaceSellerInfoUiModel;
import ie0.ProductUiState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: od0.b6, reason: from toString */
/* JADX INFO: compiled from: ProductDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u009e\u0001\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R)\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b8\u0006¢\u0006\f\n\u0004\b\"\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b3\u00104R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b8\u0006¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b*\u0010.R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b5\u0010'R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u00106\u001a\u0004\b(\u0010\u001aR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b7\u0010'¨\u00068"}, d2 = {"Lod0/b6;", "", "Lie0/e0;", "productUiState", "", "isInProgress", "isInSecondaryProgress", "enableMultiplePromos", "", "Ll30/s;", "", "related", "Lib0/l;", "shopDetail", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "topPromotion", "Lcom/ovolab/aswgandalf/model/GandalfNestedBannerComponent;", "medicalCertifications", "showModiface", "errorMsg", "scrollToGSES", "<init>", "(Lie0/e0;ZZZLjava/util/List;Lib0/l;Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;Ljava/util/List;ZLjava/lang/String;Z)V", "a", "(Lie0/e0;ZZZLjava/util/List;Lib0/l;Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;Ljava/util/List;ZLjava/lang/String;Z)Lod0/b6;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lie0/e0;", "e", "()Lie0/e0;", "b", "Z", "j", "()Z", "c", "k", "d", "getEnableMultiplePromos", "Ljava/util/List;", "f", "()Ljava/util/List;", "Lib0/l;", "g", "()Lib0/l;", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "i", "()Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "h", "Ljava/lang/String;", "getScrollToGSES", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductDetailUIState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final ProductUiState productUiState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInProgress;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInSecondaryProgress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean enableMultiplePromos;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<l30.s<String, String>> related;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final MarketplaceSellerInfoUiModel shopDetail;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final TopPromotion topPromotion;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<GandalfNestedBannerComponent> medicalCertifications;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showModiface;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String errorMsg;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean scrollToGSES;

    public ProductDetailUIState() {
        this(null, false, false, false, null, null, null, null, false, null, false, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductDetailUIState b(ProductDetailUIState productDetailUIState, ProductUiState productUiState, boolean z11, boolean z12, boolean z13, List list, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, TopPromotion topPromotion, List list2, boolean z14, String str, boolean z15, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            productUiState = productDetailUIState.productUiState;
        }
        if ((i11 & 2) != 0) {
            z11 = productDetailUIState.isInProgress;
        }
        if ((i11 & 4) != 0) {
            z12 = productDetailUIState.isInSecondaryProgress;
        }
        if ((i11 & 8) != 0) {
            z13 = productDetailUIState.enableMultiplePromos;
        }
        if ((i11 & 16) != 0) {
            list = productDetailUIState.related;
        }
        if ((i11 & 32) != 0) {
            marketplaceSellerInfoUiModel = productDetailUIState.shopDetail;
        }
        if ((i11 & 64) != 0) {
            topPromotion = productDetailUIState.topPromotion;
        }
        if ((i11 & 128) != 0) {
            list2 = productDetailUIState.medicalCertifications;
        }
        if ((i11 & 256) != 0) {
            z14 = productDetailUIState.showModiface;
        }
        if ((i11 & 512) != 0) {
            str = productDetailUIState.errorMsg;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            z15 = productDetailUIState.scrollToGSES;
        }
        String str2 = str;
        boolean z16 = z15;
        List list3 = list2;
        boolean z17 = z14;
        MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel2 = marketplaceSellerInfoUiModel;
        TopPromotion topPromotion2 = topPromotion;
        List list4 = list;
        boolean z18 = z12;
        return productDetailUIState.a(productUiState, z11, z18, z13, list4, marketplaceSellerInfoUiModel2, topPromotion2, list3, z17, str2, z16);
    }

    public final ProductDetailUIState a(ProductUiState productUiState, boolean isInProgress, boolean isInSecondaryProgress, boolean enableMultiplePromos, List<l30.s<String, String>> related, MarketplaceSellerInfoUiModel shopDetail, TopPromotion topPromotion, List<GandalfNestedBannerComponent> medicalCertifications, boolean showModiface, String errorMsg, boolean scrollToGSES) {
        kotlin.jvm.internal.s.i(related, "related");
        kotlin.jvm.internal.s.i(medicalCertifications, "medicalCertifications");
        return new ProductDetailUIState(productUiState, isInProgress, isInSecondaryProgress, enableMultiplePromos, related, shopDetail, topPromotion, medicalCertifications, showModiface, errorMsg, scrollToGSES);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final List<GandalfNestedBannerComponent> d() {
        return this.medicalCertifications;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ProductUiState getProductUiState() {
        return this.productUiState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetailUIState)) {
            return false;
        }
        ProductDetailUIState productDetailUIState = (ProductDetailUIState) other;
        return kotlin.jvm.internal.s.e(this.productUiState, productDetailUIState.productUiState) && this.isInProgress == productDetailUIState.isInProgress && this.isInSecondaryProgress == productDetailUIState.isInSecondaryProgress && this.enableMultiplePromos == productDetailUIState.enableMultiplePromos && kotlin.jvm.internal.s.e(this.related, productDetailUIState.related) && kotlin.jvm.internal.s.e(this.shopDetail, productDetailUIState.shopDetail) && kotlin.jvm.internal.s.e(this.topPromotion, productDetailUIState.topPromotion) && kotlin.jvm.internal.s.e(this.medicalCertifications, productDetailUIState.medicalCertifications) && this.showModiface == productDetailUIState.showModiface && kotlin.jvm.internal.s.e(this.errorMsg, productDetailUIState.errorMsg) && this.scrollToGSES == productDetailUIState.scrollToGSES;
    }

    public final List<l30.s<String, String>> f() {
        return this.related;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final MarketplaceSellerInfoUiModel getShopDetail() {
        return this.shopDetail;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getShowModiface() {
        return this.showModiface;
    }

    public int hashCode() {
        ProductUiState productUiState = this.productUiState;
        int iHashCode = (((((((((productUiState == null ? 0 : productUiState.hashCode()) * 31) + Boolean.hashCode(this.isInProgress)) * 31) + Boolean.hashCode(this.isInSecondaryProgress)) * 31) + Boolean.hashCode(this.enableMultiplePromos)) * 31) + this.related.hashCode()) * 31;
        MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel = this.shopDetail;
        int iHashCode2 = (iHashCode + (marketplaceSellerInfoUiModel == null ? 0 : marketplaceSellerInfoUiModel.hashCode())) * 31;
        TopPromotion topPromotion = this.topPromotion;
        int iHashCode3 = (((((iHashCode2 + (topPromotion == null ? 0 : topPromotion.hashCode())) * 31) + this.medicalCertifications.hashCode()) * 31) + Boolean.hashCode(this.showModiface)) * 31;
        String str = this.errorMsg;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.scrollToGSES);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final TopPromotion getTopPromotion() {
        return this.topPromotion;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsInProgress() {
        return this.isInProgress;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsInSecondaryProgress() {
        return this.isInSecondaryProgress;
    }

    public String toString() {
        return "ProductDetailUIState(productUiState=" + this.productUiState + ", isInProgress=" + this.isInProgress + ", isInSecondaryProgress=" + this.isInSecondaryProgress + ", enableMultiplePromos=" + this.enableMultiplePromos + ", related=" + this.related + ", shopDetail=" + this.shopDetail + ", topPromotion=" + this.topPromotion + ", medicalCertifications=" + this.medicalCertifications + ", showModiface=" + this.showModiface + ", errorMsg=" + this.errorMsg + ", scrollToGSES=" + this.scrollToGSES + ")";
    }

    public ProductDetailUIState(ProductUiState productUiState, boolean z11, boolean z12, boolean z13, List<l30.s<String, String>> related, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, TopPromotion topPromotion, List<GandalfNestedBannerComponent> medicalCertifications, boolean z14, String str, boolean z15) {
        kotlin.jvm.internal.s.i(related, "related");
        kotlin.jvm.internal.s.i(medicalCertifications, "medicalCertifications");
        this.productUiState = productUiState;
        this.isInProgress = z11;
        this.isInSecondaryProgress = z12;
        this.enableMultiplePromos = z13;
        this.related = related;
        this.shopDetail = marketplaceSellerInfoUiModel;
        this.topPromotion = topPromotion;
        this.medicalCertifications = medicalCertifications;
        this.showModiface = z14;
        this.errorMsg = str;
        this.scrollToGSES = z15;
    }

    public /* synthetic */ ProductDetailUIState(ProductUiState productUiState, boolean z11, boolean z12, boolean z13, List list, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, TopPromotion topPromotion, List list2, boolean z14, String str, boolean z15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : productUiState, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? false : z12, (i11 & 8) != 0 ? false : z13, (i11 & 16) != 0 ? kotlin.collections.u.n() : list, (i11 & 32) != 0 ? null : marketplaceSellerInfoUiModel, (i11 & 64) != 0 ? null : topPromotion, (i11 & 128) != 0 ? kotlin.collections.u.n() : list2, (i11 & 256) != 0 ? false : z14, (i11 & 512) != 0 ? null : str, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? false : z15);
    }
}
