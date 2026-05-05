package sz;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfPromoBannerNestedUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b+\b\u0007\u0018\u0000 ?2\u00020\u0001:\u00017B\u009d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001cR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u001a\u001a\u0004\b*\u0010\u001cR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010 R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u001a\u001a\u0004\b0\u0010\u001cR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u001a\u001a\u0004\b:\u0010\u001cR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lsz/k;", "Lrz/a;", "Lpz/b;", "properties", "", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Loz/d;", "backgroundImage", "content", "headline", "headerColor", "colorText", "localizedUrlLink", "media", "responsiveMedia", "urlLink", "Loz/c;", "button", "Lsz/j;", "product", "alternativeText", "", "aspectRatio", "<init>", "(Lpz/b;Ljava/lang/String;Loz/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loz/d;Loz/d;Ljava/lang/String;Loz/c;Lsz/j;Ljava/lang/String;Ljava/lang/Float;)V", "b", "Ljava/lang/String;", "getBackgroundColor", "()Ljava/lang/String;", "c", "Loz/d;", "getBackgroundImage", "()Loz/d;", "d", "getContent", "e", "getHeadline", "f", "getHeaderColor", "g", "getColorText", "h", "getLocalizedUrlLink", "i", "getMedia", "j", "getResponsiveMedia", "k", "getUrlLink", "l", "Loz/c;", "getButton", "()Loz/c;", "m", "Lsz/j;", "a", "()Lsz/j;", "n", "getAlternativeText", "o", "Ljava/lang/Float;", "getAspectRatio", "()Ljava/lang/Float;", "p", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k extends rz.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String backgroundColor;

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

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final j product;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final String alternativeText;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Float aspectRatio;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(GandalfUIComponentProperties properties, String str, GandalfUIImage gandalfUIImage, String str2, String str3, String str4, String str5, String str6, GandalfUIImage gandalfUIImage2, GandalfUIImage gandalfUIImage3, String str7, oz.c cVar, j jVar, String str8, Float f11) {
        super(properties);
        s.i(properties, "properties");
        this.backgroundColor = str;
        this.backgroundImage = gandalfUIImage;
        this.content = str2;
        this.headline = str3;
        this.headerColor = str4;
        this.colorText = str5;
        this.localizedUrlLink = str6;
        this.media = gandalfUIImage2;
        this.responsiveMedia = gandalfUIImage3;
        this.urlLink = str7;
        this.button = cVar;
        this.product = jVar;
        this.alternativeText = str8;
        this.aspectRatio = f11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final j getProduct() {
        return this.product;
    }

    public /* synthetic */ k(GandalfUIComponentProperties gandalfUIComponentProperties, String str, GandalfUIImage gandalfUIImage, String str2, String str3, String str4, String str5, String str6, GandalfUIImage gandalfUIImage2, GandalfUIImage gandalfUIImage3, String str7, oz.c cVar, j jVar, String str8, Float f11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(gandalfUIComponentProperties, str, gandalfUIImage, str2, str3, str4, str5, str6, gandalfUIImage2, gandalfUIImage3, str7, cVar, jVar, str8, (i11 & 16384) != 0 ? gandalfUIComponentProperties.getGandalfRatio() : f11);
    }
}
