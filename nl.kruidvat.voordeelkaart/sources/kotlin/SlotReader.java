package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import m20.a;

/* JADX INFO: renamed from: z3.p4, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b#\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u000eJ\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u000eJ\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0014J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u0014J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u0011J\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u0011J\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u0014J\u001f\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020#¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020#¢\u0006\u0004\b'\u0010%J\r\u0010(\u001a\u00020#¢\u0006\u0004\b(\u0010%J\r\u0010)\u001a\u00020#¢\u0006\u0004\b)\u0010%J\r\u0010*\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020#¢\u0006\u0004\b,\u0010%J\u0015\u0010-\u001a\u00020#2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020#2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b/\u0010.J\r\u00100\u001a\u00020#¢\u0006\u0004\b0\u0010%J\u0013\u00103\u001a\b\u0012\u0004\u0012\u00020201¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002082\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010@R\u001e\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010CR\u0014\u0010E\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010@R6\u0010J\u001a\"\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020G\u0018\u00010Fj\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020G\u0018\u0001`H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010IR$\u0010O\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u0010L\u001a\u0004\bM\u0010NR\"\u0010R\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010@\u001a\u0004\bP\u0010+\"\u0004\bQ\u0010.R$\u0010T\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bM\u0010@\u001a\u0004\bS\u0010+R$\u0010V\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bS\u0010@\u001a\u0004\bU\u0010+R\u0014\u0010Y\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010XR\u0016\u0010[\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010@R\u0016\u0010]\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010@R\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010@R$\u0010b\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b`\u0010L\u001a\u0004\ba\u0010NR\u0011\u0010d\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bc\u0010+R\u0011\u0010f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\be\u0010+R\u0011\u0010h\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bg\u0010NR\u0011\u0010i\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b@\u0010NR\u0011\u0010k\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bj\u0010NR\u0011\u0010m\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bl\u0010+R\u0011\u0010n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\\\u0010+R\u0011\u0010o\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b^\u0010+R\u0011\u0010q\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bp\u0010+R\u0011\u0010s\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\br\u0010NR\u0013\u0010t\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b`\u0010\"R\u0013\u0010u\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\bZ\u0010\"R\u0011\u0010w\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bv\u0010+R\u0011\u0010y\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bx\u0010+¨\u0006z"}, d2 = {"Lz3/p4;", "", "Lz3/q4;", "table", "<init>", "(Lz3/q4;)V", "", "", "index", "N", "([II)Ljava/lang/Object;", "b", i.f21752m, "Q", "(I)I", "", "K", "(I)Z", "O", "M", "(I)Ljava/lang/Object;", "F", "group", "V", a.f49006c, i.f21753n, "E", "A", "G", "e", "B", "C", "(II)Ljava/lang/Object;", i.f21760u, "()Ljava/lang/Object;", "Ll30/j0;", "c", "()V", "f", "d", "W", "X", "T", "()I", "U", "R", "(I)V", a.f49005b, "g", "", "Lz3/s1;", "h", "()Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "Lz3/b;", "a", "(I)Lz3/b;", "Lz3/q4;", "z", "()Lz3/q4;", "[I", "groups", "I", "groupsSize", "", "[Ljava/lang/Object;", "slots", "slotsSize", "Ljava/util/HashMap;", "Lz3/m1;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "sourceInformationMap", "value", "Z", "i", "()Z", "closed", "k", "setCurrentGroup", "currentGroup", "j", "currentEnd", "u", "parent", "Lz3/n1;", "Lz3/n1;", "currentSlotStack", "l", "emptyCount", "m", "currentSlot", "n", "currentSlotEnd", "o", "r", "hadNext", "x", "size", "y", "slot", "J", "isNode", "isGroupEnd", "t", "inEmpty", "p", "groupSize", "groupEnd", "groupKey", "q", "groupSlotIndex", "s", "hasObjectKey", "groupObjectKey", "groupAux", "v", "parentNodes", "w", "remainingSlots", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class SlotReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3906q4 table;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int[] groups;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int groupsSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Object[] slots;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int slotsSize;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private HashMap<C3796b, C3875m1> sourceInformationMap;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private int current;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private int end;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private int parent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final C3882n1 currentSlotStack;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int emptyCount;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int currentSlot;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int currentSlotEnd;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean hadNext;

    public SlotReader(C3906q4 c3906q4) {
        this.table = c3906q4;
        this.groups = c3906q4.getGroups();
        int groupsSize = c3906q4.getGroupsSize();
        this.groupsSize = groupsSize;
        this.slots = c3906q4.getSlots();
        this.slotsSize = c3906q4.getSlotsSize();
        this.end = groupsSize;
        this.parent = -1;
        this.currentSlotStack = new C3882n1();
    }

    private final Object N(int[] iArr, int i11) {
        int i12 = i11 * 5;
        return (iArr[i12 + 1] & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? this.slots[iArr[i12 + 4]] : InterfaceC3901q.INSTANCE.a();
    }

    private final Object P(int[] iArr, int i11) {
        if ((iArr[(i11 * 5) + 1] & 536870912) != 0) {
            return this.slots[C3920s4.r(iArr, i11)];
        }
        return null;
    }

    private final Object b(int[] iArr, int i11) {
        return (iArr[(i11 * 5) + 1] & 268435456) != 0 ? this.slots[C3920s4.m(iArr, i11)] : InterfaceC3901q.INSTANCE.a();
    }

    public final Object A(int index) {
        return b(this.groups, index);
    }

    public final Object B(int index) {
        return C(this.current, index);
    }

    public final Object C(int group, int index) {
        int iT = C3920s4.t(this.groups, group);
        int i11 = group + 1;
        int i12 = iT + index;
        return i12 < (i11 < this.groupsSize ? this.groups[(i11 * 5) + 4] : this.slotsSize) ? this.slots[i12] : InterfaceC3901q.INSTANCE.a();
    }

    public final int D(int index) {
        return this.groups[index * 5];
    }

    public final Object E(int index) {
        return P(this.groups, index);
    }

    public final int F(int index) {
        return C3920s4.o(this.groups, index);
    }

    public final boolean G(int index) {
        return (this.groups[(index * 5) + 1] & 134217728) != 0;
    }

    public final boolean H(int index) {
        return (this.groups[(index * 5) + 1] & 536870912) != 0;
    }

    public final boolean I() {
        return t() || this.current == this.end;
    }

    public final boolean J() {
        return (this.groups[(this.current * 5) + 1] & WXVideoFileObject.FILE_SIZE_LIMIT) != 0;
    }

    public final boolean K(int index) {
        return (this.groups[(index * 5) + 1] & WXVideoFileObject.FILE_SIZE_LIMIT) != 0;
    }

    public final Object L() {
        int i11;
        if (this.emptyCount > 0 || (i11 = this.currentSlot) >= this.currentSlotEnd) {
            this.hadNext = false;
            return InterfaceC3901q.INSTANCE.a();
        }
        this.hadNext = true;
        Object[] objArr = this.slots;
        this.currentSlot = i11 + 1;
        return objArr[i11];
    }

    public final Object M(int index) {
        int[] iArr = this.groups;
        if ((iArr[(index * 5) + 1] & WXVideoFileObject.FILE_SIZE_LIMIT) != 0) {
            return N(iArr, index);
        }
        return null;
    }

    public final int O(int index) {
        return this.groups[(index * 5) + 1] & 67108863;
    }

    public final int Q(int index) {
        return this.groups[(index * 5) + 2];
    }

    public final void R(int index) {
        if (!(this.emptyCount == 0)) {
            C3804c0.c("Cannot reposition while in an empty region");
        }
        this.current = index;
        int i11 = this.groupsSize;
        int i12 = index < i11 ? this.groups[(index * 5) + 2] : -1;
        if (i12 != this.parent) {
            this.parent = i12;
            if (i12 < 0) {
                this.end = i11;
            } else {
                this.end = i12 + C3920s4.o(this.groups, i12);
            }
            this.currentSlot = 0;
            this.currentSlotEnd = 0;
        }
    }

    public final void S(int index) {
        int iO = C3920s4.o(this.groups, index) + index;
        int i11 = this.current;
        if (!(i11 >= index && i11 <= iO)) {
            C3804c0.c("Index " + index + " is not a parent of " + i11);
        }
        this.parent = index;
        this.end = iO;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    public final int T() {
        if (!(this.emptyCount == 0)) {
            C3804c0.c("Cannot skip while in an empty region");
        }
        int[] iArr = this.groups;
        int i11 = this.current;
        int i12 = (iArr[(i11 * 5) + 1] & WXVideoFileObject.FILE_SIZE_LIMIT) == 0 ? iArr[(i11 * 5) + 1] & 67108863 : 1;
        this.current = i11 + C3920s4.o(iArr, i11);
        return i12;
    }

    public final void U() {
        if (!(this.emptyCount == 0)) {
            C3804c0.c("Cannot skip the enclosing group while in an empty region");
        }
        this.current = this.end;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    public final int V(int group) {
        int iT = C3920s4.t(this.groups, group);
        int i11 = group + 1;
        return (i11 < this.groupsSize ? this.groups[(i11 * 5) + 4] : this.slotsSize) - iT;
    }

    public final void W() {
        C3875m1 c3875m1;
        if (this.emptyCount <= 0) {
            int i11 = this.parent;
            int i12 = this.current;
            if (!(this.groups[(i12 * 5) + 2] == i11)) {
                C3828f3.a("Invalid slot table detected");
            }
            HashMap<C3796b, C3875m1> map = this.sourceInformationMap;
            if (map != null && (c3875m1 = map.get(a(i11))) != null) {
                c3875m1.l(this.table, i12);
            }
            C3882n1 c3882n1 = this.currentSlotStack;
            int i13 = this.currentSlot;
            int i14 = this.currentSlotEnd;
            if (i13 == 0 && i14 == 0) {
                c3882n1.h(-1);
            } else {
                c3882n1.h(i13);
            }
            this.parent = i12;
            this.end = C3920s4.o(this.groups, i12) + i12;
            int i15 = i12 + 1;
            this.current = i15;
            this.currentSlot = C3920s4.t(this.groups, i12);
            this.currentSlotEnd = i12 >= this.groupsSize - 1 ? this.slotsSize : this.groups[(i15 * 5) + 4];
        }
    }

    public final void X() {
        if (this.emptyCount <= 0) {
            if (!((this.groups[(this.current * 5) + 1] & WXVideoFileObject.FILE_SIZE_LIMIT) != 0)) {
                C3828f3.a("Expected a node group");
            }
            W();
        }
    }

    public final C3796b a(int index) {
        ArrayList<C3796b> arrayListL = this.table.l();
        int iS = C3920s4.s(arrayListL, index, this.groupsSize);
        if (iS >= 0) {
            return arrayListL.get(iS);
        }
        C3796b c3796b = new C3796b(index);
        arrayListL.add(-(iS + 1), c3796b);
        return c3796b;
    }

    public final void c() {
        this.emptyCount++;
    }

    public final void d() {
        this.closed = true;
        this.table.d(this, this.sourceInformationMap);
        this.slots = new Object[0];
    }

    public final boolean e(int index) {
        return (this.groups[(index * 5) + 1] & 67108864) != 0;
    }

    public final void f() {
        if (!(this.emptyCount > 0)) {
            C3828f3.a("Unbalanced begin/end empty");
        }
        this.emptyCount--;
    }

    public final void g() {
        if (this.emptyCount == 0) {
            if (!(this.current == this.end)) {
                C3804c0.c("endGroup() not called at the end of a group");
            }
            int[] iArr = this.groups;
            int i11 = iArr[(this.parent * 5) + 2];
            this.parent = i11;
            this.end = i11 < 0 ? this.groupsSize : C3920s4.o(iArr, i11) + i11;
            int iG = this.currentSlotStack.g();
            if (iG < 0) {
                this.currentSlot = 0;
                this.currentSlotEnd = 0;
            } else {
                this.currentSlot = iG;
                this.currentSlotEnd = i11 >= this.groupsSize - 1 ? this.slotsSize : this.groups[((i11 + 1) * 5) + 4];
            }
        }
    }

    public final List<C3917s1> h() {
        ArrayList arrayList = new ArrayList();
        if (this.emptyCount <= 0) {
            int i11 = 0;
            int iO = this.current;
            while (true) {
                int i12 = i11;
                if (iO >= this.end) {
                    break;
                }
                int[] iArr = this.groups;
                int i13 = iO * 5;
                int i14 = iArr[i13];
                Object objP = P(iArr, iO);
                int i15 = 1;
                int i16 = this.groups[i13 + 1];
                if ((1073741824 & i16) == 0) {
                    i15 = i16 & 67108863;
                }
                i11 = i12 + 1;
                arrayList.add(new C3917s1(i14, objP, iO, i15, i12));
                iO += C3920s4.o(this.groups, iO);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getCurrent() {
        return this.current;
    }

    public final Object l() {
        int i11 = this.current;
        if (i11 < this.end) {
            return b(this.groups, i11);
        }
        return 0;
    }

    public final int m() {
        return this.end;
    }

    public final int n() {
        int i11 = this.current;
        if (i11 < this.end) {
            return this.groups[i11 * 5];
        }
        return 0;
    }

    public final Object o() {
        int i11 = this.current;
        if (i11 < this.end) {
            return P(this.groups, i11);
        }
        return null;
    }

    public final int p() {
        return C3920s4.o(this.groups, this.current);
    }

    public final int q() {
        return this.currentSlot - C3920s4.t(this.groups, this.parent);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getHadNext() {
        return this.hadNext;
    }

    public final boolean s() {
        int i11 = this.current;
        return i11 < this.end && (this.groups[(i11 * 5) + 1] & 536870912) != 0;
    }

    public final boolean t() {
        return this.emptyCount > 0;
    }

    public String toString() {
        return "SlotReader(current=" + this.current + ", key=" + n() + ", parent=" + this.parent + ", end=" + this.end + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final int getParent() {
        return this.parent;
    }

    public final int v() {
        int i11 = this.parent;
        if (i11 >= 0) {
            return this.groups[(i11 * 5) + 1] & 67108863;
        }
        return 0;
    }

    public final int w() {
        return this.currentSlotEnd - this.currentSlot;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final int getGroupsSize() {
        return this.groupsSize;
    }

    public final int y() {
        return this.currentSlot - C3920s4.t(this.groups, this.parent);
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final C3906q4 getTable() {
        return this.table;
    }
}
