package androidx.view;

import a9.b;
import a9.c;
import a9.f;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0007\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0006¨\u0006\b"}, d2 = {"La9/f;", "a", "La9/f;", "VIEW_MODEL_SCOPE_LOCK", "Landroidx/lifecycle/d1;", "Lf70/o0;", "(Landroidx/lifecycle/d1;)Lf70/o0;", "viewModelScope", "lifecycle-viewmodel"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f7636a = new f();

    public static final o0 a(d1 d1Var) {
        b bVarB;
        s.i(d1Var, "<this>");
        synchronized (f7636a) {
            bVarB = (b) d1Var.n("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (bVarB == null) {
                bVarB = c.b();
                d1Var.l("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", bVarB);
            }
        }
        return bVarB;
    }
}
