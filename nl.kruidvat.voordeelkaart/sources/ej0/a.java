package ej0;

import android.content.ComponentCallbacks;
import com.adyen.threeds2.R;
import kj0.b;
import kotlin.C2470b;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AndroidKoinScopeExt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/content/ComponentCallbacks;", "Lxj0/a;", "a", "(Landroid/content/ComponentCallbacks;)Lxj0/a;", "koin-android_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final xj0.a a(ComponentCallbacks componentCallbacks) {
        s.i(componentCallbacks, "<this>");
        return componentCallbacks instanceof hj0.a ? ((hj0.a) componentCallbacks).e() : componentCallbacks instanceof b ? ((b) componentCallbacks).e() : componentCallbacks instanceof kj0.a ? ((kj0.a) componentCallbacks).h().getScopeRegistry().getRootScope() : C2470b.f48469a.get().getScopeRegistry().getRootScope();
    }
}
