package yc0;

import android.os.Bundle;
import com.adyen.threeds2.R;
import kotlin.InterfaceC1887w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: yc0.e, reason: from toString */
/* JADX INFO: compiled from: DonateDetailFragmentArgs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0013"}, d2 = {"Lyc0/e;", "Le9/w;", "", "urlLink", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DonateDetailFragmentArgs implements InterfaceC1887w {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String urlLink;

    /* JADX INFO: renamed from: yc0.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DonateDetailFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lyc0/e$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lyc0/e;", "a", "(Landroid/os/Bundle;)Lyc0/e;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DonateDetailFragmentArgs a(Bundle bundle) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            bundle.setClassLoader(DonateDetailFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey("urlLink")) {
                throw new IllegalArgumentException("Required argument \"urlLink\" is missing and does not have an android:defaultValue");
            }
            String string = bundle.getString("urlLink");
            if (string != null) {
                return new DonateDetailFragmentArgs(string);
            }
            throw new IllegalArgumentException("Argument \"urlLink\" is marked as non-null but was passed a null value.");
        }

        private Companion() {
        }
    }

    public DonateDetailFragmentArgs(String urlLink) {
        kotlin.jvm.internal.s.i(urlLink, "urlLink");
        this.urlLink = urlLink;
    }

    public static final DonateDetailFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DonateDetailFragmentArgs) && kotlin.jvm.internal.s.e(this.urlLink, ((DonateDetailFragmentArgs) other).urlLink);
    }

    public int hashCode() {
        return this.urlLink.hashCode();
    }

    public String toString() {
        return "DonateDetailFragmentArgs(urlLink=" + this.urlLink + ")";
    }
}
