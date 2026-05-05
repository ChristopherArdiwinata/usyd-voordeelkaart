package ee0;

import com.adyen.threeds2.R;
import kotlin.C3837g5;
import kotlin.Metadata;
import l4.SnapshotStateMap;

/* JADX INFO: compiled from: IndexedLazyColumn.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\f\u0010\u0012¨\u0006\u0014"}, d2 = {"Lee0/v;", "", "Lv2/z0;", "listState", "<init>", "(Lv2/z0;)V", "key", "", "index", "Ll30/j0;", "c", "(Ljava/lang/Object;I)V", "a", "Lv2/z0;", "b", "()Lv2/z0;", "Ll4/w;", "Ll4/w;", "()Ll4/w;", "itemIndexMapping", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v2.z0 listState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateMap<Object, Integer> itemIndexMapping;

    public v(v2.z0 listState) {
        kotlin.jvm.internal.s.i(listState, "listState");
        this.listState = listState;
        this.itemIndexMapping = C3837g5.h();
    }

    public final SnapshotStateMap<Object, Integer> a() {
        return this.itemIndexMapping;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final v2.z0 getListState() {
        return this.listState;
    }

    public final void c(Object key, int index) {
        kotlin.jvm.internal.s.i(key, "key");
        this.itemIndexMapping.put(key, Integer.valueOf(index));
    }
}
