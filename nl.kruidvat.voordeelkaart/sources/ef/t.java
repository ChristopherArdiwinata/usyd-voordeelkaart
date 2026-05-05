package ef;

import androidx.view.s0;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PaymentDataRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u000b\"\u0004\b\u000e\u0010\r¨\u0006\u0010"}, d2 = {"Lef/t;", "", "Landroidx/lifecycle/s0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/s0;)V", "a", "Landroidx/lifecycle/s0;", "", "paymentData", "b", "()Ljava/lang/String;", "d", "(Ljava/lang/String;)V", "c", "nativeRedirectData", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    public t(s0 savedStateHandle) {
        kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
    }

    public final String a() {
        return (String) this.savedStateHandle.a("native_redirect_data");
    }

    public final String b() {
        return (String) this.savedStateHandle.a("payment_data");
    }

    public final void c(String str) {
        this.savedStateHandle.c("native_redirect_data", str);
    }

    public final void d(String str) {
        this.savedStateHandle.c("payment_data", str);
    }
}
