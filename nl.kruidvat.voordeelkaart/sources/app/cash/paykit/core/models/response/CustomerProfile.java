package app.cash.paykit.core.models.response;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ob.a;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: CustomerProfile.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017¨\u0006\u0018"}, d2 = {"Lapp/cash/paykit/core/models/response/CustomerProfile;", "", "", "id", "Lob/a;", "cashTag", "<init>", "(Ljava/lang/String;Lob/a;)V", "copy", "(Ljava/lang/String;Lob/a;)Lapp/cash/paykit/core/models/response/CustomerProfile;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lob/a;", "()Lob/a;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CustomerProfile {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final a cashTag;

    public CustomerProfile(@e(name = "id") String id2, @e(name = "cashtag") a cashTag) {
        s.i(id2, "id");
        s.i(cashTag, "cashTag");
        this.id = id2;
        this.cashTag = cashTag;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getCashTag() {
        return this.cashTag;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final CustomerProfile copy(@e(name = "id") String id2, @e(name = "cashtag") a cashTag) {
        s.i(id2, "id");
        s.i(cashTag, "cashTag");
        return new CustomerProfile(id2, cashTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerProfile)) {
            return false;
        }
        CustomerProfile customerProfile = (CustomerProfile) other;
        return s.e(this.id, customerProfile.id) && s.e(this.cashTag, customerProfile.cashTag);
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.cashTag.hashCode();
    }

    public String toString() {
        return "CustomerProfile(id=" + this.id + ", cashTag=" + this.cashTag + ")";
    }
}
