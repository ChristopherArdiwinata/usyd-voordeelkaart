package sz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfNavigationTabWithProductCarouselNestedUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lsz/g;", "Lrz/a;", "Lpz/b;", "properties", "La70/c;", "Lsz/j;", "products", "<init>", "(Lpz/b;La70/c;)V", "b", "La70/c;", "getProducts", "()La70/c;", "c", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends rz.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a70.c<j> products;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(GandalfUIComponentProperties properties, a70.c<j> cVar) {
        super(properties);
        s.i(properties, "properties");
        this.products = cVar;
    }
}
