package ib0;

import com.adyen.threeds2.R;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ib0.i, reason: from toString */
/* JADX INFO: compiled from: KVOfflineOrderEntryUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ<\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e¨\u0006\u001f"}, d2 = {"Lib0/i;", "Lib0/h;", "", "id", "searchText", "", "isSelected", "", "listPosition", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;)V", "a", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;)Lib0/i;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "c", "e", "d", "Z", "f", "()Z", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KVOfflineOrderEntryUiModel extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String searchText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSelected;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer listPosition;

    public KVOfflineOrderEntryUiModel() {
        this(null, null, false, null, 15, null);
    }

    public static /* synthetic */ KVOfflineOrderEntryUiModel b(KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel, String str, String str2, boolean z11, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = kVOfflineOrderEntryUiModel.id;
        }
        if ((i11 & 2) != 0) {
            str2 = kVOfflineOrderEntryUiModel.searchText;
        }
        if ((i11 & 4) != 0) {
            z11 = kVOfflineOrderEntryUiModel.isSelected;
        }
        if ((i11 & 8) != 0) {
            num = kVOfflineOrderEntryUiModel.listPosition;
        }
        return kVOfflineOrderEntryUiModel.a(str, str2, z11, num);
    }

    public final KVOfflineOrderEntryUiModel a(String id2, String searchText, boolean isSelected, Integer listPosition) {
        s.i(id2, "id");
        return new KVOfflineOrderEntryUiModel(id2, searchText, isSelected, listPosition);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getListPosition() {
        return this.listPosition;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSearchText() {
        return this.searchText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KVOfflineOrderEntryUiModel)) {
            return false;
        }
        KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel = (KVOfflineOrderEntryUiModel) other;
        return s.e(this.id, kVOfflineOrderEntryUiModel.id) && s.e(this.searchText, kVOfflineOrderEntryUiModel.searchText) && this.isSelected == kVOfflineOrderEntryUiModel.isSelected && s.e(this.listPosition, kVOfflineOrderEntryUiModel.listPosition);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getIsSelected() {
        return this.isSelected;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.searchText;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isSelected)) * 31;
        Integer num = this.listPosition;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "KVOfflineOrderEntryUiModel(id=" + this.id + ", searchText=" + this.searchText + ", isSelected=" + this.isSelected + ", listPosition=" + this.listPosition + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KVOfflineOrderEntryUiModel(String id2, String str, boolean z11, Integer num) {
        super(z11, null);
        s.i(id2, "id");
        this.id = id2;
        this.searchText = str;
        this.isSelected = z11;
        this.listPosition = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KVOfflineOrderEntryUiModel(String str, String str2, boolean z11, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            str = UUID.randomUUID().toString();
            s.h(str, "toString(...)");
        }
        this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? null : num);
    }
}
