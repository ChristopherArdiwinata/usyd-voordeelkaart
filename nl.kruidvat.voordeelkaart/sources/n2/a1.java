package n2;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.m;

/* JADX INFO: compiled from: FocusedBounds.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\b\b\u0001\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0018B\u001d\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bR0\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\bR\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Ln2/a1;", "Lo4/m$c;", "Ln5/i2;", "Lkotlin/Function1;", "Ll5/a0;", "Ll30/j0;", "onPositioned", "<init>", "(Lz30/l;)V", "focusedBounds", "Z2", "(Ll5/a0;)V", "p", "Lz30/l;", "getOnPositioned", "()Lz30/l;", "setOnPositioned", "", "q", "Ljava/lang/Object;", "U", "()Ljava/lang/Object;", "traverseKey", "r", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a1 extends m.c implements n5.i2 {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f50443x = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super InterfaceC2371a0, l30.j0> onPositioned;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Object traverseKey = INSTANCE;

    /* JADX INFO: renamed from: n2.a1$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FocusedBounds.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ln2/a1$a;", "", "<init>", "()V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public a1(z30.l<? super InterfaceC2371a0, l30.j0> lVar) {
        this.onPositioned = lVar;
    }

    @Override // n5.i2
    /* JADX INFO: renamed from: U, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    public final void Z2(InterfaceC2371a0 focusedBounds) {
        this.onPositioned.invoke(focusedBounds);
        a1 a1Var = (a1) n5.j2.b(this);
        if (a1Var != null) {
            a1Var.Z2(focusedBounds);
        }
    }
}
