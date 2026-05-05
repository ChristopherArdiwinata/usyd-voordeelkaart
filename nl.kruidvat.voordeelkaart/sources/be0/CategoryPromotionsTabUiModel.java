package be0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: be0.b, reason: from toString */
/* JADX INFO: compiled from: CategoryPromotionsTabUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Lbe0/b;", "", "", "urlLink", OTUXParamsKeys.OT_UX_TITLE, "", "Lbe0/d;", "categoriesList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getTitle", "c", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CategoryPromotionsTabUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String urlLink;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<CategoryPromotionsUiModel> categoriesList;

    public CategoryPromotionsTabUiModel(String urlLink, String title, List<CategoryPromotionsUiModel> list) {
        s.i(urlLink, "urlLink");
        s.i(title, "title");
        this.urlLink = urlLink;
        this.title = title;
        this.categoriesList = list;
    }

    public final List<CategoryPromotionsUiModel> a() {
        return this.categoriesList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryPromotionsTabUiModel)) {
            return false;
        }
        CategoryPromotionsTabUiModel categoryPromotionsTabUiModel = (CategoryPromotionsTabUiModel) other;
        return s.e(this.urlLink, categoryPromotionsTabUiModel.urlLink) && s.e(this.title, categoryPromotionsTabUiModel.title) && s.e(this.categoriesList, categoryPromotionsTabUiModel.categoriesList);
    }

    public int hashCode() {
        int iHashCode = ((this.urlLink.hashCode() * 31) + this.title.hashCode()) * 31;
        List<CategoryPromotionsUiModel> list = this.categoriesList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "CategoryPromotionsTabUiModel(urlLink=" + this.urlLink + ", title=" + this.title + ", categoriesList=" + this.categoriesList + ")";
    }
}
