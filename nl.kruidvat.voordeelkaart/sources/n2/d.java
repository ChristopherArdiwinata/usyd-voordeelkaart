package n2;

import android.view.KeyEvent;
import com.adyen.threeds2.R;
import e5.IndirectPointerInputChange;
import f70.b2;
import h5.q;
import java.util.List;
import kotlin.InterfaceC2626z1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r2.o;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\b!\u0018\u0000 \u0098\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0004\u0099\u0001\u009a\u0001BM\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\u001aJ\u000f\u0010\"\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010\u001fJ\u0011\u0010%\u001a\u0004\u0018\u00010$H&¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020\u0015*\u00020'H\u0016¢\u0006\u0004\b(\u0010)JU\u0010*\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0004¢\u0006\u0004\b*\u0010+J\u001f\u00100\u001a\u00020\u00152\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0015H\u0016¢\u0006\u0004\b2\u0010\u001fJ\r\u00103\u001a\u00020\u0015¢\u0006\u0004\b3\u0010\u001fJ\u000f\u00104\u001a\u00020\u0015H\u0016¢\u0006\u0004\b4\u0010\u001fJ\r\u00105\u001a\u00020\u0015¢\u0006\u0004\b5\u0010\u001fJ\u000f\u00106\u001a\u00020\u0015H\u0004¢\u0006\u0004\b6\u0010\u001fJ'\u0010;\u001a\u00020\u00152\u0006\u00108\u001a\u0002072\u0006\u0010/\u001a\u00020.2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0015H\u0016¢\u0006\u0004\b=\u0010\u001fJ\u0015\u0010?\u001a\u00020\r2\u0006\u0010-\u001a\u00020>¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\r2\u0006\u0010-\u001a\u00020>H$¢\u0006\u0004\bA\u0010@J\u0017\u0010B\u001a\u00020\r2\u0006\u0010-\u001a\u00020>H$¢\u0006\u0004\bB\u0010@J\u000f\u0010C\u001a\u00020\u0015H\u0014¢\u0006\u0004\bC\u0010\u001fJ\u0015\u0010D\u001a\u00020\r2\u0006\u0010-\u001a\u00020>¢\u0006\u0004\bD\u0010@J\u0011\u0010E\u001a\u00020\u0015*\u00020'¢\u0006\u0004\bE\u0010)J\u0011\u0010F\u001a\u0004\u0018\u00010\u0015H\u0004¢\u0006\u0004\bF\u0010GJ\u001f\u0010K\u001a\u00020\u00152\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020\rH\u0004¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\u00020\u00152\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020\rH\u0004¢\u0006\u0004\bM\u0010LJ\u0017\u0010N\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\rH\u0004¢\u0006\u0004\bN\u0010\u001dJ\u001c\u0010P\u001a\u00020\u0015*\u00020O2\u0006\u0010I\u001a\u00020HH\u0084@¢\u0006\u0004\bP\u0010QR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u00100R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR$\u0010\u000f\u001a\u00020\r2\u0006\u0010[\u001a\u00020\r8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\\\u00100\u001a\u0004\b]\u0010\u001aR0\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010d\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\bb\u00100\u001a\u0004\bc\u0010\u001aR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010j\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010UR\u0018\u0010m\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020r0z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0017\u0010\u0080\u0001\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0019\u0010\u0081\u0001\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010tR\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bD\u0010\u0082\u0001R\u001a\u0010\u0085\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010SR\u0018\u0010\u0087\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u00100R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0095\u0001\u001a\u00030\u0090\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0013\u0010\u0097\u0001\u001a\u00020\r8F¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010\u001a¨\u0006\u009b\u0001"}, d2 = {"Ln2/d;", "Ln5/m;", "Ln5/w1;", "Lf5/g;", "Ln5/a2;", "Ln5/i2;", "Ln5/h;", "Ln5/k1;", "Le5/g;", "Lr2/m;", "interactionSource", "Ln2/t1;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Lu5/l;", "role", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "<init>", "(Lr2/m;Ln2/t1;ZZLjava/lang/String;Lu5/l;Lz30/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "M3", "()Z", "isFocused", "I3", "(Z)V", "K3", "()V", "E3", "t3", "v3", "w3", "Lh5/v0;", "s3", "()Lh5/v0;", "Lu5/i0;", "q3", "(Lu5/i0;)V", "N3", "(Lr2/m;Ln2/t1;ZZLjava/lang/String;Lu5/l;Lz30/a;)V", "Le5/c;", "event", "Lh5/p;", "pass", "Z", "(Le5/c;Lh5/p;)V", "P1", "I2", "M0", "J2", "u3", "Lh5/n;", "pointerEvent", "Ll6/s;", "bounds", "h0", "(Lh5/n;Lh5/p;J)V", "E1", "Lf5/b;", "w1", "(Landroid/view/KeyEvent;)Z", "G3", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21756q, "F3", "d1", "s2", "L3", "()Ll30/j0;", "Lu4/e;", "offset", "indirectPointer", "D3", "(JZ)V", "C3", "A3", "Lp2/z1;", "z3", "(Lp2/z1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "Lr2/m;", "x", "Ln2/t1;", "y", "A", "Ljava/lang/String;", "B", "Lu5/l;", "value", "C", "x3", m20.a.f49006c, "Lz30/a;", "y3", "()Lz30/a;", "E", "D2", "shouldAutoInvalidate", "Ln2/z0;", "F", "Ln2/z0;", "focusableNode", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "localIndicationNodeFactory", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lh5/v0;", "pointerInputNode", "Ln5/j;", "M", "Ln5/j;", "indicationNode", "Lr2/o$b;", "N", "Lr2/o$b;", "pressInteraction", "Lr2/h;", "Q", "Lr2/h;", "hoverInteraction", "Lf2/m0;", "X", "Lf2/m0;", "currentKeyPressInteractions", "Y", "J", "centerOffset", "indirectPointerPressInteraction", "Lu4/e;", "indirectPointerEventPressPosition", "s1", "userProvidedInteractionSource", "x1", "lazilyCreateIndication", "Ln2/d$a;", "y1", "Ln2/d$a;", "indirectPointerClickDetector", "Lf70/b2;", "W1", "Lf70/b2;", "delayJob", "", "X1", "Ljava/lang/Object;", "U", "()Ljava/lang/Object;", "traverseKey", "o2", "shouldMergeDescendantSemantics", "Y1", "a", "b", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class d extends n5.m implements n5.w1, f5.g, n5.a2, n5.i2, n5.h, n5.k1, e5.g {

    /* JADX INFO: renamed from: Y1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int Z1 = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private String onClickLabel;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private u5.l role;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private z30.a<l30.j0> onClick;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final z0 focusableNode;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private t1 localIndicationNodeFactory;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private h5.v0 pointerInputNode;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private n5.j indicationNode;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private o.b pressInteraction;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private r2.h hoverInteraction;

    /* JADX INFO: renamed from: W1, reason: from kotlin metadata */
    private f70.b2 delayJob;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final f2.m0<o.b> currentKeyPressInteractions;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    private final Object traverseKey;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private long centerOffset;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private o.b indirectPointerPressInteraction;

    /* JADX INFO: renamed from: d1, reason: collision with root package name and from kotlin metadata */
    private u4.e indirectPointerEventPressPosition;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private r2.m interactionSource;

    /* JADX INFO: renamed from: s1, reason: collision with root package name and from kotlin metadata */
    private r2.m userProvidedInteractionSource;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private t1 indicationNodeFactory;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private boolean lazilyCreateIndication;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean useLocalIndication;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private a indirectPointerClickDetector;

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0017"}, d2 = {"Ln2/d$a;", "", "Ln2/d;", "node", "<init>", "(Ln2/d;)V", "Le5/c;", "pointerEvent", "Lh5/p;", "pass", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "a", "(Le5/c;Lh5/p;Lz30/a;)V", "b", "()V", "Ln2/d;", "getNode", "()Ln2/d;", "Le5/f;", "Le5/f;", "downEvent", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final d node;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private IndirectPointerInputChange downEvent;

        public a(d dVar) {
            this.node = dVar;
        }

        public final void a(e5.c pointerEvent, h5.p pass, z30.a<l30.j0> onClick) {
            int i11 = 0;
            if (pass != h5.p.Main) {
                if (pass != h5.p.Final || this.downEvent == null) {
                    return;
                }
                List<IndirectPointerInputChange> listB = pointerEvent.b();
                int size = listB.size();
                while (i11 < size) {
                    IndirectPointerInputChange indirectPointerInputChange = listB.get(i11);
                    if (indirectPointerInputChange.getIsConsumed() && !kotlin.jvm.internal.s.e(indirectPointerInputChange, this.downEvent)) {
                        b();
                        return;
                    }
                    i11++;
                }
                return;
            }
            IndirectPointerInputChange indirectPointerInputChange2 = this.downEvent;
            if (indirectPointerInputChange2 == null) {
                List<IndirectPointerInputChange> listB2 = pointerEvent.b();
                int size2 = listB2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    if (f0.i(listB2.get(i12))) {
                        IndirectPointerInputChange indirectPointerInputChange3 = pointerEvent.b().get(0);
                        this.downEvent = indirectPointerInputChange3;
                        this.node.D3(indirectPointerInputChange3.getPosition(), true);
                        indirectPointerInputChange3.a();
                        return;
                    }
                }
                return;
            }
            List<IndirectPointerInputChange> listB3 = pointerEvent.b();
            int size3 = listB3.size();
            for (int i13 = 0; i13 < size3; i13++) {
                if (f0.z(listB3.get(i13))) {
                    if (Math.abs(u4.e.k(u4.e.p(pointerEvent.b().get(0).getPosition(), indirectPointerInputChange2.getPosition()))) > ((androidx.compose.ui.platform.h3) n5.i.a(this.node, androidx.compose.ui.platform.c1.u())).g()) {
                        b();
                        return;
                    }
                    return;
                }
            }
            List<IndirectPointerInputChange> listB4 = pointerEvent.b();
            int size4 = listB4.size();
            for (int i14 = 0; i14 < size4; i14++) {
                if (!f0.j(listB4.get(i14))) {
                    List<IndirectPointerInputChange> listB5 = pointerEvent.b();
                    int size5 = listB5.size();
                    while (i11 < size5) {
                        if (listB5.get(i11).getIsConsumed()) {
                            b();
                            return;
                        }
                        i11++;
                    }
                    return;
                }
            }
            pointerEvent.b().get(0).a();
            this.node.C3(indirectPointerInputChange2.getPosition(), true);
            onClick.invoke();
            this.downEvent = null;
        }

        public final void b() {
            if (this.downEvent != null) {
                this.downEvent = null;
                this.node.A3(true);
            }
        }
    }

    /* JADX INFO: renamed from: n2.d$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ln2/d$b;", "", "<init>", "()V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$emitHoverEnter$1$1", f = "Clickable.kt", l = {1785}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r2.m f50499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r2.h f50500c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(r2.m mVar, r2.h hVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f50499b = mVar;
            this.f50500c = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f50499b, this.f50500c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50498a;
            if (i11 == 0) {
                l30.v.b(obj);
                r2.m mVar = this.f50499b;
                r2.h hVar = this.f50500c;
                this.f50498a = 1;
                if (mVar.a(hVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: n2.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$emitHoverExit$1$1$1", f = "Clickable.kt", l = {1795}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class C0766d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r2.m f50502b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r2.i f50503c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0766d(r2.m mVar, r2.i iVar, Continuation<? super C0766d> continuation) {
            super(2, continuation);
            this.f50502b = mVar;
            this.f50503c = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new C0766d(this.f50502b, this.f50503c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((C0766d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50501a;
            if (i11 == 0) {
                l30.v.b(obj);
                r2.m mVar = this.f50502b;
                r2.i iVar = this.f50503c;
                this.f50501a = 1;
                if (mVar.a(iVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.l<Boolean, l30.j0> {
        e(Object obj) {
            super(1, obj, d.class, "onFocusChange", "onFocusChange(Z)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
            m(bool.booleanValue());
            return l30.j0.f45804a;
        }

        public final void m(boolean z11) {
            ((d) this.receiver).I3(z11);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", f = "Clickable.kt", l = {1750, 1752, 1759, 1760, 1770}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f50504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f50505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f50506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC2626z1 f50507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f50508e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ r2.m f50509f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f50510g;

        /* JADX INFO: compiled from: Clickable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", f = "Clickable.kt", l = {1744, 1747}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f50511a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f50512b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f50513c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f50514d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ r2.m f50515e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, long j11, r2.m mVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f50513c = dVar;
                this.f50514d = j11;
                this.f50515e = mVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f50513c, this.f50514d, this.f50515e, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                o.b bVar;
                Object objF = q30.b.f();
                int i11 = this.f50512b;
                if (i11 == 0) {
                    l30.v.b(obj);
                    if (this.f50513c.t3()) {
                        long jA = i0.a();
                        this.f50512b = 1;
                        if (f70.y0.b(jA, this) != objF) {
                        }
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar = (o.b) this.f50511a;
                        l30.v.b(obj);
                        this.f50513c.pressInteraction = bVar;
                        return l30.j0.f45804a;
                    }
                    l30.v.b(obj);
                }
                o.b bVar2 = new o.b(this.f50514d, null);
                r2.m mVar = this.f50515e;
                this.f50511a = bVar2;
                this.f50512b = 2;
                if (mVar.a(bVar2, this) != objF) {
                    bVar = bVar2;
                    this.f50513c.pressInteraction = bVar;
                    return l30.j0.f45804a;
                }
                return objF;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(InterfaceC2626z1 interfaceC2626z1, long j11, r2.m mVar, d dVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f50507d = interfaceC2626z1;
            this.f50508e = j11;
            this.f50509f = mVar;
            this.f50510g = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f50507d, this.f50508e, this.f50509f, this.f50510g, continuation);
            fVar.f50506c = obj;
            return fVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
        
            if (r3.a(r2, r16) != r1) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
        
            if (r4.a(r5, r16) == r1) goto L41;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 216
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: n2.d.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionCancel$1$1$1", f = "Clickable.kt", l = {1726}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r2.m f50517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o.a f50518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f70.g1 f50519d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(r2.m mVar, o.a aVar, f70.g1 g1Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f50517b = mVar;
            this.f50518c = aVar;
            this.f50519d = g1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f50517b, this.f50518c, this.f50519d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50516a;
            if (i11 == 0) {
                l30.v.b(obj);
                r2.m mVar = this.f50517b;
                o.a aVar = this.f50518c;
                this.f50516a = 1;
                if (mVar.a(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            f70.g1 g1Var = this.f50519d;
            if (g1Var != null) {
                g1Var.d();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$1", f = "Clickable.kt", l = {1669, 1674, 1675}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f50521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f70.b2 f50522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f50523d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r2.m f50524e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(f70.b2 b2Var, long j11, r2.m mVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f50522c = b2Var;
            this.f50523d = j11;
            this.f50524e = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new h(this.f50522c, this.f50523d, this.f50524e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
        
            if (r8.a(r1, r7) != r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r7.f50521b
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2a
                if (r1 == r5) goto L26
                if (r1 == r4) goto L1e
                if (r1 != r3) goto L16
                l30.v.b(r8)
                goto L5e
            L16:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1e:
                java.lang.Object r1 = r7.f50520a
                r2.o$c r1 = (r2.o.c) r1
                l30.v.b(r8)
                goto L51
            L26:
                l30.v.b(r8)
                goto L38
            L2a:
                l30.v.b(r8)
                f70.b2 r8 = r7.f50522c
                r7.f50521b = r5
                java.lang.Object r8 = r8.X0(r7)
                if (r8 != r0) goto L38
                goto L5d
            L38:
                r2.o$b r8 = new r2.o$b
                long r5 = r7.f50523d
                r8.<init>(r5, r2)
                r2.o$c r1 = new r2.o$c
                r1.<init>(r8)
                r2.m r5 = r7.f50524e
                r7.f50520a = r1
                r7.f50521b = r4
                java.lang.Object r8 = r5.a(r8, r7)
                if (r8 != r0) goto L51
                goto L5d
            L51:
                r2.m r8 = r7.f50524e
                r7.f50520a = r2
                r7.f50521b = r3
                java.lang.Object r8 = r8.a(r1, r7)
                if (r8 != r0) goto L5e
            L5d:
                return r0
            L5e:
                l30.j0 r8 = l30.j0.f45804a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: n2.d.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$2$1", f = "Clickable.kt", l = {1686}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o.b f50526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r2.m f50527c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(o.b bVar, r2.m mVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f50526b = bVar;
            this.f50527c = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new i(this.f50526b, this.f50527c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50525a;
            if (i11 == 0) {
                l30.v.b(obj);
                o.c cVar = new o.c(this.f50526b);
                r2.m mVar = this.f50527c;
                this.f50525a = 1;
                if (mVar.a(cVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$1", f = "Clickable.kt", l = {1624, 1625}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r2.m f50529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o.b f50530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f50531d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f50532e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(r2.m mVar, o.b bVar, boolean z11, d dVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f50529b = mVar;
            this.f50530c = bVar;
            this.f50531d = z11;
            this.f50532e = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new j(this.f50529b, this.f50530c, this.f50531d, this.f50532e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r7.a(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f50528a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r7)
                goto L3b
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                l30.v.b(r7)
                goto L2e
            L1e:
                l30.v.b(r7)
                long r4 = n2.i0.a()
                r6.f50528a = r3
                java.lang.Object r7 = f70.y0.b(r4, r6)
                if (r7 != r0) goto L2e
                goto L3a
            L2e:
                r2.m r7 = r6.f50529b
                r2.o$b r1 = r6.f50530c
                r6.f50528a = r2
                java.lang.Object r7 = r7.a(r1, r6)
                if (r7 != r0) goto L3b
            L3a:
                return r0
            L3b:
                boolean r7 = r6.f50531d
                if (r7 == 0) goto L47
                n2.d r7 = r6.f50532e
                r2.o$b r0 = r6.f50530c
                n2.d.o3(r7, r0)
                goto L4e
            L47:
                n2.d r7 = r6.f50532e
                r2.o$b r0 = r6.f50530c
                n2.d.p3(r7, r0)
            L4e:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: n2.d.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$2", f = "Clickable.kt", l = {1638}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r2.m f50534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o.b f50535c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(r2.m mVar, o.b bVar, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f50534b = mVar;
            this.f50535c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new k(this.f50534b, this.f50535c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50533a;
            if (i11 == 0) {
                l30.v.b(obj);
                r2.m mVar = this.f50534b;
                o.b bVar = this.f50535c;
                this.f50533a = 1;
                if (mVar.a(bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$onFocusChange$1$1", f = "Clickable.kt", l = {1458}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50536a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o.b f50538c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(o.b bVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f50538c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new l(this.f50538c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((l) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50536a;
            if (i11 == 0) {
                l30.v.b(obj);
                r2.m mVar = d.this.interactionSource;
                if (mVar != null) {
                    o.a aVar = new o.a(this.f50538c);
                    this.f50536a = 1;
                    if (mVar.a(aVar, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$onFocusChange$2$1", f = "Clickable.kt", l = {1461}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50539a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o.b f50541c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(o.b bVar, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f50541c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new m(this.f50541c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((m) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50539a;
            if (i11 == 0) {
                l30.v.b(obj);
                r2.m mVar = d.this.interactionSource;
                if (mVar != null) {
                    o.a aVar = new o.a(this.f50541c);
                    this.f50539a = 1;
                    if (mVar.a(aVar, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1", f = "Clickable.kt", l = {1548}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class n extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50542a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o.b f50544c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(o.b bVar, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f50544c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new n(this.f50544c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((n) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50542a;
            if (i11 == 0) {
                l30.v.b(obj);
                r2.m mVar = d.this.interactionSource;
                if (mVar != null) {
                    o.b bVar = this.f50544c;
                    this.f50542a = 1;
                    if (mVar.a(bVar, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2", f = "Clickable.kt", l = {1559}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class o extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50545a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o.b f50547c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(o.b bVar, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f50547c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new o(this.f50547c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((o) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f50545a;
            if (i11 == 0) {
                l30.v.b(obj);
                r2.m mVar = d.this.interactionSource;
                if (mVar != null) {
                    o.c cVar = new o.c(this.f50547c);
                    this.f50545a = 1;
                    if (mVar.a(cVar, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$1", f = "Clickable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class p extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50548a;

        p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new p(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((p) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f50548a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d.this.v3();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$2", f = "Clickable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class q extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50550a;

        q(Continuation<? super q> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new q(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((q) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f50550a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d.this.w3();
            return l30.j0.f45804a;
        }
    }

    public /* synthetic */ d(r2.m mVar, t1 t1Var, boolean z11, boolean z12, String str, u5.l lVar, z30.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, t1Var, z11, z12, str, lVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B3(r2.m mVar, o.a aVar, Throwable th2) {
        mVar.b(aVar);
        return l30.j0.f45804a;
    }

    private final void E3() {
        if (this.indicationNode != null) {
            return;
        }
        t1 t1Var = this.useLocalIndication ? this.localIndicationNodeFactory : this.indicationNodeFactory;
        if (t1Var != null) {
            if (this.interactionSource == null) {
                this.interactionSource = r2.l.a();
            }
            this.focusableNode.s3(this.interactionSource);
            r2.m mVar = this.interactionSource;
            kotlin.jvm.internal.s.f(mVar);
            n5.j jVarA = t1Var.a(mVar);
            Z2(jVarA);
            this.indicationNode = jVarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I3(boolean r20) {
        /*
            r19 = this;
            r0 = r19
            if (r20 == 0) goto L8
            r0.E3()
            return
        L8:
            r2.m r1 = r0.interactionSource
            r2 = 0
            if (r1 == 0) goto L79
            f2.m0<r2.o$b> r1 = r0.currentKeyPressInteractions
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L65
            r5 = 0
            r6 = r5
        L1a:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L60
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r5
        L34:
            if (r11 >= r9) goto L5e
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L5a
            int r12 = r6 << 3
            int r12 = r12 + r11
            r12 = r3[r12]
            r2.o$b r12 = (r2.o.b) r12
            f70.o0 r13 = r0.y2()
            n2.d$l r14 = new n2.d$l
            r14.<init>(r12, r2)
            r17 = 3
            r18 = 0
            r16 = r14
            r14 = 0
            r15 = 0
            f70.i.d(r13, r14, r15, r16, r17, r18)
        L5a:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L34
        L5e:
            if (r9 != r10) goto L65
        L60:
            if (r6 == r4) goto L65
            int r6 = r6 + 1
            goto L1a
        L65:
            r2.o$b r1 = r0.indirectPointerPressInteraction
            if (r1 == 0) goto L79
            f70.o0 r3 = r0.y2()
            n2.d$m r6 = new n2.d$m
            r6.<init>(r1, r2)
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            f70.i.d(r3, r4, r5, r6, r7, r8)
        L79:
            f2.m0<r2.o$b> r1 = r0.currentKeyPressInteractions
            r1.g()
            r0.indirectPointerPressInteraction = r2
            r0.F3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.d.I3(boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J3(d dVar) {
        l1 l1Var = (l1) n5.i.a(dVar, p1.d());
        if (!(l1Var instanceof t1)) {
            s2.e.a(f0.B(l1Var));
        }
        t1 t1Var = dVar.localIndicationNodeFactory;
        t1 t1Var2 = (t1) l1Var;
        dVar.localIndicationNodeFactory = t1Var2;
        if (t1Var != null && !kotlin.jvm.internal.s.e(t1Var2, t1Var)) {
            dVar.K3();
        }
        return l30.j0.f45804a;
    }

    private final void K3() {
        n5.j jVar = this.indicationNode;
        if (jVar == null && this.lazilyCreateIndication) {
            return;
        }
        if (jVar != null) {
            c3(jVar);
        }
        this.indicationNode = null;
        E3();
    }

    private final boolean M3() {
        return this.userProvidedInteractionSource == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r3(d dVar) {
        dVar.onClick.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean t3() {
        return f0.v(this) || i0.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v3() {
        if (this.hoverInteraction == null) {
            r2.h hVar = new r2.h();
            r2.m mVar = this.interactionSource;
            if (mVar != null) {
                f70.k.d(y2(), null, null, new c(mVar, hVar, null), 3, null);
            }
            this.hoverInteraction = hVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w3() {
        r2.h hVar = this.hoverInteraction;
        if (hVar != null) {
            r2.i iVar = new r2.i(hVar);
            r2.m mVar = this.interactionSource;
            if (mVar != null) {
                f70.k.d(y2(), null, null, new C0766d(mVar, iVar, null), 3, null);
            }
            this.hoverInteraction = null;
        }
    }

    protected final void A3(boolean indirectPointer) {
        final r2.m mVar = this.interactionSource;
        if (mVar != null) {
            f70.b2 b2Var = this.delayJob;
            if (b2Var == null || !b2Var.e()) {
                o.b bVar = indirectPointer ? this.indirectPointerPressInteraction : this.pressInteraction;
                if (bVar != null) {
                    final o.a aVar = new o.a(bVar);
                    f70.b2 b2Var2 = (f70.b2) y2().getCoroutineContext().get(f70.b2.INSTANCE);
                    f70.k.d(y2(), null, null, new g(mVar, aVar, b2Var2 != null ? b2Var2.W0(new z30.l() { // from class: n2.b
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return d.B3(mVar, aVar, (Throwable) obj);
                        }
                    }) : null, null), 3, null);
                }
            } else {
                f70.b2 b2Var3 = this.delayJob;
                if (b2Var3 != null) {
                    b2.a.a(b2Var3, null, 1, null);
                }
            }
            if (indirectPointer) {
                this.indirectPointerPressInteraction = null;
            } else {
                this.pressInteraction = null;
            }
        }
    }

    protected final void C3(long offset, boolean indirectPointer) {
        r2.m mVar = this.interactionSource;
        if (mVar != null) {
            f70.b2 b2Var = this.delayJob;
            if (b2Var == null || !b2Var.e()) {
                o.b bVar = indirectPointer ? this.indirectPointerPressInteraction : this.pressInteraction;
                if (bVar != null) {
                    f70.k.d(y2(), null, null, new i(bVar, mVar, null), 3, null);
                }
            } else {
                b2.a.a(b2Var, null, 1, null);
                f70.k.d(y2(), null, null, new h(b2Var, offset, mVar, null), 3, null);
            }
            if (indirectPointer) {
                this.indirectPointerPressInteraction = null;
            } else {
                this.pressInteraction = null;
            }
        }
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public final boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    protected final void D3(long offset, boolean indirectPointer) {
        r2.m mVar = this.interactionSource;
        if (mVar != null) {
            o.b bVar = new o.b(offset, null);
            if (t3()) {
                this.delayJob = f70.k.d(y2(), null, null, new j(mVar, bVar, indirectPointer, this, null), 3, null);
                return;
            }
            if (indirectPointer) {
                this.indirectPointerPressInteraction = bVar;
            } else {
                this.pressInteraction = bVar;
            }
            f70.k.d(y2(), null, null, new k(mVar, bVar, null), 3, null);
        }
    }

    @Override // n5.w1
    public void E1() {
        r2.h hVar;
        r2.m mVar = this.interactionSource;
        if (mVar != null && (hVar = this.hoverInteraction) != null) {
            mVar.b(new r2.i(hVar));
        }
        this.hoverInteraction = null;
        h5.v0 v0Var = this.pointerInputNode;
        if (v0Var != null) {
            v0Var.E1();
        }
    }

    protected abstract boolean G3(KeyEvent event);

    protected abstract boolean H3(KeyEvent event);

    @Override // o4.m.c
    public final void I2() {
        M0();
        if (!this.lazilyCreateIndication) {
            E3();
        }
        if (this.enabled) {
            Z2(this.focusableNode);
        }
    }

    @Override // o4.m.c
    public final void J2() {
        u3();
        if (this.userProvidedInteractionSource == null) {
            this.interactionSource = null;
        }
        n5.j jVar = this.indicationNode;
        if (jVar != null) {
            c3(jVar);
        }
        this.indicationNode = null;
    }

    protected final l30.j0 L3() {
        h5.v0 v0Var = this.pointerInputNode;
        if (v0Var == null) {
            return null;
        }
        v0Var.a1();
        return l30.j0.f45804a;
    }

    @Override // n5.k1
    public void M0() {
        if (this.useLocalIndication) {
            n5.l1.a(this, new z30.a() { // from class: n2.a
                @Override // z30.a
                public final Object invoke() {
                    return d.J3(this.f50441a);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void N3(r2.m r3, n2.t1 r4, boolean r5, boolean r6, java.lang.String r7, u5.l r8, z30.a<l30.j0> r9) {
        /*
            r2 = this;
            r2.m r0 = r2.userProvidedInteractionSource
            boolean r0 = kotlin.jvm.internal.s.e(r0, r3)
            r1 = 1
            if (r0 != 0) goto L12
            r2.u3()
            r2.userProvidedInteractionSource = r3
            r2.interactionSource = r3
            r3 = r1
            goto L13
        L12:
            r3 = 0
        L13:
            n2.t1 r0 = r2.indicationNodeFactory
            boolean r0 = kotlin.jvm.internal.s.e(r0, r4)
            if (r0 != 0) goto L1e
            r2.indicationNodeFactory = r4
            r3 = r1
        L1e:
            boolean r4 = r2.useLocalIndication
            if (r4 == r5) goto L2a
            r2.useLocalIndication = r5
            if (r5 == 0) goto L29
            r2.M0()
        L29:
            r3 = r1
        L2a:
            boolean r4 = r2.enabled
            if (r4 == r6) goto L43
            if (r6 == 0) goto L36
            n2.z0 r4 = r2.focusableNode
            r2.Z2(r4)
            goto L3e
        L36:
            n2.z0 r4 = r2.focusableNode
            r2.c3(r4)
            r2.u3()
        L3e:
            n5.b2.b(r2)
            r2.enabled = r6
        L43:
            java.lang.String r4 = r2.onClickLabel
            boolean r4 = kotlin.jvm.internal.s.e(r4, r7)
            if (r4 != 0) goto L50
            r2.onClickLabel = r7
            n5.b2.b(r2)
        L50:
            u5.l r4 = r2.role
            boolean r4 = kotlin.jvm.internal.s.e(r4, r8)
            if (r4 != 0) goto L5d
            r2.role = r8
            n5.b2.b(r2)
        L5d:
            r2.onClick = r9
            boolean r4 = r2.lazilyCreateIndication
            boolean r5 = r2.M3()
            if (r4 == r5) goto L74
            boolean r4 = r2.M3()
            r2.lazilyCreateIndication = r4
            if (r4 != 0) goto L74
            n5.j r4 = r2.indicationNode
            if (r4 != 0) goto L74
            goto L75
        L74:
            r1 = r3
        L75:
            if (r1 == 0) goto L7a
            r2.K3()
        L7a:
            n2.z0 r3 = r2.focusableNode
            r2.m r4 = r2.interactionSource
            r3.s3(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.d.N3(r2.m, n2.t1, boolean, boolean, java.lang.String, u5.l, z30.a):void");
    }

    @Override // e5.g
    public void P1() {
        a aVar = this.indirectPointerClickDetector;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // n5.i2
    /* JADX INFO: renamed from: U, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    @Override // e5.g
    public void Z(e5.c event, h5.p pass) {
        E3();
        if (this.enabled) {
            if (this.indirectPointerClickDetector == null) {
                this.indirectPointerClickDetector = new a(this);
            }
            a aVar = this.indirectPointerClickDetector;
            if (aVar != null) {
                aVar.a(event, pass, this.onClick);
            }
        }
    }

    @Override // f5.g
    public final boolean d1(KeyEvent event) {
        return false;
    }

    @Override // n5.w1
    public void h0(h5.n pointerEvent, h5.p pass, long bounds) {
        h5.v0 v0VarS3;
        long jB = l6.t.b(bounds);
        this.centerOffset = u4.e.e((((long) Float.floatToRawIntBits(l6.o.i(jB))) << 32) | (((long) Float.floatToRawIntBits(l6.o.j(jB))) & 4294967295L));
        E3();
        if (this.enabled && pass == h5.p.Main) {
            int type = pointerEvent.getType();
            q.Companion companion = h5.q.INSTANCE;
            if (h5.q.i(type, companion.a())) {
                f70.k.d(y2(), null, null, new p(null), 3, null);
            } else if (h5.q.i(type, companion.b())) {
                f70.k.d(y2(), null, null, new q(null), 3, null);
            }
        }
        if (this.pointerInputNode == null && (v0VarS3 = s3()) != null) {
            this.pointerInputNode = (h5.v0) Z2(v0VarS3);
        }
        h5.v0 v0Var = this.pointerInputNode;
        if (v0Var != null) {
            v0Var.h0(pointerEvent, pass, bounds);
        }
    }

    @Override // n5.a2
    /* JADX INFO: renamed from: o2 */
    public final boolean getMergeDescendants() {
        return true;
    }

    @Override // n5.a2
    public final void s2(u5.i0 i0Var) {
        u5.l lVar = this.role;
        if (lVar != null) {
            kotlin.jvm.internal.s.f(lVar);
            u5.g0.p0(i0Var, lVar.getValue());
        }
        u5.g0.w(i0Var, this.onClickLabel, new z30.a() { // from class: n2.c
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(d.r3(this.f50455a));
            }
        });
        if (this.enabled) {
            this.focusableNode.s2(i0Var);
        } else {
            u5.g0.i(i0Var);
        }
        q3(i0Var);
    }

    public abstract h5.v0 s3();

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void u3() {
        /*
            r15 = this;
            r2.m r0 = r15.interactionSource
            if (r0 == 0) goto L74
            r2.o$b r1 = r15.pressInteraction
            if (r1 == 0) goto L10
            r2.o$a r2 = new r2.o$a
            r2.<init>(r1)
            r0.b(r2)
        L10:
            r2.o$b r1 = r15.indirectPointerPressInteraction
            if (r1 == 0) goto L1c
            r2.o$a r2 = new r2.o$a
            r2.<init>(r1)
            r0.b(r2)
        L1c:
            r2.h r1 = r15.hoverInteraction
            if (r1 == 0) goto L28
            r2.i r2 = new r2.i
            r2.<init>(r1)
            r0.b(r2)
        L28:
            f2.m0<r2.o$b> r1 = r15.currentKeyPressInteractions
            java.lang.Object[] r2 = r1.values
            long[] r1 = r1.metadata
            int r3 = r1.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L74
            r4 = 0
            r5 = r4
        L35:
            r6 = r1[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L6f
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L4f:
            if (r10 >= r8) goto L6d
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L69
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r2[r11]
            r2.o$b r11 = (r2.o.b) r11
            r2.o$a r12 = new r2.o$a
            r12.<init>(r11)
            r0.b(r12)
        L69:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L4f
        L6d:
            if (r8 != r9) goto L74
        L6f:
            if (r5 == r3) goto L74
            int r5 = r5 + 1
            goto L35
        L74:
            r0 = 0
            r15.pressInteraction = r0
            r15.indirectPointerPressInteraction = r0
            r15.indirectPointerEventPressPosition = r0
            r15.hoverInteraction = r0
            f2.m0<r2.o$b> r0 = r15.currentKeyPressInteractions
            r0.g()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.d.u3():void");
    }

    @Override // f5.g
    public final boolean w1(KeyEvent event) {
        boolean z11;
        E3();
        long jA = f5.d.a(event);
        if (this.enabled && f0.A(event)) {
            if (this.currentKeyPressInteractions.a(jA)) {
                z11 = false;
            } else {
                o.b bVar = new o.b(this.centerOffset, null);
                this.currentKeyPressInteractions.q(jA, bVar);
                if (this.interactionSource != null) {
                    f70.k.d(y2(), null, null, new n(bVar, null), 3, null);
                }
                z11 = true;
            }
            return G3(event) || z11;
        }
        if (this.enabled && f0.x(event)) {
            o.b bVarN = this.currentKeyPressInteractions.n(jA);
            if (bVarN != null) {
                if (this.interactionSource != null) {
                    f70.k.d(y2(), null, null, new o(bVarN, null), 3, null);
                }
                H3(event);
            }
            if (bVarN != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x3, reason: from getter */
    protected final boolean getEnabled() {
        return this.enabled;
    }

    protected final z30.a<l30.j0> y3() {
        return this.onClick;
    }

    protected final Object z3(InterfaceC2626z1 interfaceC2626z1, long j11, Continuation<? super l30.j0> continuation) {
        Object objF;
        r2.m mVar = this.interactionSource;
        return (mVar == null || (objF = f70.p0.f(new f(interfaceC2626z1, j11, mVar, this, null), continuation)) != q30.b.f()) ? l30.j0.f45804a : objF;
    }

    private d(r2.m mVar, t1 t1Var, boolean z11, boolean z12, String str, u5.l lVar, z30.a<l30.j0> aVar) {
        this.interactionSource = mVar;
        this.indicationNodeFactory = t1Var;
        this.useLocalIndication = z11;
        this.onClickLabel = str;
        this.role = lVar;
        this.enabled = z12;
        this.onClick = aVar;
        this.focusableNode = new z0(this.interactionSource, t4.s0.INSTANCE.c(), new e(this), null);
        this.currentKeyPressInteractions = f2.x.a();
        this.centerOffset = u4.e.INSTANCE.c();
        this.userProvidedInteractionSource = this.interactionSource;
        this.lazilyCreateIndication = M3();
        this.traverseKey = INSTANCE;
    }

    protected void F3() {
    }

    public void q3(u5.i0 i0Var) {
    }
}
