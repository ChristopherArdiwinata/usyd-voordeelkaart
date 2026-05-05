package kotlin;

import com.adyen.threeds2.R;
import d8.k;
import d8.p;
import d8.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX INFO: renamed from: f8.a1, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: RemoteViewsRoot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\"\u0010\u0013\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\f\u0010\u0011\"\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, d2 = {"Lf8/a1;", "Ld8/p;", "", "maxDepth", "<init>", "(I)V", "Ld8/k;", "copy", "()Ld8/k;", "", "toString", "()Ljava/lang/String;", "d", "I", "Ld8/t;", "e", "Ld8/t;", "()Ld8/t;", "(Ld8/t;)V", "modifier", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class RemoteViewsRoot extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int maxDepth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private t modifier;

    public RemoteViewsRoot(int i11) {
        super(i11, false, 2, null);
        this.maxDepth = i11;
        this.modifier = t.INSTANCE;
    }

    @Override // d8.k
    public k copy() {
        RemoteViewsRoot remoteViewsRoot = new RemoteViewsRoot(this.maxDepth);
        remoteViewsRoot.e(getModifier());
        List<k> listB = remoteViewsRoot.b();
        List<k> listB2 = b();
        ArrayList arrayList = new ArrayList(u.y(listB2, 10));
        Iterator<T> it = listB2.iterator();
        while (it.hasNext()) {
            arrayList.add(((k) it.next()).copy());
        }
        listB.addAll(arrayList);
        return remoteViewsRoot;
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

    public String toString() {
        return "RemoteViewsRoot(modifier=" + getModifier() + ", children=[\n" + a() + "\n])";
    }
}
