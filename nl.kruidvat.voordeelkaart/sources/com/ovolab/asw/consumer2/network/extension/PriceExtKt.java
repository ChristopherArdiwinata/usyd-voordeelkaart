package com.ovolab.asw.consumer2.network.extension;

import android.text.TextUtils;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import java.util.Arrays;
import java.util.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t0;

/* JADX INFO: compiled from: PriceExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"retrieveFormattedValue", "", "Lcom/ovolab/asw/consumer2/network/model/Price;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PriceExtKt {
    public static final String retrieveFormattedValue(Price price) {
        s.i(price, "<this>");
        try {
            t0 t0Var = t0.f45130a;
            String str = String.format("%.2f " + Currency.getInstance(price.getCurrencyIso()).getSymbol(), Arrays.copyOf(new Object[]{price.getValue()}, 1));
            s.h(str, "format(...)");
            return str;
        } catch (Exception e11) {
            e11.printStackTrace();
            return TextUtils.isEmpty(price.getFormattedValue()) ? "" : price.getFormattedValue();
        }
    }
}
