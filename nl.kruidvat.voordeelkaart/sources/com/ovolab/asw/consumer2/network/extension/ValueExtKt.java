package com.ovolab.asw.consumer2.network.extension;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Query;
import com.ovolab.asw.consumer2.network.model.product.Value;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ValueExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getQueryValue", "", "Lcom/ovolab/asw/consumer2/network/model/product/Value;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ValueExtKt {
    public static final String getQueryValue(Value value) {
        Query query;
        s.i(value, "<this>");
        Query query2 = value.getQuery();
        if (query2 == null || (query = query2.getQuery()) == null) {
            return null;
        }
        return query.getValue();
    }
}
