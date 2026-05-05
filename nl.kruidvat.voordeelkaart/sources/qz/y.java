package qz;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfImageTextBannerUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0014\u001a\u0004\b&\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010\u001aR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lqz/y;", "Lpz/a;", "Lpz/b;", "properties", "Loz/d;", "backgroundImage", "", "content", "headline", "headerColor", "colorText", "localizedUrlLink", "media", "responsiveMedia", "urlLink", "Loz/c;", "button", "<init>", "(Lpz/b;Loz/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loz/d;Loz/d;Ljava/lang/String;Loz/c;)V", "c", "Loz/d;", "getBackgroundImage", "()Loz/d;", "d", "Ljava/lang/String;", "getContent", "()Ljava/lang/String;", "e", "getHeadline", "f", "getHeaderColor", "g", "getColorText", "h", "getLocalizedUrlLink", "i", "getMedia", "j", "getResponsiveMedia", "k", "getUrlLink", "l", "Loz/c;", "getButton", "()Loz/c;", "m", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y extends pz.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIImage backgroundImage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String content;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String headline;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String headerColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String colorText;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String localizedUrlLink;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIImage media;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIImage responsiveMedia;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String urlLink;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final oz.c button;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(GandalfUIComponentProperties properties, GandalfUIImage gandalfUIImage, String str, String str2, String str3, String str4, String str5, GandalfUIImage gandalfUIImage2, GandalfUIImage gandalfUIImage3, String str6, oz.c cVar) {
        super(properties);
        kotlin.jvm.internal.s.i(properties, "properties");
        this.backgroundImage = gandalfUIImage;
        this.content = str;
        this.headline = str2;
        this.headerColor = str3;
        this.colorText = str4;
        this.localizedUrlLink = str5;
        this.media = gandalfUIImage2;
        this.responsiveMedia = gandalfUIImage3;
        this.urlLink = str6;
        this.button = cVar;
    }

    public /* synthetic */ y(GandalfUIComponentProperties gandalfUIComponentProperties, GandalfUIImage gandalfUIImage, String str, String str2, String str3, String str4, String str5, GandalfUIImage gandalfUIImage2, GandalfUIImage gandalfUIImage3, String str6, oz.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(gandalfUIComponentProperties, (i11 & 2) != 0 ? null : gandalfUIImage, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : gandalfUIImage2, (i11 & 256) != 0 ? null : gandalfUIImage3, (i11 & 512) != 0 ? null : str6, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : cVar);
    }
}
