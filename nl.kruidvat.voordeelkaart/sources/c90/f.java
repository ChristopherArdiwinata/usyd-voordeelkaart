package c90;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: StoreLocatorSubmitEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\n\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u000e\u0010\r¨\u0006\u0012"}, d2 = {"Lc90/f;", "Lh80/a;", "", "searchTerms", "searchResultCount", "geoLocation", "geoLat", "geoLong", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", "d", "a", "f", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends h80.a {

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

    public f(String searchTerms, String searchResultCount, String str, String str2, String str3) {
        s.i(searchTerms, "searchTerms");
        s.i(searchResultCount, "searchResultCount");
        this.searchTerms = searchTerms;
        this.searchResultCount = searchResultCount;
        this.geoLocation = str;
        this.geoLat = str2;
        this.geoLong = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGeoLat() {
        return this.geoLat;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getGeoLocation() {
        return this.geoLocation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getGeoLong() {
        return this.geoLong;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSearchResultCount() {
        return this.searchResultCount;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSearchTerms() {
        return this.searchTerms;
    }
}
