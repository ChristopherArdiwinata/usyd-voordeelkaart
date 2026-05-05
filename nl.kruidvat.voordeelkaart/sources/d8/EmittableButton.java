package d8;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: d8.l, reason: from toString */
/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Ld8/l;", "Ld8/q;", "<init>", "()V", "Ld8/k;", "copy", "()Ld8/k;", "", "toString", "()Ljava/lang/String;", "Ld8/t;", "d", "Ld8/t;", "()Ld8/t;", "e", "(Ld8/t;)V", "modifier", "", "Z", "i", "()Z", "setEnabled", "(Z)V", "enabled", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EmittableButton extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private t modifier = t.INSTANCE;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean enabled = true;

    @Override // d8.k
    public k copy() {
        EmittableButton emittableButton = new EmittableButton();
        emittableButton.e(getModifier());
        emittableButton.h(getText());
        emittableButton.g(getStyle());
        emittableButton.enabled = this.enabled;
        emittableButton.f(getMaxLines());
        return emittableButton;
    }

    @Override // d8.k
    /* JADX INFO: renamed from: d, reason: from getter */
    public t getModifier() {
        return this.modifier;
    }

    @Override // d8.k
    public void e(t tVar) {
        this.modifier = tVar;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public String toString() {
        return "EmittableButton('" + getText() + "', enabled=" + this.enabled + ", style=" + getStyle() + ", colors=" + ((Object) null) + " modifier=" + getModifier() + ", maxLines=" + getMaxLines() + ')';
    }
}
