package ql;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import df.LookupAddress;
import kotlin.Metadata;

/* JADX INFO: renamed from: ql.x, reason: from toString */
/* JADX INFO: compiled from: AddressLookupOptionsAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\nR\u0017\u0010 \u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001f\u0010\n¨\u0006!"}, d2 = {"Lql/x;", "", "Ldf/n;", "lookupAddress", "", "isLoading", "<init>", "(Ldf/n;Z)V", "", "d", "()Ljava/lang/String;", "c", "a", "(Ldf/n;Z)Lql/x;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ldf/n;", "e", "()Ldf/n;", "b", "Z", "h", "()Z", "Ljava/lang/String;", "g", OTUXParamsKeys.OT_UX_TITLE, "f", "subtitle", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LookupOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final LookupAddress lookupAddress;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String subtitle;

    public LookupOption(LookupAddress lookupAddress, boolean z11) {
        kotlin.jvm.internal.s.i(lookupAddress, "lookupAddress");
        this.lookupAddress = lookupAddress;
        this.isLoading = z11;
        this.title = d();
        this.subtitle = c();
    }

    public static /* synthetic */ LookupOption b(LookupOption lookupOption, LookupAddress lookupAddress, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lookupAddress = lookupOption.lookupAddress;
        }
        if ((i11 & 2) != 0) {
            z11 = lookupOption.isLoading;
        }
        return lookupOption.a(lookupAddress, z11);
    }

    private final String c() {
        this.lookupAddress.a();
        throw null;
    }

    private final String d() {
        this.lookupAddress.a();
        throw null;
    }

    public final LookupOption a(LookupAddress lookupAddress, boolean isLoading) {
        kotlin.jvm.internal.s.i(lookupAddress, "lookupAddress");
        return new LookupOption(lookupAddress, isLoading);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final LookupAddress getLookupAddress() {
        return this.lookupAddress;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LookupOption)) {
            return false;
        }
        LookupOption lookupOption = (LookupOption) other;
        return kotlin.jvm.internal.s.e(this.lookupAddress, lookupOption.lookupAddress) && this.isLoading == lookupOption.isLoading;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public int hashCode() {
        return (this.lookupAddress.hashCode() * 31) + Boolean.hashCode(this.isLoading);
    }

    public String toString() {
        return "LookupOption(lookupAddress=" + this.lookupAddress + ", isLoading=" + this.isLoading + ")";
    }
}
