package com.adyen.checkout.dropin;

import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.threeds2.R;
import df.o;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SessionDropInServiceContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/adyen/checkout/dropin/e;", "", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface e {

    /* JADX INFO: compiled from: SessionDropInServiceContract.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static boolean a(e eVar, ActionComponentData actionComponentData) {
            s.i(actionComponentData, "actionComponentData");
            return false;
        }

        public static boolean b(e eVar, o<?> paymentComponentState) {
            s.i(paymentComponentState, "paymentComponentState");
            return false;
        }

        public static boolean c(e eVar, OrderRequest order, boolean z11) {
            s.i(order, "order");
            return false;
        }

        public static boolean d(e eVar) {
            return false;
        }

        public static boolean e(e eVar, o<?> state) {
            s.i(state, "state");
            return false;
        }
    }
}
