package qz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfDigitalSavingsUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0018\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\"BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lqz/m;", "Lpz/a;", "Lpz/b;", "properties", "", "countdown", "accountId", "alternativeTitle", "image", "button", "bottomText", "", "fullCard", "<init>", "(Lpz/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "c", "Ljava/lang/String;", "getCountdown", "()Ljava/lang/String;", "d", "getAccountId", "e", "getAlternativeTitle", "f", "getImage", "g", "getButton", "h", "getBottomText", "i", "Ljava/lang/Integer;", "getFullCard", "()Ljava/lang/Integer;", "j", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m extends pz.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String countdown;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String accountId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String alternativeTitle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String image;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String button;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String bottomText;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Integer fullCard;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(GandalfUIComponentProperties properties, String str, String str2, String str3, String str4, String str5, String str6, Integer num) {
        super(properties);
        kotlin.jvm.internal.s.i(properties, "properties");
        this.countdown = str;
        this.accountId = str2;
        this.alternativeTitle = str3;
        this.image = str4;
        this.button = str5;
        this.bottomText = str6;
        this.fullCard = num;
    }
}
