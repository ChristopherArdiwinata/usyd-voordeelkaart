package la0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConfigurationsControllerExtension.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "", "a", "(Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final Object a(ConfigurationsController configurationsController, Continuation<? super Boolean> continuation) {
        return configurationsController.getBooleanValue("multi.roundels.product.enabled", continuation);
    }
}
