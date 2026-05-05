package b6;

import com.adyen.threeds2.R;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;

/* JADX INFO: compiled from: FontFamilyResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0016"}, d2 = {"Lb6/a1;", "", "<init>", "()V", "Lb6/y0;", "typefaceRequest", "Lkotlin/Function1;", "Lb6/b1;", "Ll30/j0;", "resolveTypeface", "Lz3/t5;", "b", "(Lb6/y0;Lz30/l;)Lz3/t5;", "Lf6/u;", "a", "Lf6/u;", "getLock$ui_text", "()Lf6/u;", "lock", "Lf2/c0;", "Lf2/c0;", "resultCache", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f6.u lock = new f6.u();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f2.c0<TypefaceRequest, b1> resultCache = new f2.c0<>(16);

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(a1 a1Var, TypefaceRequest typefaceRequest, b1 b1Var) {
        synchronized (a1Var.lock) {
            try {
                if (b1Var.getCacheable()) {
                    a1Var.resultCache.e(typefaceRequest, b1Var);
                } else {
                    a1Var.resultCache.f(typefaceRequest);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return l30.j0.f45804a;
    }

    public final InterfaceC3928t5<Object> b(final TypefaceRequest typefaceRequest, z30.l<? super z30.l<? super b1, l30.j0>, ? extends b1> resolveTypeface) {
        synchronized (this.lock) {
            b1 b1VarD = this.resultCache.d(typefaceRequest);
            if (b1VarD != null) {
                if (b1VarD.getCacheable()) {
                    return b1VarD;
                }
                this.resultCache.f(typefaceRequest);
            }
            try {
                b1 b1VarInvoke = resolveTypeface.invoke(new z30.l() { // from class: b6.z0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return a1.c(this.f9813a, typefaceRequest, (b1) obj);
                    }
                });
                synchronized (this.lock) {
                    try {
                        if (this.resultCache.d(typefaceRequest) == null && b1VarInvoke.getCacheable()) {
                            this.resultCache.e(typefaceRequest, b1VarInvoke);
                        }
                        l30.j0 j0Var = l30.j0.f45804a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return b1VarInvoke;
            } catch (Exception e11) {
                throw new IllegalStateException("Could not load font", e11);
            }
        }
    }
}
