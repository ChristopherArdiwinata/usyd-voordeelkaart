package zm;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PageType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lzm/d;", "", "", "pType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "HOME_PAGE", "PRODUCT_PAGE", "CATEGORY_PAGE", "SEARCH_PAGE", "CONTENT_PAGE", "THEMATIC_PAGE", "CONVERSION", "OTHER_PAGE", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public enum d {
    HOME_PAGE("homepage"),
    PRODUCT_PAGE("product"),
    CATEGORY_PAGE("category"),
    SEARCH_PAGE("search"),
    CONTENT_PAGE("content"),
    THEMATIC_PAGE("thematic"),
    CONVERSION("conversion"),
    OTHER_PAGE("other");

    private final String pType;

    d(String str) {
        this.pType = str;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPType() {
        return this.pType;
    }
}
