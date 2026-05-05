package wc0;

import android.os.Bundle;
import com.adyen.threeds2.R;
import kotlin.InterfaceC1887w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: wc0.e, reason: from toString */
/* JADX INFO: compiled from: CarouselDetailFragmentArgs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0013"}, d2 = {"Lwc0/e;", "Le9/w;", "", "cmsItemId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CarouselDetailFragmentArgs implements InterfaceC1887w {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String cmsItemId;

    /* JADX INFO: renamed from: wc0.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CarouselDetailFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lwc0/e$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lwc0/e;", "a", "(Landroid/os/Bundle;)Lwc0/e;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CarouselDetailFragmentArgs a(Bundle bundle) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            bundle.setClassLoader(CarouselDetailFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey("cmsItemId")) {
                throw new IllegalArgumentException("Required argument \"cmsItemId\" is missing and does not have an android:defaultValue");
            }
            String string = bundle.getString("cmsItemId");
            if (string != null) {
                return new CarouselDetailFragmentArgs(string);
            }
            throw new IllegalArgumentException("Argument \"cmsItemId\" is marked as non-null but was passed a null value.");
        }

        private Companion() {
        }
    }

    public CarouselDetailFragmentArgs(String cmsItemId) {
        kotlin.jvm.internal.s.i(cmsItemId, "cmsItemId");
        this.cmsItemId = cmsItemId;
    }

    public static final CarouselDetailFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCmsItemId() {
        return this.cmsItemId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CarouselDetailFragmentArgs) && kotlin.jvm.internal.s.e(this.cmsItemId, ((CarouselDetailFragmentArgs) other).cmsItemId);
    }

    public int hashCode() {
        return this.cmsItemId.hashCode();
    }

    public String toString() {
        return "CarouselDetailFragmentArgs(cmsItemId=" + this.cmsItemId + ")";
    }
}
