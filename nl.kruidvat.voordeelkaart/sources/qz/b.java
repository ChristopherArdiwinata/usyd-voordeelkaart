package qz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfBlocksGridUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lqz/b;", "Lpz/a;", "La70/c;", "Lrz/a;", "nestedComponents", "", "gridLayoutsComponents", "Lpz/b;", "properties", "<init>", "(La70/c;Ljava/lang/String;Lpz/b;)V", "c", "La70/c;", "getNestedComponents", "()La70/c;", "d", "Ljava/lang/String;", "getGridLayoutsComponents", "()Ljava/lang/String;", "e", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends pz.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a70.c<rz.a> nestedComponents;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String gridLayoutsComponents;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(a70.c<? extends rz.a> nestedComponents, String str, GandalfUIComponentProperties properties) {
        super(properties);
        kotlin.jvm.internal.s.i(nestedComponents, "nestedComponents");
        kotlin.jvm.internal.s.i(properties, "properties");
        this.nestedComponents = nestedComponents;
        this.gridLayoutsComponents = str;
    }
}
