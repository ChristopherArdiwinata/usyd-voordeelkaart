package sz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfColoredBannerNestedUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lsz/c;", "Lrz/a;", "Lpz/b;", "properties", "Loz/d;", "media", "", "url", "localizedURLLink", "<init>", "(Lpz/b;Loz/d;Ljava/lang/String;Ljava/lang/String;)V", "b", "Loz/d;", "getMedia", "()Loz/d;", "c", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "d", "getLocalizedURLLink", "e", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends rz.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIImage media;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String url;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String localizedURLLink;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(GandalfUIComponentProperties properties, GandalfUIImage gandalfUIImage, String str, String str2) {
        super(properties);
        s.i(properties, "properties");
        this.media = gandalfUIImage;
        this.url = str;
        this.localizedURLLink = str2;
    }
}
