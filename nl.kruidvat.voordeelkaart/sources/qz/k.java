package qz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;
import tz.GandalfUICountdown;

/* JADX INFO: compiled from: GandalfCountdownUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b)\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010 R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b0\u0010 R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b1\u0010\u001e\u001a\u0004\b2\u0010 R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u0010 ¨\u0006;"}, d2 = {"Lqz/k;", "Lpz/a;", "Lpz/b;", "properties", "Loz/d;", "backgroundImage", "responsiveMedia", "", "content", "Loz/c;", "button", "", "gandalfPushNotification", "gandalfTextPushNotification", "gandalfTitlePushNotification", "gandalfTimingEnd", "gandalfGroups", "gandalfReschedule", "Ltz/a;", "countdown", "headerColor", "<init>", "(Lpz/b;Loz/d;Loz/d;Ljava/lang/String;Loz/c;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltz/a;Ljava/lang/String;)V", "c", "Loz/d;", "getBackgroundImage", "()Loz/d;", "d", "getResponsiveMedia", "e", "Ljava/lang/String;", "getContent", "()Ljava/lang/String;", "f", "Loz/c;", "getButton", "()Loz/c;", "g", "Ljava/lang/Boolean;", "getGandalfPushNotification", "()Ljava/lang/Boolean;", "h", "getGandalfTextPushNotification", "i", "getGandalfTitlePushNotification", "j", "getGandalfTimingEnd", "k", "getGandalfGroups", "l", "getGandalfReschedule", "m", "Ltz/a;", "getCountdown", "()Ltz/a;", "n", "getHeaderColor", "o", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k extends pz.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIImage backgroundImage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIImage responsiveMedia;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String content;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final oz.c button;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Boolean gandalfPushNotification;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String gandalfTextPushNotification;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String gandalfTitlePushNotification;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String gandalfTimingEnd;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String gandalfGroups;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final String gandalfReschedule;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final GandalfUICountdown countdown;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final String headerColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(GandalfUIComponentProperties properties, GandalfUIImage gandalfUIImage, GandalfUIImage gandalfUIImage2, String str, oz.c cVar, Boolean bool, String str2, String str3, String str4, String str5, String str6, GandalfUICountdown gandalfUICountdown, String str7) {
        super(properties);
        kotlin.jvm.internal.s.i(properties, "properties");
        this.backgroundImage = gandalfUIImage;
        this.responsiveMedia = gandalfUIImage2;
        this.content = str;
        this.button = cVar;
        this.gandalfPushNotification = bool;
        this.gandalfTextPushNotification = str2;
        this.gandalfTitlePushNotification = str3;
        this.gandalfTimingEnd = str4;
        this.gandalfGroups = str5;
        this.gandalfReschedule = str6;
        this.countdown = gandalfUICountdown;
        this.headerColor = str7;
    }
}
