package u80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: u80.a, reason: from toString */
/* JADX INFO: compiled from: FilterItemListEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ:\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"Lu80/a;", "Lh80/a;", "", "groupName", "itemName", "", "isSelecting", "", "itemsCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;)V", "a", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;)Lu80/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "c", "d", "Z", "f", "()Z", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FilterItemListEvent extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String groupName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String itemName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSelecting;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer itemsCount;

    public FilterItemListEvent(String groupName, String itemName, boolean z11, Integer num) {
        s.i(groupName, "groupName");
        s.i(itemName, "itemName");
        this.groupName = groupName;
        this.itemName = itemName;
        this.isSelecting = z11;
        this.itemsCount = num;
    }

    public static /* synthetic */ FilterItemListEvent b(FilterItemListEvent filterItemListEvent, String str, String str2, boolean z11, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = filterItemListEvent.groupName;
        }
        if ((i11 & 2) != 0) {
            str2 = filterItemListEvent.itemName;
        }
        if ((i11 & 4) != 0) {
            z11 = filterItemListEvent.isSelecting;
        }
        if ((i11 & 8) != 0) {
            num = filterItemListEvent.itemsCount;
        }
        return filterItemListEvent.a(str, str2, z11, num);
    }

    public final FilterItemListEvent a(String groupName, String itemName, boolean isSelecting, Integer itemsCount) {
        s.i(groupName, "groupName");
        s.i(itemName, "itemName");
        return new FilterItemListEvent(groupName, itemName, isSelecting, itemsCount);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getItemsCount() {
        return this.itemsCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterItemListEvent)) {
            return false;
        }
        FilterItemListEvent filterItemListEvent = (FilterItemListEvent) other;
        return s.e(this.groupName, filterItemListEvent.groupName) && s.e(this.itemName, filterItemListEvent.itemName) && this.isSelecting == filterItemListEvent.isSelecting && s.e(this.itemsCount, filterItemListEvent.itemsCount);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsSelecting() {
        return this.isSelecting;
    }

    public int hashCode() {
        int iHashCode = ((((this.groupName.hashCode() * 31) + this.itemName.hashCode()) * 31) + Boolean.hashCode(this.isSelecting)) * 31;
        Integer num = this.itemsCount;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "FilterItemListEvent(groupName=" + this.groupName + ", itemName=" + this.itemName + ", isSelecting=" + this.isSelecting + ", itemsCount=" + this.itemsCount + ")";
    }
}
