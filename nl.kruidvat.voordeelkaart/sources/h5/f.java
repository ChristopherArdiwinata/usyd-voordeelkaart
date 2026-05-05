package h5;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import h5.q;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n5.DpTouchBoundsExpansion;
import n5.f2;
import n5.h2;
import n5.i2;
import n5.j2;
import n5.w1;
import o4.m;

/* JADX INFO: compiled from: PointerIcon.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B%\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ'\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u000fJ\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u000fJ\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b&\u0010'R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010'R*\u0010\b\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010;\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00105R\u0016\u0010?\u001a\u0004\u0018\u00010<8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lh5/f;", "Lo4/m$c;", "Ln5/i2;", "Ln5/w1;", "Ln5/h;", "Lh5/u;", "icon", "", "overrideDescendants", "Ln5/s;", "dpTouchBoundsExpansion", "<init>", "(Lh5/u;ZLn5/s;)V", "Ll30/j0;", "k3", "()V", "l3", "a3", "e3", "f3", "()Lh5/f;", "d3", "g3", "c3", "Lh5/n;", "pointerEvent", "Lh5/p;", "pass", "Ll6/s;", "bounds", "h0", "(Lh5/n;Lh5/p;J)V", "E1", "J2", "Lh5/m0;", "pointerType", "j3", "(I)Z", "b3", "(Lh5/u;)V", "p", "Ln5/s;", "getDpTouchBoundsExpansion", "()Ln5/s;", "m3", "(Ln5/s;)V", "value", "q", "Lh5/u;", "getIcon", "()Lh5/u;", "n3", "r", "Z", "h3", "()Z", "o3", "(Z)V", "x", "cursorInBoundsOfNode", "Lh5/w;", "i3", "()Lh5/w;", "pointerIconService", "Ln5/f2;", "g1", "()J", "touchBoundsExpansion", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class f extends m.c implements i2, w1, n5.h {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private DpTouchBoundsExpansion dpTouchBoundsExpansion;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private u icon;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean overrideDescendants;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean cursorInBoundsOfNode;

    /* JADX INFO: compiled from: PointerIcon.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh5/f;", "it", "", "a", "(Lh5/f;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<f, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0<f> f34367b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.internal.n0<f> n0Var) {
            super(1);
            this.f34367b = n0Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(f fVar) {
            if (this.f34367b.f45123a == null && fVar.cursorInBoundsOfNode) {
                this.f34367b.f45123a = fVar;
            } else if (this.f34367b.f45123a != null && fVar.getOverrideDescendants() && fVar.cursorInBoundsOfNode) {
                this.f34367b.f45123a = fVar;
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: PointerIcon.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh5/f;", "it", "Ln5/h2;", "a", "(Lh5/f;)Ln5/h2;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<f, h2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.j0 f34368b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlin.jvm.internal.j0 j0Var) {
            super(1);
            this.f34368b = j0Var;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h2 invoke(f fVar) {
            if (!fVar.cursorInBoundsOfNode) {
                return h2.ContinueTraversal;
            }
            this.f34368b.f45117a = false;
            return h2.CancelTraversal;
        }
    }

    /* JADX INFO: compiled from: PointerIcon.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh5/f;", "it", "Ln5/h2;", "a", "(Lh5/f;)Ln5/h2;"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<f, h2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0<f> f34369b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(kotlin.jvm.internal.n0<f> n0Var) {
            super(1);
            this.f34369b = n0Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h2 invoke(f fVar) {
            h2 h2Var = h2.ContinueTraversal;
            if (fVar.cursorInBoundsOfNode) {
                this.f34369b.f45123a = fVar;
                if (fVar.getOverrideDescendants()) {
                    return h2.SkipSubtreeAndContinueTraversal;
                }
            }
            return h2Var;
        }
    }

    /* JADX INFO: compiled from: PointerIcon.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh5/f;", "it", "", "a", "(Lh5/f;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.l<f, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0<f> f34370b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(kotlin.jvm.internal.n0<f> n0Var) {
            super(1);
            this.f34370b = n0Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(f fVar) {
            if (fVar.getOverrideDescendants() && fVar.cursorInBoundsOfNode) {
                this.f34370b.f45123a = fVar;
            }
            return Boolean.TRUE;
        }
    }

    public f(u uVar, boolean z11, DpTouchBoundsExpansion dpTouchBoundsExpansion) {
        this.dpTouchBoundsExpansion = dpTouchBoundsExpansion;
        this.icon = uVar;
        this.overrideDescendants = z11;
    }

    private final void a3() {
        u uVar;
        f fVarG3 = g3();
        if (fVarG3 == null || (uVar = fVarG3.icon) == null) {
            uVar = this.icon;
        }
        b3(uVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c3() {
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        j2.d(this, new a(n0Var));
        f fVar = (f) n0Var.f45123a;
        if (fVar != null) {
            fVar.a3();
        } else {
            b3(null);
        }
    }

    private final void d3() {
        f fVarF3;
        if (this.cursorInBoundsOfNode) {
            if (this.overrideDescendants || (fVarF3 = f3()) == null) {
                fVarF3 = this;
            }
            fVarF3.a3();
        }
    }

    private final void e3() {
        kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
        j0Var.f45117a = true;
        if (!this.overrideDescendants) {
            j2.f(this, new b(j0Var));
        }
        if (j0Var.f45117a) {
            a3();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final f f3() {
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        j2.f(this, new c(n0Var));
        return (f) n0Var.f45123a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final f g3() {
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        j2.d(this, new d(n0Var));
        return (f) n0Var.f45123a;
    }

    private final void k3() {
        this.cursorInBoundsOfNode = true;
        e3();
    }

    private final void l3() {
        if (this.cursorInBoundsOfNode) {
            this.cursorInBoundsOfNode = false;
            if (getIsAttached()) {
                c3();
            }
        }
    }

    @Override // n5.w1
    public void E1() {
        l3();
    }

    @Override // o4.m.c
    public void J2() {
        l3();
        super.J2();
    }

    public abstract void b3(u icon);

    @Override // n5.w1
    public long g1() {
        DpTouchBoundsExpansion dpTouchBoundsExpansion = this.dpTouchBoundsExpansion;
        return dpTouchBoundsExpansion != null ? dpTouchBoundsExpansion.a(n5.k.m(this)) : f2.INSTANCE.b();
    }

    @Override // n5.w1
    public void h0(n pointerEvent, p pass, long bounds) {
        if (pass == p.Main) {
            List<PointerInputChange> listC = pointerEvent.c();
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (j3(listC.get(i11).getType())) {
                    int type = pointerEvent.getType();
                    q.Companion companion = q.INSTANCE;
                    if (q.i(type, companion.a())) {
                        k3();
                        return;
                    } else {
                        if (q.i(pointerEvent.getType(), companion.b())) {
                            l3();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: h3, reason: from getter */
    public final boolean getOverrideDescendants() {
        return this.overrideDescendants;
    }

    protected final w i3() {
        return (w) n5.i.a(this, c1.o());
    }

    public abstract boolean j3(int pointerType);

    public final void m3(DpTouchBoundsExpansion dpTouchBoundsExpansion) {
        this.dpTouchBoundsExpansion = dpTouchBoundsExpansion;
    }

    public final void n3(u uVar) {
        if (kotlin.jvm.internal.s.e(this.icon, uVar)) {
            return;
        }
        this.icon = uVar;
        if (this.cursorInBoundsOfNode) {
            e3();
        }
    }

    public final void o3(boolean z11) {
        if (this.overrideDescendants != z11) {
            this.overrideDescendants = z11;
            if (z11) {
                if (this.cursorInBoundsOfNode) {
                    a3();
                }
            } else if (this.cursorInBoundsOfNode) {
                d3();
            }
        }
    }

    public /* synthetic */ f(u uVar, boolean z11, DpTouchBoundsExpansion dpTouchBoundsExpansion, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(uVar, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? null : dpTouchBoundsExpansion);
    }
}
