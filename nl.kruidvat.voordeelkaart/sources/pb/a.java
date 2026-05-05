package pb;

import app.cash.paykit.core.models.common.Action;
import app.cash.paykit.core.models.request.CustomerRequestData;
import app.cash.paykit.core.models.sdk.CashAppPayCurrency;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import qb.a;

/* JADX INFO: compiled from: CustomerRequestDataFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lpb/a;", "", "<init>", "()V", "", "clientId", "Lqb/a$a;", "onFileAction", "Lapp/cash/paykit/core/models/common/Action;", "c", "(Ljava/lang/String;Lqb/a$a;)Lapp/cash/paykit/core/models/common/Action;", "Lqb/a$b;", "oneTimeAction", "d", "(Ljava/lang/String;Lqb/a$b;)Lapp/cash/paykit/core/models/common/Action;", "redirectUri", "referenceId", "", "Lqb/a;", "paymentActions", "", "isRequestUpdate", "Lapp/cash/paykit/core/models/request/CustomerRequestData;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)Lapp/cash/paykit/core/models/request/CustomerRequestData;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f61164a = new a();

    private a() {
    }

    public static /* synthetic */ CustomerRequestData b(a aVar, String str, String str2, String str3, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        return aVar.a(str, str2, str3, list, z11);
    }

    private final Action c(String clientId, a.OnFileAction onFileAction) {
        String scopeId = onFileAction.getScopeId();
        String str = scopeId == null ? clientId : scopeId;
        String accountReferenceId = onFileAction.getAccountReferenceId();
        return new Action(null, null, str, "ON_FILE_PAYMENT", accountReferenceId != null ? new ob.a(accountReferenceId) : null, 3, null);
    }

    private final Action d(String clientId, a.OneTimeAction oneTimeAction) {
        String scopeId = oneTimeAction.getScopeId();
        String str = scopeId == null ? clientId : scopeId;
        Integer amount = oneTimeAction.getAmount();
        CashAppPayCurrency currency = oneTimeAction.getCurrency();
        return new Action(amount, currency != null ? currency.getBackendValue() : null, str, "ONE_TIME_PAYMENT", null, 16, null);
    }

    public final CustomerRequestData a(String clientId, String redirectUri, String referenceId, List<? extends qb.a> paymentActions, boolean isRequestUpdate) {
        s.i(clientId, "clientId");
        s.i(paymentActions, "paymentActions");
        ArrayList arrayList = new ArrayList(paymentActions.size());
        for (qb.a aVar : paymentActions) {
            if (aVar instanceof a.OnFileAction) {
                arrayList.add(c(clientId, (a.OnFileAction) aVar));
            } else if (aVar instanceof a.OneTimeAction) {
                arrayList.add(d(clientId, (a.OneTimeAction) aVar));
            }
        }
        if (isRequestUpdate) {
            return new CustomerRequestData(arrayList, null, null, referenceId != null ? new ob.a(referenceId) : null);
        }
        return new CustomerRequestData(arrayList, "IN_APP", redirectUri != null ? new ob.a(redirectUri) : null, referenceId != null ? new ob.a(referenceId) : null);
    }
}
