package tz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.product.ProductBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfUIProductBadge.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;", "Ltz/e;", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;)Ltz/e;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final e a(ProductBadge productBadge) {
        s.i(productBadge, "<this>");
        String label = productBadge.getLabel();
        String textColorHexCode = productBadge.getTextColorHexCode();
        String backgroundColorHexCode = productBadge.getBackgroundColorHexCode();
        ImageResource image = productBadge.getImage();
        return new e(label, textColorHexCode, backgroundColorHexCode, image != null ? image.getUrl() : null, productBadge.getHeadline());
    }
}
