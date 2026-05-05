package z90;

import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FirebaseStoreLocatorSubmitEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Lz90/k;", "Lf90/a;", "", "searchTerms", "searchResultCount", "geoLocation", "geoLat", "geoLong", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Ljava/lang/String;", "c", "d", "e", "f", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String searchTerms;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String searchResultCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String geoLocation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String geoLat;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String geoLong;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String searchTerms, String searchResultCount, String str, String str2, String str3) {
        super("storelocator_submit");
        s.i(searchTerms, "searchTerms");
        s.i(searchResultCount, "searchResultCount");
        this.searchTerms = searchTerms;
        this.searchResultCount = searchResultCount;
        this.geoLocation = str;
        this.geoLat = str2;
        this.geoLong = str3;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g80.b.e(linkedHashMap, "event_type", "storelocator");
        g80.b.e(linkedHashMap, "search_term", this.searchTerms);
        g80.b.e(linkedHashMap, "search_result_count", this.searchResultCount);
        g80.b.e(linkedHashMap, "geo_location", this.geoLocation);
        g80.b.e(linkedHashMap, "geo_lat", this.geoLat);
        g80.b.e(linkedHashMap, "geo_lon", this.geoLong);
        return linkedHashMap;
    }
}
