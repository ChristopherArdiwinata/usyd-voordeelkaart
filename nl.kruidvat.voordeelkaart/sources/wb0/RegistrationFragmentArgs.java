package wb0;

import android.os.Bundle;
import com.adyen.threeds2.R;
import kotlin.InterfaceC1887w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: wb0.v, reason: from toString */
/* JADX INFO: compiled from: RegistrationFragmentArgs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, d2 = {"Lwb0/v;", "Le9/w;", "", "showPasswordResetConfirmation", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class RegistrationFragmentArgs implements InterfaceC1887w {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showPasswordResetConfirmation;

    /* JADX INFO: renamed from: wb0.v$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RegistrationFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lwb0/v$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lwb0/v;", "a", "(Landroid/os/Bundle;)Lwb0/v;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RegistrationFragmentArgs a(Bundle bundle) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            bundle.setClassLoader(RegistrationFragmentArgs.class.getClassLoader());
            return new RegistrationFragmentArgs(bundle.containsKey("showPasswordResetConfirmation") ? bundle.getBoolean("showPasswordResetConfirmation") : false);
        }

        private Companion() {
        }
    }

    public RegistrationFragmentArgs() {
        this(false, 1, null);
    }

    public static final RegistrationFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getShowPasswordResetConfirmation() {
        return this.showPasswordResetConfirmation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RegistrationFragmentArgs) && this.showPasswordResetConfirmation == ((RegistrationFragmentArgs) other).showPasswordResetConfirmation;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showPasswordResetConfirmation);
    }

    public String toString() {
        return "RegistrationFragmentArgs(showPasswordResetConfirmation=" + this.showPasswordResetConfirmation + ")";
    }

    public RegistrationFragmentArgs(boolean z11) {
        this.showPasswordResetConfirmation = z11;
    }

    public /* synthetic */ RegistrationFragmentArgs(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11);
    }
}
