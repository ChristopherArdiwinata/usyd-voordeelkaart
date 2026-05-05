package ib;

import app.cash.paykit.core.models.common.Action;
import app.cash.paykit.core.models.response.CustomerResponseData;
import com.adyen.threeds2.R;
import hb.f;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PayKitAnalyticsEventDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J5\u0010\u000e\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001e\u0010\u0004¨\u0006\u001f"}, d2 = {"Lib/b;", "", "Ll30/j0;", "g", "()V", "e", "f", "", "Lqb/a;", "paymentKitActions", "Lapp/cash/paykit/core/models/common/Action;", "apiActions", "", "redirectUri", "a", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "Lhb/f;", "cashAppPayState", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "customerResponseData", "d", "(Lhb/f;Lapp/cash/paykit/core/models/response/CustomerResponseData;)V", "Lhb/f$a;", "approved", "b", "(Lhb/f$a;)V", "Lhb/f$c;", "payKitExceptionState", "c", "(Lhb/f$c;Lapp/cash/paykit/core/models/response/CustomerResponseData;)V", "shutdown", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b {
    void a(List<? extends qb.a> paymentKitActions, List<Action> apiActions, String redirectUri);

    void b(f.a approved);

    void c(f.c payKitExceptionState, CustomerResponseData customerResponseData);

    void d(f cashAppPayState, CustomerResponseData customerResponseData);

    void e();

    void f();

    void g();

    void shutdown();
}
