package nl.kruidvat.customer.app.ui.mykruidvat;

import android.os.Bundle;
import com.adyen.threeds2.R;
import kotlin.ActionOnlyNavDirections;
import kotlin.InterfaceC1848l1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MyKruidvatFragmentDirections.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0002\u0004¨\u0006\u0005"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/a;", "", "a", "b", "c", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.mykruidvat.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: MyKruidvatFragmentDirections.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u001a\u0010\u0016\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/a$a;", "Le9/l1;", "", "cmsItemId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCmsItemId", "b", "I", "d", "actionId", "Landroid/os/Bundle;", "c", "()Landroid/os/Bundle;", "arguments", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class ActionMyKruidvatFragmentToCarouselDetailFragment implements InterfaceC1848l1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String cmsItemId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int actionId;

        public ActionMyKruidvatFragmentToCarouselDetailFragment(String cmsItemId) {
            s.i(cmsItemId, "cmsItemId");
            this.cmsItemId = cmsItemId;
            this.actionId = nl.kruidvat.voordeelkaart.R.id.action_myKruidvatFragment_to_carouselDetailFragment;
        }

        @Override // kotlin.InterfaceC1848l1
        /* JADX INFO: renamed from: c */
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putString("cmsItemId", this.cmsItemId);
            return bundle;
        }

        @Override // kotlin.InterfaceC1848l1
        /* JADX INFO: renamed from: d, reason: from getter */
        public int getActionId() {
            return this.actionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionMyKruidvatFragmentToCarouselDetailFragment) && s.e(this.cmsItemId, ((ActionMyKruidvatFragmentToCarouselDetailFragment) other).cmsItemId);
        }

        public int hashCode() {
            return this.cmsItemId.hashCode();
        }

        public String toString() {
            return "ActionMyKruidvatFragmentToCarouselDetailFragment(cmsItemId=" + this.cmsItemId + ")";
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.mykruidvat.a$b, reason: from toString */
    /* JADX INFO: compiled from: MyKruidvatFragmentDirections.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u001a\u0010\u0016\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/a$b;", "Le9/l1;", "", "urlLink", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUrlLink", "b", "I", "d", "actionId", "Landroid/os/Bundle;", "c", "()Landroid/os/Bundle;", "arguments", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class ActionMyKruidvatFragmentToDonateFragment implements InterfaceC1848l1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String urlLink;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int actionId;

        public ActionMyKruidvatFragmentToDonateFragment(String urlLink) {
            s.i(urlLink, "urlLink");
            this.urlLink = urlLink;
            this.actionId = nl.kruidvat.voordeelkaart.R.id.action_myKruidvatFragment_to_DonateFragment;
        }

        @Override // kotlin.InterfaceC1848l1
        /* JADX INFO: renamed from: c */
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putString("urlLink", this.urlLink);
            return bundle;
        }

        @Override // kotlin.InterfaceC1848l1
        /* JADX INFO: renamed from: d, reason: from getter */
        public int getActionId() {
            return this.actionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionMyKruidvatFragmentToDonateFragment) && s.e(this.urlLink, ((ActionMyKruidvatFragmentToDonateFragment) other).urlLink);
        }

        public int hashCode() {
            return this.urlLink.hashCode();
        }

        public String toString() {
            return "ActionMyKruidvatFragmentToDonateFragment(urlLink=" + this.urlLink + ")";
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.mykruidvat.a$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MyKruidvatFragmentDirections.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/a$c;", "", "<init>", "()V", "Le9/l1;", "e", "()Le9/l1;", "", "urlLink", "c", "(Ljava/lang/String;)Le9/l1;", "d", "a", "cmsItemId", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InterfaceC1848l1 a() {
            return new ActionOnlyNavDirections(nl.kruidvat.voordeelkaart.R.id.action_myKruidvatFragment_to_BabyClubFragment);
        }

        public final InterfaceC1848l1 b(String cmsItemId) {
            s.i(cmsItemId, "cmsItemId");
            return new ActionMyKruidvatFragmentToCarouselDetailFragment(cmsItemId);
        }

        public final InterfaceC1848l1 c(String urlLink) {
            s.i(urlLink, "urlLink");
            return new ActionMyKruidvatFragmentToDonateFragment(urlLink);
        }

        public final InterfaceC1848l1 d() {
            return new ActionOnlyNavDirections(nl.kruidvat.voordeelkaart.R.id.action_myKruidvatFragment_to_ExtraKortigFragment);
        }

        public final InterfaceC1848l1 e() {
            return new ActionOnlyNavDirections(nl.kruidvat.voordeelkaart.R.id.action_to_become_member);
        }

        private Companion() {
        }
    }
}
