package r90;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import u80.FilterItemListEvent;

/* JADX INFO: compiled from: FirebaseFilterItemListEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lu80/a;", "Lr90/a;", "a", "(Lu80/a;)Lr90/a;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final FirebaseFilterItemListEvent a(FilterItemListEvent filterItemListEvent) {
        s.i(filterItemListEvent, "<this>");
        String groupName = filterItemListEvent.getGroupName();
        String itemName = filterItemListEvent.getItemName();
        String str = filterItemListEvent.getIsSelecting() ? "select" : "unselect";
        Integer itemsCount = filterItemListEvent.getItemsCount();
        return new FirebaseFilterItemListEvent(groupName, itemName, str, itemsCount != null ? itemsCount.intValue() : 0);
    }
}
