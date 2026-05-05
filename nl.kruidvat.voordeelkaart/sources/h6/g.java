package h6;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import com.adyen.threeds2.R;
import f6.j;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import u4.k;
import v4.a4;

/* JADX INFO: compiled from: ShaderBrushSpan.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R+\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a\"\u0004\b\u0018\u0010\u001bR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lh6/g;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "Lv4/a4;", "shaderBrush", "", "alpha", "<init>", "(Lv4/a4;F)V", "Landroid/text/TextPaint;", "textPaint", "Ll30/j0;", "updateDrawState", "(Landroid/text/TextPaint;)V", "a", "Lv4/a4;", "getShaderBrush", "()Lv4/a4;", "b", "F", "getAlpha", "()F", "Lu4/k;", "<set-?>", "c", "Lz3/i2;", "()J", "(J)V", "size", "Lz3/t5;", "Landroid/graphics/Shader;", "d", "Lz3/t5;", "shaderState", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a4 shaderBrush;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float alpha;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 size = C3886n5.e(k.c(k.INSTANCE.a()), null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5<Shader> shaderState = C3837g5.e(new z30.a() { // from class: h6.f
        @Override // z30.a
        public final Object invoke() {
            return g.d(this.f34652a);
        }
    });

    public g(a4 a4Var, float f11) {
        this.shaderBrush = a4Var;
        this.alpha = f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shader d(g gVar) {
        if (gVar.b() == 9205357640488583168L || k.k(gVar.b())) {
            return null;
        }
        return gVar.shaderBrush.b(gVar.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long b() {
        return ((k) this.size.getValue()).getPackedValue();
    }

    public final void c(long j11) {
        this.size.setValue(k.c(j11));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        j.a(textPaint, this.alpha);
        textPaint.setShader(this.shaderState.getValue());
    }
}
