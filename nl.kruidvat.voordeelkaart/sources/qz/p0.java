package qz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfTextUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0018"}, d2 = {"Lqz/p0;", "Lpz/a;", "Lpz/b;", "properties", "La70/c;", "Lsz/f;", "nestedUIComponents", "", "localizedUrl", "urlLink", "<init>", "(Lpz/b;La70/c;Ljava/lang/String;Ljava/lang/String;)V", "c", "La70/c;", "getNestedUIComponents", "()La70/c;", "d", "Ljava/lang/String;", "getLocalizedUrl", "()Ljava/lang/String;", "e", "getUrlLink", "f", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p0 extends pz.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a70.c<sz.f> nestedUIComponents;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String localizedUrl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String urlLink;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(GandalfUIComponentProperties properties, a70.c<sz.f> nestedUIComponents, String str, String str2) {
        super(properties);
        kotlin.jvm.internal.s.i(properties, "properties");
        kotlin.jvm.internal.s.i(nestedUIComponents, "nestedUIComponents");
        this.nestedUIComponents = nestedUIComponents;
        this.localizedUrl = str;
        this.urlLink = str2;
    }
}
