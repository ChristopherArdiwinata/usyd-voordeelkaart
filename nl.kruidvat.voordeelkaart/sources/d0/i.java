package d0;

import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContract;
import com.adyen.threeds2.R;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B1\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00028\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R&\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Ld0/i;", "I", "O", "Landroidx/activity/result/ActivityResultLauncher;", "Ld0/a;", "launcher", "Lz3/t5;", "Landroidx/activity/result/contract/ActivityResultContract;", "currentContract", "<init>", "(Ld0/a;Lz3/t5;)V", "Ll30/j0;", "c", "()V", "input", "Landroidx/core/app/d;", "options", "b", "(Ljava/lang/Object;Landroidx/core/app/d;)V", "a", "Ld0/a;", "Lz3/t5;", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i<I, O> extends ActivityResultLauncher<I> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22958c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<I> launcher;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5<ActivityResultContract<I, O>> currentContract;

    /* JADX WARN: Multi-variable type inference failed */
    public i(a<I> aVar, InterfaceC3928t5<? extends ActivityResultContract<I, O>> interfaceC3928t5) {
        this.launcher = aVar;
        this.currentContract = interfaceC3928t5;
    }

    @Override // androidx.view.result.ActivityResultLauncher
    public void b(I input, androidx.core.app.d options) {
        this.launcher.a(input, options);
    }

    @Override // androidx.view.result.ActivityResultLauncher
    @l30.e
    public void c() {
        throw new UnsupportedOperationException("Registration is automatically handled by rememberLauncherForActivityResult");
    }
}
