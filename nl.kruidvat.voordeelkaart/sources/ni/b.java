package ni;

import com.adyen.threeds2.R;
import fh.i;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;

/* JADX INFO: compiled from: MealVoucherFRValidator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lni/b;", "Lfh/i;", "<init>", "()V", "", "number", "Lof/l;", "b", "(Ljava/lang/String;)Lof/l;", "pin", "c", "expiryDate", "a", "meal-voucher-fr_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements i {
    @Override // fh.i
    public FieldState<String> a(String expiryDate) {
        s.i(expiryDate, "expiryDate");
        return a.f52746a.a(expiryDate);
    }

    @Override // fh.i
    public FieldState<String> b(String number) {
        s.i(number, "number");
        return a.f52746a.b(number);
    }

    @Override // fh.i
    public FieldState<String> c(String pin) {
        s.i(pin, "pin");
        return a.f52746a.c(pin);
    }
}
