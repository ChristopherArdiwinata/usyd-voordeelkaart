package g9;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.AbstractC1837i2;
import kotlin.C1815d0;
import kotlin.C1840j1;
import kotlin.C1886v1;
import kotlin.InterfaceC1846l;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DialogNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@AbstractC1837i2.b("dialog")
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\b\u0007\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u001a\u0010\tR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001f0\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001d¨\u0006%"}, d2 = {"Lg9/n;", "Le9/i2;", "Lg9/n$b;", "<init>", "()V", "Le9/d0;", "backStackEntry", "Ll30/j0;", "q", "(Le9/d0;)V", "", "entries", "Le9/v1;", "navOptions", "Le9/i2$a;", "navigatorExtras", "g", "(Ljava/util/List;Le9/v1;Le9/i2$a;)V", "p", "()Lg9/n$b;", "popUpTo", "", "savedState", "n", "(Le9/d0;Z)V", "entry", "t", "Li70/p0;", "r", "()Li70/p0;", "backStack", "", "s", "transitionInProgress", "d", "b", "a", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n extends AbstractC1837i2<b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31617e = 8;

    public n() {
        super("dialog");
    }

    @Override // kotlin.AbstractC1837i2
    public void g(List<C1815d0> entries, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            d().l((C1815d0) it.next());
        }
    }

    @Override // kotlin.AbstractC1837i2
    public void n(C1815d0 popUpTo, boolean savedState) {
        d().j(popUpTo, savedState);
        int iW0 = kotlin.collections.u.w0(d().d().getValue(), popUpTo);
        int i11 = 0;
        for (Object obj : d().d().getValue()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            C1815d0 c1815d0 = (C1815d0) obj;
            if (i11 > iW0) {
                t(c1815d0);
            }
            i11 = i12;
        }
    }

    @Override // kotlin.AbstractC1837i2
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this, null, c.f31524a.a(), 2, null);
    }

    public final void q(C1815d0 backStackEntry) {
        n(backStackEntry, false);
    }

    public final i70.p0<List<C1815d0>> r() {
        return d().c();
    }

    public final i70.p0<Set<C1815d0>> s() {
        return d().d();
    }

    public final void t(C1815d0 entry) {
        d().f(entry);
    }

    /* JADX INFO: compiled from: DialogNavigator.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lg9/n$b;", "Le9/j1;", "Le9/l;", "Lg9/n;", "navigator", "Landroidx/compose/ui/window/m;", "dialogProperties", "Lkotlin/Function1;", "Le9/d0;", "Ll30/j0;", "content", "<init>", "(Lg9/n;Landroidx/compose/ui/window/m;Lz30/q;)V", "h", "Landroidx/compose/ui/window/m;", "J", "()Landroidx/compose/ui/window/m;", "i", "Lz30/q;", "I", "()Lz30/q;", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends C1840j1 implements InterfaceC1846l {

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final androidx.compose.ui.window.m dialogProperties;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final z30.q<C1815d0, InterfaceC3901q, Integer, l30.j0> content;

        public /* synthetic */ b(n nVar, androidx.compose.ui.window.m mVar, z30.q qVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(nVar, (i11 & 2) != 0 ? new androidx.compose.ui.window.m(false, false, false, 7, null) : mVar, qVar);
        }

        public final z30.q<C1815d0, InterfaceC3901q, Integer, l30.j0> I() {
            return this.content;
        }

        /* JADX INFO: renamed from: J, reason: from getter */
        public final androidx.compose.ui.window.m getDialogProperties() {
            return this.dialogProperties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(n nVar, androidx.compose.ui.window.m mVar, z30.q<? super C1815d0, ? super InterfaceC3901q, ? super Integer, l30.j0> qVar) {
            super(nVar);
            this.dialogProperties = mVar;
            this.content = qVar;
        }
    }
}
