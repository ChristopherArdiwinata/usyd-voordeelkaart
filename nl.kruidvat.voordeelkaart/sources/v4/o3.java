package v4;

import android.graphics.Paint;
import android.graphics.Shader;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Paint.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u000b\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0011\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0017\u001a\u00020\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\u00020\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001c\u0010\u001e\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\nR\u001c\u0010\"\u001a\u00020\u001f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\u001c\u0010&\u001a\u00020#8&@&X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u001c\u0010)\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR\u001c\u0010-\u001a\u00020*8&@&X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R$\u00104\u001a\n\u0018\u00010.j\u0004\u0018\u0001`/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u0010:\u001a\u0004\u0018\u0001058&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010@\u001a\u0004\u0018\u00010;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006AÀ\u0006\u0001"}, d2 = {"Lv4/o3;", "", "Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/NativePaint;", "q", "()Landroid/graphics/Paint;", "", "a", "()F", "g", "(F)V", "alpha", "Lv4/r1;", "d", "()J", "l", "(J)V", "color", "Lv4/c1;", "e", "()I", "c", "(I)V", "blendMode", "Lv4/p3;", "getStyle-TiuSbCo", "v", "style", "x", "w", "strokeWidth", "Lv4/h4;", "j", "h", "strokeCap", "Lv4/i4;", "o", "k", "strokeJoin", "p", "t", "strokeMiterLimit", "Lv4/y2;", "u", "i", "filterQuality", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "s", "()Landroid/graphics/Shader;", "r", "(Landroid/graphics/Shader;)V", "shader", "Lv4/s1;", "b", "()Lv4/s1;", "f", "(Lv4/s1;)V", "colorFilter", "Lv4/r3;", "m", "()Lv4/r3;", "n", "(Lv4/r3;)V", "pathEffect", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface o3 {
    float a();

    s1 b();

    void c(int i11);

    long d();

    int e();

    void f(s1 s1Var);

    void g(float f11);

    void h(int i11);

    void i(int i11);

    int j();

    void k(int i11);

    void l(long j11);

    r3 m();

    void n(r3 r3Var);

    int o();

    float p();

    Paint q();

    void r(Shader shader);

    Shader s();

    void t(float f11);

    int u();

    void v(int i11);

    void w(float f11);

    float x();
}
