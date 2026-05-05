package ef;

import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import f70.b2;
import f70.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import l30.j0;
import sf.b;

/* JADX INFO: compiled from: ObserverContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\r\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0003R\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u0014"}, d2 = {"Lef/q;", "", "<init>", "()V", "T", "Li70/g;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lf70/o0;", "coroutineScope", "Lkotlin/Function1;", "Ll30/j0;", "callback", "a", "(Li70/g;Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "b", "", "Lf70/b2;", "Ljava/util/List;", "observerJobs", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<b2> observerJobs = new ArrayList();

    public final <T> void a(i70.g<? extends T> gVar, LifecycleOwner lifecycleOwner, o0 coroutineScope, z30.l<? super T, j0> callback) {
        kotlin.jvm.internal.s.i(gVar, "<this>");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(callback, "callback");
        this.observerJobs.add(pf.k.a(gVar, lifecycleOwner, coroutineScope, callback));
    }

    public final void b() {
        if (this.observerJobs.isEmpty()) {
            return;
        }
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = q.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "cleaning up existing observer", null);
        }
        Iterator<T> it = this.observerJobs.iterator();
        while (it.hasNext()) {
            b2.a.a((b2) it.next(), null, 1, null);
        }
        this.observerJobs.clear();
    }
}
