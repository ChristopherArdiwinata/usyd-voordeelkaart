package r90;

import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: r90.a, reason: from toString */
/* JADX INFO: compiled from: FirebaseFilterItemListEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011¨\u0006 "}, d2 = {"Lr90/a;", "Lf90/a;", "", "label", "context", "action", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "", "Lg80/a;", "b", "()Ljava/util/Map;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabel", "c", "getContext", "d", "getAction", "e", "I", "getValue", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FirebaseFilterItemListEvent extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String label;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String action;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseFilterItemListEvent(String label, String context, String action, int i11) {
        super("filter_item_list");
        s.i(label, "label");
        s.i(context, "context");
        s.i(action, "action");
        this.label = label;
        this.context = context;
        this.action = action;
        this.value = i11;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g80.b.e(linkedHashMap, "event_type", "ecommerce");
        g80.b.e(linkedHashMap, "event_label", this.label);
        g80.b.e(linkedHashMap, "event_context", this.context);
        g80.b.e(linkedHashMap, "event_action", this.action);
        g80.b.c(linkedHashMap, "value", Integer.valueOf(this.value));
        return linkedHashMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirebaseFilterItemListEvent)) {
            return false;
        }
        FirebaseFilterItemListEvent firebaseFilterItemListEvent = (FirebaseFilterItemListEvent) other;
        return s.e(this.label, firebaseFilterItemListEvent.label) && s.e(this.context, firebaseFilterItemListEvent.context) && s.e(this.action, firebaseFilterItemListEvent.action) && this.value == firebaseFilterItemListEvent.value;
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.context.hashCode()) * 31) + this.action.hashCode()) * 31) + Integer.hashCode(this.value);
    }

    public String toString() {
        return "FirebaseFilterItemListEvent(label=" + this.label + ", context=" + this.context + ", action=" + this.action + ", value=" + this.value + ")";
    }
}
