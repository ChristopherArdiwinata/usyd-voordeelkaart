package d8;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import q8.EmittableText;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ld8/l;", "Lq8/a;", "a", "(Ld8/l;)Lq8/a;", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final EmittableText a(EmittableButton emittableButton) {
        EmittableText emittableText = new EmittableText();
        emittableText.e(emittableButton.getModifier());
        emittableText.h(emittableButton.getText());
        emittableText.g(emittableButton.getStyle());
        emittableText.f(emittableButton.getMaxLines());
        return emittableText;
    }
}
