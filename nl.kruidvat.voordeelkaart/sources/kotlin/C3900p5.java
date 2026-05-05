package kotlin;

import a40.a;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import n4.m;

/* JADX INFO: renamed from: z3.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u0016\u0010$\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0016¨\u0006%"}, d2 = {"Lz3/p5;", "", "Ln4/m;", "Lz3/q4;", "table", "", "parent", "Lz3/m1;", "group", "Lz3/q5;", "path", "<init>", "(Lz3/q4;ILz3/m1;Lz3/q5;)V", "", "hasNext", "()Z", "b", "()Ln4/m;", "a", "Lz3/q4;", "getTable", "()Lz3/q4;", "I", "getParent", "()I", "c", "Lz3/m1;", "getGroup", "()Lz3/m1;", "d", "Lz3/q5;", "getPath", "()Lz3/q5;", "e", "version", "f", "index", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3900p5 implements Iterator<m>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3906q4 table;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int parent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C3875m1 group;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3907q5 path;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int version;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int index;

    public C3900p5(C3906q4 c3906q4, int i11, C3875m1 c3875m1, AbstractC3907q5 abstractC3907q5) {
        this.table = c3906q4;
        this.parent = i11;
        this.group = c3875m1;
        this.path = abstractC3907q5;
        this.version = c3906q4.getVersion();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m next() {
        Object obj;
        ArrayList<Object> arrayListF = this.group.f();
        if (arrayListF != null) {
            int i11 = this.index;
            this.index = i11 + 1;
            obj = arrayListF.get(i11);
        } else {
            obj = null;
        }
        if (obj instanceof C3796b) {
            return new C3913r4(this.table, ((C3796b) obj).getLocation(), this.version);
        }
        if (obj instanceof C3875m1) {
            return new C3914r5(this.table, this.parent, (C3875m1) obj, new C3822e4(this.path, this.index - 1));
        }
        C3804c0.d("Unexpected group information structure");
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ArrayList<Object> arrayListF = this.group.f();
        return arrayListF != null && this.index < arrayListF.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
