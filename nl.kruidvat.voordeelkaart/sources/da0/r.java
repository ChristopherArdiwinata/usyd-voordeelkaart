package da0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ReviewSorting.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lda0/r;", "", "", "displayTextResource", "", "apiValue", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "c", "()I", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "NEWEST", "MOST_HELPFUL", "HIGHEST_RATING", "MEDIA_SORT", "LOWEST_RATING", "OLDEST", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ r[] $VALUES;
    private final String apiValue;
    private final int displayTextResource;
    public static final r NEWEST = new r("NEWEST", 0, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_sort_newest, "Newest");
    public static final r MOST_HELPFUL = new r("MOST_HELPFUL", 1, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_sort_most_helpful, "MostHelpful");
    public static final r HIGHEST_RATING = new r("HIGHEST_RATING", 2, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_sort_highest_rating, "HighestRating");
    public static final r MEDIA_SORT = new r("MEDIA_SORT", 3, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_sort_media_sort, "MediaSort");
    public static final r LOWEST_RATING = new r("LOWEST_RATING", 4, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_sort_lowest_rating, "LowestRating");
    public static final r OLDEST = new r("OLDEST", 5, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_sort_oldest, "Oldest");

    static {
        r[] rVarArrA = a();
        $VALUES = rVarArrA;
        $ENTRIES = r30.b.a(rVarArrA);
    }

    private r(String str, int i11, int i12, String str2) {
        this.displayTextResource = i12;
        this.apiValue = str2;
    }

    private static final /* synthetic */ r[] a() {
        return new r[]{NEWEST, MOST_HELPFUL, HIGHEST_RATING, MEDIA_SORT, LOWEST_RATING, OLDEST};
    }

    public static r30.a<r> d() {
        return $ENTRIES;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getApiValue() {
        return this.apiValue;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getDisplayTextResource() {
        return this.displayTextResource;
    }
}
