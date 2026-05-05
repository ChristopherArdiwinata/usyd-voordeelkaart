package w90;

import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FirebaseViewSearchResultEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lw90/g;", "Lf90/a;", "", "searchTerm", "", "searchResultCount", "location", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Ljava/lang/String;", "c", "Ljava/lang/Integer;", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String searchTerm;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Integer searchResultCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String location;

    public g(String str, Integer num, String str2) {
        super("view_search_results");
        this.searchTerm = str;
        this.searchResultCount = num;
        this.location = str2;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g80.b.e(linkedHashMap, "event_type", "internal_search");
        g80.b.e(linkedHashMap, "event_category", "main_search");
        g80.b.e(linkedHashMap, "search_term", this.searchTerm);
        g80.b.c(linkedHashMap, "search_result_count", this.searchResultCount);
        g80.b.e(linkedHashMap, "location", this.location);
        return linkedHashMap;
    }
}
