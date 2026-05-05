package sz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfBannerBlockSlotNestedUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!¨\u0006&"}, d2 = {"Lsz/a;", "Lrz/a;", "Lpz/b;", "properties", "Lsz/k;", "banner", "", "buttonText", "content", "gridLayoutsComponents", "urlLink", "Loz/e;", "horizontalLength", "verticalLength", "<init>", "(Lpz/b;Lsz/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loz/e;Loz/e;)V", "b", "Lsz/k;", "getBanner", "()Lsz/k;", "c", "Ljava/lang/String;", "getButtonText", "()Ljava/lang/String;", "d", "getContent", "e", "getGridLayoutsComponents", "f", "getUrlLink", "g", "Loz/e;", "getHorizontalLength", "()Loz/e;", "h", "getVerticalLength", "i", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends rz.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k banner;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String buttonText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String content;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String gridLayoutsComponents;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String urlLink;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final oz.e horizontalLength;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final oz.e verticalLength;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(GandalfUIComponentProperties properties, k kVar, String str, String str2, String str3, String str4, oz.e eVar, oz.e eVar2) {
        super(properties);
        s.i(properties, "properties");
        this.banner = kVar;
        this.buttonText = str;
        this.content = str2;
        this.gridLayoutsComponents = str3;
        this.urlLink = str4;
        this.horizontalLength = eVar;
        this.verticalLength = eVar2;
    }
}
