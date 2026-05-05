package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.ui.platform.r3;
import com.adyen.threeds2.R;
import kotlin.C3968z3;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowRecomposer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/r3;", "", "Landroid/view/View;", "windowRootView", "Lz3/z3;", "a", "(Landroid/view/View;)Lz3/z3;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f4815a;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.r3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/platform/r3$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/r3;", "b", "Landroidx/compose/ui/platform/r3;", "c", "()Landroidx/compose/ui/platform/r3;", "LifecycleAware", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f4815a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final r3 LifecycleAware = new r3() { // from class: androidx.compose.ui.platform.q3
            @Override // androidx.compose.ui.platform.r3
            public final C3968z3 a(View view) {
                return r3.Companion.b(view);
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C3968z3 b(View view) {
            return t3.c(view, null, null, 3, null);
        }

        public final r3 c() {
            return LifecycleAware;
        }
    }

    C3968z3 a(View windowRootView);
}
