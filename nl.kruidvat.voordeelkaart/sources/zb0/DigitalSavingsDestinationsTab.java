package zb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: zb0.h0, reason: from toString */
/* JADX INFO: compiled from: DigitalSavingsUiState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Lzb0/h0;", "", "Lzb0/g0;", "destination", "", "label", "<init>", "(Lzb0/g0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lzb0/g0;", "()Lzb0/g0;", "b", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DigitalSavingsDestinationsTab {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final g0 destination;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String label;

    public DigitalSavingsDestinationsTab(g0 destination, String label) {
        kotlin.jvm.internal.s.i(destination, "destination");
        kotlin.jvm.internal.s.i(label, "label");
        this.destination = destination;
        this.label = label;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final g0 getDestination() {
        return this.destination;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalSavingsDestinationsTab)) {
            return false;
        }
        DigitalSavingsDestinationsTab digitalSavingsDestinationsTab = (DigitalSavingsDestinationsTab) other;
        return this.destination == digitalSavingsDestinationsTab.destination && kotlin.jvm.internal.s.e(this.label, digitalSavingsDestinationsTab.label);
    }

    public int hashCode() {
        return (this.destination.hashCode() * 31) + this.label.hashCode();
    }

    public String toString() {
        return "DigitalSavingsDestinationsTab(destination=" + this.destination + ", label=" + this.label + ")";
    }
}
