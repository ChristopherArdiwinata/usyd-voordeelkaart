package kotlin;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: z3.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\fR\u0017\u0010\u001d\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010'\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001cR6\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010(j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00105\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u00101\u001a\u0004\b%\u00102\"\u0004\b3\u00104R\"\u00108\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001a\u001a\u0004\b*\u0010\u001c\"\u0004\b6\u00107¨\u00069"}, d2 = {"Lz3/m1;", "", "j", "()Lz3/m1;", "group", "Ll30/j0;", "a", "(Ljava/lang/Object;)V", "Lz3/b;", "anchor", "", "i", "(Lz3/b;)Z", "Lz3/t4;", "writer", "", "m", "(Lz3/t4;I)V", "Lz3/q4;", "table", "l", "(Lz3/q4;I)V", "predecessor", "b", "(Lz3/t4;II)V", "k", "I", "g", "()I", "key", "", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setSourceInformation", "(Ljava/lang/String;)V", "sourceInformation", "c", "e", "dataStartOffset", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "f", "()Ljava/util/ArrayList;", "setGroups", "(Ljava/util/ArrayList;)V", "groups", "Z", "()Z", "setClosed", "(Z)V", "closed", "setDataEndOffset", "(I)V", "dataEndOffset", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3875m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String sourceInformation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int dataStartOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ArrayList<Object> groups;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int dataEndOffset;

    private final void a(Object group) {
        ArrayList<Object> arrayList = this.groups;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.groups = arrayList;
        arrayList.add(group);
    }

    private final boolean i(C3796b anchor) {
        ArrayList<Object> arrayList = this.groups;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = arrayList.get(i11);
                if (s.e(obj, anchor)) {
                    return true;
                }
                if ((obj instanceof C3875m1) && ((C3875m1) obj).i(anchor)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final C3875m1 j() {
        Object obj;
        C3875m1 c3875m1J;
        ArrayList<Object> arrayList = this.groups;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                obj = arrayList.get(size);
                if ((obj instanceof C3875m1) && !((C3875m1) obj).closed) {
                    break;
                }
            }
            obj = null;
        } else {
            obj = null;
        }
        C3875m1 c3875m1 = obj instanceof C3875m1 ? (C3875m1) obj : null;
        return (c3875m1 == null || (c3875m1J = c3875m1.j()) == null) ? this : c3875m1J;
    }

    public final void b(SlotWriter writer, int predecessor, int group) {
        C3796b c3796bR1;
        ArrayList<Object> arrayList = this.groups;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.groups = arrayList;
        }
        int i11 = 0;
        if (predecessor >= 0 && (c3796bR1 = writer.r1(predecessor)) != null) {
            int size = arrayList.size();
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                Object obj = arrayList.get(i11);
                if (s.e(obj, c3796bR1) || ((obj instanceof C3875m1) && ((C3875m1) obj).i(c3796bR1))) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        arrayList.add(i11, writer.B(group));
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getDataEndOffset() {
        return this.dataEndOffset;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getDataStartOffset() {
        return this.dataStartOffset;
    }

    public final ArrayList<Object> f() {
        return this.groups;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSourceInformation() {
        return this.sourceInformation;
    }

    public final boolean k(C3796b anchor) {
        ArrayList<Object> arrayList = this.groups;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof C3796b) {
                    if (s.e(obj, anchor)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof C3875m1) && !((C3875m1) obj).k(anchor)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.groups = null;
                return false;
            }
        }
        return true;
    }

    public final void l(C3906q4 table, int group) {
        j().a(table.b(group));
    }

    public final void m(SlotWriter writer, int group) {
        j().a(writer.B(group));
    }
}
