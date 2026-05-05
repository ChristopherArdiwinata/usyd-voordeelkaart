package l90;

import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FirebaseGenericButtonEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Ll90/a;", "Lf90/a;", "", "clickText", "clickUrl", "location", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Ljava/lang/String;", "getClickText", "()Ljava/lang/String;", "c", "getClickUrl", "d", "getLocation", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String clickText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String clickUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String location;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String clickText, String str, String str2) {
        super("button");
        s.i(clickText, "clickText");
        this.clickText = clickText;
        this.clickUrl = str;
        this.location = str2;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g80.b.e(linkedHashMap, "event", "button");
        g80.b.e(linkedHashMap, "event_type", "element");
        g80.b.e(linkedHashMap, "click_text", b.b(this.clickText));
        g80.b.e(linkedHashMap, "click_url", this.clickUrl);
        String str = this.location;
        if (str == null) {
            str = "in_page";
        }
        g80.b.e(linkedHashMap, "location", str);
        return linkedHashMap;
    }
}
