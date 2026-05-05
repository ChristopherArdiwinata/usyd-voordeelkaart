package nl.kruidvat.customer.app.model.deeplinks;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import ea0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import s70.h;

/* JADX INFO: compiled from: SupportedLink.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lnl/kruidvat/customer/app/model/deeplinks/SupportedLink;", "", "type", "Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkType;", "pattern", "", "urlComponent", "screenName", "Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkScreen;", "tabName", "Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkTab;", "<init>", "(Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkType;Ljava/lang/String;Ljava/lang/String;Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkScreen;Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkTab;)V", "getType", "()Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkType;", "getPattern", "()Ljava/lang/String;", "getUrlComponent", "getScreenName$annotations", "()V", "getScreenName", "()Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkScreen;", "getTabName", "()Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkTab;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SupportedLink {
    public static final int $stable = 0;
    private final String pattern;
    private final DeepLinkScreen screenName;
    private final DeepLinkTab tabName;
    private final DeepLinkType type;
    private final String urlComponent;

    public SupportedLink(DeepLinkType type, String pattern, String urlComponent, DeepLinkScreen deepLinkScreen, DeepLinkTab deepLinkTab) {
        s.i(type, "type");
        s.i(pattern, "pattern");
        s.i(urlComponent, "urlComponent");
        this.type = type;
        this.pattern = pattern;
        this.urlComponent = urlComponent;
        this.screenName = deepLinkScreen;
        this.tabName = deepLinkTab;
    }

    public static /* synthetic */ SupportedLink copy$default(SupportedLink supportedLink, DeepLinkType deepLinkType, String str, String str2, DeepLinkScreen deepLinkScreen, DeepLinkTab deepLinkTab, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            deepLinkType = supportedLink.type;
        }
        if ((i11 & 2) != 0) {
            str = supportedLink.pattern;
        }
        if ((i11 & 4) != 0) {
            str2 = supportedLink.urlComponent;
        }
        if ((i11 & 8) != 0) {
            deepLinkScreen = supportedLink.screenName;
        }
        if ((i11 & 16) != 0) {
            deepLinkTab = supportedLink.tabName;
        }
        DeepLinkTab deepLinkTab2 = deepLinkTab;
        String str3 = str2;
        return supportedLink.copy(deepLinkType, str, str3, deepLinkScreen, deepLinkTab2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeepLinkType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPattern() {
        return this.pattern;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrlComponent() {
        return this.urlComponent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DeepLinkScreen getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DeepLinkTab getTabName() {
        return this.tabName;
    }

    public final SupportedLink copy(DeepLinkType type, String pattern, String urlComponent, DeepLinkScreen screenName, DeepLinkTab tabName) {
        s.i(type, "type");
        s.i(pattern, "pattern");
        s.i(urlComponent, "urlComponent");
        return new SupportedLink(type, pattern, urlComponent, screenName, tabName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupportedLink)) {
            return false;
        }
        SupportedLink supportedLink = (SupportedLink) other;
        return this.type == supportedLink.type && s.e(this.pattern, supportedLink.pattern) && s.e(this.urlComponent, supportedLink.urlComponent) && this.screenName == supportedLink.screenName && this.tabName == supportedLink.tabName;
    }

    public final String getPattern() {
        return this.pattern;
    }

    public final DeepLinkScreen getScreenName() {
        return this.screenName;
    }

    public final DeepLinkTab getTabName() {
        return this.tabName;
    }

    public final DeepLinkType getType() {
        return this.type;
    }

    public final String getUrlComponent() {
        return this.urlComponent;
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + this.pattern.hashCode()) * 31) + this.urlComponent.hashCode()) * 31;
        DeepLinkScreen deepLinkScreen = this.screenName;
        int iHashCode2 = (iHashCode + (deepLinkScreen == null ? 0 : deepLinkScreen.hashCode())) * 31;
        DeepLinkTab deepLinkTab = this.tabName;
        return iHashCode2 + (deepLinkTab != null ? deepLinkTab.hashCode() : 0);
    }

    public String toString() {
        return "SupportedLink(type=" + this.type + ", pattern=" + this.pattern + ", urlComponent=" + this.urlComponent + ", screenName=" + this.screenName + ", tabName=" + this.tabName + ")";
    }

    @h(with = a.class)
    public static /* synthetic */ void getScreenName$annotations() {
    }
}
