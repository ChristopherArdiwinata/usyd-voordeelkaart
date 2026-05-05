package of;

import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: of.p, reason: from toString */
/* JADX INFO: compiled from: SessionInstallmentConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R'\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lof/p;", "", "", "", "Lof/q;", "installmentOptions", "", "showInstallmentAmount", "<init>", "(Ljava/util/Map;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SessionInstallmentConfiguration {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Map<String, SessionInstallmentOptionsParams> installmentOptions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean showInstallmentAmount;

    public SessionInstallmentConfiguration(Map<String, SessionInstallmentOptionsParams> map, Boolean bool) {
        this.installmentOptions = map;
        this.showInstallmentAmount = bool;
    }

    public final Map<String, SessionInstallmentOptionsParams> a() {
        return this.installmentOptions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getShowInstallmentAmount() {
        return this.showInstallmentAmount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionInstallmentConfiguration)) {
            return false;
        }
        SessionInstallmentConfiguration sessionInstallmentConfiguration = (SessionInstallmentConfiguration) other;
        return kotlin.jvm.internal.s.e(this.installmentOptions, sessionInstallmentConfiguration.installmentOptions) && kotlin.jvm.internal.s.e(this.showInstallmentAmount, sessionInstallmentConfiguration.showInstallmentAmount);
    }

    public int hashCode() {
        Map<String, SessionInstallmentOptionsParams> map = this.installmentOptions;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Boolean bool = this.showInstallmentAmount;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SessionInstallmentConfiguration(installmentOptions=" + this.installmentOptions + ", showInstallmentAmount=" + this.showInstallmentAmount + ")";
    }
}
