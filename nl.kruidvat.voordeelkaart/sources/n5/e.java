package n5;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: compiled from: NodeKind.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Ln5/e;", "Lt4/v;", "<init>", "()V", "", "q", "()Z", "Ll30/j0;", "r", "c", "Ljava/lang/Boolean;", "canFocusValue", "value", "k", "j", "(Z)V", "canFocus", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class e implements t4.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f51150b = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static Boolean canFocusValue;

    private e() {
    }

    @Override // t4.v
    public void j(boolean z11) {
        canFocusValue = Boolean.valueOf(z11);
    }

    @Override // t4.v
    public boolean k() {
        Boolean bool = canFocusValue;
        if (bool != null) {
            return bool.booleanValue();
        }
        k5.a.d("canFocus is read before it is written");
        throw new KotlinNothingValueException();
    }

    public final boolean q() {
        return canFocusValue != null;
    }

    public final void r() {
        canFocusValue = null;
    }
}
