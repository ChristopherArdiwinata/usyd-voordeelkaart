package g90;

import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FirebaseSubItemSelectEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lg90/k;", "Lf90/a;", "", "eventName", "<init>", "(Ljava/lang/String;)V", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String eventName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String eventName) {
        super("sub_item_select");
        s.i(eventName, "eventName");
        this.eventName = eventName;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g80.b.e(linkedHashMap, "event_type", "navigation");
        g80.b.e(linkedHashMap, "click_text", this.eventName);
        return linkedHashMap;
    }
}
