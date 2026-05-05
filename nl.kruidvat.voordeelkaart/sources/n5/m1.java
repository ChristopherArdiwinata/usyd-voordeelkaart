package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ObserverModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Ln5/m1;", "Ln5/r1;", "Ln5/k1;", "observerNode", "<init>", "(Ln5/k1;)V", "a", "Ln5/k1;", "b", "()Ln5/k1;", "", "m1", "()Z", "isValidOwnerScope", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m1 implements r1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f51285c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z30.l<m1, l30.j0> f51286d = a.f51288b;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k1 observerNode;

    /* JADX INFO: compiled from: ObserverModifierNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/m1;", "it", "Ll30/j0;", "a", "(Ln5/m1;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<m1, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f51288b = new a();

        a() {
            super(1);
        }

        public final void a(m1 m1Var) {
            if (m1Var.m1()) {
                m1Var.getObserverNode().M0();
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(m1 m1Var) {
            a(m1Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: n5.m1$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ObserverModifierNode.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ln5/m1$b;", "", "<init>", "()V", "Lkotlin/Function1;", "Ln5/m1;", "Ll30/j0;", "OnObserveReadsChanged", "Lz30/l;", "a", "()Lz30/l;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z30.l<m1, l30.j0> a() {
            return m1.f51286d;
        }

        private Companion() {
        }
    }

    public m1(k1 k1Var) {
        this.observerNode = k1Var;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final k1 getObserverNode() {
        return this.observerNode;
    }

    @Override // n5.r1
    public boolean m1() {
        return this.observerNode.getNode().getIsAttached();
    }
}
