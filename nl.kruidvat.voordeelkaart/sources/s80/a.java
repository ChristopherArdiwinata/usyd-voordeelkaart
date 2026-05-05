package s80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ActivateNotificationEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0013"}, d2 = {"Ls80/a;", "Lh80/a;", "", "eventLabel", "contentName", "Ls80/d;", "contentType", "location", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ls80/d;Ljava/lang/String;)V", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "a", "d", "Ls80/d;", "()Ls80/d;", "e", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String eventLabel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String contentName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final d contentType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String location;

    public a(String eventLabel, String contentName, d contentType, String location) {
        s.i(eventLabel, "eventLabel");
        s.i(contentName, "contentName");
        s.i(contentType, "contentType");
        s.i(location, "location");
        this.eventLabel = eventLabel;
        this.contentName = contentName;
        this.contentType = contentType;
        this.location = location;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContentName() {
        return this.contentName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEventLabel() {
        return this.eventLabel;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLocation() {
        return this.location;
    }
}
