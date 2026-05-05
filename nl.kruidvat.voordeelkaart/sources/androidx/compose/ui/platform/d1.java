package androidx.compose.ui.platform;

import android.view.View;
import androidx.core.view.ViewCompat;
import c5.b;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: HapticFeedback.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/platform/d1;", "Lc5/a;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lc5/b;", "hapticFeedbackType", "Ll30/j0;", "a", "(I)V", "Landroid/view/View;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d1 implements c5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View view;

    public d1(View view) {
        this.view = view;
    }

    @Override // c5.a
    public void a(int hapticFeedbackType) {
        b.Companion companion = c5.b.INSTANCE;
        ViewCompat.Y(this.view, c5.b.b(hapticFeedbackType, companion.a()) ? 16 : c5.b.b(hapticFeedbackType, companion.b()) ? 6 : c5.b.b(hapticFeedbackType, companion.c()) ? 13 : c5.b.b(hapticFeedbackType, companion.d()) ? 23 : c5.b.b(hapticFeedbackType, companion.e()) ? 3 : c5.b.b(hapticFeedbackType, companion.f()) ? 0 : c5.b.b(hapticFeedbackType, companion.g()) ? 17 : c5.b.b(hapticFeedbackType, companion.h()) ? 27 : c5.b.b(hapticFeedbackType, companion.i()) ? 26 : c5.b.b(hapticFeedbackType, companion.j()) ? 9 : c5.b.b(hapticFeedbackType, companion.k()) ? 22 : c5.b.b(hapticFeedbackType, companion.l()) ? 21 : c5.b.b(hapticFeedbackType, companion.m()) ? 1 : -1);
    }
}
