package hb;

import app.cash.paykit.core.models.analytics.EventStream2Response;
import app.cash.paykit.core.models.response.CustomerTopLevelResponse;
import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NetworkManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J?\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lhb/g;", "", "", "clientId", "", "Lqb/a;", "paymentActions", "redirectUri", "referenceId", "Lnb/a;", "Lapp/cash/paykit/core/models/response/CustomerTopLevelResponse;", "a", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lnb/a;", "requestId", "b", "(Ljava/lang/String;Ljava/lang/String;)Lnb/a;", "eventsAsJson", "Lapp/cash/paykit/core/models/analytics/EventStream2Response;", "c", "(Ljava/util/List;)Lnb/a;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface g {
    nb.a<CustomerTopLevelResponse> a(String clientId, List<? extends qb.a> paymentActions, String redirectUri, String referenceId) throws IOException;

    nb.a<CustomerTopLevelResponse> b(String clientId, String requestId);

    nb.a<EventStream2Response> c(List<String> eventsAsJson);
}
