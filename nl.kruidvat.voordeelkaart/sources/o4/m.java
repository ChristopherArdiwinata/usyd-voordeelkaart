package o4;

import androidx.compose.ui.ModifierNodeDetachedCancellationException;
import com.adyen.threeds2.R;
import f70.b2;
import f70.d2;
import f70.o0;
import f70.p0;
import kotlin.Metadata;
import l30.j0;
import n5.f1;
import n5.m1;

/* JADX INFO: compiled from: Modifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bg\u0018\u0000 \u00112\u00020\u0001:\u0003\u0012\u0011\u0013J7\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0004¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lo4/m;", "", "R", "initial", "Lkotlin/Function2;", "Lo4/m$b;", "operation", "f", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "e", "(Lz30/l;)Z", "other", "x", "(Lo4/m;)Lo4/m;", "c", "b", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface m {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f56070d;

    /* JADX INFO: compiled from: Modifier.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J7\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lo4/m$b;", "Lo4/m;", "R", "initial", "Lkotlin/Function2;", "operation", "f", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "e", "(Lz30/l;)Z", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface b extends m {
        @Override // o4.m
        default boolean e(z30.l<? super b, Boolean> predicate) {
            return predicate.invoke(this).booleanValue();
        }

        @Override // o4.m
        default <R> R f(R initial, z30.p<? super R, ? super b, ? extends R> operation) {
            return operation.invoke(initial, this);
        }
    }

    boolean e(z30.l<? super b, Boolean> predicate);

    <R> R f(R initial, z30.p<? super R, ? super b, ? extends R> operation);

    default m x(m other) {
        return other == INSTANCE ? this : new h(this, other);
    }

    /* JADX INFO: compiled from: Modifier.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u001f\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u001b\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u0016\u0010\u0017R*\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00008\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R$\u00101\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u0017R$\u00105\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001a\u001a\u0004\b3\u0010\u001c\"\u0004\b4\u0010\u0017R$\u0010=\u001a\u0004\u0018\u0001068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\"\u0010I\u001a\u00020B8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010M\u001a\u00020B8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010D\u001a\u0004\bK\u0010F\"\u0004\bL\u0010HR\u0016\u0010O\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010DR\u0016\u0010Q\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010DR*\u0010W\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010\u0014R$\u0010Z\u001a\u00020B2\u0006\u0010\u0018\u001a\u00020B8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bX\u0010D\u001a\u0004\bY\u0010FR\u0011\u0010]\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u001a\u0010`\u001a\u00020B8VX\u0096\u0004¢\u0006\f\u0012\u0004\b_\u0010\u0003\u001a\u0004\b^\u0010F¨\u0006a"}, d2 = {"Lo4/m$c;", "Ln5/j;", "<init>", "()V", "Ln5/f1;", "coordinator", "Ll30/j0;", "Y2", "(Ln5/f1;)V", "G2", "M2", "N2", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21755p, "L2", "I2", "J2", "K2", "Lkotlin/Function0;", "effect", "X2", "(Lz30/a;)V", "owner", "P2", "(Lo4/m$c;)V", "value", "a", "Lo4/m$c;", "e", "()Lo4/m$c;", "getNode$annotations", "node", "Lf70/o0;", "b", "Lf70/o0;", "scope", "", "c", "I", "A2", "()I", "T2", "(I)V", "kindSet", "d", "v2", "O2", "aggregateChildKindSet", "C2", "V2", "parent", "f", "w2", "Q2", "child", "Ln5/m1;", "g", "Ln5/m1;", "B2", "()Ln5/m1;", "U2", "(Ln5/m1;)V", "ownerScope", "h", "Ln5/f1;", "x2", "()Ln5/f1;", "", "i", "Z", "z2", "()Z", "S2", "(Z)V", "insertedNodeAwaitingAttachForInvalidation", "j", "E2", "W2", "updatedNodeAwaitingAttachForInvalidation", "k", "onAttachRunExpected", "l", "onDetachRunExpected", "m", "Lz30/a;", "getDetachedListener$ui", "()Lz30/a;", "R2", "detachedListener", "n", "F2", "isAttached", "y2", "()Lf70/o0;", "coroutineScope", "D2", "getShouldAutoInvalidate$annotations", "shouldAutoInvalidate", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class c implements n5.j {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f56071o = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private o0 scope;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int kindSet;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private c parent;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private c child;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private m1 ownerScope;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private f1 coordinator;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private boolean insertedNodeAwaitingAttachForInvalidation;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private boolean updatedNodeAwaitingAttachForInvalidation;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private boolean onAttachRunExpected;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private boolean onDetachRunExpected;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private z30.a<j0> detachedListener;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private boolean isAttached;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private c node = this;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int aggregateChildKindSet = -1;

        /* JADX INFO: renamed from: A2, reason: from getter */
        public final int getKindSet() {
            return this.kindSet;
        }

        /* JADX INFO: renamed from: B2, reason: from getter */
        public final m1 getOwnerScope() {
            return this.ownerScope;
        }

        /* JADX INFO: renamed from: C2, reason: from getter */
        public final c getParent() {
            return this.parent;
        }

        public boolean D2() {
            return true;
        }

        /* JADX INFO: renamed from: E2, reason: from getter */
        public final boolean getUpdatedNodeAwaitingAttachForInvalidation() {
            return this.updatedNodeAwaitingAttachForInvalidation;
        }

        /* JADX INFO: renamed from: F2, reason: from getter */
        public final boolean getIsAttached() {
            return this.isAttached;
        }

        public void G2() {
            if (this.isAttached) {
                k5.a.c("node attached multiple times");
            }
            if (!(this.coordinator != null)) {
                k5.a.c("attach invoked on a node without a coordinator");
            }
            this.isAttached = true;
            this.onAttachRunExpected = true;
        }

        public void H2() {
            if (!this.isAttached) {
                k5.a.c("Cannot detach a node that is not attached");
            }
            if (this.onAttachRunExpected) {
                k5.a.c("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.onDetachRunExpected) {
                k5.a.c("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.isAttached = false;
            o0 o0Var = this.scope;
            if (o0Var != null) {
                p0.d(o0Var, new ModifierNodeDetachedCancellationException());
                this.scope = null;
            }
        }

        public void L2() {
            if (!this.isAttached) {
                k5.a.c("reset() called on an unattached node");
            }
            K2();
        }

        public void M2() {
            if (!this.isAttached) {
                k5.a.c("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.onAttachRunExpected) {
                k5.a.c("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.onAttachRunExpected = false;
            I2();
            this.onDetachRunExpected = true;
        }

        public void N2() {
            if (!this.isAttached) {
                k5.a.c("node detached multiple times");
            }
            if (!(this.coordinator != null)) {
                k5.a.c("detach invoked on a node without a coordinator");
            }
            if (!this.onDetachRunExpected) {
                k5.a.c("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.onDetachRunExpected = false;
            z30.a<j0> aVar = this.detachedListener;
            if (aVar != null) {
                aVar.invoke();
            }
            J2();
        }

        public final void O2(int i11) {
            this.aggregateChildKindSet = i11;
        }

        public void P2(c owner) {
            this.node = owner;
        }

        public final void Q2(c cVar) {
            this.child = cVar;
        }

        public final void R2(z30.a<j0> aVar) {
            this.detachedListener = aVar;
        }

        public final void S2(boolean z11) {
            this.insertedNodeAwaitingAttachForInvalidation = z11;
        }

        public final void T2(int i11) {
            this.kindSet = i11;
        }

        public final void U2(m1 m1Var) {
            this.ownerScope = m1Var;
        }

        public final void V2(c cVar) {
            this.parent = cVar;
        }

        public final void W2(boolean z11) {
            this.updatedNodeAwaitingAttachForInvalidation = z11;
        }

        public final void X2(z30.a<j0> effect) {
            n5.k.r(this).t(effect);
        }

        public void Y2(f1 coordinator) {
            this.coordinator = coordinator;
        }

        @Override // n5.j
        /* JADX INFO: renamed from: e, reason: from getter */
        public final c getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: v2, reason: from getter */
        public final int getAggregateChildKindSet() {
            return this.aggregateChildKindSet;
        }

        /* JADX INFO: renamed from: w2, reason: from getter */
        public final c getChild() {
            return this.child;
        }

        /* JADX INFO: renamed from: x2, reason: from getter */
        public final f1 getCoordinator() {
            return this.coordinator;
        }

        public final o0 y2() {
            o0 o0Var = this.scope;
            if (o0Var != null) {
                return o0Var;
            }
            o0 o0VarA = p0.a(n5.k.r(this).getCoroutineContext().plus(d2.a((b2) n5.k.r(this).getCoroutineContext().get(b2.INSTANCE))));
            this.scope = o0VarA;
            return o0VarA;
        }

        /* JADX INFO: renamed from: z2, reason: from getter */
        public final boolean getInsertedNodeAwaitingAttachForInvalidation() {
            return this.insertedNodeAwaitingAttachForInvalidation;
        }

        public void I2() {
        }

        public void J2() {
        }

        public void K2() {
        }
    }

    /* JADX INFO: renamed from: o4.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Modifier.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0096\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lo4/m$a;", "Lo4/m;", "<init>", "()V", "R", "initial", "Lkotlin/Function2;", "Lo4/m$b;", "operation", "f", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "e", "(Lz30/l;)Z", "other", "x", "(Lo4/m;)Lo4/m;", "", "toString", "()Ljava/lang/String;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements m {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ Companion f56070d = new Companion();

        private Companion() {
        }

        @Override // o4.m
        public boolean e(z30.l<? super b, Boolean> predicate) {
            return true;
        }

        public String toString() {
            return "Modifier";
        }

        @Override // o4.m
        public m x(m other) {
            return other;
        }

        @Override // o4.m
        public <R> R f(R initial, z30.p<? super R, ? super b, ? extends R> operation) {
            return initial;
        }
    }
}
