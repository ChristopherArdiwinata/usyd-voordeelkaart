package sz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfIconLinkNestedUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lsz/f;", "Lrz/a;", "Lpz/b;", "properties", "", "linkName", "localizedUrl", "urlLink", "Loz/d;", "icon", "<init>", "(Lpz/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loz/d;)V", "b", "Ljava/lang/String;", "getLinkName", "()Ljava/lang/String;", "c", "getLocalizedUrl", "d", "getUrlLink", "e", "Loz/d;", "getIcon", "()Loz/d;", "f", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends rz.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String linkName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String localizedUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String urlLink;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIImage icon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(GandalfUIComponentProperties properties, String str, String str2, String str3, GandalfUIImage gandalfUIImage) {
        super(properties);
        s.i(properties, "properties");
        this.linkName = str;
        this.localizedUrl = str2;
        this.urlLink = str3;
        this.icon = gandalfUIImage;
    }
}
