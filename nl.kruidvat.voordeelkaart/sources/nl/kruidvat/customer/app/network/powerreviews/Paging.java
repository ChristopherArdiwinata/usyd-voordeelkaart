package nl.kruidvat.customer.app.network.powerreviews;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: PowerReviews.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/Paging;", "", "totalResults", "", "totalPages", "pageSize", "currentPageNum", "<init>", "(IIII)V", "getTotalResults", "()I", "getTotalPages", "getPageSize", "getCurrentPageNum", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Paging {
    public static final int $stable = 0;

    @SerializedName("current_page_number")
    private final int currentPageNum;

    @SerializedName("page_size")
    private final int pageSize;

    @SerializedName("pages_total")
    private final int totalPages;

    @SerializedName("total_results")
    private final int totalResults;

    public Paging(int i11, int i12, int i13, int i14) {
        this.totalResults = i11;
        this.totalPages = i12;
        this.pageSize = i13;
        this.currentPageNum = i14;
    }

    public static /* synthetic */ Paging copy$default(Paging paging, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = paging.totalResults;
        }
        if ((i15 & 2) != 0) {
            i12 = paging.totalPages;
        }
        if ((i15 & 4) != 0) {
            i13 = paging.pageSize;
        }
        if ((i15 & 8) != 0) {
            i14 = paging.currentPageNum;
        }
        return paging.copy(i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalResults() {
        return this.totalResults;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalPages() {
        return this.totalPages;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCurrentPageNum() {
        return this.currentPageNum;
    }

    public final Paging copy(int totalResults, int totalPages, int pageSize, int currentPageNum) {
        return new Paging(totalResults, totalPages, pageSize, currentPageNum);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Paging)) {
            return false;
        }
        Paging paging = (Paging) other;
        return this.totalResults == paging.totalResults && this.totalPages == paging.totalPages && this.pageSize == paging.pageSize && this.currentPageNum == paging.currentPageNum;
    }

    public final int getCurrentPageNum() {
        return this.currentPageNum;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final int getTotalPages() {
        return this.totalPages;
    }

    public final int getTotalResults() {
        return this.totalResults;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.totalResults) * 31) + Integer.hashCode(this.totalPages)) * 31) + Integer.hashCode(this.pageSize)) * 31) + Integer.hashCode(this.currentPageNum);
    }

    public String toString() {
        return "Paging(totalResults=" + this.totalResults + ", totalPages=" + this.totalPages + ", pageSize=" + this.pageSize + ", currentPageNum=" + this.currentPageNum + ")";
    }
}
