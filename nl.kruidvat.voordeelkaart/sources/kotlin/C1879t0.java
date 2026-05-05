package kotlin;

import androidx.view.ViewModelProvider;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import y8.b;
import z30.l;

/* JADX INFO: renamed from: e9.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavControllerViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "Landroidx/lifecycle/ViewModelProvider$Factory;", "FACTORY", "navigation-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1879t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ViewModelProvider.Factory f25220a;

    static {
        b bVar = new b();
        bVar.a(o0.c(C1871r0.class), new l() { // from class: e9.s0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C1879t0.b((CreationExtras) obj);
            }
        });
        f25220a = bVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1871r0 b(CreationExtras initializer) {
        s.i(initializer, "$this$initializer");
        return new C1871r0();
    }
}
