package sz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import oz.GandalfUIArticle;
import pz.GandalfUIComponentProperties;

/* JADX INFO: compiled from: GandalfContentHubTileNestedUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lsz/d;", "Lrz/a;", "Lpz/b;", "properties", "Loz/a;", "article", "<init>", "(Lpz/b;Loz/a;)V", "b", "Loz/a;", "getArticle", "()Loz/a;", "c", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends rz.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIArticle article;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(GandalfUIComponentProperties properties, GandalfUIArticle gandalfUIArticle) {
        super(properties);
        s.i(properties, "properties");
        this.article = gandalfUIArticle;
    }
}
