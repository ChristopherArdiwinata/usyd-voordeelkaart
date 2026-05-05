package t4;

import android.view.KeyEvent;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import e5.IndirectPointerInputChange;
import f5.c;
import j5.RotaryScrollEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import n5.d1;
import n5.h1;
import n5.q1;
import n5.z0;
import o4.m;

/* JADX INFO: compiled from: FocusOwnerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J/\u0010(\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b,\u0010+J\u001f\u0010.\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010/J7\u00103\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u00100\u001a\u0004\u0018\u00010\u001a2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b01H\u0016¢\u0006\u0004\b3\u00104J%\u00107\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u00106\u001a\b\u0012\u0004\u0012\u00020\b05H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b9\u0010\u0017J%\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u00020:2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\b05H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\b2\u0006\u0010;\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020 H\u0016¢\u0006\u0004\bA\u0010\"J\u000f\u0010B\u001a\u00020 H\u0016¢\u0006\u0004\bB\u0010\"J\u0017\u0010D\u001a\u00020 2\u0006\u0010C\u001a\u00020\rH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020 2\u0006\u0010C\u001a\u00020FH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020 H\u0016¢\u0006\u0004\bI\u0010\"J\u0011\u0010J\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\bH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010PR\"\u0010T\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010Q\u001a\u0004\bR\u0010\u000f\"\u0004\bS\u0010ER\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001a\u0010\\\u001a\u00020Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010Z\u001a\u0004\bV\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R \u0010e\u001a\b\u0012\u0004\u0012\u00020b0a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010c\u001a\u0004\b^\u0010dR.\u0010i\u001a\u0004\u0018\u00010\r2\b\u0010f\u001a\u0004\u0018\u00010\r8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010Q\u001a\u0004\bg\u0010\u000f\"\u0004\bh\u0010ER*\u0010m\u001a\u00020\b2\u0006\u0010f\u001a\u00020\b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010j\u001a\u0004\bk\u0010M\"\u0004\bl\u0010&R\u0014\u0010q\u001a\u00020n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006r"}, d2 = {"Lt4/t;", "Lt4/s;", "Lt4/v0;", "platformFocusOwner", "Ln5/q1;", "owner", "<init>", "(Lt4/v0;Ln5/q1;)V", "", "forced", "refreshFocusEvents", m20.a.f49006c, "(ZZ)Z", "Lt4/o0;", "E", "()Lt4/o0;", "Ln5/j;", "Lo4/m$c;", "G", "(Ln5/j;)Lo4/m$c;", "Lf5/b;", "keyEvent", "J", "(Landroid/view/KeyEvent;)Z", "Lt4/g;", "focusDirection", "Lu4/g;", "previouslyFocusedRect", "a", "(Lt4/g;Lu4/g;)Z", "I", "(ILu4/g;)Z", "Ll30/j0;", "z", "()V", "c", "force", "C", "(Z)V", "clearOwnerFocus", "t", "(ZZZI)Z", "w", "(I)Z", "j", "wrapAroundForOneDimensionalFocus", "g", "(IZ)Z", "focusedRect", "Lkotlin/Function1;", "onFound", "y", "(ILu4/g;Lz30/l;)Ljava/lang/Boolean;", "Lkotlin/Function0;", "onFocusedItem", "p", "(Landroid/view/KeyEvent;Lz30/a;)Z", "l", "Lj5/b;", "event", "h", "(Lj5/b;Lz30/a;)Z", "Le5/c;", "B", "(Le5/c;)Z", "q", "b", "node", "n", "(Lt4/o0;)V", "Lt4/j;", "i", "(Lt4/j;)V", "o", "e", "()Lu4/g;", "v", "()Z", "s", "Lt4/v0;", "Ln5/q1;", "Lt4/o0;", "F", "setRootFocusNode$ui", "rootFocusNode", "Lt4/m;", "d", "Lt4/m;", "focusInvalidationManager", "Lo4/m;", "Lo4/m;", "()Lo4/m;", "modifier", "Lf2/n0;", "f", "Lf2/n0;", "keysCurrentlyDown", "Lf2/q0;", "Lt4/n;", "Lf2/q0;", "()Lf2/q0;", "listeners", "value", "m", "x", "activeFocusTargetNode", "Z", "r", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "isFocusCaptured", "Lt4/k0;", "u", "()Lt4/k0;", "rootState", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v0 platformFocusOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q1 owner;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m focusInvalidationManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private f2.n0 keysCurrentlyDown;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private o0 activeFocusTargetNode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isFocusCaptured;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private o0 rootFocusNode = new o0(s0.INSTANCE.b(), false, null, null, 14, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final o4.m modifier = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final f2.q0<n> listeners = new f2.q0<>(1);

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f70991a;

        static {
            int[] iArr = new int[t4.c.values().length];
            try {
                iArr[t4.c.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t4.c.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t4.c.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[t4.c.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f70991a = iArr;
        }
    }

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lt4/o0;", "it", "", "a", "(Lt4/o0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<o0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f70992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t f70993c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<o0, Boolean> f70994d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(o0 o0Var, t tVar, z30.l<? super o0, Boolean> lVar) {
            super(1);
            this.f70992b = o0Var;
            this.f70993c = tVar;
            this.f70994d = lVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(o0 o0Var) {
            boolean zBooleanValue;
            if (kotlin.jvm.internal.s.e(o0Var, this.f70992b)) {
                zBooleanValue = false;
            } else {
                if (kotlin.jvm.internal.s.e(o0Var, this.f70993c.getRootFocusNode())) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = this.f70994d.invoke(o0Var).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lt4/o0;", "it", "", "a", "(Lt4/o0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.l<o0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0<Boolean> f70996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f70997c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(kotlin.jvm.internal.n0<Boolean> n0Var, int i11) {
            super(1);
            this.f70996b = n0Var;
            this.f70997c = i11;
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Boolean] */
        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(o0 o0Var) {
            this.f70996b.f45123a = Boolean.valueOf(o0Var.P(this.f70997c));
            return this.f70996b.f45123a;
        }
    }

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lt4/o0;", "it", "", "a", "(Lt4/o0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.l<o0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f70998b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i11) {
            super(1);
            this.f70998b = i11;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(o0 o0Var) {
            return Boolean.valueOf(o0Var.P(this.f70998b));
        }
    }

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lt4/o0;", "it", "", "a", "(Lt4/o0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.l<o0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f70999b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i11) {
            super(1);
            this.f70999b = i11;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(o0 o0Var) {
            return Boolean.valueOf(o0Var.P(this.f70999b));
        }
    }

    public t(v0 v0Var, q1 q1Var) {
        this.platformFocusOwner = v0Var;
        this.owner = q1Var;
        this.focusInvalidationManager = new m(this, q1Var);
    }

    private final boolean D(boolean forced, boolean refreshFocusEvents) {
        d1 nodes;
        if (m() == null) {
            return true;
        }
        if (getIsFocusCaptured() && !forced) {
            return false;
        }
        o0 o0VarM = m();
        x(null);
        if (refreshFocusEvents && o0VarM != null) {
            o0VarM.f3(getIsFocusCaptured() ? l0.Captured : l0.Active, l0.Inactive);
            int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            if (!o0VarM.getNode().getIsAttached()) {
                k5.a.c("visitAncestors called on an unattached node");
            }
            m.c parent = o0VarM.getNode().getParent();
            n5.j0 j0VarQ = n5.k.q(o0VarM);
            while (j0VarQ != null) {
                if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iA) != 0) {
                            b4.c cVar = null;
                            m.c cVarJ = parent;
                            while (cVarJ != null) {
                                if (cVarJ instanceof o0) {
                                    ((o0) cVarJ).f3(l0.ActiveParent, l0.Inactive);
                                } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                    int i11 = 0;
                                    for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarJ = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new b4.c(new m.c[16], 0);
                                                }
                                                if (cVarJ != null) {
                                                    cVar.b(cVarJ);
                                                    cVarJ = null;
                                                }
                                                cVar.b(delegate);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarJ = n5.k.j(cVar);
                            }
                        }
                        parent = parent.getParent();
                    }
                }
                j0VarQ = j0VarQ.C0();
                parent = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
            }
        }
        return true;
    }

    private final o0 E() {
        return r0.b(this.rootFocusNode);
    }

    private final m.c G(n5.j jVar) {
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) | h1.a(8192);
        if (!jVar.getNode().getIsAttached()) {
            k5.a.c("visitLocalDescendants called on an unattached node");
        }
        m.c node = jVar.getNode();
        m.c cVar = null;
        if ((node.getAggregateChildKindSet() & iA) != 0) {
            for (m.c child = node.getChild(); child != null; child = child.getChild()) {
                if ((child.getKindSet() & iA) != 0) {
                    if ((h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) & child.getKindSet()) != 0) {
                        return cVar;
                    }
                    cVar = child;
                }
            }
        }
        return cVar;
    }

    private final boolean J(KeyEvent keyEvent) {
        long jA = f5.d.a(keyEvent);
        int iB = f5.d.b(keyEvent);
        c.Companion companion = f5.c.INSTANCE;
        if (f5.c.e(iB, companion.a())) {
            f2.n0 n0Var = this.keysCurrentlyDown;
            if (n0Var == null) {
                n0Var = new f2.n0(3);
                this.keysCurrentlyDown = n0Var;
            }
            n0Var.l(jA);
        } else if (f5.c.e(iB, companion.b())) {
            f2.n0 n0Var2 = this.keysCurrentlyDown;
            if (n0Var2 == null || !n0Var2.a(jA)) {
                return false;
            }
            f2.n0 n0Var3 = this.keysCurrentlyDown;
            if (n0Var3 != null) {
                n0Var3.m(jA);
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // t4.s
    public boolean B(e5.c event) {
        e5.g gVar;
        int size;
        int size2;
        d1 nodes;
        ?? J;
        d1 nodes2;
        if (this.focusInvalidationManager.getIsInvalidationScheduled()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated.");
            return false;
        }
        o0 o0VarM = m();
        if (o0VarM != null) {
            int iA = h1.a(2097152);
            if (!o0VarM.getNode().getIsAttached()) {
                k5.a.c("visitAncestors called on an unattached node");
            }
            m.c node = o0VarM.getNode();
            n5.j0 j0VarQ = n5.k.q(o0VarM);
            loop0: while (true) {
                if (j0VarQ == null) {
                    J = 0;
                    break;
                }
                if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                    while (node != null) {
                        if ((node.getKindSet() & iA) != 0) {
                            b4.c cVar = null;
                            J = node;
                            while (J != 0) {
                                if (J instanceof e5.g) {
                                    break loop0;
                                }
                                if ((J.getKindSet() & iA) != 0 && (J instanceof n5.m)) {
                                    m.c delegate = ((n5.m) J).getDelegate();
                                    int i11 = 0;
                                    J = J;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                J = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new b4.c(new m.c[16], 0);
                                                }
                                                if (J != 0) {
                                                    cVar.b(J);
                                                    J = 0;
                                                }
                                                cVar.b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        J = J;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                J = n5.k.j(cVar);
                            }
                        }
                        node = node.getParent();
                    }
                }
                j0VarQ = j0VarQ.C0();
                node = (j0VarQ == null || (nodes2 = j0VarQ.getNodes()) == null) ? null : nodes2.getTail();
            }
            gVar = (e5.g) J;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            int iA2 = h1.a(2097152);
            if (!gVar.getNode().getIsAttached()) {
                k5.a.c("visitAncestors called on an unattached node");
            }
            m.c parent = gVar.getNode().getParent();
            n5.j0 j0VarQ2 = n5.k.q(gVar);
            ArrayList arrayList = null;
            while (j0VarQ2 != null) {
                if ((j0VarQ2.getNodes().getHead().getAggregateChildKindSet() & iA2) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iA2) != 0) {
                            m.c cVarJ = parent;
                            b4.c cVar2 = null;
                            while (cVarJ != null) {
                                if (cVarJ instanceof e5.g) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarJ);
                                } else if ((cVarJ.getKindSet() & iA2) != 0 && (cVarJ instanceof n5.m)) {
                                    int i12 = 0;
                                    for (m.c delegate2 = ((n5.m) cVarJ).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                        if ((delegate2.getKindSet() & iA2) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                cVarJ = delegate2;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new b4.c(new m.c[16], 0);
                                                }
                                                if (cVarJ != null) {
                                                    cVar2.b(cVarJ);
                                                    cVarJ = null;
                                                }
                                                cVar2.b(delegate2);
                                            }
                                        }
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                cVarJ = n5.k.j(cVar2);
                            }
                        }
                        parent = parent.getParent();
                    }
                }
                j0VarQ2 = j0VarQ2.C0();
                parent = (j0VarQ2 == null || (nodes = j0VarQ2.getNodes()) == null) ? null : nodes.getTail();
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i13 = size2 - 1;
                    ((e5.g) arrayList.get(size2)).Z(event, h5.p.Initial);
                    if (i13 < 0) {
                        break;
                    }
                    size2 = i13;
                }
            }
            gVar.Z(event, h5.p.Initial);
            gVar.Z(event, h5.p.Main);
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i14 = 0; i14 < size3; i14++) {
                    ((e5.g) arrayList.get(i14)).Z(event, h5.p.Main);
                }
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i15 = size - 1;
                    ((e5.g) arrayList.get(size)).Z(event, h5.p.Final);
                    if (i15 < 0) {
                        break;
                    }
                    size = i15;
                }
            }
            gVar.Z(event, h5.p.Final);
        }
        List<IndirectPointerInputChange> listB = event.b();
        int size4 = listB.size();
        for (int i16 = 0; i16 < size4; i16++) {
            if (listB.get(i16).getIsConsumed()) {
                return true;
            }
        }
        return false;
    }

    @Override // t4.o
    public void C(boolean force) {
        t(force, true, true, g.INSTANCE.c());
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final o0 getRootFocusNode() {
        return this.rootFocusNode;
    }

    public void H(boolean z11) {
        if (!((z11 && m() == null) ? false : true)) {
            k5.a.a("Cannot capture focus when the active focus target node is unset");
        }
        this.isFocusCaptured = z11;
    }

    public boolean I(int focusDirection, u4.g previouslyFocusedRect) {
        Boolean boolY = y(focusDirection, previouslyFocusedRect, new f(focusDirection));
        if (boolY != null) {
            return boolY.booleanValue();
        }
        return false;
    }

    @Override // t4.s
    public boolean a(g focusDirection, u4.g previouslyFocusedRect) {
        return this.platformFocusOwner.a(focusDirection, previouslyFocusedRect);
    }

    @Override // t4.s
    public void b() {
        this.platformFocusOwner.b();
    }

    @Override // t4.s
    public void c() {
        this.platformFocusOwner.c();
    }

    @Override // t4.s
    /* JADX INFO: renamed from: d, reason: from getter */
    public o4.m getModifier() {
        return this.modifier;
    }

    @Override // t4.s
    public u4.g e() {
        o0 o0VarE = E();
        if (o0VarE != null) {
            return r0.d(o0VarE);
        }
        return null;
    }

    @Override // t4.s
    public f2.q0<n> f() {
        return this.listeners;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Boolean] */
    @Override // t4.s
    public boolean g(int focusDirection, boolean wrapAroundForOneDimensionalFocus) {
        o0 o0VarM;
        if ((o4.i.isViewFocusFixEnabled || (o4.i.isBypassUnfocusableComposeViewEnabled && (o0VarM = m()) != null && o0VarM.getIsInteropViewHost())) && this.platformFocusOwner.e(focusDirection)) {
            return true;
        }
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        n0Var.f45123a = Boolean.FALSE;
        o0 o0VarM2 = m();
        Boolean boolY = y(focusDirection, this.platformFocusOwner.getEmbeddedViewFocusRect(), new d(n0Var, focusDirection));
        if (kotlin.jvm.internal.s.e(boolY, Boolean.TRUE) && o0VarM2 != m()) {
            return true;
        }
        if (boolY != null && n0Var.f45123a != 0) {
            if (boolY.booleanValue() && ((Boolean) n0Var.f45123a).booleanValue()) {
                return true;
            }
            if (u.a(focusDirection) && wrapAroundForOneDimensionalFocus) {
                return t(false, true, false, focusDirection) && I(focusDirection, null);
            }
            if (!o4.i.isViewFocusFixEnabled && !o4.i.isBypassUnfocusableComposeViewEnabled) {
                return this.platformFocusOwner.e(focusDirection);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r4v10, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v5, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r4v9, types: [o4.m$c] */
    @Override // t4.s
    public boolean h(RotaryScrollEvent event, z30.a<Boolean> onFocusedItem) {
        j5.a aVar;
        int size;
        d1 nodes;
        ?? J;
        d1 nodes2;
        if (this.focusInvalidationManager.getIsInvalidationScheduled()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        o0 o0VarE = E();
        if (o0VarE != null) {
            int iA = h1.a(16384);
            if (!o0VarE.getNode().getIsAttached()) {
                k5.a.c("visitAncestors called on an unattached node");
            }
            m.c node = o0VarE.getNode();
            n5.j0 j0VarQ = n5.k.q(o0VarE);
            loop0: while (true) {
                if (j0VarQ == null) {
                    J = 0;
                    break;
                }
                if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                    while (node != null) {
                        if ((node.getKindSet() & iA) != 0) {
                            b4.c cVar = null;
                            J = node;
                            while (J != 0) {
                                if (J instanceof j5.a) {
                                    break loop0;
                                }
                                if ((J.getKindSet() & iA) != 0 && (J instanceof n5.m)) {
                                    m.c delegate = ((n5.m) J).getDelegate();
                                    int i11 = 0;
                                    J = J;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                J = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new b4.c(new m.c[16], 0);
                                                }
                                                if (J != 0) {
                                                    cVar.b(J);
                                                    J = 0;
                                                }
                                                cVar.b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        J = J;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                J = n5.k.j(cVar);
                            }
                        }
                        node = node.getParent();
                    }
                }
                j0VarQ = j0VarQ.C0();
                node = (j0VarQ == null || (nodes2 = j0VarQ.getNodes()) == null) ? null : nodes2.getTail();
            }
            aVar = (j5.a) J;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            int iA2 = h1.a(16384);
            if (!aVar.getNode().getIsAttached()) {
                k5.a.c("visitAncestors called on an unattached node");
            }
            m.c parent = aVar.getNode().getParent();
            n5.j0 j0VarQ2 = n5.k.q(aVar);
            ArrayList arrayList = null;
            while (j0VarQ2 != null) {
                if ((j0VarQ2.getNodes().getHead().getAggregateChildKindSet() & iA2) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iA2) != 0) {
                            m.c cVarJ = parent;
                            b4.c cVar2 = null;
                            while (cVarJ != null) {
                                if (cVarJ instanceof j5.a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarJ);
                                } else if ((cVarJ.getKindSet() & iA2) != 0 && (cVarJ instanceof n5.m)) {
                                    int i12 = 0;
                                    for (m.c delegate2 = ((n5.m) cVarJ).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                        if ((delegate2.getKindSet() & iA2) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                cVarJ = delegate2;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new b4.c(new m.c[16], 0);
                                                }
                                                if (cVarJ != null) {
                                                    cVar2.b(cVarJ);
                                                    cVarJ = null;
                                                }
                                                cVar2.b(delegate2);
                                            }
                                        }
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                cVarJ = n5.k.j(cVar2);
                            }
                        }
                        parent = parent.getParent();
                    }
                }
                j0VarQ2 = j0VarQ2.C0();
                parent = (j0VarQ2 == null || (nodes = j0VarQ2.getNodes()) == null) ? null : nodes.getTail();
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i13 = size - 1;
                    if (((j5.a) arrayList.get(size)).Y1(event)) {
                        return true;
                    }
                    if (i13 < 0) {
                        break;
                    }
                    size = i13;
                }
            }
            ?? node2 = aVar.getNode();
            b4.c cVar3 = null;
            while (node2 != 0) {
                if (node2 instanceof j5.a) {
                    if (((j5.a) node2).Y1(event)) {
                        return true;
                    }
                } else if ((node2.getKindSet() & iA2) != 0 && (node2 instanceof n5.m)) {
                    m.c delegate3 = ((n5.m) node2).getDelegate();
                    int i14 = 0;
                    node2 = node2;
                    while (delegate3 != null) {
                        if ((delegate3.getKindSet() & iA2) != 0) {
                            i14++;
                            if (i14 == 1) {
                                node2 = delegate3;
                            } else {
                                if (cVar3 == null) {
                                    cVar3 = new b4.c(new m.c[16], 0);
                                }
                                if (node2 != 0) {
                                    cVar3.b(node2);
                                    node2 = 0;
                                }
                                cVar3.b(delegate3);
                            }
                        }
                        delegate3 = delegate3.getChild();
                        node2 = node2;
                    }
                    if (i14 == 1) {
                    }
                }
                node2 = n5.k.j(cVar3);
            }
            if (onFocusedItem.invoke().booleanValue()) {
                return true;
            }
            ?? node3 = aVar.getNode();
            b4.c cVar4 = null;
            while (node3 != 0) {
                if (node3 instanceof j5.a) {
                    if (((j5.a) node3).v1(event)) {
                        return true;
                    }
                } else if ((node3.getKindSet() & iA2) != 0 && (node3 instanceof n5.m)) {
                    m.c delegate4 = ((n5.m) node3).getDelegate();
                    int i15 = 0;
                    node3 = node3;
                    while (delegate4 != null) {
                        if ((delegate4.getKindSet() & iA2) != 0) {
                            i15++;
                            if (i15 == 1) {
                                node3 = delegate4;
                            } else {
                                if (cVar4 == null) {
                                    cVar4 = new b4.c(new m.c[16], 0);
                                }
                                if (node3 != 0) {
                                    cVar4.b(node3);
                                    node3 = 0;
                                }
                                cVar4.b(delegate4);
                            }
                        }
                        delegate4 = delegate4.getChild();
                        node3 = node3;
                    }
                    if (i15 == 1) {
                    }
                }
                node3 = n5.k.j(cVar4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i16 = 0; i16 < size2; i16++) {
                    if (((j5.a) arrayList.get(i16)).v1(event)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // t4.s
    public void i(j node) {
        this.focusInvalidationManager.f(node);
    }

    @Override // t4.o
    public boolean j(int focusDirection) {
        return g(focusDirection, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v4, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v5, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r2v6, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r2v7, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // t4.s
    public boolean l(KeyEvent keyEvent) {
        f5.j jVar;
        int size;
        d1 nodes;
        ?? J;
        d1 nodes2;
        if (this.focusInvalidationManager.getIsInvalidationScheduled()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        o0 o0VarB = r0.b(this.rootFocusNode);
        if (o0VarB != null) {
            int iA = h1.a(WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT);
            if (!o0VarB.getNode().getIsAttached()) {
                k5.a.c("visitAncestors called on an unattached node");
            }
            m.c node = o0VarB.getNode();
            n5.j0 j0VarQ = n5.k.q(o0VarB);
            loop0: while (true) {
                if (j0VarQ == null) {
                    J = 0;
                    break;
                }
                if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                    while (node != null) {
                        if ((node.getKindSet() & iA) != 0) {
                            b4.c cVar = null;
                            J = node;
                            while (J != 0) {
                                if (J instanceof f5.j) {
                                    break loop0;
                                }
                                if ((J.getKindSet() & iA) != 0 && (J instanceof n5.m)) {
                                    m.c delegate = ((n5.m) J).getDelegate();
                                    int i11 = 0;
                                    J = J;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                J = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new b4.c(new m.c[16], 0);
                                                }
                                                if (J != 0) {
                                                    cVar.b(J);
                                                    J = 0;
                                                }
                                                cVar.b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        J = J;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                J = n5.k.j(cVar);
                            }
                        }
                        node = node.getParent();
                    }
                }
                j0VarQ = j0VarQ.C0();
                node = (j0VarQ == null || (nodes2 = j0VarQ.getNodes()) == null) ? null : nodes2.getTail();
            }
            jVar = (f5.j) J;
        } else {
            jVar = null;
        }
        if (jVar != null) {
            int iA2 = h1.a(WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT);
            if (!jVar.getNode().getIsAttached()) {
                k5.a.c("visitAncestors called on an unattached node");
            }
            m.c parent = jVar.getNode().getParent();
            n5.j0 j0VarQ2 = n5.k.q(jVar);
            ArrayList arrayList = null;
            while (j0VarQ2 != null) {
                if ((j0VarQ2.getNodes().getHead().getAggregateChildKindSet() & iA2) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iA2) != 0) {
                            m.c cVarJ = parent;
                            b4.c cVar2 = null;
                            while (cVarJ != null) {
                                if (cVarJ instanceof f5.j) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarJ);
                                } else if ((cVarJ.getKindSet() & iA2) != 0 && (cVarJ instanceof n5.m)) {
                                    int i12 = 0;
                                    for (m.c delegate2 = ((n5.m) cVarJ).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                        if ((delegate2.getKindSet() & iA2) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                cVarJ = delegate2;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new b4.c(new m.c[16], 0);
                                                }
                                                if (cVarJ != null) {
                                                    cVar2.b(cVarJ);
                                                    cVarJ = null;
                                                }
                                                cVar2.b(delegate2);
                                            }
                                        }
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                cVarJ = n5.k.j(cVar2);
                            }
                        }
                        parent = parent.getParent();
                    }
                }
                j0VarQ2 = j0VarQ2.C0();
                parent = (j0VarQ2 == null || (nodes = j0VarQ2.getNodes()) == null) ? null : nodes.getTail();
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i13 = size - 1;
                    if (((f5.j) arrayList.get(size)).V(keyEvent)) {
                        return true;
                    }
                    if (i13 < 0) {
                        break;
                    }
                    size = i13;
                }
            }
            ?? node2 = jVar.getNode();
            b4.c cVar3 = null;
            while (node2 != 0) {
                if (node2 instanceof f5.j) {
                    if (((f5.j) node2).V(keyEvent)) {
                        return true;
                    }
                } else if ((node2.getKindSet() & iA2) != 0 && (node2 instanceof n5.m)) {
                    m.c delegate3 = ((n5.m) node2).getDelegate();
                    int i14 = 0;
                    node2 = node2;
                    while (delegate3 != null) {
                        if ((delegate3.getKindSet() & iA2) != 0) {
                            i14++;
                            if (i14 == 1) {
                                node2 = delegate3;
                            } else {
                                if (cVar3 == null) {
                                    cVar3 = new b4.c(new m.c[16], 0);
                                }
                                if (node2 != 0) {
                                    cVar3.b(node2);
                                    node2 = 0;
                                }
                                cVar3.b(delegate3);
                            }
                        }
                        delegate3 = delegate3.getChild();
                        node2 = node2;
                    }
                    if (i14 == 1) {
                    }
                }
                node2 = n5.k.j(cVar3);
            }
            ?? node3 = jVar.getNode();
            b4.c cVar4 = null;
            while (node3 != 0) {
                if (node3 instanceof f5.j) {
                    if (((f5.j) node3).D0(keyEvent)) {
                        return true;
                    }
                } else if ((node3.getKindSet() & iA2) != 0 && (node3 instanceof n5.m)) {
                    m.c delegate4 = ((n5.m) node3).getDelegate();
                    int i15 = 0;
                    node3 = node3;
                    while (delegate4 != null) {
                        if ((delegate4.getKindSet() & iA2) != 0) {
                            i15++;
                            if (i15 == 1) {
                                node3 = delegate4;
                            } else {
                                if (cVar4 == null) {
                                    cVar4 = new b4.c(new m.c[16], 0);
                                }
                                if (node3 != 0) {
                                    cVar4.b(node3);
                                    node3 = 0;
                                }
                                cVar4.b(delegate4);
                            }
                        }
                        delegate4 = delegate4.getChild();
                        node3 = node3;
                    }
                    if (i15 == 1) {
                    }
                }
                node3 = n5.k.j(cVar4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i16 = 0; i16 < size2; i16++) {
                    if (((f5.j) arrayList.get(i16)).D0(keyEvent)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // t4.s
    public o0 m() {
        o0 o0Var = this.activeFocusTargetNode;
        if (o0Var == null || !o0Var.getIsAttached()) {
            return null;
        }
        return this.activeFocusTargetNode;
    }

    @Override // t4.s
    public void n(o0 node) {
        this.focusInvalidationManager.g(node);
    }

    @Override // t4.s
    public void o() {
        this.focusInvalidationManager.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e3 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018e, B:116:0x019c, B:117:0x019f, B:119:0x01ae, B:122:0x01bf, B:126:0x01ca, B:129:0x01d0, B:130:0x01d5, B:150:0x0217, B:131:0x01d9, B:133:0x01e0, B:135:0x01e4, B:137:0x01ee, B:139:0x01f5, B:141:0x01f9, B:143:0x01ff, B:145:0x0208, B:146:0x020c, B:147:0x020f, B:151:0x021c, B:152:0x0221, B:154:0x0227, B:156:0x022d, B:159:0x0238, B:161:0x0240, B:168:0x0257, B:169:0x0259, B:171:0x0260, B:173:0x0264, B:196:0x02ae, B:177:0x0270, B:179:0x0277, B:181:0x027b, B:183:0x0285, B:185:0x028c, B:187:0x0290, B:189:0x0296, B:191:0x029f, B:192:0x02a3, B:193:0x02a6, B:197:0x02b3, B:201:0x02c3, B:203:0x02ca, B:205:0x02ce, B:228:0x0318, B:209:0x02da, B:211:0x02e1, B:213:0x02e5, B:215:0x02ef, B:217:0x02f6, B:219:0x02fa, B:221:0x0300, B:223:0x0309, B:224:0x030d, B:225:0x0310, B:230:0x031f, B:232:0x0326, B:237:0x0339, B:238:0x033b, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d9, B:65:0x00dd, B:35:0x007d, B:37:0x0084, B:39:0x0088, B:41:0x0092, B:43:0x0099, B:45:0x009d, B:47:0x00a3, B:49:0x00ac, B:50:0x00b0, B:51:0x00b3, B:54:0x00bb, B:55:0x00c0, B:56:0x00c5, B:58:0x00cb, B:60:0x00d1, B:66:0x00e3, B:68:0x00f3, B:69:0x00f6, B:71:0x0104, B:74:0x0115, B:78:0x0120, B:109:0x0182, B:111:0x0186, B:81:0x0126, B:83:0x012d, B:85:0x0131, B:87:0x013b, B:89:0x0142, B:91:0x0146, B:93:0x014c, B:95:0x0155, B:96:0x0159, B:97:0x015c, B:100:0x0164, B:101:0x0169, B:102:0x016e, B:104:0x0174, B:106:0x017a), top: B:243:0x0009 }] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v29 */
    @Override // t4.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean p(android.view.KeyEvent r17, z30.a<java.lang.Boolean> r18) {
        /*
            Method dump skipped, instruction units count: 837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.t.p(android.view.KeyEvent, z30.a):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // t4.s
    public void q() {
        e5.g gVar;
        d1 nodes;
        ?? J;
        d1 nodes2;
        o0 o0VarM = m();
        if (o0VarM != null) {
            int iA = h1.a(2097152);
            if (!o0VarM.getNode().getIsAttached()) {
                k5.a.c("visitAncestors called on an unattached node");
            }
            m.c node = o0VarM.getNode();
            n5.j0 j0VarQ = n5.k.q(o0VarM);
            loop0: while (true) {
                if (j0VarQ == null) {
                    J = 0;
                    break;
                }
                if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                    while (node != null) {
                        if ((node.getKindSet() & iA) != 0) {
                            b4.c cVar = null;
                            J = node;
                            while (J != 0) {
                                if (J instanceof e5.g) {
                                    break loop0;
                                }
                                if ((J.getKindSet() & iA) != 0 && (J instanceof n5.m)) {
                                    m.c delegate = ((n5.m) J).getDelegate();
                                    int i11 = 0;
                                    J = J;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                J = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new b4.c(new m.c[16], 0);
                                                }
                                                if (J != 0) {
                                                    cVar.b(J);
                                                    J = 0;
                                                }
                                                cVar.b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        J = J;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                J = n5.k.j(cVar);
                            }
                        }
                        node = node.getParent();
                    }
                }
                j0VarQ = j0VarQ.C0();
                node = (j0VarQ == null || (nodes2 = j0VarQ.getNodes()) == null) ? null : nodes2.getTail();
            }
            gVar = (e5.g) J;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            int iA2 = h1.a(2097152);
            if (!gVar.getNode().getIsAttached()) {
                k5.a.c("visitAncestors called on an unattached node");
            }
            m.c parent = gVar.getNode().getParent();
            n5.j0 j0VarQ2 = n5.k.q(gVar);
            ArrayList arrayList = null;
            while (j0VarQ2 != null) {
                if ((j0VarQ2.getNodes().getHead().getAggregateChildKindSet() & iA2) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iA2) != 0) {
                            m.c cVarJ = parent;
                            b4.c cVar2 = null;
                            while (cVarJ != null) {
                                if (cVarJ instanceof e5.g) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarJ);
                                } else if ((cVarJ.getKindSet() & iA2) != 0 && (cVarJ instanceof n5.m)) {
                                    int i12 = 0;
                                    for (m.c delegate2 = ((n5.m) cVarJ).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                        if ((delegate2.getKindSet() & iA2) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                cVarJ = delegate2;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new b4.c(new m.c[16], 0);
                                                }
                                                if (cVarJ != null) {
                                                    cVar2.b(cVarJ);
                                                    cVarJ = null;
                                                }
                                                cVar2.b(delegate2);
                                            }
                                        }
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                cVarJ = n5.k.j(cVar2);
                            }
                        }
                        parent = parent.getParent();
                    }
                }
                j0VarQ2 = j0VarQ2.C0();
                parent = (j0VarQ2 == null || (nodes = j0VarQ2.getNodes()) == null) ? null : nodes.getTail();
            }
            gVar.P1();
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i13 = 0; i13 < size; i13++) {
                    ((e5.g) arrayList.get(i13)).P1();
                }
            }
        }
    }

    @Override // t4.s
    /* JADX INFO: renamed from: r, reason: from getter */
    public boolean getIsFocusCaptured() {
        return this.isFocusCaptured;
    }

    @Override // t4.s
    public boolean s() {
        if (!this.rootFocusNode.getIsAttached()) {
            return false;
        }
        o0 o0Var = this.rootFocusNode;
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitSubtreeIf called on an unattached node");
        }
        b4.c cVar = new b4.c(new m.c[16], 0);
        m.c child = o0Var.getNode().getChild();
        if (child == null) {
            n5.k.c(cVar, o0Var.getNode(), false);
        } else {
            cVar.b(child);
        }
        while (cVar.getSize() != 0) {
            m.c cVar2 = (m.c) cVar.r(cVar.getSize() - 1);
            if ((cVar2.getAggregateChildKindSet() & iA) != 0) {
                for (m.c child2 = cVar2; child2 != null && child2.getIsAttached(); child2 = child2.getChild()) {
                    if ((child2.getKindSet() & iA) != 0) {
                        m.c cVarJ = child2;
                        b4.c cVar3 = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                o0 o0Var2 = (o0) cVarJ;
                                if (o0Var2.getIsAttached()) {
                                    v vVarG3 = o0Var2.g3();
                                    if (o0Var2.getIsAttached() && !o0Var2.getIsInteropViewHost() && vVarG3.getCanFocus()) {
                                        return true;
                                    }
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i11 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != null) {
                                                cVar3.b(cVarJ);
                                                cVarJ = null;
                                            }
                                            cVar3.b(delegate);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar3);
                        }
                    }
                }
            }
            n5.k.c(cVar, cVar2, false);
        }
        return false;
    }

    @Override // t4.s
    public boolean t(boolean force, boolean refreshFocusEvents, boolean clearOwnerFocus, int focusDirection) {
        boolean zD;
        if (force) {
            zD = D(force, refreshFocusEvents);
        } else {
            int i11 = a.f70991a[q0.e(this.rootFocusNode, focusDirection).ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                zD = false;
            } else {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                zD = D(force, refreshFocusEvents);
            }
        }
        if (zD && clearOwnerFocus) {
            c();
        }
        return zD;
    }

    @Override // t4.s
    public k0 u() {
        return this.rootFocusNode.d0();
    }

    @Override // t4.s
    public boolean v() {
        if (!this.rootFocusNode.getIsAttached()) {
            return false;
        }
        o0 o0Var = this.rootFocusNode;
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitSubtreeIf called on an unattached node");
        }
        b4.c cVar = new b4.c(new m.c[16], 0);
        m.c child = o0Var.getNode().getChild();
        if (child == null) {
            n5.k.c(cVar, o0Var.getNode(), false);
        } else {
            cVar.b(child);
        }
        while (cVar.getSize() != 0) {
            m.c cVar2 = (m.c) cVar.r(cVar.getSize() - 1);
            if ((cVar2.getAggregateChildKindSet() & iA) != 0) {
                for (m.c child2 = cVar2; child2 != null && child2.getIsAttached(); child2 = child2.getChild()) {
                    if ((child2.getKindSet() & iA) != 0) {
                        m.c cVarJ = child2;
                        b4.c cVar3 = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                o0 o0Var2 = (o0) cVarJ;
                                if (o0Var2.getIsAttached() && o0Var2.g3().getCanFocus()) {
                                    return true;
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i11 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != null) {
                                                cVar3.b(cVarJ);
                                                cVarJ = null;
                                            }
                                            cVar3.b(delegate);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar3);
                        }
                    }
                }
            }
            n5.k.c(cVar, cVar2, false);
        }
        return false;
    }

    @Override // t4.s
    public boolean w(int focusDirection) {
        if (!t(false, true, false, focusDirection)) {
            return false;
        }
        Boolean boolY = y(focusDirection, null, new e(focusDirection));
        boolean zBooleanValue = boolY != null ? boolY.booleanValue() : false;
        if (!zBooleanValue) {
            c();
        }
        return zBooleanValue;
    }

    @Override // t4.s
    public void x(o0 o0Var) {
        o0 o0Var2 = this.activeFocusTargetNode;
        this.activeFocusTargetNode = o0Var;
        if (o0Var == null || o0Var2 != o0Var) {
            H(false);
        }
        if (o4.i.isSemanticAutofillEnabled) {
            f2.q0<n> q0VarF = f();
            Object[] objArr = q0VarF.content;
            int i11 = q0VarF._size;
            for (int i12 = 0; i12 < i11; i12++) {
                ((n) objArr[i12]).m(o0Var2, o0Var);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x00b1, code lost:
    
        continue;
     */
    @Override // t4.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean y(int r18, u4.g r19, z30.l<? super t4.o0, java.lang.Boolean> r20) {
        /*
            Method dump skipped, instruction units count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.t.y(int, u4.g, z30.l):java.lang.Boolean");
    }

    @Override // t4.s
    public void z() {
        q0.b(this.rootFocusNode, true, true);
        if (!o4.i.isOptimizedFocusEventDispatchEnabled || m() == null) {
            return;
        }
        o0 o0VarM = m();
        x(null);
        if (o0VarM != null) {
            o0VarM.f3(l0.Active, l0.Inactive);
        }
    }

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"t4/t$c", "Ln5/z0;", "Lt4/o0;", "c", "()Lt4/o0;", "node", "Ll30/j0;", "g", "(Lt4/o0;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends z0<o0> {
        c() {
        }

        @Override // n5.z0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public o0 a() {
            return t.this.getRootFocusNode();
        }

        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return t.this.getRootFocusNode().hashCode();
        }

        @Override // n5.z0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void b(o0 node) {
        }
    }
}
