package sz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;
import tz.GandalfUIProduct;

/* JADX INFO: compiled from: GandalfProductBlockSlotNestedUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001d"}, d2 = {"Lsz/i;", "Lrz/a;", "Lpz/b;", "properties", "Ltz/d;", "product", "", "gridLayoutsComponents", "Loz/e;", "horizontalLength", "verticalLength", "<init>", "(Lpz/b;Ltz/d;Ljava/lang/String;Loz/e;Loz/e;)V", "b", "Ltz/d;", "getProduct", "()Ltz/d;", "c", "Ljava/lang/String;", "getGridLayoutsComponents", "()Ljava/lang/String;", "d", "Loz/e;", "getHorizontalLength", "()Loz/e;", "e", "getVerticalLength", "f", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i extends rz.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIProduct product;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String gridLayoutsComponents;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final oz.e horizontalLength;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final oz.e verticalLength;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(GandalfUIComponentProperties properties, GandalfUIProduct product, String str, oz.e eVar, oz.e eVar2) {
        super(properties);
        s.i(properties, "properties");
        s.i(product, "product");
        this.product = product;
        this.gridLayoutsComponents = str;
        this.horizontalLength = eVar;
        this.verticalLength = eVar2;
    }
}
