package qz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfTitleUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u0011"}, d2 = {"Lqz/r0;", "Lpz/a;", "Lpz/b;", "properties", "", "paragraph", "colorText", "<init>", "(Lpz/b;Ljava/lang/String;Ljava/lang/String;)V", "c", "Ljava/lang/String;", "getParagraph", "()Ljava/lang/String;", "d", "getColorText", "e", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r0 extends pz.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String paragraph;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String colorText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(GandalfUIComponentProperties properties, String str, String str2) {
        super(properties);
        kotlin.jvm.internal.s.i(properties, "properties");
        this.paragraph = str;
        this.colorText = str2;
    }
}
