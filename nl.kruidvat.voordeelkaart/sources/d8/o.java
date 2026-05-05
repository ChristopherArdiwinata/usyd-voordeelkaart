package d8;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import m8.Alignment;

/* JADX INFO: compiled from: Emittables.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ld8/o;", "Ld8/p;", "<init>", "()V", "Lm8/a;", "d", "Lm8/a;", "h", "()Lm8/a;", "i", "(Lm8/a;)V", "alignment", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class o extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Alignment alignment;

    public o() {
        super(0, false, 3, null);
        this.alignment = Alignment.INSTANCE.b();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final void i(Alignment alignment) {
        this.alignment = alignment;
    }
}
