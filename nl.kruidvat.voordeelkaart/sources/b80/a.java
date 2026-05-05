package b80;

import android.os.Bundle;
import com.adyen.threeds2.R;
import kotlin.InterfaceC1848l1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: NavigationMainDirections.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0006\u0003\u0002\u0004\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lb80/a;", "", "a", "b", "c", "d", "e", "f", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b80.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: NavigationMainDirections.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0005\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0014\u0010\u001d\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001e"}, d2 = {"Lb80/a$a;", "Le9/l1;", "", "cmsItemId", "", "isClubOffers", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCmsItemId", "b", "Z", "()Z", "c", "I", "d", "actionId", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "arguments", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class ActionToAllOffersFragment implements InterfaceC1848l1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String cmsItemId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isClubOffers;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int actionId;

        public ActionToAllOffersFragment(String cmsItemId, boolean z11) {
            s.i(cmsItemId, "cmsItemId");
            this.cmsItemId = cmsItemId;
            this.isClubOffers = z11;
            this.actionId = nl.kruidvat.voordeelkaart.R.id.action_to_allOffersFragment;
        }

        @Override // kotlin.InterfaceC1848l1
        public Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putString("cmsItemId", this.cmsItemId);
            bundle.putBoolean("isClubOffers", this.isClubOffers);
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
            if (!(other instanceof ActionToAllOffersFragment)) {
                return false;
            }
            ActionToAllOffersFragment actionToAllOffersFragment = (ActionToAllOffersFragment) other;
            return s.e(this.cmsItemId, actionToAllOffersFragment.cmsItemId) && this.isClubOffers == actionToAllOffersFragment.isClubOffers;
        }

        public int hashCode() {
            return (this.cmsItemId.hashCode() * 31) + Boolean.hashCode(this.isClubOffers);
        }

        public String toString() {
            return "ActionToAllOffersFragment(cmsItemId=" + this.cmsItemId + ", isClubOffers=" + this.isClubOffers + ")";
        }
    }

    /* JADX INFO: renamed from: b80.a$b, reason: from toString */
    /* JADX INFO: compiled from: NavigationMainDirections.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u001b\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0014\u0010\u001e\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"Lb80/a$b;", "Le9/l1;", "", "openPtlp", "", "selectedTab", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getOpenPtlp", "()Z", "b", "Ljava/lang/String;", "getSelectedTab", "c", "I", "d", "actionId", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "arguments", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class ActionToFolders implements InterfaceC1848l1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean openPtlp;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String selectedTab;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int actionId = nl.kruidvat.voordeelkaart.R.id.action_to_folders;

        public ActionToFolders(boolean z11, String str) {
            this.openPtlp = z11;
            this.selectedTab = str;
        }

        @Override // kotlin.InterfaceC1848l1
        public Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("openPtlp", this.openPtlp);
            bundle.putString("selectedTab", this.selectedTab);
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
            if (!(other instanceof ActionToFolders)) {
                return false;
            }
            ActionToFolders actionToFolders = (ActionToFolders) other;
            return this.openPtlp == actionToFolders.openPtlp && s.e(this.selectedTab, actionToFolders.selectedTab);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.openPtlp) * 31;
            String str = this.selectedTab;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ActionToFolders(openPtlp=" + this.openPtlp + ", selectedTab=" + this.selectedTab + ")";
        }
    }

    /* JADX INFO: renamed from: b80.a$c, reason: from toString */
    /* JADX INFO: compiled from: NavigationMainDirections.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0019\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001b¨\u0006\u001d"}, d2 = {"Lb80/a$c;", "Le9/l1;", "", "uri", "cookieUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUri", "b", "getCookieUrl", "c", "I", "d", "actionId", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "arguments", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class ActionToPdfViewer implements InterfaceC1848l1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String uri;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String cookieUrl;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int actionId;

        public ActionToPdfViewer(String uri, String str) {
            s.i(uri, "uri");
            this.uri = uri;
            this.cookieUrl = str;
            this.actionId = nl.kruidvat.voordeelkaart.R.id.action_to_pdf_viewer;
        }

        @Override // kotlin.InterfaceC1848l1
        public Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putString("uri", this.uri);
            bundle.putString("cookieUrl", this.cookieUrl);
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
            if (!(other instanceof ActionToPdfViewer)) {
                return false;
            }
            ActionToPdfViewer actionToPdfViewer = (ActionToPdfViewer) other;
            return s.e(this.uri, actionToPdfViewer.uri) && s.e(this.cookieUrl, actionToPdfViewer.cookieUrl);
        }

        public int hashCode() {
            int iHashCode = this.uri.hashCode() * 31;
            String str = this.cookieUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ActionToPdfViewer(uri=" + this.uri + ", cookieUrl=" + this.cookieUrl + ")";
        }
    }

    /* JADX INFO: renamed from: b80.a$d, reason: from toString */
    /* JADX INFO: compiled from: NavigationMainDirections.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lb80/a$d;", "Le9/l1;", "", "showPasswordResetConfirmation", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getShowPasswordResetConfirmation", "()Z", "b", "I", "d", "actionId", "Landroid/os/Bundle;", "c", "()Landroid/os/Bundle;", "arguments", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class ActionToRegistration implements InterfaceC1848l1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean showPasswordResetConfirmation;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int actionId = nl.kruidvat.voordeelkaart.R.id.action_to_registration;

        public ActionToRegistration(boolean z11) {
            this.showPasswordResetConfirmation = z11;
        }

        @Override // kotlin.InterfaceC1848l1
        public Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("showPasswordResetConfirmation", this.showPasswordResetConfirmation);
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
            return (other instanceof ActionToRegistration) && this.showPasswordResetConfirmation == ((ActionToRegistration) other).showPasswordResetConfirmation;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showPasswordResetConfirmation);
        }

        public String toString() {
            return "ActionToRegistration(showPasswordResetConfirmation=" + this.showPasswordResetConfirmation + ")";
        }
    }

    /* JADX INFO: renamed from: b80.a$e, reason: from toString */
    /* JADX INFO: compiled from: NavigationMainDirections.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0005\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0014\u0010\u001d\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001e"}, d2 = {"Lb80/a$e;", "Le9/l1;", "", "cmsItemId", "", "isClubOffers", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCmsItemId", "b", "Z", "()Z", "c", "I", "d", "actionId", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "arguments", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class ActiongToPreviousPurchased implements InterfaceC1848l1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String cmsItemId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isClubOffers;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int actionId;

        public ActiongToPreviousPurchased(String cmsItemId, boolean z11) {
            s.i(cmsItemId, "cmsItemId");
            this.cmsItemId = cmsItemId;
            this.isClubOffers = z11;
            this.actionId = nl.kruidvat.voordeelkaart.R.id.actiong_to_previous_purchased;
        }

        @Override // kotlin.InterfaceC1848l1
        public Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putString("cmsItemId", this.cmsItemId);
            bundle.putBoolean("isClubOffers", this.isClubOffers);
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
            if (!(other instanceof ActiongToPreviousPurchased)) {
                return false;
            }
            ActiongToPreviousPurchased actiongToPreviousPurchased = (ActiongToPreviousPurchased) other;
            return s.e(this.cmsItemId, actiongToPreviousPurchased.cmsItemId) && this.isClubOffers == actiongToPreviousPurchased.isClubOffers;
        }

        public int hashCode() {
            return (this.cmsItemId.hashCode() * 31) + Boolean.hashCode(this.isClubOffers);
        }

        public String toString() {
            return "ActiongToPreviousPurchased(cmsItemId=" + this.cmsItemId + ", isClubOffers=" + this.isClubOffers + ")";
        }
    }

    /* JADX INFO: renamed from: b80.a$f, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavigationMainDirections.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Lb80/a$f;", "", "<init>", "()V", "", "openPtlp", "", "selectedTab", "Le9/l1;", "b", "(ZLjava/lang/String;)Le9/l1;", "cmsItemId", "isClubOffers", "a", "(Ljava/lang/String;Z)Le9/l1;", "uri", "cookieUrl", "c", "(Ljava/lang/String;Ljava/lang/String;)Le9/l1;", "showPasswordResetConfirmation", "d", "(Z)Le9/l1;", "e", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InterfaceC1848l1 a(String cmsItemId, boolean isClubOffers) {
            s.i(cmsItemId, "cmsItemId");
            return new ActionToAllOffersFragment(cmsItemId, isClubOffers);
        }

        public final InterfaceC1848l1 b(boolean openPtlp, String selectedTab) {
            return new ActionToFolders(openPtlp, selectedTab);
        }

        public final InterfaceC1848l1 c(String uri, String cookieUrl) {
            s.i(uri, "uri");
            return new ActionToPdfViewer(uri, cookieUrl);
        }

        public final InterfaceC1848l1 d(boolean showPasswordResetConfirmation) {
            return new ActionToRegistration(showPasswordResetConfirmation);
        }

        public final InterfaceC1848l1 e(String cmsItemId, boolean isClubOffers) {
            s.i(cmsItemId, "cmsItemId");
            return new ActiongToPreviousPurchased(cmsItemId, isClubOffers);
        }

        private Companion() {
        }
    }
}
