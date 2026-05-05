package h8;

import com.adyen.threeds2.R;
import d8.k;
import d8.o;
import d8.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX INFO: renamed from: h8.f, reason: from toString */
/* JADX INFO: compiled from: LazyVerticalGrid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000b\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lh8/f;", "Ld8/o;", "<init>", "()V", "Ld8/k;", "copy", "()Ld8/k;", "", "toString", "()Ljava/lang/String;", "Ld8/t;", "e", "Ld8/t;", "d", "()Ld8/t;", "(Ld8/t;)V", "modifier", "", "f", "J", "j", "()J", "setItemId", "(J)V", "itemId", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EmittableLazyVerticalGridListItem extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private t modifier = m8.o.c(m8.o.e(t.INSTANCE));

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long itemId;

    @Override // d8.k
    public k copy() {
        EmittableLazyVerticalGridListItem emittableLazyVerticalGridListItem = new EmittableLazyVerticalGridListItem();
        emittableLazyVerticalGridListItem.itemId = this.itemId;
        emittableLazyVerticalGridListItem.i(getAlignment());
        List<k> listB = emittableLazyVerticalGridListItem.b();
        List<k> listB2 = b();
        ArrayList arrayList = new ArrayList(u.y(listB2, 10));
        Iterator<T> it = listB2.iterator();
        while (it.hasNext()) {
            arrayList.add(((k) it.next()).copy());
        }
        listB.addAll(arrayList);
        return emittableLazyVerticalGridListItem;
    }

    @Override // d8.k
    /* JADX INFO: renamed from: d, reason: from getter */
    public t getModifier() {
        return this.modifier;
    }

    @Override // d8.k
    public void e(t tVar) {
        this.modifier = tVar;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getItemId() {
        return this.itemId;
    }

    public String toString() {
        return "EmittableLazyVerticalGridListItem(modifier=" + getModifier() + ", alignment=" + getAlignment() + ", children=[\n" + a() + "\n])";
    }
}
