package kg;

import com.adyen.checkout.components.core.Amount;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import of.DropInOverrideParams;
import wk.SessionDetails;

/* JADX INFO: compiled from: DropInOverrideParamsFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkg/c;", "", "<init>", "()V", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Lwk/a;", "sessionDetails", "Lof/k;", "a", "(Lcom/adyen/checkout/components/core/Amount;Lwk/a;)Lof/k;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f44577a = new c();

    private c() {
    }

    public final DropInOverrideParams a(Amount amount, SessionDetails sessionDetails) {
        return new DropInOverrideParams(amount, sessionDetails != null ? xk.a.f87631a.b(sessionDetails) : null, false, 4, null);
    }
}
