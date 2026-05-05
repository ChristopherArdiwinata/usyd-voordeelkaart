package jc0;

import android.os.Bundle;
import com.adyen.threeds2.R;
import kotlin.InterfaceC1887w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: jc0.j0, reason: from toString */
/* JADX INFO: compiled from: FoldersFragmentArgs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0017"}, d2 = {"Ljc0/j0;", "Le9/w;", "", "openPtlp", "", "selectedTab", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Ljava/lang/String;", "c", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FoldersFragmentArgs implements InterfaceC1887w {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean openPtlp;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String selectedTab;

    /* JADX INFO: renamed from: jc0.j0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FoldersFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljc0/j0$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Ljc0/j0;", "a", "(Landroid/os/Bundle;)Ljc0/j0;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FoldersFragmentArgs a(Bundle bundle) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            bundle.setClassLoader(FoldersFragmentArgs.class.getClassLoader());
            return new FoldersFragmentArgs(bundle.containsKey("openPtlp") ? bundle.getBoolean("openPtlp") : false, bundle.containsKey("selectedTab") ? bundle.getString("selectedTab") : null);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FoldersFragmentArgs() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static final FoldersFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getOpenPtlp() {
        return this.openPtlp;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSelectedTab() {
        return this.selectedTab;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FoldersFragmentArgs)) {
            return false;
        }
        FoldersFragmentArgs foldersFragmentArgs = (FoldersFragmentArgs) other;
        return this.openPtlp == foldersFragmentArgs.openPtlp && kotlin.jvm.internal.s.e(this.selectedTab, foldersFragmentArgs.selectedTab);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.openPtlp) * 31;
        String str = this.selectedTab;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FoldersFragmentArgs(openPtlp=" + this.openPtlp + ", selectedTab=" + this.selectedTab + ")";
    }

    public FoldersFragmentArgs(boolean z11, String str) {
        this.openPtlp = z11;
        this.selectedTab = str;
    }

    public /* synthetic */ FoldersFragmentArgs(boolean z11, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : str);
    }
}
