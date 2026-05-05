package k90;

import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FirebaseNewsletterSubscribeEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lk90/c;", "Lf90/a;", "", "label", "location", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "c", "getLocation", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String label;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String location;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String label, String location) {
        super("newsletter_subscribe");
        s.i(label, "label");
        s.i(location, "location");
        this.label = label;
        this.location = location;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g80.b.e(linkedHashMap, "event_type", "form_submit");
        g80.b.e(linkedHashMap, "location", this.location);
        g80.b.e(linkedHashMap, "event_label", this.label);
        return linkedHashMap;
    }
}
