package w80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PromotionEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b'\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014¨\u0006\u0015"}, d2 = {"Lw80/c;", "Lh80/a;", "", "promotionId", "promotionName", "creativeName", "creativeSlot", "Lw80/a;", "locationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lw80/a;)V", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "c", "e", "a", "f", "Lw80/a;", "()Lw80/a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class c extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String promotionId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String promotionName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String creativeName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String creativeSlot;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final a locationId;

    public c(String str, String str2, String str3, String str4, a locationId) {
        s.i(locationId, "locationId");
        this.promotionId = str;
        this.promotionName = str2;
        this.creativeName = str3;
        this.creativeSlot = str4;
        this.locationId = locationId;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCreativeName() {
        return this.creativeName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCreativeSlot() {
        return this.creativeSlot;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPromotionId() {
        return this.promotionId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPromotionName() {
        return this.promotionName;
    }

    public /* synthetic */ c(String str, String str2, String str3, String str4, a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i11 & 16) != 0 ? b.a() : aVar);
    }
}
