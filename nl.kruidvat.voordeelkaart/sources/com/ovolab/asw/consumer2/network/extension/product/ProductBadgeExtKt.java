package com.ovolab.asw.consumer2.network.extension.product;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import b7.a;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.ProductBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ProductBadgeExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"getBackgroundColor", "", "Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;", "context", "Landroid/content/Context;", "getTextColor", "(Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;)Ljava/lang/Integer;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ProductBadgeExtKt {
    public static final int getBackgroundColor(ProductBadge productBadge, Context context) {
        s.i(productBadge, "<this>");
        s.i(context, "context");
        return TextUtils.isEmpty(productBadge.getBackgroundColorHexCode()) ? a.d(context, android.R.color.transparent) : Color.parseColor(productBadge.getBackgroundColorHexCode());
    }

    public static final Integer getTextColor(ProductBadge productBadge) {
        s.i(productBadge, "<this>");
        if (TextUtils.isEmpty(productBadge.getTextColorHexCode())) {
            return null;
        }
        return Integer.valueOf(Color.parseColor(productBadge.getTextColorHexCode()));
    }
}
