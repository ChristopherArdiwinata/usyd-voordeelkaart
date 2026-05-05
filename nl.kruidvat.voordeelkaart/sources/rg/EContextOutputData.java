package rg;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.o;

/* JADX INFO: renamed from: rg.b, reason: from toString */
/* JADX INFO: compiled from: EContextOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lrg/b;", "Lof/o;", "Lof/l;", "", "firstNameState", "lastNameState", "phoneNumberState", "emailAddressState", "<init>", "(Lof/l;Lof/l;Lof/l;Lof/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lof/l;", "b", "()Lof/l;", "c", "d", "e", "()Z", "isValid", "econtext_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class EContextOutputData implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> firstNameState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> lastNameState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> phoneNumberState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldState<String> emailAddressState;

    public EContextOutputData(FieldState<String> firstNameState, FieldState<String> lastNameState, FieldState<String> phoneNumberState, FieldState<String> emailAddressState) {
        s.i(firstNameState, "firstNameState");
        s.i(lastNameState, "lastNameState");
        s.i(phoneNumberState, "phoneNumberState");
        s.i(emailAddressState, "emailAddressState");
        this.firstNameState = firstNameState;
        this.lastNameState = lastNameState;
        this.phoneNumberState = phoneNumberState;
        this.emailAddressState = emailAddressState;
    }

    public final FieldState<String> a() {
        return this.emailAddressState;
    }

    public final FieldState<String> b() {
        return this.firstNameState;
    }

    public final FieldState<String> c() {
        return this.lastNameState;
    }

    public final FieldState<String> d() {
        return this.phoneNumberState;
    }

    public boolean e() {
        return this.firstNameState.getValidation().a() && this.lastNameState.getValidation().a() && this.phoneNumberState.getValidation().a() && this.emailAddressState.getValidation().a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EContextOutputData)) {
            return false;
        }
        EContextOutputData eContextOutputData = (EContextOutputData) other;
        return s.e(this.firstNameState, eContextOutputData.firstNameState) && s.e(this.lastNameState, eContextOutputData.lastNameState) && s.e(this.phoneNumberState, eContextOutputData.phoneNumberState) && s.e(this.emailAddressState, eContextOutputData.emailAddressState);
    }

    public int hashCode() {
        return (((((this.firstNameState.hashCode() * 31) + this.lastNameState.hashCode()) * 31) + this.phoneNumberState.hashCode()) * 31) + this.emailAddressState.hashCode();
    }

    public String toString() {
        return "EContextOutputData(firstNameState=" + this.firstNameState + ", lastNameState=" + this.lastNameState + ", phoneNumberState=" + this.phoneNumberState + ", emailAddressState=" + this.emailAddressState + ")";
    }
}
