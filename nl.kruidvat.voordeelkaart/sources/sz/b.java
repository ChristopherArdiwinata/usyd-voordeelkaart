package sz;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;
import v4.r1;

/* JADX INFO: compiled from: GandalfCategoryFeatureNestedUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\"BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001e¨\u0006#"}, d2 = {"Lsz/b;", "Lrz/a;", "Lpz/b;", "properties", "", "category", "categoryUrl", "Loz/d;", "media", "urlLink", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "headerColor", "<init>", "(Lpz/b;Ljava/lang/String;Ljava/lang/String;Loz/d;Ljava/lang/String;Lv4/r1;Lv4/r1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "Ljava/lang/String;", "getCategory", "()Ljava/lang/String;", "c", "getCategoryUrl", "d", "Loz/d;", "getMedia", "()Loz/d;", "e", "getUrlLink", "f", "Lv4/r1;", "getBackgroundColor-QN2ZGVo", "()Lv4/r1;", "g", "getHeaderColor-QN2ZGVo", "h", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends rz.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String category;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String categoryUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIImage media;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String urlLink;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final r1 backgroundColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final r1 headerColor;

    public /* synthetic */ b(GandalfUIComponentProperties gandalfUIComponentProperties, String str, String str2, GandalfUIImage gandalfUIImage, String str3, r1 r1Var, r1 r1Var2, DefaultConstructorMarker defaultConstructorMarker) {
        this(gandalfUIComponentProperties, str, str2, gandalfUIImage, str3, r1Var, r1Var2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(GandalfUIComponentProperties properties, String str, String str2, GandalfUIImage gandalfUIImage, String str3, r1 r1Var, r1 r1Var2) {
        super(properties);
        s.i(properties, "properties");
        this.category = str;
        this.categoryUrl = str2;
        this.media = gandalfUIImage;
        this.urlLink = str3;
        this.backgroundColor = r1Var;
        this.headerColor = r1Var2;
    }
}
