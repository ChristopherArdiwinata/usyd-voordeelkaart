package hb;

import app.cash.paykit.core.exceptions.CashAppPayIntegrationException;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CashAppPay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H'¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH&¢\u0006\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lhb/a;", "", "", "Lqb/a;", "paymentActions", "", "redirectUri", "referenceId", "Ll30/j0;", "c", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "a", "()V", "Lhb/e;", "listener", "f", "(Lhb/e;)V", "e", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface a {

    /* JADX INFO: renamed from: hb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CashAppPay.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0487a {
        public static /* synthetic */ void a(a aVar, List list, String str, String str2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCustomerRequest");
            }
            if ((i11 & 4) != 0) {
                str2 = null;
            }
            aVar.c(list, str, str2);
        }
    }

    void a() throws IllegalArgumentException, CashAppPayIntegrationException;

    void c(List<? extends qb.a> paymentActions, String redirectUri, String referenceId);

    void e();

    void f(e listener);
}
