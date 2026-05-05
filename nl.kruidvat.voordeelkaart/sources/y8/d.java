package y8;

import androidx.view.d1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import z30.l;

/* JADX INFO: compiled from: InitializerViewModelFactory.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Ly8/d;", "Landroidx/lifecycle/d1;", "T", "", "Lg40/d;", "clazz", "Lkotlin/Function1;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "initializer", "<init>", "(Lg40/d;Lz30/l;)V", "a", "Lg40/d;", "()Lg40/d;", "b", "Lz30/l;", "()Lz30/l;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d<T extends d1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g40.d<T> clazz;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<CreationExtras, T> initializer;

    /* JADX WARN: Multi-variable type inference failed */
    public d(g40.d<T> clazz, l<? super CreationExtras, ? extends T> initializer) {
        s.i(clazz, "clazz");
        s.i(initializer, "initializer");
        this.clazz = clazz;
        this.initializer = initializer;
    }

    public final g40.d<T> a() {
        return this.clazz;
    }

    public final l<CreationExtras, T> b() {
        return this.initializer;
    }
}
