package t4;

import com.adyen.threeds2.R;
import f2.i1;
import kotlin.Metadata;
import n5.q1;

/* JADX INFO: compiled from: FocusInvalidationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001e¨\u0006 "}, d2 = {"Lt4/m;", "", "Lt4/s;", "focusOwner", "Ln5/q1;", "owner", "<init>", "(Lt4/s;Ln5/q1;)V", "Ll30/j0;", "c", "()V", "d", "Lt4/o0;", "node", "g", "(Lt4/o0;)V", "Lt4/j;", "f", "(Lt4/j;)V", "e", "", "b", "()Z", "a", "Lt4/s;", "Ln5/q1;", "Lf2/u0;", "Lf2/u0;", "focusTargetNodes", "focusEventNodes", "Z", "isInvalidationScheduled", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s focusOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q1 owner;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f2.u0<o0> focusTargetNodes = i1.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f2.u0<j> focusEventNodes = i1.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isInvalidationScheduled;

    /* JADX INFO: compiled from: FocusInvalidationManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        a(Object obj) {
            super(0, obj, m.class, "invalidateNodes", "invalidateNodes()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((m) this.receiver).c();
        }
    }

    public m(s sVar, q1 q1Var) {
        this.focusOwner = sVar;
        this.owner = q1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.m.c():void");
    }

    private final void d() {
        if (this.focusOwner.m() == null || this.focusOwner.u() == l0.Inactive) {
            this.focusOwner.c();
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsInvalidationScheduled() {
        return this.isInvalidationScheduled;
    }

    public final void e() {
        if (this.isInvalidationScheduled) {
            return;
        }
        this.owner.t(new a(this));
        this.isInvalidationScheduled = true;
    }

    public final void f(j node) {
        if (this.focusEventNodes.h(node)) {
            e();
        }
    }

    public final void g(o0 node) {
        if (this.focusTargetNodes.h(node)) {
            e();
        }
    }
}
