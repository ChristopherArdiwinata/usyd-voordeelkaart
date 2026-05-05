package we;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ne.m;
import of.FieldState;
import of.t;

/* JADX INFO: compiled from: KcpValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lwe/k;", "", "<init>", "()V", "", "birthDateOrTaxNumber", "Lof/l;", "a", "(Ljava/lang/String;)Lof/l;", "cardPassword", "b", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f84104a = new k();

    private k() {
    }

    public final FieldState<String> a(String birthDateOrTaxNumber) {
        s.i(birthDateOrTaxNumber, "birthDateOrTaxNumber");
        int length = birthDateOrTaxNumber.length();
        t invalid = ((length == 6 && pf.j.f61443a.e(birthDateOrTaxNumber, "yyMMdd")) || length == 10) ? t.b.f58004a : new t.Invalid(m.f52590t, false, 2, null);
        return new FieldState<>(birthDateOrTaxNumber, invalid);
    }

    public final FieldState<String> b(String cardPassword) {
        s.i(cardPassword, "cardPassword");
        return new FieldState<>(cardPassword, cardPassword.length() == 2 ? t.b.f58004a : new t.Invalid(m.f52591u, false, 2, null));
    }
}
