package kotlin;

import com.adyen.threeds2.R;
import f2.j0;
import f2.k0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import m20.a;
import n4.g;
import n4.m;

/* JADX INFO: renamed from: z3.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010(\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\nJ\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u000b2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001eH\u0000¢\u0006\u0004\b!\u0010\"J\u008f\u0001\u00101\u001a\u00020 2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00062\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u0006\u0010*\u001a\u00020\u00062\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`,2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0000¢\u0006\u0004\b1\u00102J\u0087\u0001\u00103\u001a\u00020 2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00062\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u0006\u0010*\u001a\u00020\u00062\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`,2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0000¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0015¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0004\u0018\u00010\u001d2\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020 ¢\u0006\u0004\b:\u0010\u0005J\r\u0010;\u001a\u00020 ¢\u0006\u0004\b;\u0010\u0005J!\u0010=\u001a\u0004\u0018\u00010(2\u0006\u00107\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0000¢\u0006\u0004\b=\u0010>J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00030?H\u0096\u0002¢\u0006\u0004\b@\u0010AR$\u0010%\u001a\u00020$2\u0006\u0010B\u001a\u00020$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR$\u0010&\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010G\u001a\u0004\bH\u0010IR4\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010J\u001a\u0004\bK\u0010LR$\u0010*\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010G\u001a\u0004\bM\u0010IR\u0016\u0010O\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010GR\u0018\u0010R\u001a\u00060(j\u0002`P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010QR$\u0010#\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b:\u0010S\u001a\u0004\bT\u00106R\"\u0010X\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010G\u001a\u0004\bU\u0010I\"\u0004\bV\u0010WR2\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^RB\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR*\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0014\u0010j\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u00106¨\u0006k"}, d2 = {"Lz3/q4;", "Ln4/g;", "", "Ln4/m;", "<init>", "()V", "", "index", "Lz3/b;", "G", "(I)Lz3/b;", "Lz3/p4;", "x", "()Lz3/p4;", "Lz3/t4;", "A", "()Lz3/t4;", "b", "anchor", "c", "(Lz3/b;)I", "", "B", "(Lz3/b;)Z", "groupIndex", "w", "(ILz3/b;)Z", "reader", "Ljava/util/HashMap;", "Lz3/m1;", "Lkotlin/collections/HashMap;", "sourceInformationMap", "Ll30/j0;", "d", "(Lz3/p4;Ljava/util/HashMap;)V", "writer", "", "groups", "groupsSize", "", "", "slots", "slotsSize", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "anchors", "Lf2/j0;", "Lf2/k0;", "calledByMap", "f", "(Lz3/t4;[II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Lf2/j0;)V", "C", "([II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Lf2/j0;)V", "j", "()Z", "group", "F", "(I)Lz3/m1;", "g", "h", "slotIndex", a.f49006c, "(II)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", "value", "a", "[I", "n", "()[I", "I", "o", "()I", "[Ljava/lang/Object;", "p", "()[Ljava/lang/Object;", "q", "e", "readers", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "lock", "Z", "v", "t", "setVersion$runtime", "(I)V", "version", "i", "Ljava/util/ArrayList;", "l", "()Ljava/util/ArrayList;", "setAnchors$runtime", "(Ljava/util/ArrayList;)V", "Ljava/util/HashMap;", "r", "()Ljava/util/HashMap;", "setSourceInformationMap$runtime", "(Ljava/util/HashMap;)V", "k", "Lf2/j0;", "m", "()Lf2/j0;", "setCalledByMap$runtime", "(Lf2/j0;)V", "isEmpty", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3906q4 implements g, Iterable<m>, a40.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int groupsSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int slotsSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int readers;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean writer;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int version;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private HashMap<C3796b, C3875m1> sourceInformationMap;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private j0<k0> calledByMap;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int[] groups = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Object[] slots = new Object[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ArrayList<C3796b> anchors = new ArrayList<>();

    private final C3796b G(int index) {
        int i11;
        if (this.writer) {
            C3804c0.c("use active SlotWriter to crate an anchor for location instead");
        }
        if (index < 0 || index >= (i11 = this.groupsSize)) {
            return null;
        }
        return C3920s4.n(this.anchors, index, i11);
    }

    public final SlotWriter A() {
        if (this.writer) {
            C3804c0.c("Cannot start a writer when another writer is pending");
        }
        if (!(this.readers <= 0)) {
            C3804c0.c("Cannot start a writer when a reader is pending");
        }
        this.writer = true;
        this.version++;
        return new SlotWriter(this);
    }

    public final boolean B(C3796b anchor) {
        int iS;
        return anchor.b() && (iS = C3920s4.s(this.anchors, anchor.getLocation(), this.groupsSize)) >= 0 && s.e(this.anchors.get(iS), anchor);
    }

    public final void C(int[] groups, int groupsSize, Object[] slots, int slotsSize, ArrayList<C3796b> anchors, HashMap<C3796b, C3875m1> sourceInformationMap, j0<k0> calledByMap) {
        this.groups = groups;
        this.groupsSize = groupsSize;
        this.slots = slots;
        this.slotsSize = slotsSize;
        this.anchors = anchors;
        this.sourceInformationMap = sourceInformationMap;
        this.calledByMap = calledByMap;
    }

    public final Object D(int group, int slotIndex) {
        int iT = C3920s4.t(this.groups, group);
        int i11 = group + 1;
        return (slotIndex < 0 || slotIndex >= (i11 < this.groupsSize ? this.groups[(i11 * 5) + 4] : this.slots.length) - iT) ? InterfaceC3901q.INSTANCE.a() : this.slots[iT + slotIndex];
    }

    public final C3875m1 F(int group) {
        C3796b c3796bG;
        HashMap<C3796b, C3875m1> map = this.sourceInformationMap;
        if (map == null || (c3796bG = G(group)) == null) {
            return null;
        }
        return map.get(c3796bG);
    }

    public final C3796b b(int index) {
        if (this.writer) {
            C3804c0.c("use active SlotWriter to create an anchor location instead");
        }
        boolean z11 = false;
        if (index >= 0 && index < this.groupsSize) {
            z11 = true;
        }
        if (!z11) {
            C3828f3.a("Parameter index is out of range");
        }
        ArrayList<C3796b> arrayList = this.anchors;
        int iS = C3920s4.s(arrayList, index, this.groupsSize);
        if (iS >= 0) {
            return arrayList.get(iS);
        }
        C3796b c3796b = new C3796b(index);
        arrayList.add(-(iS + 1), c3796b);
        return c3796b;
    }

    public final int c(C3796b anchor) {
        if (this.writer) {
            C3804c0.c("Use active SlotWriter to determine anchor location instead");
        }
        if (!anchor.b()) {
            C3828f3.a("Anchor refers to a group that was removed");
        }
        return anchor.getLocation();
    }

    public final void d(SlotReader reader, HashMap<C3796b, C3875m1> sourceInformationMap) {
        if (!(reader.getTable() == this && this.readers > 0)) {
            C3804c0.c("Unexpected reader close()");
        }
        this.readers--;
        if (sourceInformationMap != null) {
            synchronized (this.lock) {
                try {
                    HashMap<C3796b, C3875m1> map = this.sourceInformationMap;
                    if (map != null) {
                        map.putAll(sourceInformationMap);
                    } else {
                        this.sourceInformationMap = sourceInformationMap;
                    }
                    l30.j0 j0Var = l30.j0.f45804a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void f(SlotWriter writer, int[] groups, int groupsSize, Object[] slots, int slotsSize, ArrayList<C3796b> anchors, HashMap<C3796b, C3875m1> sourceInformationMap, j0<k0> calledByMap) {
        if (!(writer.getTable() == this && this.writer)) {
            C3828f3.a("Unexpected writer close()");
        }
        this.writer = false;
        C(groups, groupsSize, slots, slotsSize, anchors, sourceInformationMap, calledByMap);
    }

    public final void g() {
        this.calledByMap = new j0<>(0, 1, null);
    }

    public final void h() {
        this.sourceInformationMap = new HashMap<>();
    }

    public boolean isEmpty() {
        return this.groupsSize == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<m> iterator() {
        return new C3861k1(this, 0, this.groupsSize);
    }

    public final boolean j() {
        return this.groupsSize > 0 && (this.groups[1] & 67108864) != 0;
    }

    public final ArrayList<C3796b> l() {
        return this.anchors;
    }

    public final j0<k0> m() {
        return this.calledByMap;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int[] getGroups() {
        return this.groups;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getGroupsSize() {
        return this.groupsSize;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Object[] getSlots() {
        return this.slots;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getSlotsSize() {
        return this.slotsSize;
    }

    public final HashMap<C3796b, C3875m1> r() {
        return this.sourceInformationMap;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getWriter() {
        return this.writer;
    }

    public final boolean w(int groupIndex, C3796b anchor) {
        if (this.writer) {
            C3804c0.c("Writer is active");
        }
        if (!(groupIndex >= 0 && groupIndex < this.groupsSize)) {
            C3804c0.c("Invalid group index");
        }
        if (B(anchor)) {
            int iO = C3920s4.o(this.groups, groupIndex) + groupIndex;
            int iA = anchor.getLocation();
            if (groupIndex <= iA && iA < iO) {
                return true;
            }
        }
        return false;
    }

    public final SlotReader x() {
        if (this.writer) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.readers++;
        return new SlotReader(this);
    }
}
