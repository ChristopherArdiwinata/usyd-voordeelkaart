package qz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfTextWithTitleUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lqz/q0;", "Lpz/a;", "", "headlineHtml", "Lpz/b;", "properties", "<init>", "(Ljava/lang/String;Lpz/b;)V", "c", "Ljava/lang/String;", "getHeadlineHtml", "()Ljava/lang/String;", "d", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 extends pz.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String headlineHtml;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(String str, GandalfUIComponentProperties properties) {
        super(properties);
        kotlin.jvm.internal.s.i(properties, "properties");
        this.headlineHtml = str;
    }
}
