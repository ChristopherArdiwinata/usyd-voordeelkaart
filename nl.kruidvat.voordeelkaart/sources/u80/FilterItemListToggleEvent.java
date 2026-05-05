package u80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: u80.b, reason: from toString */
/* JADX INFO: compiled from: FilterItemListToggleEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Lu80/b;", "Lh80/a;", "", "groupName", "", "isExpanding", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "a", "c", "Z", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FilterItemListToggleEvent extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String groupName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isExpanding;

    public FilterItemListToggleEvent(String groupName, boolean z11) {
        s.i(groupName, "groupName");
        this.groupName = groupName;
        this.isExpanding = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsExpanding() {
        return this.isExpanding;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterItemListToggleEvent)) {
            return false;
        }
        FilterItemListToggleEvent filterItemListToggleEvent = (FilterItemListToggleEvent) other;
        return s.e(this.groupName, filterItemListToggleEvent.groupName) && this.isExpanding == filterItemListToggleEvent.isExpanding;
    }

    public int hashCode() {
        return (this.groupName.hashCode() * 31) + Boolean.hashCode(this.isExpanding);
    }

    public String toString() {
        return "FilterItemListToggleEvent(groupName=" + this.groupName + ", isExpanding=" + this.isExpanding + ")";
    }
}
