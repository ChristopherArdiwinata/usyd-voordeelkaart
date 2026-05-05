package zc;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.t;
import tc.h;
import x60.r;

/* JADX INFO: compiled from: ACHDirectDebitValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lzc/a;", "", "<init>", "()V", "", "accountNumber", "Lof/l;", "a", "(Ljava/lang/String;)Lof/l;", "bankLocationId", "b", "ownerName", "c", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f92951a = new a();

    private a() {
    }

    public final FieldState<String> a(String accountNumber) {
        s.i(accountNumber, "accountNumber");
        int length = accountNumber.length();
        return (4 > length || length >= 18) ? new FieldState<>(accountNumber, new t.Invalid(h.f73494c, false, 2, null)) : new FieldState<>(accountNumber, t.b.f58004a);
    }

    public final FieldState<String> b(String bankLocationId) {
        s.i(bankLocationId, "bankLocationId");
        return bankLocationId.length() == 9 ? new FieldState<>(bankLocationId, t.b.f58004a) : new FieldState<>(bankLocationId, new t.Invalid(h.f73493b, false, 2, null));
    }

    public final FieldState<String> c(String ownerName) {
        s.i(ownerName, "ownerName");
        return !r.q0(ownerName) ? new FieldState<>(ownerName, t.b.f58004a) : new FieldState<>(ownerName, new t.Invalid(h.f73492a, false, 2, null));
    }
}
