package z80;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SearchSubmitEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lz80/b;", "Lh80/a;", "", "searchTerm", "Lg80/c;", "listId", "<init>", "(Ljava/lang/String;Lg80/c;)V", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Lg80/c;", "a", "()Lg80/c;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String searchTerm;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g80.c listId;

    public b(String str, g80.c cVar) {
        this.searchTerm = str;
        this.listId = cVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final g80.c getListId() {
        return this.listId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }
}
