package v4;

import android.graphics.Shader;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.r1;

/* JADX INFO: compiled from: Brush.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R.\u0010!\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lv4/a4;", "Lv4/j1;", "<init>", "()V", "Lv4/o4;", "c", "()Lv4/o4;", "Lu4/k;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "b", "(J)Landroid/graphics/Shader;", "Lv4/o3;", "p", "", "alpha", "Ll30/j0;", "a", "(JLv4/o3;F)V", "Lv4/o4;", "internalTransformShader", "d", "J", "createdSize", "Lv4/k3;", "value", "e", "[F", "getTransform-3i98HWw", "()[F", "setTransform-Q8lPUPs", "([F)V", "transform", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a4 extends j1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private o4 internalTransformShader;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long createdSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float[] transform;

    public a4() {
        super(null);
        this.createdSize = u4.k.INSTANCE.a();
    }

    private final o4 c() {
        o4 o4Var = this.internalTransformShader;
        if (o4Var != null) {
            return o4Var;
        }
        o4 o4Var2 = new o4();
        this.internalTransformShader = o4Var2;
        return o4Var2;
    }

    @Override // v4.j1
    public final void a(long size, o3 p11, float alpha) {
        o4 o4VarC = this.internalTransformShader;
        if (o4VarC == null || !u4.k.f(this.createdSize, size)) {
            if (u4.k.k(size)) {
                this.internalTransformShader = null;
                this.createdSize = u4.k.INSTANCE.a();
                o4VarC = null;
            } else {
                o4VarC = c();
                float[] fArr = this.transform;
                if (fArr != null) {
                    o4VarC.d(fArr);
                }
                o4VarC.c(b(size));
                this.internalTransformShader = o4VarC;
                this.createdSize = size;
            }
        }
        long jD = p11.d();
        r1.Companion companion = r1.INSTANCE;
        if (!r1.p(jD, companion.a())) {
            p11.l(companion.a());
        }
        if (!kotlin.jvm.internal.s.e(p11.s(), o4VarC != null ? o4VarC.getShader() : null)) {
            p11.r(o4VarC != null ? o4VarC.getShader() : null);
        }
        if (p11.a() == alpha) {
            return;
        }
        p11.g(alpha);
    }

    public abstract Shader b(long size);
}
