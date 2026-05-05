package androidx.compose.ui.platform;

import com.adyen.threeds2.R;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidWindowInfo.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR+\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\r\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/ui/platform/f2;", "Landroidx/compose/ui/platform/o3;", "<init>", "()V", "Lkotlin/Function0;", "Landroidx/compose/ui/platform/f1;", "onInitializeContainerSize", "Ll30/j0;", "e", "(Lz30/a;)V", "a", "Lz30/a;", "Lz3/i2;", "b", "Lz3/i2;", "_containerSize", "", "<set-?>", "c", "()Z", "f", "(Z)V", "isWindowFocused", "Lh5/l0;", "value", "getKeyboardModifiers-k7X9c1A", "()I", "d", "(I)V", "keyboardModifiers", "Ll6/s;", "()J", "containerSize", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f2 implements o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private z30.a<f1> onInitializeContainerSize;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3848i2<f1> _containerSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isWindowFocused = C3886n5.e(Boolean.FALSE, null, 2, null);

    @Override // androidx.compose.ui.platform.o3
    public long a() {
        f1 f1VarC;
        if (this._containerSize == null) {
            z30.a<f1> aVar = this.onInitializeContainerSize;
            if (aVar == null || (f1VarC = aVar.invoke()) == null) {
                f1VarC = f1.INSTANCE.c();
            }
            this._containerSize = C3886n5.e(f1VarC, null, 2, null);
            this.onInitializeContainerSize = null;
        }
        InterfaceC3848i2<f1> interfaceC3848i2 = this._containerSize;
        kotlin.jvm.internal.s.f(interfaceC3848i2);
        return interfaceC3848i2.getValue().getPxSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.platform.o3
    public boolean b() {
        return ((Boolean) this.isWindowFocused.getValue()).booleanValue();
    }

    public void d(int i11) {
        p3.INSTANCE.a().setValue(h5.l0.a(i11));
    }

    public final void e(z30.a<f1> onInitializeContainerSize) {
        if (this._containerSize == null) {
            this.onInitializeContainerSize = onInitializeContainerSize;
        }
    }

    public void f(boolean z11) {
        this.isWindowFocused.setValue(Boolean.valueOf(z11));
    }
}
