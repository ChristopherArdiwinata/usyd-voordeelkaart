package q8;

import com.adyen.threeds2.R;
import d8.k;
import d8.q;
import d8.t;
import kotlin.Metadata;

/* JADX INFO: renamed from: q8.a, reason: from toString */
/* JADX INFO: compiled from: Text.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lq8/a;", "Ld8/q;", "<init>", "()V", "Ld8/k;", "copy", "()Ld8/k;", "", "toString", "()Ljava/lang/String;", "Ld8/t;", "d", "Ld8/t;", "()Ld8/t;", "e", "(Ld8/t;)V", "modifier", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EmittableText extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private t modifier = t.INSTANCE;

    @Override // d8.k
    public k copy() {
        EmittableText emittableText = new EmittableText();
        emittableText.e(getModifier());
        emittableText.h(getText());
        emittableText.g(getStyle());
        emittableText.f(getMaxLines());
        return emittableText;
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

    public String toString() {
        return "EmittableText(" + getText() + ", style=" + getStyle() + ", modifier=" + getModifier() + ", maxLines=" + getMaxLines() + ')';
    }
}
