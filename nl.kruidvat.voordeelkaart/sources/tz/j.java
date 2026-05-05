package tz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.VariantSwatch;
import com.ovolab.asw.consumer2.network.model.product.VariantSwatchType;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfUIVariantSwatch.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/VariantSwatch;", "Ltz/i;", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/VariantSwatch;)Ltz/i;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    public static final GandalfUIVariantSwatch a(VariantSwatch variantSwatch) {
        s.i(variantSwatch, "<this>");
        boolean z11 = variantSwatch.getType() == VariantSwatchType.HEX_CODE;
        String value = variantSwatch.getValue();
        if (value == null) {
            value = "";
        }
        return new GandalfUIVariantSwatch(z11, value);
    }
}
