package rk;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.o;
import of.t;

/* JADX INFO: compiled from: SepaOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0019"}, d2 = {"Lrk/c;", "Lof/o;", "", "ownerName", "ibanNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lrk/a;", "iban", "Lof/l;", "d", "(Ljava/lang/String;Lrk/a;)Lof/l;", "a", "Lof/l;", "b", "()Lof/l;", "ownerNameField", "ibanNumberField", "c", "Lrk/a;", "getIban", "()Lrk/a;", "", "()Z", "isValid", "sepa_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> ownerNameField;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> ibanNumberField;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a iban;

    public c(String ownerName, String ibanNumber) {
        s.i(ownerName, "ownerName");
        s.i(ibanNumber, "ibanNumber");
        this.ownerNameField = new FieldState<>(ownerName, ownerName.length() == 0 ? new t.Invalid(nk.c.f52786a, false, 2, null) : t.b.f58004a);
        a aVarE = a.INSTANCE.e(ibanNumber);
        this.iban = aVarE;
        this.ibanNumberField = d(ibanNumber, aVarE);
    }

    private final FieldState<String> d(String ibanNumber, a iban) {
        return new FieldState<>(ibanNumber, iban != null ? t.b.f58004a : new t.Invalid(nk.c.f52787b, false, 2, null));
    }

    public final FieldState<String> a() {
        return this.ibanNumberField;
    }

    public final FieldState<String> b() {
        return this.ownerNameField;
    }

    public boolean c() {
        return this.ownerNameField.getValidation().a() && this.ibanNumberField.getValidation().a();
    }
}
