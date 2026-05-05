package ae0;

import be0.CategoryPromotionsTabUiModel;
import be0.CategoryPromotionsUiModel;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsTab;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import fa0.UIError;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ae0.v, reason: from toString */
/* JADX INFO: compiled from: ProductListerTaxonomyViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J \u0001\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b3\u0010,R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b)\u0010,R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b/\u00105\u001a\u0004\b4\u00106R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b+\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010\u001cR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b#\u0010;\u001a\u0004\b-\u0010\u001c¨\u0006<"}, d2 = {"Lae0/v;", "", "", "isLoading", "Lfa0/d;", "error", "", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsTab;", "tabs", "", "selectedTabIndex", "Lbe0/b;", "categories", "Lcom/ovolab/asw/consumer2/network/model/promotion/PromotionTile;", "gridCategories", "Lbe0/d;", "availableCategories", "scrollIndex", "", "timestamp", "", "topText", "bottomText", "<init>", "(ZLfa0/d;Ljava/util/List;ILbe0/b;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/String;)V", "a", "(ZLfa0/d;Ljava/util/List;ILbe0/b;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/String;)Lae0/v;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "k", "()Z", "b", "Lfa0/d;", "getError", "()Lfa0/d;", "c", "Ljava/util/List;", "i", "()Ljava/util/List;", "d", "I", "h", "e", "Lbe0/b;", "()Lbe0/b;", "f", "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "J", "getTimestamp", "()J", "j", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductListerTaxonomyUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<CategoriesPromotionsTab> tabs;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int selectedTabIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final CategoryPromotionsTabUiModel categories;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<PromotionTile> gridCategories;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<CategoryPromotionsUiModel> availableCategories;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer scrollIndex;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String topText;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final String bottomText;

    public ProductListerTaxonomyUiState() {
        this(false, null, null, 0, null, null, null, null, 0L, null, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductListerTaxonomyUiState b(ProductListerTaxonomyUiState productListerTaxonomyUiState, boolean z11, UIError uIError, List list, int i11, CategoryPromotionsTabUiModel categoryPromotionsTabUiModel, List list2, List list3, Integer num, long j11, String str, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z11 = productListerTaxonomyUiState.isLoading;
        }
        if ((i12 & 2) != 0) {
            uIError = productListerTaxonomyUiState.error;
        }
        if ((i12 & 4) != 0) {
            list = productListerTaxonomyUiState.tabs;
        }
        if ((i12 & 8) != 0) {
            i11 = productListerTaxonomyUiState.selectedTabIndex;
        }
        if ((i12 & 16) != 0) {
            categoryPromotionsTabUiModel = productListerTaxonomyUiState.categories;
        }
        if ((i12 & 32) != 0) {
            list2 = productListerTaxonomyUiState.gridCategories;
        }
        if ((i12 & 64) != 0) {
            list3 = productListerTaxonomyUiState.availableCategories;
        }
        if ((i12 & 128) != 0) {
            num = productListerTaxonomyUiState.scrollIndex;
        }
        if ((i12 & 256) != 0) {
            j11 = productListerTaxonomyUiState.timestamp;
        }
        if ((i12 & 512) != 0) {
            str = productListerTaxonomyUiState.topText;
        }
        if ((i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            str2 = productListerTaxonomyUiState.bottomText;
        }
        long j12 = j11;
        List list4 = list3;
        Integer num2 = num;
        CategoryPromotionsTabUiModel categoryPromotionsTabUiModel2 = categoryPromotionsTabUiModel;
        List list5 = list2;
        List list6 = list;
        int i13 = i11;
        return productListerTaxonomyUiState.a(z11, uIError, list6, i13, categoryPromotionsTabUiModel2, list5, list4, num2, j12, str, str2);
    }

    public final ProductListerTaxonomyUiState a(boolean isLoading, UIError error, List<CategoriesPromotionsTab> tabs, int selectedTabIndex, CategoryPromotionsTabUiModel categories, List<PromotionTile> gridCategories, List<CategoryPromotionsUiModel> availableCategories, Integer scrollIndex, long timestamp, String topText, String bottomText) {
        return new ProductListerTaxonomyUiState(isLoading, error, tabs, selectedTabIndex, categories, gridCategories, availableCategories, scrollIndex, timestamp, topText, bottomText);
    }

    public final List<CategoryPromotionsUiModel> c() {
        return this.availableCategories;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getBottomText() {
        return this.bottomText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CategoryPromotionsTabUiModel getCategories() {
        return this.categories;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductListerTaxonomyUiState)) {
            return false;
        }
        ProductListerTaxonomyUiState productListerTaxonomyUiState = (ProductListerTaxonomyUiState) other;
        return this.isLoading == productListerTaxonomyUiState.isLoading && kotlin.jvm.internal.s.e(this.error, productListerTaxonomyUiState.error) && kotlin.jvm.internal.s.e(this.tabs, productListerTaxonomyUiState.tabs) && this.selectedTabIndex == productListerTaxonomyUiState.selectedTabIndex && kotlin.jvm.internal.s.e(this.categories, productListerTaxonomyUiState.categories) && kotlin.jvm.internal.s.e(this.gridCategories, productListerTaxonomyUiState.gridCategories) && kotlin.jvm.internal.s.e(this.availableCategories, productListerTaxonomyUiState.availableCategories) && kotlin.jvm.internal.s.e(this.scrollIndex, productListerTaxonomyUiState.scrollIndex) && this.timestamp == productListerTaxonomyUiState.timestamp && kotlin.jvm.internal.s.e(this.topText, productListerTaxonomyUiState.topText) && kotlin.jvm.internal.s.e(this.bottomText, productListerTaxonomyUiState.bottomText);
    }

    public final List<PromotionTile> f() {
        return this.gridCategories;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getScrollIndex() {
        return this.scrollIndex;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getSelectedTabIndex() {
        return this.selectedTabIndex;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        UIError uIError = this.error;
        int iHashCode2 = (iHashCode + (uIError == null ? 0 : uIError.hashCode())) * 31;
        List<CategoriesPromotionsTab> list = this.tabs;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.selectedTabIndex)) * 31;
        CategoryPromotionsTabUiModel categoryPromotionsTabUiModel = this.categories;
        int iHashCode4 = (iHashCode3 + (categoryPromotionsTabUiModel == null ? 0 : categoryPromotionsTabUiModel.hashCode())) * 31;
        List<PromotionTile> list2 = this.gridCategories;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<CategoryPromotionsUiModel> list3 = this.availableCategories;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.scrollIndex;
        int iHashCode7 = (((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31) + Long.hashCode(this.timestamp)) * 31;
        String str = this.topText;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bottomText;
        return iHashCode8 + (str2 != null ? str2.hashCode() : 0);
    }

    public final List<CategoriesPromotionsTab> i() {
        return this.tabs;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTopText() {
        return this.topText;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "ProductListerTaxonomyUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", tabs=" + this.tabs + ", selectedTabIndex=" + this.selectedTabIndex + ", categories=" + this.categories + ", gridCategories=" + this.gridCategories + ", availableCategories=" + this.availableCategories + ", scrollIndex=" + this.scrollIndex + ", timestamp=" + this.timestamp + ", topText=" + this.topText + ", bottomText=" + this.bottomText + ")";
    }

    public ProductListerTaxonomyUiState(boolean z11, UIError uIError, List<CategoriesPromotionsTab> list, int i11, CategoryPromotionsTabUiModel categoryPromotionsTabUiModel, List<PromotionTile> list2, List<CategoryPromotionsUiModel> list3, Integer num, long j11, String str, String str2) {
        this.isLoading = z11;
        this.error = uIError;
        this.tabs = list;
        this.selectedTabIndex = i11;
        this.categories = categoryPromotionsTabUiModel;
        this.gridCategories = list2;
        this.availableCategories = list3;
        this.scrollIndex = num;
        this.timestamp = j11;
        this.topText = str;
        this.bottomText = str2;
    }

    public /* synthetic */ ProductListerTaxonomyUiState(boolean z11, UIError uIError, List list, int i11, CategoryPromotionsTabUiModel categoryPromotionsTabUiModel, List list2, List list3, Integer num, long j11, String str, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? false : z11, (i12 & 2) != 0 ? null : uIError, (i12 & 4) != 0 ? null : list, (i12 & 8) == 0 ? i11 : 0, (i12 & 16) != 0 ? null : categoryPromotionsTabUiModel, (i12 & 32) != 0 ? null : list2, (i12 & 64) != 0 ? null : list3, (i12 & 128) != 0 ? null : num, (i12 & 256) != 0 ? System.currentTimeMillis() : j11, (i12 & 512) != 0 ? null : str, (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str2);
    }
}
