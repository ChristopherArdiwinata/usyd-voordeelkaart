package yc0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCMSParagraphComponent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: yc0.u, reason: from toString */
/* JADX INFO: compiled from: DonateDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJb\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b#\u0010\u0012R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b \u0010%R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b&\u0010%¨\u0006'"}, d2 = {"Lyc0/u;", "", "", "isLoading", "", "exception", "", "pageTitle", "imageUrl", "", "Lcom/ovolab/aswgandalf/model/GandalfCMSParagraphComponent;", "donatePoints", "pageParagraph", "<init>", "(ZLjava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "a", "(ZLjava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lyc0/u;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "h", "()Z", "b", "Ljava/lang/Throwable;", "d", "()Ljava/lang/Throwable;", "c", "Ljava/lang/String;", "g", "e", "Ljava/util/List;", "()Ljava/util/List;", "f", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DonateUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Throwable exception;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String pageTitle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String imageUrl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<GandalfCMSParagraphComponent> donatePoints;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<GandalfCMSParagraphComponent> pageParagraph;

    public DonateUiState() {
        this(false, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DonateUiState b(DonateUiState donateUiState, boolean z11, Throwable th2, String str, String str2, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = donateUiState.isLoading;
        }
        if ((i11 & 2) != 0) {
            th2 = donateUiState.exception;
        }
        if ((i11 & 4) != 0) {
            str = donateUiState.pageTitle;
        }
        if ((i11 & 8) != 0) {
            str2 = donateUiState.imageUrl;
        }
        if ((i11 & 16) != 0) {
            list = donateUiState.donatePoints;
        }
        if ((i11 & 32) != 0) {
            list2 = donateUiState.pageParagraph;
        }
        List list3 = list;
        List list4 = list2;
        return donateUiState.a(z11, th2, str, str2, list3, list4);
    }

    public final DonateUiState a(boolean isLoading, Throwable exception, String pageTitle, String imageUrl, List<GandalfCMSParagraphComponent> donatePoints, List<GandalfCMSParagraphComponent> pageParagraph) {
        return new DonateUiState(isLoading, exception, pageTitle, imageUrl, donatePoints, pageParagraph);
    }

    public final List<GandalfCMSParagraphComponent> c() {
        return this.donatePoints;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Throwable getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DonateUiState)) {
            return false;
        }
        DonateUiState donateUiState = (DonateUiState) other;
        return this.isLoading == donateUiState.isLoading && kotlin.jvm.internal.s.e(this.exception, donateUiState.exception) && kotlin.jvm.internal.s.e(this.pageTitle, donateUiState.pageTitle) && kotlin.jvm.internal.s.e(this.imageUrl, donateUiState.imageUrl) && kotlin.jvm.internal.s.e(this.donatePoints, donateUiState.donatePoints) && kotlin.jvm.internal.s.e(this.pageParagraph, donateUiState.pageParagraph);
    }

    public final List<GandalfCMSParagraphComponent> f() {
        return this.pageParagraph;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        Throwable th2 = this.exception;
        int iHashCode2 = (iHashCode + (th2 == null ? 0 : th2.hashCode())) * 31;
        String str = this.pageTitle;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<GandalfCMSParagraphComponent> list = this.donatePoints;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<GandalfCMSParagraphComponent> list2 = this.pageParagraph;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "DonateUiState(isLoading=" + this.isLoading + ", exception=" + this.exception + ", pageTitle=" + this.pageTitle + ", imageUrl=" + this.imageUrl + ", donatePoints=" + this.donatePoints + ", pageParagraph=" + this.pageParagraph + ")";
    }

    public DonateUiState(boolean z11, Throwable th2, String str, String str2, List<GandalfCMSParagraphComponent> list, List<GandalfCMSParagraphComponent> list2) {
        this.isLoading = z11;
        this.exception = th2;
        this.pageTitle = str;
        this.imageUrl = str2;
        this.donatePoints = list;
        this.pageParagraph = list2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ DonateUiState(boolean r2, java.lang.Throwable r3, java.lang.String r4, java.lang.String r5, java.util.List r6, java.util.List r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L5
            r2 = 0
        L5:
            r9 = r8 & 2
            r0 = 0
            if (r9 == 0) goto Lb
            r3 = r0
        Lb:
            r9 = r8 & 4
            if (r9 == 0) goto L10
            r4 = r0
        L10:
            r9 = r8 & 8
            if (r9 == 0) goto L15
            r5 = r0
        L15:
            r9 = r8 & 16
            if (r9 == 0) goto L1a
            r6 = r0
        L1a:
            r8 = r8 & 32
            if (r8 == 0) goto L26
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2d
        L26:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2d:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yc0.DonateUiState.<init>(boolean, java.lang.Throwable, java.lang.String, java.lang.String, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
