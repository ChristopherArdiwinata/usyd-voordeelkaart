package ei;

import ai.g;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.o;
import of.t;
import pf.p;

/* JADX INFO: compiled from: MBWayOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lei/b;", "Lof/o;", "", "mobilePhoneNumber", "<init>", "(Ljava/lang/String;)V", "mobileNumber", "Lof/l;", "c", "(Ljava/lang/String;)Lof/l;", "a", "Lof/l;", "()Lof/l;", "mobilePhoneNumberFieldState", "", "b", "()Z", "isValid", "mbway_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> mobilePhoneNumberFieldState;

    public b(String mobilePhoneNumber) {
        s.i(mobilePhoneNumber, "mobilePhoneNumber");
        this.mobilePhoneNumberFieldState = c(mobilePhoneNumber);
    }

    private final FieldState<String> c(String mobileNumber) {
        return (mobileNumber.length() <= 0 || !p.f61449a.c(mobileNumber)) ? new FieldState<>(mobileNumber, new t.Invalid(g.f2358a, false, 2, null)) : new FieldState<>(mobileNumber, t.b.f58004a);
    }

    public final FieldState<String> a() {
        return this.mobilePhoneNumberFieldState;
    }

    public boolean b() {
        return this.mobilePhoneNumberFieldState.getValidation().a();
    }
}
