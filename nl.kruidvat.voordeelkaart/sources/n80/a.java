package n80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GenericButtonEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\b\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\f\u0010\u000b¨\u0006\u000e"}, d2 = {"Ln80/a;", "Lh80/a;", "", "clickText", "clickUrl", "location", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "b", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String clickText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String clickUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String location;

    public a(String clickText, String str, String str2) {
        s.i(clickText, "clickText");
        this.clickText = clickText;
        this.clickUrl = str;
        this.location = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getClickText() {
        return this.clickText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getClickUrl() {
        return this.clickUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    public /* synthetic */ a(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3);
    }
}
