package qz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfMainBannerUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lqz/c0;", "Lpz/a;", "Lpz/b;", "properties", "", "headline", "subtitle", "colorText", "localizedUrlLink", "urlLink", "contentTitle", "contentTitleColor", "Loz/d;", "backgroundMedia", "<init>", "(Lpz/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loz/d;)V", "c", "Ljava/lang/String;", "getHeadline", "()Ljava/lang/String;", "d", "getSubtitle", "e", "getColorText", "f", "getLocalizedUrlLink", "g", "getUrlLink", "h", "getContentTitle", "i", "getContentTitleColor", "j", "Loz/d;", "getBackgroundMedia", "()Loz/d;", "k", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c0 extends pz.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String headline;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String subtitle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String colorText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String localizedUrlLink;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String urlLink;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String contentTitle;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String contentTitleColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIImage backgroundMedia;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(GandalfUIComponentProperties properties, String str, String str2, String str3, String str4, String str5, String str6, String str7, GandalfUIImage gandalfUIImage) {
        super(properties);
        kotlin.jvm.internal.s.i(properties, "properties");
        this.headline = str;
        this.subtitle = str2;
        this.colorText = str3;
        this.localizedUrlLink = str4;
        this.urlLink = str5;
        this.contentTitle = str6;
        this.contentTitleColor = str7;
        this.backgroundMedia = gandalfUIImage;
    }
}
