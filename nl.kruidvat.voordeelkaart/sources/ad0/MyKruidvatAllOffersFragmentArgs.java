package ad0;

import android.os.Bundle;
import com.adyen.threeds2.R;
import kotlin.InterfaceC1887w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ad0.j, reason: from toString */
/* JADX INFO: compiled from: MyKruidvatAllOffersFragmentArgs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"Lad0/j;", "Le9/w;", "", "cmsItemId", "", "isClubOffers", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "c", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MyKruidvatAllOffersFragmentArgs implements InterfaceC1887w {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String cmsItemId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isClubOffers;

    /* JADX INFO: renamed from: ad0.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MyKruidvatAllOffersFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lad0/j$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lad0/j;", "a", "(Landroid/os/Bundle;)Lad0/j;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MyKruidvatAllOffersFragmentArgs a(Bundle bundle) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            bundle.setClassLoader(MyKruidvatAllOffersFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey("cmsItemId")) {
                throw new IllegalArgumentException("Required argument \"cmsItemId\" is missing and does not have an android:defaultValue");
            }
            String string = bundle.getString("cmsItemId");
            if (string == null) {
                throw new IllegalArgumentException("Argument \"cmsItemId\" is marked as non-null but was passed a null value.");
            }
            if (bundle.containsKey("isClubOffers")) {
                return new MyKruidvatAllOffersFragmentArgs(string, bundle.getBoolean("isClubOffers"));
            }
            throw new IllegalArgumentException("Required argument \"isClubOffers\" is missing and does not have an android:defaultValue");
        }

        private Companion() {
        }
    }

    public MyKruidvatAllOffersFragmentArgs(String cmsItemId, boolean z11) {
        kotlin.jvm.internal.s.i(cmsItemId, "cmsItemId");
        this.cmsItemId = cmsItemId;
        this.isClubOffers = z11;
    }

    public static final MyKruidvatAllOffersFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCmsItemId() {
        return this.cmsItemId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsClubOffers() {
        return this.isClubOffers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyKruidvatAllOffersFragmentArgs)) {
            return false;
        }
        MyKruidvatAllOffersFragmentArgs myKruidvatAllOffersFragmentArgs = (MyKruidvatAllOffersFragmentArgs) other;
        return kotlin.jvm.internal.s.e(this.cmsItemId, myKruidvatAllOffersFragmentArgs.cmsItemId) && this.isClubOffers == myKruidvatAllOffersFragmentArgs.isClubOffers;
    }

    public int hashCode() {
        return (this.cmsItemId.hashCode() * 31) + Boolean.hashCode(this.isClubOffers);
    }

    public String toString() {
        return "MyKruidvatAllOffersFragmentArgs(cmsItemId=" + this.cmsItemId + ", isClubOffers=" + this.isClubOffers + ")";
    }
}
