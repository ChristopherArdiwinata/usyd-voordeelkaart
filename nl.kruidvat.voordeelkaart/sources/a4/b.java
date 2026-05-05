package a4;

import com.adyen.threeds2.R;
import h4.IntRef;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC3818e0;
import kotlin.C3796b;
import kotlin.C3804c0;
import kotlin.C3813d2;
import kotlin.C3820e2;
import kotlin.C3843h4;
import kotlin.C3882n1;
import kotlin.C3898p3;
import kotlin.C3906q4;
import kotlin.C3921s5;
import kotlin.C3950x;
import kotlin.InterfaceC3811d0;
import kotlin.InterfaceC3944w0;
import kotlin.Metadata;
import kotlin.SlotReader;
import l30.j0;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: ComposerChangeListWriter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00132\u00020\u0001:\u00017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\nJ\u0015\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b0\u0010/J\u0015\u00101\u001a\u00020\b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b1\u0010/J\u001f\u00103\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u00012\u0006\u00102\u001a\u00020\u0018¢\u0006\u0004\b3\u00104J'\u00105\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0018¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b9\u0010%J\r\u0010:\u001a\u00020\b¢\u0006\u0004\b:\u0010\nJ\u0017\u0010<\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\b¢\u0006\u0004\b>\u0010\nJ\r\u0010?\u001a\u00020\b¢\u0006\u0004\b?\u0010\nJ\r\u0010@\u001a\u00020\b¢\u0006\u0004\b@\u0010\nJ\r\u0010A\u001a\u00020\b¢\u0006\u0004\bA\u0010\nJ\u001d\u0010C\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020B¢\u0006\u0004\bC\u0010DJ%\u0010G\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020B2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020\u0018¢\u0006\u0004\bJ\u0010%J)\u0010O\u001a\u00020\b2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020\b0K2\u0006\u0010N\u001a\u00020L¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\b2\b\u0010Q\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bR\u0010=J;\u0010V\u001a\u00020\b\"\u0004\b\u0000\u0010:\"\u0004\b\u0001\u0010S2\u0006\u0010)\u001a\u00028\u00012\u0018\u0010U\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0T¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\u00020\b2\u0006\u0010X\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\bY\u0010\u001cJ%\u0010Z\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\bZ\u0010!J\r\u0010[\u001a\u00020\b¢\u0006\u0004\b[\u0010\nJ\r\u0010\\\u001a\u00020\b¢\u0006\u0004\b\\\u0010\nJ\u001d\u0010^\u001a\u00020\b2\u0006\u0010X\u001a\u00020\u00182\u0006\u0010]\u001a\u00020\u0018¢\u0006\u0004\b^\u0010\u001cJ\r\u0010_\u001a\u00020\b¢\u0006\u0004\b_\u0010\nJ\u0017\u0010`\u001a\u00020\b2\b\u0010Q\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b`\u0010=J\u001b\u0010c\u001a\u00020\b2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\b0a¢\u0006\u0004\bc\u0010dJ\u001d\u0010g\u001a\u00020\b2\u0006\u0010f\u001a\u00020e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bg\u0010hJ%\u0010l\u001a\u00020\b2\u000e\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010i2\u0006\u0010k\u001a\u00020e¢\u0006\u0004\bl\u0010mJ/\u0010s\u001a\u00020\b2\b\u0010o\u001a\u0004\u0018\u00010n2\u0006\u0010q\u001a\u00020p2\u0006\u0010\u001e\u001a\u00020r2\u0006\u0010\u001d\u001a\u00020r¢\u0006\u0004\bs\u0010tJ%\u0010w\u001a\u00020\b2\u0006\u0010N\u001a\u00020u2\u0006\u0010q\u001a\u00020p2\u0006\u0010v\u001a\u00020r¢\u0006\u0004\bw\u0010xJ\r\u0010y\u001a\u00020\b¢\u0006\u0004\by\u0010\nJ!\u0010{\u001a\u00020\b2\u0006\u0010z\u001a\u00020\u00042\n\b\u0002\u0010k\u001a\u0004\u0018\u00010e¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020\b¢\u0006\u0004\b}\u0010\nJ\r\u0010~\u001a\u00020\b¢\u0006\u0004\b~\u0010\nJ\r\u0010\u007f\u001a\u00020\b¢\u0006\u0004\b\u007f\u0010\nR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010\u0080\u0001R&\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bl\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0005\bS\u0010\u0084\u0001R\u0017\u0010\u0085\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u00100R\u0017\u0010\u0088\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0087\u0001R&\u0010\u008c\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\bg\u00100\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0005\b\u008b\u0001\u0010\u000fR\u0017\u0010\u008d\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010\u0017R\u0017\u0010\u008e\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010\u0017R\u001f\u0010\u0091\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u008f\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\by\u0010\u0090\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010\u0017R\u0017\u0010\u0092\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\u0017R\u0017\u0010\u0093\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010\u0017R\u0018\u0010\u0097\u0001\u001a\u00030\u0094\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0014\u0010\u0099\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u008a\u0001¨\u0006\u009a\u0001"}, d2 = {"La4/b;", "", "Lz3/x;", "composer", "La4/a;", "changeList", "<init>", "(Lz3/x;La4/a;)V", "Ll30/j0;", "C", "()V", "E", "", "useParentSlot", "F", "(Z)V", "n", "Lz3/b;", "anchor", "m", "(Lz3/b;)V", "forParent", "J", "I", "", "removeFrom", "moveCount", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(II)V", "to", "from", "count", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(III)V", m20.a.f49006c, "location", "z", "(I)V", "A", "M", "Lz3/h4;", "value", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lz3/h4;)V", "Lz3/p3;", "scope", "Q", "(Lz3/p3;)V", "Z", "k", "groupSlotIndex", "e0", "(Ljava/lang/Object;I)V", "b0", "(Ljava/lang/Object;Lz3/b;I)V", "a", "(Lz3/b;Ljava/lang/Object;)V", "a0", "T", "data", "c0", "(Ljava/lang/Object;)V", "l", "g", "Y", "R", "Lz3/q4;", "u", "(Lz3/b;Lz3/q4;)V", "La4/c;", "fixups", "v", "(Lz3/b;Lz3/q4;La4/c;)V", "offset", "w", "Lkotlin/Function1;", "Lz3/d0;", "action", "composition", "f", "(Lz30/l;Lz3/d0;)V", "node", "f0", "V", "Lkotlin/Function2;", "block", "d0", "(Ljava/lang/Object;Lz30/p;)V", "nodeIndex", m20.a.f49005b, "y", "N", "i", "group", "j", "B", "x", "Lkotlin/Function0;", "effect", "X", "(Lz30/a;)V", "Lh4/o;", "effectiveNodeIndexOut", "e", "(Lh4/o;Lz3/b;)V", "", "nodes", "effectiveNodeIndex", "b", "(Ljava/util/List;Lh4/o;)V", "Lz3/d2;", "resolvedState", "Lz3/e0;", "parentContext", "Lz3/e2;", "c", "(Lz3/d2;Lz3/e0;Lz3/e2;Lz3/e2;)V", "Lz3/w0;", "reference", "O", "(Lz3/w0;Lz3/e0;Lz3/e2;)V", "h", "other", "t", "(La4/a;Lh4/o;)V", "o", "U", "d", "Lz3/x;", "La4/a;", "p", "()La4/a;", "(La4/a;)V", "startedGroup", "Lz3/n1;", "Lz3/n1;", "startedGroups", "q", "()Z", "W", "implicitRootStart", "writersReaderDelta", "pendingUps", "Lz3/s5;", "Ljava/util/ArrayList;", "pendingDownNodes", "moveFrom", "moveTo", "Lz3/p4;", "s", "()Lz3/p4;", "reader", "r", "pastParent", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f581n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3950x composer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a changeList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean startedGroup;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int writersReaderDelta;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int pendingUps;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int moveCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C3882n1 startedGroups = new C3882n1();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean implicitRootStart = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Object> pendingDownNodes = C3921s5.c(null, 1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int removeFrom = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int moveFrom = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int moveTo = -1;

    public b(C3950x c3950x, a aVar) {
        this.composer = c3950x;
        this.changeList = aVar;
    }

    private final void C() {
        D();
    }

    private final void D() {
        int i11 = this.pendingUps;
        if (i11 > 0) {
            this.changeList.K(i11);
            this.pendingUps = 0;
        }
        if (C3921s5.f(this.pendingDownNodes)) {
            this.changeList.k(C3921s5.k(this.pendingDownNodes));
            C3921s5.a(this.pendingDownNodes);
        }
    }

    private final void E() {
        K(this, false, 1, null);
        M();
    }

    private final void F(boolean useParentSlot) {
        J(useParentSlot);
    }

    static /* synthetic */ void G(b bVar, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        bVar.F(z11);
    }

    private final void H(int to2, int from, int count) {
        C();
        this.changeList.v(to2, from, count);
    }

    private final void I() {
        int i11 = this.moveCount;
        if (i11 > 0) {
            int i12 = this.removeFrom;
            if (i12 >= 0) {
                L(i12, i11);
                this.removeFrom = -1;
            } else {
                H(this.moveTo, this.moveFrom, i11);
                this.moveFrom = -1;
                this.moveTo = -1;
            }
            this.moveCount = 0;
        }
    }

    private final void J(boolean forParent) {
        int parent = forParent ? s().getParent() : s().getCurrent();
        int i11 = parent - this.writersReaderDelta;
        if (!(i11 >= 0)) {
            C3804c0.c("Tried to seek backward");
        }
        if (i11 > 0) {
            this.changeList.e(i11);
            this.writersReaderDelta = parent;
        }
    }

    static /* synthetic */ void K(b bVar, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        bVar.J(z11);
    }

    private final void L(int removeFrom, int moveCount) {
        C();
        this.changeList.A(removeFrom, moveCount);
    }

    private final void m(C3796b anchor) {
        G(this, false, 1, null);
        this.changeList.p(anchor);
        this.startedGroup = true;
    }

    private final void n() {
        if (this.startedGroup || !this.implicitRootStart) {
            return;
        }
        G(this, false, 1, null);
        this.changeList.q();
        this.startedGroup = true;
    }

    private final SlotReader s() {
        return this.composer.getReader();
    }

    public final void A(int location) {
        this.writersReaderDelta = location;
    }

    public final void B() {
        I();
        if (C3921s5.f(this.pendingDownNodes)) {
            C3921s5.i(this.pendingDownNodes);
        } else {
            this.pendingUps++;
        }
    }

    public final void M() {
        SlotReader slotReaderS;
        int parent;
        if (s().getGroupsSize() <= 0 || this.startedGroups.f(-2) == (parent = (slotReaderS = s()).getParent())) {
            return;
        }
        n();
        if (parent > 0) {
            C3796b c3796bA = slotReaderS.a(parent);
            this.startedGroups.h(parent);
            m(c3796bA);
        }
    }

    public final void N() {
        D();
        if (this.startedGroup) {
            Y();
            l();
        }
    }

    public final void O(InterfaceC3944w0 composition, AbstractC3818e0 parentContext, C3820e2 reference) {
        this.changeList.w(composition, parentContext, reference);
    }

    public final void P(C3843h4 value) {
        this.changeList.x(value);
    }

    public final void Q(C3898p3 scope) {
        this.changeList.y(scope);
    }

    public final void R() {
        E();
        this.changeList.z();
        this.writersReaderDelta += s().p();
    }

    public final void S(int nodeIndex, int count) {
        if (count > 0) {
            if (!(nodeIndex >= 0)) {
                C3804c0.c("Invalid remove index " + nodeIndex);
            }
            if (this.removeFrom == nodeIndex) {
                this.moveCount += count;
                return;
            }
            I();
            this.removeFrom = nodeIndex;
            this.moveCount = count;
        }
    }

    public final void T() {
        this.changeList.B();
    }

    public final void U() {
        this.startedGroup = false;
        this.startedGroups.a();
        this.writersReaderDelta = 0;
        this.implicitRootStart = true;
        this.pendingUps = 0;
        C3921s5.a(this.pendingDownNodes);
        this.removeFrom = -1;
        this.moveFrom = -1;
        this.moveTo = -1;
        this.moveCount = 0;
    }

    public final void V(a aVar) {
        this.changeList = aVar;
    }

    public final void W(boolean z11) {
        this.implicitRootStart = z11;
    }

    public final void X(z30.a<j0> effect) {
        this.changeList.C(effect);
    }

    public final void Y() {
        this.changeList.D();
    }

    public final void Z(C3898p3 scope) {
        this.changeList.E(scope);
    }

    public final void a(C3796b anchor, Object value) {
        this.changeList.f(anchor, value);
    }

    public final void a0(int count) {
        if (count > 0) {
            E();
            this.changeList.F(count);
        }
    }

    public final void b(List<? extends Object> nodes, IntRef effectiveNodeIndex) {
        this.changeList.g(nodes, effectiveNodeIndex);
    }

    public final void b0(Object value, C3796b anchor, int groupSlotIndex) {
        this.changeList.G(value, anchor, groupSlotIndex);
    }

    public final void c(C3813d2 resolvedState, AbstractC3818e0 parentContext, C3820e2 from, C3820e2 to2) {
        this.changeList.h(resolvedState, parentContext, from, to2);
    }

    public final void c0(Object data) {
        G(this, false, 1, null);
        this.changeList.H(data);
    }

    public final void d() {
        G(this, false, 1, null);
        this.changeList.i();
    }

    public final <T, V> void d0(V value, p<? super T, ? super V, j0> block) {
        C();
        this.changeList.I(value, block);
    }

    public final void e(IntRef effectiveNodeIndexOut, C3796b anchor) {
        D();
        this.changeList.j(effectiveNodeIndexOut, anchor);
    }

    public final void e0(Object value, int groupSlotIndex) {
        F(true);
        this.changeList.J(value, groupSlotIndex);
    }

    public final void f(l<? super InterfaceC3811d0, j0> action, InterfaceC3811d0 composition) {
        this.changeList.l(action, composition);
    }

    public final void f0(Object node) {
        C();
        this.changeList.L(node);
    }

    public final void g() {
        int parent = s().getParent();
        if (!(this.startedGroups.f(-1) <= parent)) {
            C3804c0.c("Missed recording an endGroup");
        }
        if (this.startedGroups.f(-1) == parent) {
            G(this, false, 1, null);
            this.startedGroups.g();
            this.changeList.m();
        }
    }

    public final void h() {
        D();
        this.changeList.n();
        this.writersReaderDelta = 0;
    }

    public final void i() {
        I();
    }

    public final void j(int nodeIndex, int group) {
        i();
        D();
        int iO = s().K(group) ? 1 : s().O(group);
        if (iO > 0) {
            S(nodeIndex, iO);
        }
    }

    public final void k(C3898p3 scope) {
        this.changeList.o(scope);
    }

    public final void l() {
        if (this.startedGroup) {
            G(this, false, 1, null);
            G(this, false, 1, null);
            this.changeList.m();
            this.startedGroup = false;
        }
    }

    public final void o() {
        D();
        if (this.startedGroups.tos == 0) {
            return;
        }
        C3804c0.c("Missed recording an endGroup()");
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final a getChangeList() {
        return this.changeList;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getImplicitRootStart() {
        return this.implicitRootStart;
    }

    public final boolean r() {
        return s().getParent() - this.writersReaderDelta < 0;
    }

    public final void t(a other, IntRef effectiveNodeIndex) {
        this.changeList.r(other, effectiveNodeIndex);
    }

    public final void u(C3796b anchor, C3906q4 from) {
        D();
        E();
        I();
        this.changeList.s(anchor, from);
    }

    public final void v(C3796b anchor, C3906q4 from, c fixups) {
        D();
        E();
        I();
        this.changeList.t(anchor, from, fixups);
    }

    public final void w(int offset) {
        E();
        this.changeList.u(offset);
    }

    public final void x(Object node) {
        I();
        C3921s5.j(this.pendingDownNodes, node);
    }

    public final void y(int from, int to2, int count) {
        if (count > 0) {
            int i11 = this.moveCount;
            if (i11 > 0 && this.moveFrom == from - i11 && this.moveTo == to2 - i11) {
                this.moveCount = i11 + count;
                return;
            }
            I();
            this.moveFrom = from;
            this.moveTo = to2;
            this.moveCount = count;
        }
    }

    public final void z(int location) {
        this.writersReaderDelta += location - s().getCurrent();
    }
}
