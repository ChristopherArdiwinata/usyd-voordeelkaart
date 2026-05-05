package zb0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.ovolab.aswgandalf.model.GandalfProductsAdditionalInformation;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: zb0.l2, reason: from toString */
/* JADX INFO: compiled from: DigitalSavingsUiState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u009a\u0001\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b)\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b-\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b3\u00108\u001a\u0004\b5\u00109R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b.\u0010\u001cR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b<\u0010*\u001a\u0004\b:\u0010,¨\u0006>"}, d2 = {"Lzb0/l2;", "", "", "isLoading", "", "url", "", "Lzb0/h0;", "tabs", "accountId", "Lzb0/b1;", "header", "Lzb0/t1;", "points", "Lzb0/w;", "bodyComponentState", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "infoComponentState", "Lzb0/o2;", "warningDialogInfo", "error", "Lcom/ovolab/aswgandalf/model/GandalfProductsAdditionalInformation;", "productsAdditionalInformation", "<init>", "(ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Lzb0/b1;Lzb0/t1;Lzb0/w;Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;Lzb0/o2;Ljava/lang/String;Ljava/util/List;)V", "a", "(ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Lzb0/b1;Lzb0/t1;Lzb0/w;Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;Lzb0/o2;Ljava/lang/String;Ljava/util/List;)Lzb0/l2;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "l", "()Z", "b", "Ljava/lang/String;", "getUrl", "c", "Ljava/util/List;", "j", "()Ljava/util/List;", "d", "e", "Lzb0/b1;", "f", "()Lzb0/b1;", "Lzb0/t1;", "h", "()Lzb0/t1;", "g", "Lzb0/w;", "()Lzb0/w;", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "()Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "i", "Lzb0/o2;", "k", "()Lzb0/o2;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DigitalSavingsUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String url;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<DigitalSavingsDestinationsTab> tabs;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String accountId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final DigitalSavingsHeaderState header;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final DigitalSavingsPointsState points;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final DigitalSavingsBodyState bodyComponentState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final GandalfDigitalSavings infoComponentState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final DigitalSavingsWarningDialogInfo warningDialogInfo;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String error;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<GandalfProductsAdditionalInformation> productsAdditionalInformation;

    public DigitalSavingsUiState() {
        this(false, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DigitalSavingsUiState b(DigitalSavingsUiState digitalSavingsUiState, boolean z11, String str, List list, String str2, DigitalSavingsHeaderState digitalSavingsHeaderState, DigitalSavingsPointsState digitalSavingsPointsState, DigitalSavingsBodyState digitalSavingsBodyState, GandalfDigitalSavings gandalfDigitalSavings, DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo, String str3, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = digitalSavingsUiState.isLoading;
        }
        if ((i11 & 2) != 0) {
            str = digitalSavingsUiState.url;
        }
        if ((i11 & 4) != 0) {
            list = digitalSavingsUiState.tabs;
        }
        if ((i11 & 8) != 0) {
            str2 = digitalSavingsUiState.accountId;
        }
        if ((i11 & 16) != 0) {
            digitalSavingsHeaderState = digitalSavingsUiState.header;
        }
        if ((i11 & 32) != 0) {
            digitalSavingsPointsState = digitalSavingsUiState.points;
        }
        if ((i11 & 64) != 0) {
            digitalSavingsBodyState = digitalSavingsUiState.bodyComponentState;
        }
        if ((i11 & 128) != 0) {
            gandalfDigitalSavings = digitalSavingsUiState.infoComponentState;
        }
        if ((i11 & 256) != 0) {
            digitalSavingsWarningDialogInfo = digitalSavingsUiState.warningDialogInfo;
        }
        if ((i11 & 512) != 0) {
            str3 = digitalSavingsUiState.error;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            list2 = digitalSavingsUiState.productsAdditionalInformation;
        }
        String str4 = str3;
        List list3 = list2;
        GandalfDigitalSavings gandalfDigitalSavings2 = gandalfDigitalSavings;
        DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo2 = digitalSavingsWarningDialogInfo;
        DigitalSavingsPointsState digitalSavingsPointsState2 = digitalSavingsPointsState;
        DigitalSavingsBodyState digitalSavingsBodyState2 = digitalSavingsBodyState;
        DigitalSavingsHeaderState digitalSavingsHeaderState2 = digitalSavingsHeaderState;
        List list4 = list;
        return digitalSavingsUiState.a(z11, str, list4, str2, digitalSavingsHeaderState2, digitalSavingsPointsState2, digitalSavingsBodyState2, gandalfDigitalSavings2, digitalSavingsWarningDialogInfo2, str4, list3);
    }

    public final DigitalSavingsUiState a(boolean isLoading, String url, List<DigitalSavingsDestinationsTab> tabs, String accountId, DigitalSavingsHeaderState header, DigitalSavingsPointsState points, DigitalSavingsBodyState bodyComponentState, GandalfDigitalSavings infoComponentState, DigitalSavingsWarningDialogInfo warningDialogInfo, String error, List<GandalfProductsAdditionalInformation> productsAdditionalInformation) {
        kotlin.jvm.internal.s.i(header, "header");
        kotlin.jvm.internal.s.i(points, "points");
        return new DigitalSavingsUiState(isLoading, url, tabs, accountId, header, points, bodyComponentState, infoComponentState, warningDialogInfo, error, productsAdditionalInformation);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final DigitalSavingsBodyState getBodyComponentState() {
        return this.bodyComponentState;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalSavingsUiState)) {
            return false;
        }
        DigitalSavingsUiState digitalSavingsUiState = (DigitalSavingsUiState) other;
        return this.isLoading == digitalSavingsUiState.isLoading && kotlin.jvm.internal.s.e(this.url, digitalSavingsUiState.url) && kotlin.jvm.internal.s.e(this.tabs, digitalSavingsUiState.tabs) && kotlin.jvm.internal.s.e(this.accountId, digitalSavingsUiState.accountId) && kotlin.jvm.internal.s.e(this.header, digitalSavingsUiState.header) && kotlin.jvm.internal.s.e(this.points, digitalSavingsUiState.points) && kotlin.jvm.internal.s.e(this.bodyComponentState, digitalSavingsUiState.bodyComponentState) && kotlin.jvm.internal.s.e(this.infoComponentState, digitalSavingsUiState.infoComponentState) && kotlin.jvm.internal.s.e(this.warningDialogInfo, digitalSavingsUiState.warningDialogInfo) && kotlin.jvm.internal.s.e(this.error, digitalSavingsUiState.error) && kotlin.jvm.internal.s.e(this.productsAdditionalInformation, digitalSavingsUiState.productsAdditionalInformation);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final DigitalSavingsHeaderState getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final GandalfDigitalSavings getInfoComponentState() {
        return this.infoComponentState;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final DigitalSavingsPointsState getPoints() {
        return this.points;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<DigitalSavingsDestinationsTab> list = this.tabs;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.accountId;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.header.hashCode()) * 31) + this.points.hashCode()) * 31;
        DigitalSavingsBodyState digitalSavingsBodyState = this.bodyComponentState;
        int iHashCode5 = (iHashCode4 + (digitalSavingsBodyState == null ? 0 : digitalSavingsBodyState.hashCode())) * 31;
        GandalfDigitalSavings gandalfDigitalSavings = this.infoComponentState;
        int iHashCode6 = (iHashCode5 + (gandalfDigitalSavings == null ? 0 : gandalfDigitalSavings.hashCode())) * 31;
        DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo = this.warningDialogInfo;
        int iHashCode7 = (iHashCode6 + (digitalSavingsWarningDialogInfo == null ? 0 : digitalSavingsWarningDialogInfo.hashCode())) * 31;
        String str3 = this.error;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<GandalfProductsAdditionalInformation> list2 = this.productsAdditionalInformation;
        return iHashCode8 + (list2 != null ? list2.hashCode() : 0);
    }

    public final List<GandalfProductsAdditionalInformation> i() {
        return this.productsAdditionalInformation;
    }

    public final List<DigitalSavingsDestinationsTab> j() {
        return this.tabs;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final DigitalSavingsWarningDialogInfo getWarningDialogInfo() {
        return this.warningDialogInfo;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "DigitalSavingsUiState(isLoading=" + this.isLoading + ", url=" + this.url + ", tabs=" + this.tabs + ", accountId=" + this.accountId + ", header=" + this.header + ", points=" + this.points + ", bodyComponentState=" + this.bodyComponentState + ", infoComponentState=" + this.infoComponentState + ", warningDialogInfo=" + this.warningDialogInfo + ", error=" + this.error + ", productsAdditionalInformation=" + this.productsAdditionalInformation + ")";
    }

    public DigitalSavingsUiState(boolean z11, String str, List<DigitalSavingsDestinationsTab> list, String str2, DigitalSavingsHeaderState header, DigitalSavingsPointsState points, DigitalSavingsBodyState digitalSavingsBodyState, GandalfDigitalSavings gandalfDigitalSavings, DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo, String str3, List<GandalfProductsAdditionalInformation> list2) {
        kotlin.jvm.internal.s.i(header, "header");
        kotlin.jvm.internal.s.i(points, "points");
        this.isLoading = z11;
        this.url = str;
        this.tabs = list;
        this.accountId = str2;
        this.header = header;
        this.points = points;
        this.bodyComponentState = digitalSavingsBodyState;
        this.infoComponentState = gandalfDigitalSavings;
        this.warningDialogInfo = digitalSavingsWarningDialogInfo;
        this.error = str3;
        this.productsAdditionalInformation = list2;
    }

    public /* synthetic */ DigitalSavingsUiState(boolean z11, String str, List list, String str2, DigitalSavingsHeaderState digitalSavingsHeaderState, DigitalSavingsPointsState digitalSavingsPointsState, DigitalSavingsBodyState digitalSavingsBodyState, GandalfDigitalSavings gandalfDigitalSavings, DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo, String str3, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : list, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? new DigitalSavingsHeaderState(null, null, null, null, null, 31, null) : digitalSavingsHeaderState, (i11 & 32) != 0 ? new DigitalSavingsPointsState(0, 0, 0, 0, 0, 31, null) : digitalSavingsPointsState, (i11 & 64) != 0 ? null : digitalSavingsBodyState, (i11 & 128) != 0 ? null : gandalfDigitalSavings, (i11 & 256) != 0 ? null : digitalSavingsWarningDialogInfo, (i11 & 512) != 0 ? null : str3, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : list2);
    }
}
