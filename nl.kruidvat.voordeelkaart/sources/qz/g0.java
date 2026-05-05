package qz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfProductRecallUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0017"}, d2 = {"Lqz/g0;", "Lpz/a;", "Lpz/b;", "properties", "", "text", "titleColor", "date", "localizedUrl", "<init>", "(Lpz/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "c", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "d", "getTitleColor", "e", "getDate", "f", "getLocalizedUrl", "g", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 extends pz.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String titleColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String date;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String localizedUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(GandalfUIComponentProperties properties, String str, String str2, String str3, String str4) {
        super(properties);
        kotlin.jvm.internal.s.i(properties, "properties");
        this.text = str;
        this.titleColor = str2;
        this.date = str3;
        this.localizedUrl = str4;
    }
}
