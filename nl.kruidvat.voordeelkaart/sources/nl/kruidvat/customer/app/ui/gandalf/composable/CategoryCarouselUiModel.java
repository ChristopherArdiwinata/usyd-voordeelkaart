package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.aswgandalf.model.GandalfCategoryCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfCategoryCarouselItemComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import java.util.ArrayList;
import java.util.List;
import kotlin.C1421b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.gandalf.composable.v, reason: from toString */
/* JADX INFO: compiled from: CategoryCarouselComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B1\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e¨\u0006\u001f"}, d2 = {"Lnl/kruidvat/customer/app/ui/gandalf/composable/v;", "", "Lcom/ovolab/aswgandalf/model/GandalfCategoryCarouselComponent;", "component", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfCategoryCarouselComponent;)V", "", OTUXParamsKeys.OT_UX_TITLE, "Lv4/r1;", "titleColor", "", "Lnl/kruidvat/customer/app/ui/gandalf/composable/v$a;", "items", "(Ljava/lang/String;Lv4/r1;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lv4/r1;", "c", "()Lv4/r1;", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CategoryCarouselUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final v4.r1 titleColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Item> items;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.gandalf.composable.v$a, reason: from toString */
    /* JADX INFO: compiled from: CategoryCarouselComposable.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0018"}, d2 = {"Lnl/kruidvat/customer/app/ui/gandalf/composable/v$a;", "", "", OTUXParamsKeys.OT_UX_TITLE, "imageUrl", "categoryUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/ovolab/aswgandalf/model/GandalfCategoryCarouselItemComponent;", "component", "(Lcom/ovolab/aswgandalf/model/GandalfCategoryCarouselItemComponent;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Item {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String imageUrl;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final String categoryUrl;

        public Item() {
            this(null, null, null, 7, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCategoryUrl() {
            return this.categoryUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return kotlin.jvm.internal.s.e(this.title, item.title) && kotlin.jvm.internal.s.e(this.imageUrl, item.imageUrl) && kotlin.jvm.internal.s.e(this.categoryUrl, item.categoryUrl);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.imageUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.categoryUrl;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Item(title=" + this.title + ", imageUrl=" + this.imageUrl + ", categoryUrl=" + this.categoryUrl + ")";
        }

        public Item(String str, String str2, String str3) {
            this.title = str;
            this.imageUrl = str2;
            this.categoryUrl = str3;
        }

        public /* synthetic */ Item(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Item(GandalfCategoryCarouselItemComponent component) {
            kotlin.jvm.internal.s.i(component, "component");
            String title = component.getTitle();
            GandalfImage media = component.getMedia();
            this(title, media != null ? media.getUrl() : null, component.getCategoryUrl());
        }
    }

    public /* synthetic */ CategoryCarouselUiModel(String str, v4.r1 r1Var, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, r1Var, list);
    }

    public final List<Item> a() {
        return this.items;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final v4.r1 getTitleColor() {
        return this.titleColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryCarouselUiModel)) {
            return false;
        }
        CategoryCarouselUiModel categoryCarouselUiModel = (CategoryCarouselUiModel) other;
        return kotlin.jvm.internal.s.e(this.title, categoryCarouselUiModel.title) && kotlin.jvm.internal.s.e(this.titleColor, categoryCarouselUiModel.titleColor) && kotlin.jvm.internal.s.e(this.items, categoryCarouselUiModel.items);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        v4.r1 r1Var = this.titleColor;
        int iV = (iHashCode + (r1Var == null ? 0 : v4.r1.v(r1Var.getValue()))) * 31;
        List<Item> list = this.items;
        return iV + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "CategoryCarouselUiModel(title=" + this.title + ", titleColor=" + this.titleColor + ", items=" + this.items + ")";
    }

    private CategoryCarouselUiModel(String str, v4.r1 r1Var, List<Item> list) {
        this.title = str;
        this.titleColor = r1Var;
        this.items = list;
    }

    public CategoryCarouselUiModel(GandalfCategoryCarouselComponent component) {
        ArrayList arrayList;
        kotlin.jvm.internal.s.i(component, "component");
        String header = component.getHeader();
        String headerColor = component.getHeaderColor();
        DefaultConstructorMarker defaultConstructorMarker = null;
        v4.r1 r1VarJ = headerColor != null ? v4.r1.j(C1421b.a(headerColor)) : null;
        List<GandalfComponent> gandalfNestedComponents = component.getGandalfNestedComponents();
        if (gandalfNestedComponents != null) {
            arrayList = new ArrayList();
            for (GandalfComponent gandalfComponent : gandalfNestedComponents) {
                GandalfCategoryCarouselItemComponent gandalfCategoryCarouselItemComponent = gandalfComponent instanceof GandalfCategoryCarouselItemComponent ? (GandalfCategoryCarouselItemComponent) gandalfComponent : null;
                Item item = gandalfCategoryCarouselItemComponent != null ? new Item(gandalfCategoryCarouselItemComponent) : null;
                if (item != null) {
                    arrayList.add(item);
                }
            }
        } else {
            arrayList = null;
        }
        this(header, r1VarJ, arrayList, defaultConstructorMarker);
    }
}
