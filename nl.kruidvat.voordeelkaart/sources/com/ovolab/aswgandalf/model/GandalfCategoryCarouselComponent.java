package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfCategoryCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCategoryCarouselComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "categoryItems", "", "gandalfNestedComponents", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCategoryItems", "()Ljava/lang/String;", "getGandalfNestedComponents", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfCategoryCarouselComponent extends GandalfComponent {

    @SerializedName("categoryItems")
    private final String categoryItems;

    @SerializedName("gandalfNestedComponents")
    private final List<GandalfComponent> gandalfNestedComponents;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfCategoryCarouselComponent(String str, List<? extends GandalfComponent> list) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.categoryItems = str;
        this.gandalfNestedComponents = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfCategoryCarouselComponent copy$default(GandalfCategoryCarouselComponent gandalfCategoryCarouselComponent, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfCategoryCarouselComponent.categoryItems;
        }
        if ((i11 & 2) != 0) {
            list = gandalfCategoryCarouselComponent.gandalfNestedComponents;
        }
        return gandalfCategoryCarouselComponent.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryItems() {
        return this.categoryItems;
    }

    public final List<GandalfComponent> component2() {
        return this.gandalfNestedComponents;
    }

    public final GandalfCategoryCarouselComponent copy(String categoryItems, List<? extends GandalfComponent> gandalfNestedComponents) {
        return new GandalfCategoryCarouselComponent(categoryItems, gandalfNestedComponents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfCategoryCarouselComponent)) {
            return false;
        }
        GandalfCategoryCarouselComponent gandalfCategoryCarouselComponent = (GandalfCategoryCarouselComponent) other;
        return s.e(this.categoryItems, gandalfCategoryCarouselComponent.categoryItems) && s.e(this.gandalfNestedComponents, gandalfCategoryCarouselComponent.gandalfNestedComponents);
    }

    public final String getCategoryItems() {
        return this.categoryItems;
    }

    public final List<GandalfComponent> getGandalfNestedComponents() {
        return this.gandalfNestedComponents;
    }

    public int hashCode() {
        String str = this.categoryItems;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<GandalfComponent> list = this.gandalfNestedComponents;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GandalfCategoryCarouselComponent(categoryItems=" + this.categoryItems + ", gandalfNestedComponents=" + this.gandalfNestedComponents + ')';
    }

    public /* synthetic */ GandalfCategoryCarouselComponent(String str, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, list);
    }
}
