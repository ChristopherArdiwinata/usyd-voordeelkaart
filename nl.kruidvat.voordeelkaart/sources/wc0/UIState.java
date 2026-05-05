package wc0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import ha0.AccountBannerCarouselComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: wc0.u, reason: from toString */
/* JADX INFO: compiled from: CarouselDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJD\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, d2 = {"Lwc0/u;", "", "", "isLoading", "", "exception", "Lha0/a;", "component", "", "Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "folders", "<init>", "(ZLjava/lang/Throwable;Lha0/a;Ljava/util/List;)V", "a", "(ZLjava/lang/Throwable;Lha0/a;Ljava/util/List;)Lwc0/u;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", "Ljava/lang/Throwable;", "getException", "()Ljava/lang/Throwable;", "c", "Lha0/a;", "()Lha0/a;", "d", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class UIState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Throwable exception;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final AccountBannerCarouselComponent component;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<GandalfPromoBannerComponent> folders;

    public UIState() {
        this(false, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UIState b(UIState uIState, boolean z11, Throwable th2, AccountBannerCarouselComponent accountBannerCarouselComponent, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = uIState.isLoading;
        }
        if ((i11 & 2) != 0) {
            th2 = uIState.exception;
        }
        if ((i11 & 4) != 0) {
            accountBannerCarouselComponent = uIState.component;
        }
        if ((i11 & 8) != 0) {
            list = uIState.folders;
        }
        return uIState.a(z11, th2, accountBannerCarouselComponent, list);
    }

    public final UIState a(boolean isLoading, Throwable exception, AccountBannerCarouselComponent component, List<GandalfPromoBannerComponent> folders) {
        return new UIState(isLoading, exception, component, folders);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final AccountBannerCarouselComponent getComponent() {
        return this.component;
    }

    public final List<GandalfPromoBannerComponent> d() {
        return this.folders;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIState)) {
            return false;
        }
        UIState uIState = (UIState) other;
        return this.isLoading == uIState.isLoading && kotlin.jvm.internal.s.e(this.exception, uIState.exception) && kotlin.jvm.internal.s.e(this.component, uIState.component) && kotlin.jvm.internal.s.e(this.folders, uIState.folders);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        Throwable th2 = this.exception;
        int iHashCode2 = (iHashCode + (th2 == null ? 0 : th2.hashCode())) * 31;
        AccountBannerCarouselComponent accountBannerCarouselComponent = this.component;
        int iHashCode3 = (iHashCode2 + (accountBannerCarouselComponent == null ? 0 : accountBannerCarouselComponent.hashCode())) * 31;
        List<GandalfPromoBannerComponent> list = this.folders;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "UIState(isLoading=" + this.isLoading + ", exception=" + this.exception + ", component=" + this.component + ", folders=" + this.folders + ")";
    }

    public UIState(boolean z11, Throwable th2, AccountBannerCarouselComponent accountBannerCarouselComponent, List<GandalfPromoBannerComponent> list) {
        this.isLoading = z11;
        this.exception = th2;
        this.component = accountBannerCarouselComponent;
        this.folders = list;
    }

    public /* synthetic */ UIState(boolean z11, Throwable th2, AccountBannerCarouselComponent accountBannerCarouselComponent, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : th2, (i11 & 4) != 0 ? null : accountBannerCarouselComponent, (i11 & 8) != 0 ? null : list);
    }
}
