package sz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import pz.GandalfUIComponentProperties;
import tz.GandalfUIProduct;

/* JADX INFO: compiled from: GandalfProductNestedUIComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u0013"}, d2 = {"Lsz/j;", "Lrz/a;", "Lpz/b;", "properties", "Ltz/d;", "product", "", "isSponsored", "<init>", "(Lpz/b;Ltz/d;Z)V", "b", "Ltz/d;", "getProduct", "()Ltz/d;", "c", "Z", "()Z", "d", "a", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends rz.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final GandalfUIProduct product;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isSponsored;

    /* JADX INFO: renamed from: sz.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GandalfProductNestedUIComponent.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lsz/j$a;", "", "<init>", "()V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "isSponsored", "Lsz/j;", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Z)Lsz/j;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a(Product product, boolean isSponsored) {
            s.i(product, "product");
            return new j(new GandalfUIComponentProperties(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null), tz.g.d(product), isSponsored);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(GandalfUIComponentProperties properties, GandalfUIProduct product, boolean z11) {
        super(properties);
        s.i(properties, "properties");
        s.i(product, "product");
        this.product = product;
        this.isSponsored = z11;
    }
}
