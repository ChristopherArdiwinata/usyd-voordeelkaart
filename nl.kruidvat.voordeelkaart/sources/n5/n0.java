package n5;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Ln5/j0;", "Ln5/q1;", "b", "(Ln5/j0;)Ln5/q1;", "Ll6/e;", "a", "Ll6/e;", "DefaultDensity", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l6.e f51292a = l6.g.b(1.0f, 0.0f, 2, null);

    public static final q1 b(j0 j0Var) {
        q1 owner = j0Var.getOwner();
        if (owner != null) {
            return owner;
        }
        k5.a.d("LayoutNode should be attached to an owner");
        throw new KotlinNothingValueException();
    }
}
