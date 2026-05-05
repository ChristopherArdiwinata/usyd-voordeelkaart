package r90;

import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: r90.e, reason: from toString */
/* JADX INFO: compiled from: FirebaseFilterItemSearchEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\f¨\u0006\u0019"}, d2 = {"Lr90/e;", "Lf90/a;", "", "label", "context", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Lg80/a;", "b", "()Ljava/util/Map;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabel", "c", "getContext", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FirebaseFilterItemSearchEvent extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String label;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseFilterItemSearchEvent(String label, String context) {
        super("filter_item_search");
        s.i(label, "label");
        s.i(context, "context");
        this.label = label;
        this.context = context;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g80.b.e(linkedHashMap, "event_type", "ecommerce");
        g80.b.e(linkedHashMap, "event_label", this.label);
        g80.b.e(linkedHashMap, "event_context", this.context);
        return linkedHashMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirebaseFilterItemSearchEvent)) {
            return false;
        }
        FirebaseFilterItemSearchEvent firebaseFilterItemSearchEvent = (FirebaseFilterItemSearchEvent) other;
        return s.e(this.label, firebaseFilterItemSearchEvent.label) && s.e(this.context, firebaseFilterItemSearchEvent.context);
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.context.hashCode();
    }

    public String toString() {
        return "FirebaseFilterItemSearchEvent(label=" + this.label + ", context=" + this.context + ")";
    }
}
