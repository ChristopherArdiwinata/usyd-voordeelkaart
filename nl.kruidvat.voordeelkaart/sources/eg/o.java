package eg;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import androidx.view.result.contract.ActivityResultContract;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.checkout.dropin.internal.ui.DropInActivity;
import com.adyen.threeds2.R;
import eg.n;
import kg.SessionDropInResultContractParams;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import tk.SessionPaymentResult;

/* JADX INFO: compiled from: SessionDropInResultContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Leg/o;", "Landroidx/activity/result/contract/ActivityResultContract;", "Lkg/p;", "Leg/n;", "<init>", "()V", "", StatusResponse.RESULT_CODE, "Landroid/content/Intent;", "data", "e", "(ILandroid/content/Intent;)Leg/n;", "Landroid/content/Context;", "context", "input", "d", "(Landroid/content/Context;Lkg/p;)Landroid/content/Intent;", "intent", "f", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o extends ActivityResultContract<SessionDropInResultContractParams, n> {
    private final n e(int resultCode, Intent data) {
        if (data == null) {
            return null;
        }
        if (resultCode == 0 && data.hasExtra("error_reason")) {
            String stringExtra = data.getStringExtra("error_reason");
            if (stringExtra == null) {
                stringExtra = "";
            }
            return s.e(stringExtra, "Canceled by user") ? new n.a() : new n.b(stringExtra);
        }
        if (resultCode == -1 && data.hasExtra("session_payment_result")) {
            Parcelable parcelableExtra = data.getParcelableExtra("session_payment_result");
            if (parcelableExtra != null) {
                return new n.c((SessionPaymentResult) parcelableExtra);
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        if (resultCode == -1 && data.hasExtra("payment_result")) {
            return new n.c(new SessionPaymentResult(null, null, null, data.getStringExtra("payment_result"), null));
        }
        return null;
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, SessionDropInResultContractParams input) {
        s.i(context, "context");
        s.i(input, "input");
        return DropInActivity.INSTANCE.a(context, input.getCheckoutConfiguration(), input.getCheckoutSession(), new ComponentName(context, input.c()));
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public n c(int resultCode, Intent intent) {
        return e(resultCode, intent);
    }
}
